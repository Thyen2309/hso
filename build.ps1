# build.ps1 - build mod va patch THANG vao KnightOnline_v404.jar (idempotent)
# powershell -ExecutionPolicy Bypass -File E:\hso\build.ps1

$ErrorActionPreference = 'Stop'
$root   = Split-Path -Parent $MyInvocation.MyCommand.Path
$jdk    = "$root\tools\jdk8\jdk8u514-b01\bin"
$target = "$root\KnightOnline_v404.jar"
$tmp    = "$root\work\KnightOnline_v404.tmp.jar"

New-Item -ItemType Directory -Force "$root\build\mod", "$root\build\inject", "$root\build\stub", "$root\work", "$root\dist", "$root\release" | Out-Null
Remove-Item "$root\build\mod\*" -Recurse -Force -ErrorAction SilentlyContinue

Write-Host '== compile MIDP stubs =='
& "$jdk\javac.exe" -nowarn -source 1.4 -target 1.4 -d "$root\build\stub" (Get-ChildItem -Recurse "$root\tools\stub\*.java").FullName
if ($LASTEXITCODE -ne 0) { throw 'compile stubs failed' }

Write-Host '== compile mod helpers (full source: HsoMaxStat dung varargs/enhanced-for) =='
& "$jdk\javac.exe" -nowarn -encoding UTF-8 -d "$root\build\mod" "$root\src\mod\HsoMaxStat.java"
if ($LASTEXITCODE -ne 0) { throw 'compile mod helpers failed' }

Write-Host '== compile mod =='
$modSrc = Get-ChildItem "$root\src\mod\*.java" | Where-Object { $_.Name -ne 'HsoMaxStat.java' }
& "$jdk\javac.exe" -nowarn -encoding UTF-8 -source 1.4 -target 1.4 -cp "$root\build\mod;$target;$root\build\stub;$root\tools\f2p\freej2me_plus.jar" -d "$root\build\mod" $modSrc.FullName
if ($LASTEXITCODE -ne 0) { throw 'compile mod failed' }

Write-Host '== compile injector =='
& "$jdk\javac.exe" -nowarn -cp "$root\tools\asm.jar" -d "$root\build\inject" (Get-ChildItem "$root\tools\src\*.java").FullName
if ($LASTEXITCODE -ne 0) { throw 'compile injector failed' }

Write-Host '== patch jar =='
& "$jdk\java.exe" -cp "$root\tools\asm.jar;$root\build\inject" Inject $target "$root\build\mod" $tmp
if ($LASTEXITCODE -ne 0) { throw 'inject failed' }

Copy-Item $tmp $target -Force
Remove-Item $tmp -Force -ErrorAction SilentlyContinue
Copy-Item $target "$root\dist\KnightOnline_mod.jar" -Force
# Ban phat hanh: chi 1 file jar duy nhat, copy sang may khac la chay.
Copy-Item $target "$root\release\KnightOnline_v404.jar" -Force

Write-Host "== done: $target ==" -ForegroundColor Green
Write-Host "== release: $root\release\KnightOnline_v404.jar ==" -ForegroundColor Green
