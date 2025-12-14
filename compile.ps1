# Script PowerShell pour compiler uniquement

Write-Host "Compilation du projet SmartBooking..." -ForegroundColor Yellow

# Créer le dossier bin s'il n'existe pas
if (-not (Test-Path "bin")) {
    New-Item -ItemType Directory -Path "bin" | Out-Null
}

# Compiler
javac -encoding UTF-8 -d bin src/models/*.java src/factory/*.java src/strategy/*.java src/observer/*.java src/decorator/*.java src/services/*.java src/gui/*.java src/Main.java

if ($LASTEXITCODE -eq 0) {
    Write-Host "✓ Compilation réussie!" -ForegroundColor Green
} else {
    Write-Host "✗ Erreur de compilation!" -ForegroundColor Red
    exit 1
}
