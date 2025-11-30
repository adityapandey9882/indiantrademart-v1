# ============================================================================
# Test Admin Login
# ============================================================================

$baseUrl = "http://localhost:8080"

Write-Host "`n🧪 Testing Admin Login...`n" -ForegroundColor Cyan

# Test Admin Login
$loginBody = @{
    emailOrPhone = "admin@indiantrademart.com"
    password = "Admin@123"
} | ConvertTo-Json

Write-Host "Attempting admin login..." -ForegroundColor Yellow
Write-Host "Email: admin@indiantrademart.com" -ForegroundColor White
Write-Host "Password: Admin@123`n" -ForegroundColor White

try {
    $response = Invoke-RestMethod -Uri "$baseUrl/api/v1/auth/user/login" `
        -Method POST `
        -Body $loginBody `
        -ContentType "application/json" `
        -TimeoutSec 30 `
        -ErrorAction Stop
    
    Write-Host "✅ Admin Login Successful!" -ForegroundColor Green
    Write-Host "`nResponse:" -ForegroundColor Cyan
    $response | ConvertTo-Json -Depth 10
    Write-Host ""
}
catch {
    Write-Host "❌ Admin Login Failed!" -ForegroundColor Red
    Write-Host "Error: $($_.Exception.Message)`n" -ForegroundColor Red
    
    if ($_.Exception.Response) {
        $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
        $reader.BaseStream.Position = 0
        $responseBody = $reader.ReadToEnd()
        Write-Host "Response Body: $responseBody`n" -ForegroundColor Yellow
    }
}

Write-Host "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━`n" -ForegroundColor DarkGray
