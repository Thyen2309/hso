param(
  [Parameter(Mandatory=$true)][string]$Out,
  [switch]$Crop,           # crop to game canvas
  [int]$X=20, [int]$Y=20, [int]$W=470, [int]$H=720
)
$ErrorActionPreference = 'Stop'
Add-Type -ReferencedAssemblies System.Drawing -TypeDefinition @"
using System;
using System.Runtime.InteropServices;
using System.Drawing;
public class HeroCap {
  [DllImport("user32.dll")] public static extern bool PrintWindow(IntPtr h, IntPtr hdc, uint flags);
  [DllImport("user32.dll")] public static extern bool GetWindowRect(IntPtr h, out RECT r);
  [DllImport("user32.dll")] public static extern bool ShowWindow(IntPtr h, int n);
  [DllImport("user32.dll")] public static extern bool SetWindowPos(IntPtr h, IntPtr a, int x,int y,int w,int t,uint f);
  [StructLayout(LayoutKind.Sequential)] public struct RECT { public int l,t,r,b; }
  public static IntPtr H = IntPtr.Zero;
  public static string Fix(string path) {
    ShowWindow(H, 9);
    SetWindowPos(H, new IntPtr(-1), 20,20,470,720, 0x40|0x10);  // SHOWWINDOW|NOACTIVATE: force pos+size+topmost
    System.Threading.Thread.Sleep(500);
    RECT r; GetWindowRect(H, out r);
    Bitmap bmp = new Bitmap(r.r-r.l, r.b-r.t);
    using(Graphics g = Graphics.FromImage(bmp)) { IntPtr hdc=g.GetHdc(); PrintWindow(H,hdc,2); g.ReleaseHdc(hdc); }
    bmp.Save(path, System.Drawing.Imaging.ImageFormat.Png); return (r.r-r.l)+"x"+(r.b-r.t);
  }
}
"@
$p = Get-Process javaw -ErrorAction SilentlyContinue | Where-Object { $_.MainWindowTitle -eq 'HERO Emulator' } | Select-Object -First 1
if (-not $p) { Write-Error 'HERO not running'; exit 1 }
[HeroCap]::H = $p.MainWindowHandle
$raw = "$Out.raw.png"
$sz = [HeroCap]::Fix($raw)
Write-Host "captured $sz -> $Out.raw.png"
if ($Crop) {
  $src = [System.Drawing.Image]::FromFile($raw)
  $rect = New-Object System.Drawing.Rectangle($X, $Y, $W, $H)
  $s = 2.0
  $bmp = New-Object System.Drawing.Bitmap([int]($W*$s), [int]($H*$s))
  $g = [System.Drawing.Graphics]::FromImage($bmp)
  $g.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::NearestNeighbor
  $g.DrawImage($src, (New-Object System.Drawing.Rectangle(0,0,$bmp.Width,$bmp.Height)), $rect, [System.Drawing.GraphicsUnit]::Pixel)
  $g.Dispose(); $bmp.Save($Out); $bmp.Dispose(); $src.Dispose()
  Write-Host "cropped -> $Out"
}
