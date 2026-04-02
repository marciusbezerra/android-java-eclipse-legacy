param(
    [string]$OutputDirectory = "_release_assets",
    [string]$ZipName = "legacy-binaries-v1.zip"
)

$ErrorActionPreference = "Stop"

$root = Split-Path -Parent $MyInvocation.MyCommand.Path
$outputPath = Join-Path $root $OutputDirectory
$zipPath = Join-Path $root $ZipName

$files = @(
    "AutoCompleteAndCustomizedToast\bin\ListTest.apk",
    "Foto e Video do SD\bin\Foto e Video do SD.apk",
    "MCB Pratice in Fragment\bin\MCB Pratice in Fragment.apk",
    "MCB Sms\bin\MCB Sms.apk",
    "MCBServiceApplication\bin\MCBServiceApplication.apk",
    "MovieCollection\bin\MovieCollection.apk",
    "PushNotifications\bin\PushNotifications.apk",
    "Task Counter\bin\Task Counter.apk",
    "TestScroll\bin\TestScroll.apk",
    "TestWidgets\bin\TestWidgets.apk",
    "VeicaMobile\bin\VeicaMobile.apk",
    "FileExplorer\bin\fileexplorer.jar",
    "MCB Utils\bin\mcb utils.jar",
    "appcompat_v7\bin\appcompat_v7.jar",
    "google-play-services_lib\bin\google-play-services_lib.jar"
)

if (!(Test-Path $outputPath)) {
    New-Item -ItemType Directory -Path $outputPath | Out-Null
}
else {
    Get-ChildItem -LiteralPath $outputPath -File -ErrorAction SilentlyContinue | Remove-Item -Force -ErrorAction SilentlyContinue
}

$copied = @()
$missing = @()

foreach ($relativePath in $files) {
    $sourcePath = Join-Path $root $relativePath
    if (Test-Path $sourcePath) {
        $destinationName = $relativePath -replace '[\\/:*?"<>|]', ' - '
        $destinationPath = Join-Path $outputPath $destinationName
        Copy-Item -LiteralPath $sourcePath -Destination $destinationPath -Force
        $copied += [pscustomobject]@{
            Source = $relativePath
            Output = $destinationName
            SizeKB = [math]::Round((Get-Item -LiteralPath $sourcePath).Length / 1KB, 2)
        }
    }
    else {
        $missing += $relativePath
    }
}

if (Test-Path $zipPath) {
    Remove-Item -Force $zipPath
}

$pythonScript = @"
from pathlib import Path
import zipfile

output_dir = Path(r"$outputPath")
zip_path = Path(r"$zipPath")

with zipfile.ZipFile(zip_path, "w", compression=zipfile.ZIP_DEFLATED) as archive:
    for file_path in sorted(output_dir.iterdir()):
        if file_path.is_file():
            archive.write(file_path, arcname=file_path.name)
"@

$pythonScript | python -

Write-Host "Arquivos copiados:" -ForegroundColor Cyan
$copied | Format-Table -AutoSize

if ($missing.Count -gt 0) {
    Write-Host ""
    Write-Host "Arquivos não encontrados:" -ForegroundColor Yellow
    $missing | ForEach-Object { Write-Host "- $_" }
}

Write-Host ""
Write-Host "Pacote gerado em: $zipPath" -ForegroundColor Green
