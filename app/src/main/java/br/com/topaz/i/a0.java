package br.com.topaz.i;

import br.com.topaz.heartbeat.utils.OFDException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class a0 {
    private final br.com.topaz.w.i a;
    private final br.com.topaz.o.m b;
    private final OFDException c;
    private final br.com.topaz.f1.u d;
    private final br.com.topaz.o.g0 e;

    public void a(String str) {
        try {
            u uVarH = this.e.l().h();
            if (uVarH.I() && uVarH.w().contains(str)) {
                HashMap map = new HashMap();
                map.put("1", str);
                map.put("2", "2");
                this.b.a("6", this.d.a(216));
                this.b.a("7", map);
                this.a.b(this.b);
            }
        } catch (Exception e) {
            this.c.b(e, "296");
        }
    }

    public a0(br.com.topaz.w.i iVar, br.com.topaz.o.m mVar, OFDException oFDException, br.com.topaz.f1.u uVar, br.com.topaz.o.g0 g0Var) {
        this.a = iVar;
        this.b = mVar;
        this.c = oFDException;
        this.d = uVar;
        this.e = g0Var;
    }
}
