package br.com.topaz.i1;

import br.com.topaz.heartbeat.crypto.MidCrypt;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class d implements a {
    private g0 a;
    private b b;
    private MidCrypt c;
    private OFDException d;

    @Override // br.com.topaz.i1.a
    public String a(String str) {
        try {
            String strI = this.a.l().I();
            StringBuilder sb = new StringBuilder();
            sb.append(this.b.d());
            sb.append(this.b.c());
            return this.c.a(sb.toString(), str, strI);
        } catch (IOException | JSONException e) {
            this.d.b(e, "013");
            return "";
        }
    }

    public d(g0 g0Var, b bVar, MidCrypt midCrypt, OFDException oFDException) {
        this.a = g0Var;
        this.b = bVar;
        this.c = midCrypt;
        this.d = oFDException;
    }
}
