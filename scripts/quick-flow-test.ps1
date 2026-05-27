$ErrorActionPreference = "Stop"
$base = "http://localhost:8080"

Write-Host "Register user"
try {
  Invoke-RestMethod -Method Post -Uri "$base/api/auth/register" -ContentType "application/json" -Body '{"firstName":"Hakan","lastName":"Polat","email":"hakan@example.com","password":"123456"}'
} catch { Write-Host "User may already exist, continuing..." }

Write-Host "Login"
$login = Invoke-RestMethod -Method Post -Uri "$base/api/auth/login" -ContentType "application/json" -Body '{"email":"hakan@example.com","password":"123456"}'
$token = $login.token
$headers = @{ Authorization = "Bearer $token" }

Write-Host "Products"
Invoke-RestMethod -Method Get -Uri "$base/api/products" -Headers $headers

Write-Host "Create order"
$order = Invoke-RestMethod -Method Post -Uri "$base/api/orders" -Headers $headers -ContentType "application/json" -Body '{"userEmail":"hakan@example.com","items":[{"productId":1,"quantity":2,"unitPrice":2499.90}]}'
$order
Write-Host "Order id: $($order.id)"
Start-Sleep -Seconds 8
Write-Host "Order after event flow"
Invoke-RestMethod -Method Get -Uri "$base/api/orders/$($order.id)" -Headers $headers
Write-Host "Notifications"
Invoke-RestMethod -Method Get -Uri "$base/api/notifications?userEmail=hakan@example.com" -Headers $headers
