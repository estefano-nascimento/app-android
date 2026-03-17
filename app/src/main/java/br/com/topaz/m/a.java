package br.com.topaz.m;

import android.content.Context;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.m;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import br.com.topaz.w.b;
import br.com.topaz.w.o;
import br.com.topaz.w0.e;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class a implements o.c, b.a {
    private Context a;

    @Override // br.com.topaz.w.o.c
    public void b() {
    }

    @Override // br.com.topaz.w.o.c
    public void e() {
    }

    @Override // br.com.topaz.w.b.a
    public void a(m mVar) {
        o oVarB = br.com.topaz.w.a.b(this.a, mVar);
        oVarB.a(this);
        oVarB.a();
    }

    public void a(Context context) {
        this.a = context;
        try {
            p pVarA = q.a(context);
            boolean zA = pVarA.l().l().a();
            e eVar = new e(context, new OFDException(pVarA));
            if (!zA || eVar.g()) {
                b(context);
            }
        } catch (IOException | JSONException unused) {
        }
    }

    private void b(Context context) {
        m mVar = new m();
        mVar.a("6", "CRON");
        br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(context, mVar);
        bVarA.a(this);
        bVarA.a();
    }
}
