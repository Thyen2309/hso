param(
  [Parameter(Mandatory=$true)][string]$Action,   # click|rclick|key|move
  [int]$X = 0,
  [int]$Y = 0,
  [int]$Key = 0
)
$ErrorActionPreference = 'Stop'
Add-Type -TypeDefinition @"
using System;
using System.Runtime.InteropServices;
public class Fg {
  [DllImport("user32.dll")] public static extern void keybd_event(byte vk, byte scan, uint flags, IntPtr extra);
  [DllImport("user32.dll")] public static extern bool SetForegroundWindow(IntPtr h);
  [DllImport("user32.dll")] public static extern IntPtr GetForegroundWindow();
  [DllImport("user32.dll")] public static extern bool BringWindowToTop(IntPtr h);
  [DllImport("user32.dll")] public static extern IntPtr SetActiveWindow(IntPtr h);
  public static IntPtr Find(string title) {
    IntPtr found = IntPtr.Zero;
    foreach (System.Diagnostics.Process p in System.Diagnostics.Process.GetProcesses()) {
      try { if (p.MainWindowTitle == title) { found = p.MainWindowHandle; break; } } catch {}
    }
    return found;
  }
  public static IntPtr Ensure(string title) {
    IntPtr h = Find(title);
    if (h == IntPtr.Zero) return IntPtr.Zero;
    if (GetForegroundWindow() == h) return h;
    keybd_event(0x12, 0, 0, IntPtr.Zero);
    System.Threading.Thread.Sleep(40);
    keybd_event(0x12, 0, 2, IntPtr.Zero);
    System.Threading.Thread.Sleep(120);
    BringWindowToTop(h);
    SetActiveWindow(h);
    SetForegroundWindow(h);
    System.Threading.Thread.Sleep(300);
    return h;
  }
}
"@
$h = [Fg]::Ensure('HERO Emulator')
if ($h -eq [IntPtr]::Zero) { Write-Error 'HERO window not found'; exit 1 }
$jdk = 'D:\hso\tools\jdk8\jdk8u514-b01\bin'
$out = 'D:\hso\tools\desk\build'
switch ($Action) {
  'click'  { & "$jdk\java.exe" -cp $out Desk click $X $Y }
  'rclick' { & "$jdk\java.exe" -cp $out Desk rclick $X $Y }
  'move'   { & "$jdk\java.exe" -cp $out Desk move $X $Y }
  'key'    { & "$jdk\java.exe" -cp $out Desk key $Key }
  default  { Write-Error "unknown action $Action"; exit 1 }
}
"fg=$h action=$Action"
