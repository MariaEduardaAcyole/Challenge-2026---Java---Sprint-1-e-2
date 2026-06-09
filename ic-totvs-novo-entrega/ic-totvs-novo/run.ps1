# Script para executar a aplicação principal

$outDir = "target\classes"
$resourceDir = "src\main\resources"

# Compilar primeiro se necessário
if (-not (Test-Path "$outDir\ic\Main.class")) {
    Write-Host "=== COMPILANDO PROJETO ===" -ForegroundColor Green
    & .\compile.ps1
    if ($LASTEXITCODE -ne 0) {
        exit 1
    }
}

# Copiar recursos
Write-Host "=== COPIANDO RECURSOS ===" -ForegroundColor Green
Copy-Item "$resourceDir\*" -Destination $outDir -Force

# Executar
Write-Host "`n=== EXECUTANDO APLICAÇÃO ===" -ForegroundColor Green
& java -cp $outDir ic.Main

if ($LASTEXITCODE -ne 0) {
    Write-Host "`n✗ Erro ao executar aplicação!" -ForegroundColor Red
} else {
    Write-Host "`n✓ Aplicação encerrada!" -ForegroundColor Green
}
