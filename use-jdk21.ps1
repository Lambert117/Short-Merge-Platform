param(
    [string]$JdkPath = ""
)

$ErrorActionPreference = "Stop"

function Resolve-Jdk21Path {
    param([string]$InputPath)

    if ($InputPath -and (Test-Path $InputPath)) {
        return (Resolve-Path $InputPath).Path
    }

    $candidates = @(
        "F:\jdk21\jdk-21.0.11",
        "C:\Program Files\Java\jdk-21",
        "C:\Program Files\Java\jdk-21.0.8",
        "C:\Program Files\Eclipse Adoptium",
        "C:\Program Files\Microsoft",
        "D:\JDK21",
        "D:\jdk-21"
    )

    foreach ($candidate in $candidates) {
        if (-not (Test-Path $candidate)) {
            continue
        }

        if ((Split-Path $candidate -Leaf) -like "jdk-21*") {
            return (Resolve-Path $candidate).Path
        }

        $match = Get-ChildItem -Path $candidate -Directory -Filter "jdk-21*" -ErrorAction SilentlyContinue |
            Select-Object -First 1
        if ($match) {
            return $match.FullName
        }
    }

    throw "JDK 21 was not found. Run: .\use-jdk21.ps1 -JdkPath `"C:\Path\To\jdk-21`""
}

$resolvedJdkPath = Resolve-Jdk21Path -InputPath $JdkPath
$env:JAVA_HOME = $resolvedJdkPath
$env:Path = "$env:JAVA_HOME\bin;$env:Path"

Write-Host "JAVA_HOME=$env:JAVA_HOME"
java -version
mvn -version
