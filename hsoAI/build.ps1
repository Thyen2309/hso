# build.ps1 - build HSO AI (project rieng, KHONG dung file cua ..\hso)
#
# - Doc tool dung chung o ..\tools (chi doc, khong sua).
# - Patch vao ban copy: base\KnightOnline_v404.jar (khong dung file goc).
# - Xuat ra: dist\KnightOnline_hsoAI.jar + release\KnightOnline_hsoAI.jar

$ErrorActionPreference = 'Stop'
$root   = Split-Path -Parent $MyInvocation.MyCommand.Path
$tools  = (Resolve-Path "$root\..\tools").Path
$jdk    = "$tools\jdk8\jdk8u514-b01\bin"
$asm    = "$tools\asm.jar"
$base   = "$root\base\KnightOnline_v404.jar"
$target = "$root\work\KnightOnline_hsoAI.jar"
$tmp    = "$root\work\KnightOnline_hsoAI.tmp.jar"

if (!(Test-Path "$jdk\javac.exe")) { throw "khong thay JDK: $jdk" }
if (!(Test-Path $asm))            { throw "khong thay ASM: $asm" }
if (!(Test-Path $base))           { throw "khong thay base jar: $base" }

New-Item -ItemType Directory -Force "$root\build\mod", "$root\build\inject", "$root\build\stub", "$root\work", "$root\dist", "$root\release" | Out-Null

# Xoa class cu de khong con sot class da bo.
Remove-Item "$root\build\mod\*" -Recurse -Force -ErrorAction SilentlyContinue
Remove-Item "$root\build\inject\*" -Recurse -Force -ErrorAction SilentlyContinue
Remove-Item "$root\build\stub\*" -Recurse -Force -ErrorAction SilentlyContinue

Write-Host '== copy base jar (khong dung file goc) =='
Copy-Item $base $target -Force

Write-Host '== compile MIDP stubs =='
& "$jdk\javac.exe" -nowarn -source 1.4 -target 1.4 -d "$root\build\stub" (Get-ChildItem -Recurse "$tools\stub\*.java").FullName
if ($LASTEXITCODE -ne 0) { throw 'compile stubs failed' }

Write-Host '== compile HSO AI mod =='
& "$jdk\javac.exe" -nowarn -source 1.4 -target 1.4 -cp "$target;$root\build\stub;$tools\f2p\freej2me_plus.jar" -d "$root\build\mod" (Get-ChildItem "$root\src\mod\*.java").FullName
if ($LASTEXITCODE -ne 0) { throw 'compile mod failed' }

Write-Host '== compile injector =='
& "$jdk\javac.exe" -nowarn -cp "$asm" -d "$root\build\inject" (Get-ChildItem "$tools\src\*.java").FullName
if ($LASTEXITCODE -ne 0) { throw 'compile injector failed' }

Write-Host '== patch jar (ban copy) =='
& "$jdk\java.exe" -cp "$asm;$root\build\inject" Inject $target "$root\build\mod" $tmp
if ($LASTEXITCODE -ne 0) { throw 'inject failed' }

Copy-Item $tmp $target -Force
Remove-Item $tmp -Force -ErrorAction SilentlyContinue
Copy-Item $target "$root\dist\KnightOnline_hsoAI.jar" -Force
Copy-Item $target "$root\release\KnightOnline_hsoAI.jar" -Force

Write-Host "== done: $target ==" -ForegroundColor Green
Write-Host "== release: $root\release\KnightOnline_hsoAI.jar ==" -ForegroundColor Green
