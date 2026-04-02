param(
    [string]$RepoName = "android-java-eclipse",
    [string]$Visibility = "public",
    [string]$ReleaseTag = "legacy-binaries-v1",
    [string]$ReleaseTitle = "Legacy binaries v1",
    [string]$ReleaseAsset = "legacy-binaries-v1.zip"
)

$ErrorActionPreference = "Stop"

$root = Split-Path -Parent $MyInvocation.MyCommand.Path
$assetPath = Join-Path $root $ReleaseAsset

if (!(Test-Path $assetPath)) {
    throw "Arquivo de release nao encontrado: $assetPath"
}

$insideRepo = git rev-parse --is-inside-work-tree 2>$null
if ($LASTEXITCODE -ne 0 -or $insideRepo -ne "true") {
    throw "A pasta atual nao esta em um repositorio Git valido."
}

$remoteUrl = git remote get-url origin 2>$null
if ($LASTEXITCODE -ne 0 -or [string]::IsNullOrWhiteSpace($remoteUrl)) {
    gh repo create $RepoName --$Visibility --source . --remote origin --push
}
else {
    git push -u origin HEAD
}

$releaseNotes = @"
Pacote historico com APKs e JARs legados preservados a partir do workspace Eclipse.

Conteudo:
- APKs selecionados dos projetos que aparentam estar mais completos
- JARs de bibliotecas/projetos utilitarios considerados relevantes para preservacao

Observacao:
- Os binarios de build transitorios continuam fora do versionamento do codigo-fonte
- Este pacote existe como snapshot historico do acervo
"@

gh release create $ReleaseTag $assetPath --title $ReleaseTitle --notes $releaseNotes
