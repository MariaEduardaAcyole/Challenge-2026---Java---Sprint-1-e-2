$srcDir = "src\main\java"
$outDir = "target\classes"

New-Item -ItemType Directory -Force -Path $outDir | Out-Null
Copy-Item "src\main\resources\*" -Destination $outDir -Force 2>$null

Write-Host "=== COMPILANDO ===" -ForegroundColor Green

$files = Get-ChildItem -Path $srcDir -Filter "*.java" -Recurse
$javaFiles = $files.FullName

& javac -d $outDir -encoding UTF-8 $javaFiles

if ($LASTEXITCODE -eq 0) {
    Write-Host "OK!" -ForegroundColor Green
} else {
    Write-Host "ERRO!" -ForegroundColor Red
}
