# Script PowerShell pour compiler et exécuter SmartBooking

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  SmartBooking Platform - Build Script" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Créer le dossier bin s'il n'existe pas
if (-not (Test-Path "bin")) {
    Write-Host "Création du dossier bin..." -ForegroundColor Yellow
    New-Item -ItemType Directory -Path "bin" | Out-Null
}

# Compiler le projet
Write-Host "Compilation du projet..." -ForegroundColor Yellow
javac -encoding UTF-8 -d bin src/models/*.java src/factory/*.java src/strategy/*.java src/observer/*.java src/decorator/*.java src/services/*.java src/gui/*.java src/Main.java

if ($LASTEXITCODE -eq 0) {
    Write-Host "✓ Compilation réussie!" -ForegroundColor Green
    Write-Host ""
    Write-Host "Lancement de l'application..." -ForegroundColor Yellow
    Write-Host ""
    
    # Exécuter l'application
    java -cp bin Main
} else {
    Write-Host "✗ Erreur de compilation!" -ForegroundColor Red
    exit 1
}
