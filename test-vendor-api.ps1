#!/usr/bin/env pwsh

# Vendor Dashboard API Test Script
# Test all endpoints with the provided Bearer token

$baseUrl = "http://localhost:8080"
$token = "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJyaW5raUBnbWFpbC5jb20iLCJyb2xlIjoiU0VMTEVSIiwidXNlcklkIjoyNSwiaWF0IjoxNzY0MTkwMzAzLCJleHAiOjE3NjQyNzY3MDN9.yfNX4NHVbm240c1inWbOiv1caoFGmyqKc-Mf8Dfp_mNvFvc5QZ_4S3L_eeUlddssiuYMqL4rxUCd99MroQ7Lsw"
$headers = @{
    "Authorization" = "Bearer $token"
    "Content-Type" = "application/json"
}

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "🚀 VENDOR DASHBOARD API TEST SUITE" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Test 1: Get Vendor Products
Write-Host "📦 TEST 1: Fetch Vendor Products" -ForegroundColor Yellow
Write-Host "GET /api/products/my-products" -ForegroundColor Gray
try {
    $response = Invoke-WebRequest -Uri "$baseUrl/api/products/my-products" `
        -Headers $headers -Method GET -ErrorAction Stop
    $data = $response.Content | ConvertFrom-Json
    Write-Host "✅ SUCCESS (HTTP 200)" -ForegroundColor Green
    Write-Host "Products Found: $($data.totalElements)" -ForegroundColor White
    if ($data.data -and $data.data.Count -gt 0) {
        Write-Host "Sample Product: $($data.data[0].productName) (ID: $($data.data[0].id))" -ForegroundColor White
        $firstProductId = $data.data[0].id
    } else {
        Write-Host "No products found - will create one" -ForegroundColor Gray
        $firstProductId = $null
    }
} catch {
    Write-Host "❌ FAILED" -ForegroundColor Red
    Write-Host "Error: $($_.Exception.Message)" -ForegroundColor Red
    if ($_.Exception.Response) {
        $errorContent = [System.IO.StreamReader]::new($_.Exception.Response.GetResponseStream()).ReadToEnd()
        Write-Host "Response: $errorContent" -ForegroundColor Red
    }
}
Write-Host ""

# Test 2: Create Product
Write-Host "➕ TEST 2: Create New Product" -ForegroundColor Yellow
Write-Host "POST /api/products" -ForegroundColor Gray
$productData = @{
    name = "Test Product $(Get-Random 10000)"
    description = "This is a test product for vendor dashboard"
    price = 999.99
    stockQuantity = 50
    category = "Electronics"
    sku = "TEST-SKU-$(Get-Random 10000)"
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri "$baseUrl/api/products" `
        -Headers $headers -Method POST -Body $productData -ErrorAction Stop
    $data = $response.Content | ConvertFrom-Json
    Write-Host "✅ SUCCESS (HTTP 201)" -ForegroundColor Green
    $createdProductId = $data.data.id
    Write-Host "Created Product: $($data.data.productName) (ID: $createdProductId)" -ForegroundColor White
    Write-Host "SKU: $($data.data.sku), Price: $($data.data.unitPrice)" -ForegroundColor White
} catch {
    Write-Host "❌ FAILED" -ForegroundColor Red
    Write-Host "Error: $($_.Exception.Message)" -ForegroundColor Red
    if ($_.Exception.Response) {
        $errorContent = [System.IO.StreamReader]::new($_.Exception.Response.GetResponseStream()).ReadToEnd()
        Write-Host "Response: $errorContent" -ForegroundColor Red
    }
    $createdProductId = $null
}
Write-Host ""

# Test 3: Get Single Product
if ($createdProductId) {
    Write-Host "🔍 TEST 3: Get Product by ID" -ForegroundColor Yellow
    Write-Host "GET /api/products/$createdProductId" -ForegroundColor Gray
    try {
        $response = Invoke-WebRequest -Uri "$baseUrl/api/products/$createdProductId" `
            -Headers $headers -Method GET -ErrorAction Stop
        $data = $response.Content | ConvertFrom-Json
        Write-Host "✅ SUCCESS (HTTP 200)" -ForegroundColor Green
        Write-Host "Product: $($data.data.productName)" -ForegroundColor White
        Write-Host "Status: $($data.data.status), Stock: $($data.data.stockQuantity)" -ForegroundColor White
    } catch {
        Write-Host "❌ FAILED" -ForegroundColor Red
        Write-Host "Error: $($_.Exception.Message)" -ForegroundColor Red
    }
    Write-Host ""

    # Test 4: Update Product
    Write-Host "✏️ TEST 4: Update Product" -ForegroundColor Yellow
    Write-Host "PUT /api/products/$createdProductId" -ForegroundColor Gray
    $updateData = @{
        productName = "Updated Test Product $(Get-Random 10000)"
        unitPrice = 1299.99
        stockQuantity = 75
    } | ConvertTo-Json

    try {
        $response = Invoke-WebRequest -Uri "$baseUrl/api/products/$createdProductId" `
            -Headers $headers -Method PUT -Body $updateData -ErrorAction Stop
        $data = $response.Content | ConvertFrom-Json
        Write-Host "✅ SUCCESS (HTTP 200)" -ForegroundColor Green
        Write-Host "Updated: $($data.data.productName), New Price: $($data.data.unitPrice)" -ForegroundColor White
    } catch {
        Write-Host "❌ FAILED" -ForegroundColor Red
        Write-Host "Error: $($_.Exception.Message)" -ForegroundColor Red
    }
    Write-Host ""

    # Test 5: Update Product Status
    Write-Host "🔄 TEST 5: Update Product Status" -ForegroundColor Yellow
    Write-Host "PATCH /api/products/$createdProductId/status" -ForegroundColor Gray
    $statusData = @{
        status = "PUBLISHED"
    } | ConvertTo-Json

    try {
        $response = Invoke-WebRequest -Uri "$baseUrl/api/products/$createdProductId/status" `
            -Headers $headers -Method PATCH -Body $statusData -ErrorAction Stop
        Write-Host "✅ SUCCESS (HTTP 200)" -ForegroundColor Green
        Write-Host "Product status updated to: PUBLISHED" -ForegroundColor White
    } catch {
        Write-Host "❌ FAILED" -ForegroundColor Red
        Write-Host "Error: $($_.Exception.Message)" -ForegroundColor Red
    }
    Write-Host ""

    # Test 6: Delete Product
    Write-Host "🗑️ TEST 6: Delete Product" -ForegroundColor Yellow
    Write-Host "DELETE /api/products/$createdProductId" -ForegroundColor Gray
    try {
        $response = Invoke-WebRequest -Uri "$baseUrl/api/products/$createdProductId" `
            -Headers $headers -Method DELETE -ErrorAction Stop
        Write-Host "✅ SUCCESS (HTTP 200)" -ForegroundColor Green
        Write-Host "Product deleted successfully" -ForegroundColor White
    } catch {
        Write-Host "❌ FAILED" -ForegroundColor Red
        Write-Host "Error: $($_.Exception.Message)" -ForegroundColor Red
    }
    Write-Host ""
}
else {
    Write-Host "⚠️ Could not create product, skipping remaining tests" -ForegroundColor Yellow
}

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "✅ TEST SUITE COMPLETED" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
