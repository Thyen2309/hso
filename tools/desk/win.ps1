$sig = @'
using System;
using System.Text;
using System.Collections.Generic;
using System.Runtime.InteropServices;
public class Win32 {
    [DllImport("user32.dll")] public static extern bool EnumWindows(EnumWindowsProc lpEnumFunc, IntPtr lParam);
    public delegate bool EnumWindowsProc(IntPtr hWnd, IntPtr lParam);
    [DllImport("user32.dll")] public static extern int GetWindowText(IntPtr hWnd, StringBuilder text, int count);
    [DllImport("user32.dll")] public static extern bool IsWindowVisible(IntPtr hWnd);
    [DllImport("user32.dll")] public static extern bool GetWindowRect(IntPtr hWnd, out RECT lpRect);
    [DllImport("user32.dll")] public static extern IntPtr GetForegroundWindow();
    [DllImport("user32.dll")] public static extern bool SetForegroundWindow(IntPtr hWnd);
    [DllImport("user32.dll")] public static extern bool ShowWindow(IntPtr hWnd, int nCmdShow);
    [DllImport("user32.dll")] public static extern bool SetWindowPos(IntPtr hWnd, IntPtr after, int x, int y, int cx, int cy, uint flags);
    [StructLayout(LayoutKind.Sequential)] public struct RECT { public int Left, Top, Right, Bottom; }
    public static List<string> List() {
        List<string> res = new List<string>();
        EnumWindows(delegate(IntPtr h, IntPtr l) {
            if (!IsWindowVisible(h)) return true;
            StringBuilder sb = new StringBuilder(256);
            GetWindowText(h, sb, 256);
            string t = sb.ToString();
            if (t.Length > 0) {
                RECT r;
                GetWindowRect(h, out r);
                res.Add(h.ToInt64() + "|" + r.Left + "|" + r.Top + "|" + r.Right + "|" + r.Bottom + "|" + t);
            }
            return true;
        }, IntPtr.Zero);
        return res;
    }
    public static void Focus(long h) {
        IntPtr p = new IntPtr(h);
        ShowWindow(p, 9); // SW_RESTORE
        SetWindowPos(p, new IntPtr(-1), 0,0,0,0, 0x0001 | 0x0002); // TOPMOST, NOSIZE, NOMOVE
        SetWindowPos(p, new IntPtr(-2), 0,0,0,0, 0x0001 | 0x0002); // NOTOPMOST
        SetForegroundWindow(p);
    }
}
'@
Add-Type -TypeDefinition $sig
if ($args.Count -ge 1 -and $args[0] -eq "focus") {
    [Win32]::Focus([long]$args[1])
    Write-Output ("focused " + $args[1])
} else {
    [Win32]::List() | ForEach-Object { Write-Output $_ }
}
