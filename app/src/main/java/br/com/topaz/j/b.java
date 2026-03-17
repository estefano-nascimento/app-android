package br.com.topaz.j;

import android.content.Context;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.p;
import br.com.topaz.o.q;

/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static void a(Context context) {
        try {
            p pVarA = q.a(context);
            br.com.topaz.x.a aVarA = br.com.topaz.x.c.a();
            OFDException oFDException = new OFDException(pVarA);
            new c(context.getApplicationContext(), aVarA, pVarA, d.a(pVarA), oFDException).c();
        } catch (Exception unused) {
        }
    }
}
