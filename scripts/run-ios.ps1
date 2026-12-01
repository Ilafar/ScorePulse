param(
    [Parameter(ValueFromRemainingArguments = $true)]
    [string[]]$ExtraArgs
)

$ErrorActionPreference = 'Stop'

# Refresh PATH from Machine + User registry so Android Studio sees newly installed toolchains immediately.
$machinePath = [Environment]::GetEnvironmentVariable('Path', 'Machine')
$userPath = [Environment]::GetEnvironmentVariable('Path', 'User')
$env:Path = @($machinePath, $userPath) -join ';'

$xcross = Get-Command xcross -ErrorAction SilentlyContinue
if (-not $xcross) {
    $fallback = Join-Path $env:LOCALAPPDATA 'xcross\bin\xcross.exe'
    if (Test-Path $fallback) {
        $xcross = Get-Item $fallback
    } else {
        Write-Error "xcross is not installed. Run: irm https://raw.githubusercontent.com/arxdeus/xcross/main/install.ps1 | iex"
        exit 1
    }
}

$xcrossExe = if ($xcross.Source) { $xcross.Source } else { $xcross.FullName }

Write-Host "==> Running ScorePulse on iPhone via xcross..." -ForegroundColor Cyan
& $xcrossExe compose run @ExtraArgs
exit $LASTEXITCODE
