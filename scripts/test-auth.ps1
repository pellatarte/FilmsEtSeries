$ErrorActionPreference = 'Stop'
$base = 'http://localhost:8086'
function Csrf { (Invoke-RestMethod "$base/auth/csrf" -WebSession $session).token }
$session = New-Object Microsoft.PowerShell.Commands.WebRequestSession
$email = Read-Host 'Email du compte existant'
$secret = Read-Host 'Mot de passe' -AsSecureString
$ptr = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($secret)
try { $body = @{email=$email;password=[Runtime.InteropServices.Marshal]::PtrToStringBSTR($ptr)} | ConvertTo-Json
Invoke-RestMethod "$base/auth/login" -Method Post -WebSession $session -Headers @{'X-XSRF-TOKEN'=(Csrf)} -ContentType 'application/json' -Body $body
Invoke-RestMethod "$base/auth/me" -WebSession $session
Invoke-RestMethod "$base/films" -WebSession $session
Invoke-RestMethod "$base/auth/logout" -Method Post -WebSession $session -Headers @{'X-XSRF-TOKEN'=(Csrf)}
} finally { [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($ptr); Remove-Variable body -ErrorAction SilentlyContinue }
