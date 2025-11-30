# Vendor Dashboard API Tests

## Setup
```powershell
$token = "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJyaW5raUBnbWFpbC5jb20iLCJyb2xlIjoiU0VMTEVSIiwidXNlcklkIjoyNSwiaWF0IjoxNzY0MTkwMzAzLCJleHAiOjE3NjQyNzY3MDN9.yfNX4NHVbm240c1inWbOiv1caoFGmyqKc-Mf8Dfp_mNvFvc5QZ_4S3L_eeUlddssiuYMqL4rxUCd99MroQ7Lsw"
$base = "http://localhost:8080"
$headers = @{
    "Authorization" = "Bearer $token"
    "Content-Type" = "application/json"
}
```

## Test 1: Get Vendor Products
```powershell
$response = Invoke-WebRequest -Uri "$base/api/products/my-products" -Headers $headers -Method GET
$response.Content | ConvertFrom-Json | ConvertTo-Json -Depth 10
```

**Expected**: HTTP 200 with list of products (or empty if no products)

---

## Test 2: Create Product
```powershell
$product = @{
    name = "Premium Laptop"
    description = "High-end laptop for professionals"
    price = 89999.00
    stockQuantity = 25
    category = "Electronics"
    sku = "LAPTOP-001"
} | ConvertTo-Json

$response = Invoke-WebRequest -Uri "$base/api/products" -Headers $headers -Method POST -Body $product
$response.Content | ConvertFrom-Json | ConvertTo-Json -Depth 10
```

**Expected**: HTTP 201 with created product data and ID

---

## Test 3: Get Single Product
After Test 2, get the product ID and run:

```powershell
$productId = 1  # Replace with actual ID from Test 2
$response = Invoke-WebRequest -Uri "$base/api/products/$productId" -Headers $headers -Method GET
$response.Content | ConvertFrom-Json | ConvertTo-Json -Depth 10
```

**Expected**: HTTP 200 with product details

---

## Test 4: Update Product
```powershell
$productId = 1  # Replace with actual ID
$update = @{
    productName = "Updated Premium Laptop Pro"
    unitPrice = 99999.00
    stockQuantity = 30
} | ConvertTo-Json

$response = Invoke-WebRequest -Uri "$base/api/products/$productId" -Headers $headers -Method PUT -Body $update
$response.Content | ConvertFrom-Json | ConvertTo-Json -Depth 10
```

**Expected**: HTTP 200 with updated product

---

## Test 5: Update Product Status
```powershell
$productId = 1  # Replace with actual ID
$status = @{
    status = "PUBLISHED"
} | ConvertTo-Json

$response = Invoke-WebRequest -Uri "$base/api/products/$productId/status" -Headers $headers -Method PATCH -Body $status
$response.Content
```

**Expected**: HTTP 200

---

## Test 6: Delete Product
```powershell
$productId = 1  # Replace with actual ID
$response = Invoke-WebRequest -Uri "$base/api/products/$productId" -Headers $headers -Method DELETE
$response.Content
```

**Expected**: HTTP 200 with success message

---

## What We Fixed

1. **Lazy Loading Issue**: Added `@Transactional(readOnly = true)` to product fetch methods
2. **Safe Collection Access**: Try-catch blocks for lazy-loaded collections in convertToDto()
3. **JWT Token**: Using provided token from Rinki user (ID: 25, SELLER role)

## Expected Results After Fix

All endpoints should now work without LazyInitializationException errors.
