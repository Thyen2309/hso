param(
    [string]$JarPath = (Join-Path (Split-Path -Parent $PSScriptRoot) 'release\KnightOnline_v404.jar')
)

$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $PSScriptRoot
$jdk = Join-Path $root 'tools\jdk8\jdk8u514-b01\bin'
$midp = Join-Path $root 'tools\f2p\freej2me_plus.jar'
$temp = Join-Path $env:TEMP ('hso-midlet-verify-' + [guid]::NewGuid().ToString('N'))
New-Item -ItemType Directory -Path $temp | Out-Null

try {
    $javaSource = @'
import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;

public final class VerifyMidlet {
    public static void main(String[] args) throws Exception {
        URL jar = new File(args[0]).toURI().toURL();
        URLClassLoader loader = new URLClassLoader(
            new URL[] { jar }, VerifyMidlet.class.getClassLoader());
        Class<?> midlet = Class.forName("com.silverknight.TemMidlet", true, loader);
        System.out.println("MIDlet class loaded and verified: " + midlet.getName());
    }
}
'@
    $sourcePath = Join-Path $temp 'VerifyMidlet.java'
    Set-Content -LiteralPath $sourcePath -Value $javaSource -Encoding ASCII
    & (Join-Path $jdk 'javac.exe') -cp $midp -d $temp $sourcePath
    if ($LASTEXITCODE -ne 0) { throw 'Could not compile MIDlet verifier.' }
    & (Join-Path $jdk 'java.exe') -Xverify:all -cp "$temp;$midp" VerifyMidlet $JarPath
    if ($LASTEXITCODE -ne 0) { throw 'MIDlet class verification failed.' }
}
finally {
    Remove-Item -LiteralPath $temp -Recurse -Force -ErrorAction SilentlyContinue
}
