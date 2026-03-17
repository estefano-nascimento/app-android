package br.com.topaz.z0;

import br.com.topaz.f1.d;
import br.com.topaz.f1.o;
import br.com.topaz.heartbeat.crypto.MidCrypt;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class b implements a {
    private final g0 a;
    private final br.com.topaz.i1.b b;
    private final OFDException c;
    private final d d;
    private final br.com.topaz.f1.b e;
    private final PreferenceStorage f;

    @Override // br.com.topaz.z0.a
    public String b() {
        return d();
    }

    @Override // br.com.topaz.z0.a
    public String a() {
        String strC = c();
        try {
            c cVarH0 = this.a.l().h0();
            if (cVarH0.c() && !cVarH0.a().isEmpty()) {
                StringBuilder sb = new StringBuilder();
                sb.append(a(cVarH0.b()));
                sb.append(a(cVarH0.a()));
                strC = sb.toString();
            }
        } catch (IOException | JSONException e) {
            this.c.b(e, "106");
        }
        return this.e.a(strC.getBytes());
    }

    private String d() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jR0 = this.f.r0();
        StringBuilder sb = new StringBuilder();
        sb.append(this.b.d());
        sb.append(this.b.c());
        sb.append("|");
        sb.append(jCurrentTimeMillis + jR0);
        return sb.toString();
    }

    private String c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jR0 = this.f.r0();
        String strA = new o(this.f, this.c).a();
        StringBuilder sb = new StringBuilder();
        sb.append(strA);
        sb.append("|");
        sb.append(jCurrentTimeMillis + jR0);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder("-1_|_-1_|_");
        sb2.append(string);
        return sb2.toString();
    }

    private String a(String str, String str2) {
        return this.d.a(str, str2);
    }

    private String a(String str) {
        return a(d(), str);
    }

    private String a(int i) {
        StringBuilder sb = new StringBuilder("1_|_");
        sb.append(i);
        sb.append("_|_");
        return sb.toString();
    }

    public b(MidCrypt midCrypt, br.com.topaz.f1.b bVar, g0 g0Var, br.com.topaz.i1.b bVar2, OFDException oFDException, PreferenceStorage preferenceStorage) {
        this.d = new d(midCrypt, bVar);
        this.e = bVar;
        this.a = g0Var;
        this.b = bVar2;
        this.c = oFDException;
        this.f = preferenceStorage;
    }
}
