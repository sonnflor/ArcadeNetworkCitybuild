$Url        = "https://myberry.ddnsfree.com/shared/sn/ArcadeNetwork-1.0-SNAPSHOT.jar"
$Dateiname  = "ArcadeNetwork-1.0-SNAPSHOT.jar.new"
$ZielOrdner = "C:\Users\gemar\Documents\001-Maurice\001-Minecraft\localhost2.0proxy\lobby\plugins\"

$ErrorActionPreference = "Stop"

try {
    # Zielordner erstellen, falls nicht vorhanden
    if (-not (Test-Path -LiteralPath $ZielOrdner)) {
        New-Item -ItemType Directory -Path $ZielOrdner -Force | Out-Null
    }

    # Zielpfad zusammensetzen
    $ZielDatei = Join-Path -Path $ZielOrdner -ChildPath $Dateiname

    # Datei herunterladen
    Write-Host "Download gestartet: $Url"

    Invoke-WebRequest -Uri $Url -OutFile $ZielDatei -ErrorAction Stop

    Write-Host "Download erfolgreich abgeschlossen." -ForegroundColor Green
    Write-Host "Datei gespeichert unter: $ZielDatei"
}
catch {
    Write-Host "Download fehlgeschlagen: $($_.Exception.Message)" -ForegroundColor Red
    exit 1
}