# PowerShell script to download H2 Database JAR
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Downloading H2 Database JAR" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Create lib directory if it doesn't exist
if (-not (Test-Path "lib")) {
    New-Item -ItemType Directory -Path "lib" | Out-Null
    Write-Host "Created 'lib' directory" -ForegroundColor Green
}

$h2Url = "https://repo1.maven.org/maven2/com/h2database/h2/2.2.224/h2-2.2.224.jar"
$h2Path = "lib\h2-2.2.224.jar"

if (Test-Path $h2Path) {
    Write-Host "H2 JAR already exists at: $h2Path" -ForegroundColor Yellow
    Write-Host "Skipping download..." -ForegroundColor Yellow
} else {
    Write-Host "Downloading H2 Database JAR..." -ForegroundColor Yellow
    Write-Host "URL: $h2Url" -ForegroundColor Gray
    Write-Host ""
    
    try {
        Invoke-WebRequest -Uri $h2Url -OutFile $h2Path -UseBasicParsing
        Write-Host "Download successful!" -ForegroundColor Green
        Write-Host "File saved to: $h2Path" -ForegroundColor Green
    } catch {
        Write-Host "Download failed!" -ForegroundColor Red
        Write-Host "Error: $_" -ForegroundColor Red
        Write-Host ""
        Write-Host "Please download manually from:" -ForegroundColor Yellow
        Write-Host $h2Url -ForegroundColor Cyan
        Write-Host ""
        Write-Host "And save it to: $h2Path" -ForegroundColor Yellow
        exit 1
    }
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Setup complete!" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "You can now compile and run the project:" -ForegroundColor Yellow
Write-Host "  .\compile.bat" -ForegroundColor Cyan
Write-Host "  .\run.bat" -ForegroundColor Cyan
Write-Host ""

