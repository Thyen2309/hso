/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.TextBox;
import javax.microedition.midlet.MIDlet;

class k
implements CommandListener {
    private final TextBox a;
    private final j b;

    k(j j2, TextBox textBox) {
        this.b = j2;
        this.a = textBox;
    }

    public void commandAction(Command command, Displayable displayable) {
        j.ab = false;
        this.b.i = false;
        if (command.getLabel().equals("OK")) {
            this.b.b(this.a.getString());
            if (dp.c) {
                if (dp.a().a.l().length() > 0) {
                    cy.g.da = dp.a().a.l();
                    gr.a().b(dp.a().a.l());
                    dp.a().a.b("");
                }
                dp.c = false;
            } else if (er.y != null && er.y == er.i) {
                dy.l.a();
            }
        }
        if (command.getLabel().equals("Cancel") && dp.c) {
            dp.c = false;
        }
        Display.getDisplay((MIDlet)TemMidlet.instance).setCurrent((Displayable)TemMidlet.temCanvas);
        TemMidlet.temCanvas.setFullScreenMode(true);
    }
}

