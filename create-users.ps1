# ============================================================================
# Create Test Users - Admin, HR, CTO, Employee
# ============================================================================
# Run this script after starting the backend on localhost:8080
# PowerShell script to create users via API

$baseUrl = "http://localhost:8080"

Write-Host "`n🚀 Creating test users for Indian Trade Mart Backend...`n" -ForegroundColor Cyan

# Function to create user
function Create-User {
    param (
        [string]$endpoint,
        [string]$name,
        [string]$email,
        [string]$phone,
        [string]$password,
        [string]$role
    )
    
    $body = @{
        name = $name
        email = $email
        phone = $phone
        password = $password
    } | ConvertTo-Json
    
    Write-Host "Creating $role - $name ($email)..." -ForegroundColor Yellow
    
    try {
        $response = Invoke-RestMethod -Uri "$baseUrl$endpoint" `
            -Method POST `
            -Body $body `
            -ContentType "application/json" `
            -ErrorAction Stop
        
        Write-Host "✅ $role created successfully: $response`n" -ForegroundColor Green
    }
    catch {
        Write-Host "❌ Failed to create $role : $($_.Exception.Message)`n" -ForegroundColor Red
    }
}

# ============================================================================
# Create Users
# ============================================================================

# 1. Admin User
Create-User -endpoint "/auth/admin/register" `
    -name "Admin User" `
    -email "admin@indiantrademart.com" `
    -phone "9999999901" `
    -password "Admin@123" `
    -role "ADMIN"

Start-Sleep -Seconds 1

# 2. HR (Support) User
Create-User -endpoint "/auth/support/register" `
    -name "HR Manager" `
    -email "hr@indiantrademart.com" `
    -phone "9999999902" `
    -password "HR@123" `
    -role "HR (SUPPORT)"

Start-Sleep -Seconds 1

# 3. CTO User
Create-User -endpoint "/auth/cto/register" `
    -name "CTO Tech Lead" `
    -email "cto@indiantrademart.com" `
    -phone "9999999903" `
    -password "CTO@123" `
    -role "CTO"

Start-Sleep -Seconds 1

# 4. Employee (Data Entry User)
Create-User -endpoint "/auth/data-entry/register" `
    -name "Employee User" `
    -email "employee@indiantrademart.com" `
    -phone "9999999904" `
    -password "Employee@123" `
    -role "EMPLOYEE (DATA_ENTRY)"

Write-Host "`n✅ All users created successfully!`n" -ForegroundColor Green
Write-Host "📋 User Credentials:" -ForegroundColor Cyan
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" -ForegroundColor DarkGray
Write-Host "1. Admin     : admin@indiantrademart.com     | Admin@123" -ForegroundColor White
Write-Host "2. HR        : hr@indiantrademart.com        | HR@123" -ForegroundColor White
Write-Host "3. CTO       : cto@indiantrademart.com       | CTO@123" -ForegroundColor White
Write-Host "4. Employee  : employee@indiantrademart.com  | Employee@123" -ForegroundColor White
Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━`n" -ForegroundColor DarkGray
