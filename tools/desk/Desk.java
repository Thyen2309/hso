import java.awt.Robot;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/** Cong cu dieu khien desktop cho test: capture / click / key / type / wheel. */
public class Desk {
    public static void main(String[] a) throws Exception {
        if (a.length == 0) {
            System.out.println("usage: capture <png> | click <x> <y> | rclick <x> <y> | move <x> <y> | key <code> | type <text> | wheel <n>");
            return;
        }
        Robot r = new Robot();
        r.setAutoDelay(40);
        String cmd = a[0];
        if ("size".equals(cmd)) {
            java.awt.Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
            System.out.println("screen " + d.width + "x" + d.height);
        } else if ("probe".equals(cmd)) {
            int x = Integer.parseInt(a[1]);
            int y = Integer.parseInt(a[2]);
            java.awt.Color c = r.getPixelColor(x, y);
            System.out.println("px(" + x + "," + y + ")=" + c.getRed() + "," + c.getGreen() + "," + c.getBlue());
        } else if ("capture".equals(cmd)) {
            Rectangle s = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
            BufferedImage img = r.createScreenCapture(s);
            ImageIO.write(img, "png", new File(a[1]));
            System.out.println("captured " + s.width + "x" + s.height + " -> " + a[1]);
        } else if ("click".equals(cmd)) {
            r.mouseMove(Integer.parseInt(a[1]), Integer.parseInt(a[2]));
            r.delay(120);
            r.mousePress(InputEvent.BUTTON1_DOWN_MASK);
            r.delay(60);
            r.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
            System.out.println("click " + a[1] + "," + a[2]);
        } else if ("rclick".equals(cmd)) {
            r.mouseMove(Integer.parseInt(a[1]), Integer.parseInt(a[2]));
            r.delay(120);
            r.mousePress(InputEvent.BUTTON3_DOWN_MASK);
            r.delay(60);
            r.mouseRelease(InputEvent.BUTTON3_DOWN_MASK);
            System.out.println("rclick " + a[1] + "," + a[2]);
        } else if ("move".equals(cmd)) {
            r.mouseMove(Integer.parseInt(a[1]), Integer.parseInt(a[2]));
            System.out.println("move " + a[1] + "," + a[2]);
        } else if ("ctrlv".equals(cmd)) {
            r.keyPress(KeyEvent.VK_CONTROL);
            r.keyPress(KeyEvent.VK_V);
            r.delay(80);
            r.keyRelease(KeyEvent.VK_V);
            r.keyRelease(KeyEvent.VK_CONTROL);
            System.out.println("ctrlv ok");
        } else if ("paste".equals(cmd)) {
            java.awt.datatransfer.StringSelection ss = new java.awt.datatransfer.StringSelection(a[1]);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
            r.delay(120);
            r.keyPress(KeyEvent.VK_CONTROL);
            r.keyPress(KeyEvent.VK_V);
            r.delay(80);
            r.keyRelease(KeyEvent.VK_V);
            r.keyRelease(KeyEvent.VK_CONTROL);
            System.out.println("paste ok");
        } else if ("key".equals(cmd)) {
            int code = Integer.parseInt(a[1]);
            r.keyPress(code);
            r.delay(60);
            r.keyRelease(code);
            System.out.println("key " + code);
        } else if ("type".equals(cmd)) {
            String s = a[1];
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                boolean upper = Character.isUpperCase(c);
                int code = KeyEvent.getExtendedKeyCodeForChar(c);
                if (upper) r.keyPress(KeyEvent.VK_SHIFT);
                r.keyPress(code);
                r.delay(30);
                r.keyRelease(code);
                if (upper) r.keyRelease(KeyEvent.VK_SHIFT);
            }
            System.out.println("type ok");
        } else if ("wheel".equals(cmd)) {
            r.mouseWheel(Integer.parseInt(a[1]));
            System.out.println("wheel " + a[1]);
        } else {
            System.out.println("unknown: " + cmd);
        }
    }
}