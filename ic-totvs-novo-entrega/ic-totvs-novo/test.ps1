# Script para compilar testes e rodar com JUnit

$srcDir = "src\main\java"
$testDir = "src\test\java"
$outDir = "target\classes"
$testOutDir = "target\test-classes"

# Compilar código principal primeiro
Write-Host "=== COMPILANDO CÓDIGO PRINCIPAL ===" -ForegroundColor Green
New-Item -ItemType Directory -Force -Path $outDir | Out-Null
$mainFiles = Get-ChildItem -Path $srcDir -Filter "*.java" -Recurse
$mainJavaFiles = @()
foreach ($file in $mainFiles) {
    $mainJavaFiles += $file.FullName
}

if ($mainJavaFiles.Count -gt 0) {
    & javac -d $outDir -encoding UTF-8 @mainJavaFiles
}

# Compilar testes
Write-Host "`n=== COMPILANDO TESTES ===" -ForegroundColor Green
New-Item -ItemType Directory -Force -Path $testOutDir | Out-Null
$testFiles = Get-ChildItem -Path $testDir -Filter "*.java" -Recurse
$testJavaFiles = @()
foreach ($file in $testFiles) {
    $testJavaFiles += $file.FullName
}

if ($testJavaFiles.Count -gt 0) {
    & javac -cp "$outDir;." -d $testOutDir -encoding UTF-8 @testJavaFiles
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✓ Compilação de testes bem-sucedida!" -ForegroundColor Green
    } else {
        Write-Host "✗ Erro ao compilar testes!" -ForegroundColor Red
        exit 1
    }
}

Write-Host "`nℹ Nota: Para rodar JUnit 5, você precisa de Maven ou das JARs do JUnit." -ForegroundColor Cyan
Write-Host "Recomendação: Instale Maven para testar facilmente." -ForegroundColor Cyan
