$ErrorActionPreference = "Stop"
Set-Location $PSScriptRoot



Write-Host "Building TarkaVed AI..." -ForegroundColor Cyan


# Load environment variables from .env
Get-Content "$PSScriptRoot\.env" | ForEach-Object {
    if ($_ -match '^\s*([^#=\s]+)\s*=(.*)$') {
        $key = $Matches[1].Trim()
        $value = $Matches[2].Trim()

        [System.Environment]::SetEnvironmentVariable(
            $key, $value, "Process"
        )
    }
}

Write-Host "AI Mode: $env:AI_MODE"
Write-Host "AI Model: $env:AI_MODEL"

Write-Host "Starting Judge Agent..." -ForegroundColor Green

Start-Process powershell -ArgumentList '-NoExit', '-Command',
    'java -jar judge-agent/target/judge-agent-0.1.0.jar'

Start-Sleep -Seconds 5

Write-Host "Starting Prosecution Agent..." -ForegroundColor Green

Start-Process powershell -ArgumentList '-NoExit', '-Command',
    'java -jar prosecution-agent/target/prosecution-agent-0.1.0.jar'

Write-Host "Starting Defense Agent..." -ForegroundColor Green

Start-Process powershell -ArgumentList '-NoExit', '-Command',
    'java -jar defense-agent/target/defense-agent-0.1.0.jar'

Write-Host "All agents launched!" -ForegroundColor Cyan