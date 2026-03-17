package br.com.topaz.t;

import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.j;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private c a;
    private OFDException b;

    public String a(j jVar) {
        if (jVar == null) {
            return null;
        }
        try {
            if (jVar.a() == null) {
                return null;
            }
            String strA = this.a.a(jVar.b());
            if (jVar.a().contains(strA)) {
                return null;
            }
            return strA;
        } catch (UnknownHostException e) {
            this.b.b(e, "026");
            return null;
        }
    }

    public e(c cVar, OFDException oFDException) {
        this.a = cVar;
        this.b = oFDException;
    }
}
