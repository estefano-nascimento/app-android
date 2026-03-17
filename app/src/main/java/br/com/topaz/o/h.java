package br.com.topaz.o;

import com.dynatrace.android.agent.Global;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class h {
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private Map<String, String> l = new HashMap();
    private String m;
    private String n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f21o;

    public void m(String str) {
        this.f = str;
    }

    public void l(String str) {
        this.e = str;
    }

    public void k(String str) {
        this.d = str;
    }

    public void j(String str) {
        this.c = str;
    }

    public void i(String str) {
        this.j = str;
    }

    public void h(String str) {
        this.i = str;
    }

    public void g(String str) {
        this.n = f(str);
    }

    public void e(String str) {
        this.m = f(str);
    }

    public void d(String str) {
        this.h = str;
    }

    public void c(String str) {
        this.b = str;
    }

    public void b(boolean z) {
        this.k = z ? "1" : "";
    }

    public void b(String str) {
        this.a = str;
    }

    public void a(boolean z) {
        this.f21o = z ? "262144" : "";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r7, java.lang.String r8) {
        /*
            r6 = this;
            r7.hashCode()
            r7.hashCode()
            int r0 = r7.hashCode()
            r1 = 2008640127(0x77b96a7f, float:7.5213665E33)
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r0 == r1) goto L3f
            switch(r0) {
                case 234830936: goto L35;
                case 234830937: goto L2b;
                case 234830938: goto L21;
                case 234830939: goto L17;
                default: goto L16;
            }
        L16:
            goto L49
        L17:
            java.lang.String r0 = "USER_PARAM4"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L49
            r0 = r3
            goto L4a
        L21:
            java.lang.String r0 = "USER_PARAM3"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L49
            r0 = r4
            goto L4a
        L2b:
            java.lang.String r0 = "USER_PARAM2"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L49
            r0 = r5
            goto L4a
        L35:
            java.lang.String r0 = "USER_PARAM1"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L49
            r0 = 0
            goto L4a
        L3f:
            java.lang.String r0 = "CLIENT_NAME"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L49
            r0 = r2
            goto L4a
        L49:
            r0 = -1
        L4a:
            if (r0 == 0) goto L6a
            if (r0 == r5) goto L66
            if (r0 == r4) goto L62
            if (r0 == r3) goto L5e
            if (r0 == r2) goto L5a
            java.util.Map<java.lang.String, java.lang.String> r0 = r6.l
            r0.put(r7, r8)
            return
        L5a:
            r6.a(r8)
            return
        L5e:
            r6.m(r8)
            return
        L62:
            r6.l(r8)
            return
        L66:
            r6.k(r8)
            return
        L6a:
            r6.j(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.o.h.a(java.lang.String, java.lang.String):void");
    }

    public void a(String str) {
        this.g = str;
    }

    public String a() {
        return a(a(a(a(a(a(a(a(a(a(a(a(a(a(a(new StringBuilder("3"), "28", this.b), "1", this.a), "108", this.n), "107", this.m), "3", "30"), "9", this.g), "6", this.c), "7", this.d), "8", this.e), "32", this.f), "35", this.i), "2", this.j), "56", this.k), "63", this.f21o), "5", b()).toString();
    }

    private String f(String str) {
        try {
            return String.format(Locale.US, "%.5f", Double.valueOf(Double.parseDouble(str)));
        } catch (NumberFormatException unused) {
            return "";
        }
    }

    private String b() {
        if (this.l.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str : this.l.keySet()) {
            sb.append(str);
            sb.append(Global.COLON);
            sb.append(this.l.get(str));
            sb.append(Global.SEMICOLON);
        }
        return sb.deleteCharAt(sb.length() - 1).toString();
    }

    private StringBuilder a(StringBuilder sb, String str, String str2) {
        if (str2 != null && !str2.isEmpty()) {
            sb.append("|");
            sb.append(str);
            sb.append("=");
            sb.append(str2);
        }
        return sb;
    }
}
