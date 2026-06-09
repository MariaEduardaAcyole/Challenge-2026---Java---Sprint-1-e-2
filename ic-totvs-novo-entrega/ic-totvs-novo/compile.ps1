# Script para compilar o projeto sem Maven

$srcDir = "src\main\java"
$outDir = "target\classes"

# Criar diretório de saída
New-Item -ItemType Directory -Force -Path $outDir | Out-Null

# Copiar recursos
Copy-Item "src\main\resources\*" -Destination $outDir -Force 2>$null

Write-Host "=== COMPILANDO CÓDIGO PRINCIPAL ===" -ForegroundColor Green

# Compilar código principal
$files = Get-ChildItem -Path $srcDir -Filter "*.java" -Recurse
$javaFiles = @()
foreach ($file in $files) {
    $javaFiles += $file.FullName
}

if ($javaFiles.Count -gt 0) {
    & javac -d $outDir -encoding UTF-8 @javaFiles
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✓ Compilação bem-sucedida!" -ForegroundColor Green
    } else {
        Write-Host "✗ Erro na compilação!" -ForegroundColor Red
        exit 1
    }
} else {
    Write-Host "Nenhum arquivo .java encontrado em $srcDir" -ForegroundColor Red
    exit 1
}
