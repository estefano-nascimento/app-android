package br.com.topaz.o;

import br.com.topaz.heartbeat.crypto.MidCrypt;
import com.dynatrace.android.agent.AdkSettings;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private String a;
    private String b;
    private String c;
    private String d;
    private t e;
    private MidCrypt f;
    private o g;

    public void e() {
        String strValueOf = String.valueOf(System.currentTimeMillis());
        this.g.a("mid1", c(), strValueOf);
        this.g.a("mid2", d(), strValueOf);
    }

    public String d() {
        String strA = this.e.a(this.a, "");
        String strA2 = this.e.a(this.b, "");
        String strF = this.f.f(strA);
        String strA3 = this.f.a(strA2);
        if (a(strF, strA3)) {
            return strA3;
        }
        return null;
    }

    public String c() {
        String strA = this.e.a(this.a, "");
        String strA2 = this.e.a(this.b, "");
        String strF = this.f.f(strA);
        if (a(strF, this.f.a(strA2))) {
            return strF;
        }
        return null;
    }

    public void b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.e.b(this.b, this.f.c(str));
        this.e.b(this.d, this.f.g(str));
        try {
            this.g.a("mid2", str, String.valueOf(jCurrentTimeMillis));
        } catch (Exception unused) {
        }
    }

    public List<Map<String, String>> b() {
        return this.g.a();
    }

    public void a(String str) {
        String strValueOf = String.valueOf(System.currentTimeMillis());
        this.e.b("aWNjdA==", strValueOf);
        this.e.b(this.a, this.f.d(str));
        this.e.b(this.c, this.f.g(str));
        try {
            this.g.a("mid1", str, strValueOf);
        } catch (Exception unused) {
        }
    }

    public long a() {
        return Long.parseLong(this.e.a("aWNjdA==", AdkSettings.PLATFORM_TYPE_MOBILE));
    }

    private boolean a(String str, String str2) {
        String strA = this.e.a(this.c, "");
        String strA2 = this.e.a(this.d, "");
        return (strA.isEmpty() || !strA.equals(this.f.g(str)) || strA2.isEmpty() || !strA2.equals(this.f.g(str2)) || str.isEmpty() || str2.isEmpty()) ? false : true;
    }

    public c(t tVar, MidCrypt midCrypt, br.com.topaz.f1.u uVar, o oVar) {
        this.e = tVar;
        this.f = midCrypt;
        this.a = uVar.a(12);
        this.b = uVar.a(13);
        this.c = uVar.a(14);
        this.d = uVar.a(15);
        this.g = oVar;
    }
}
