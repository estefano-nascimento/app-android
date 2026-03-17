package br.com.topaz.heartbeat.utils;

import br.com.topaz.o.g;
import br.com.topaz.o.g0;
import br.com.topaz.v.b;
import br.com.topaz.v.c;
import br.com.topaz.v.f;
import br.com.topaz.v.h;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes.dex */
public class OFDException {
    private static g d;
    private boolean a;
    private f b;
    private final b c;

    public void c(String str) {
    }

    public void b(String str) {
        b(null, str);
    }

    public void b(Exception exc, String str) {
        a(str);
        a(exc, str);
        if (!this.a || exc == null) {
            return;
        }
        exc.printStackTrace();
    }

    public static void a(String str) {
        StringBuilder sb = new StringBuilder("OFDHB:");
        if (str.length() <= 0) {
            str = "999";
        }
        sb.append(str);
        System.err.println(sb.toString());
    }

    private void a(Exception exc, String str) {
        b bVar = this.c;
        f fVar = this.b;
        if (fVar == null || !fVar.i()) {
            return;
        }
        new Thread(new a(exc, str, bVar)).start();
    }

    class a implements Runnable {
        final /* synthetic */ Exception a;
        final /* synthetic */ String b;
        final /* synthetic */ b c;

        @Override // java.lang.Runnable
        public void run() {
            String string;
            String message;
            if (this.a != null) {
                PrintWriter printWriter = new PrintWriter(new StringWriter());
                this.a.printStackTrace(printWriter);
                string = printWriter.toString();
                if (string.length() > OFDException.this.b.d()) {
                    string = string.substring(0, OFDException.this.b.d());
                }
                message = this.a.getMessage();
            } else {
                string = "";
                message = "";
            }
            this.c.a(new h(this.b, message, string));
        }

        a(Exception exc, String str, b bVar) {
            this.a = exc;
            this.b = str;
            this.c = bVar;
        }
    }

    public OFDException(g0 g0Var, b bVar) {
        this.a = false;
        this.c = bVar;
        try {
            if (d == null) {
                d = g0Var.l();
            }
            this.b = d.u();
            this.a = d.E0();
        } catch (Exception unused) {
        }
    }

    public OFDException(g0 g0Var) {
        this(g0Var, new c(g0Var));
    }
}
