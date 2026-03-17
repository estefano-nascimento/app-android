package br.com.topaz.heartbeat.sensors;

import android.content.Context;
import br.com.topaz.heartbeat.sensors.c;
import br.com.topaz.o.m;
import br.com.topaz.w.b;
import br.com.topaz.w.o;

/* JADX INFO: loaded from: classes6.dex */
public class e implements b.a, o.c, c.a {
    private Context a;

    @Override // br.com.topaz.w.o.c
    public void b() {
    }

    @Override // br.com.topaz.w.o.c
    public void e() {
    }

    @Override // br.com.topaz.heartbeat.sensors.c.a
    public void b(m mVar) {
        br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(this.a, mVar);
        bVarA.a(this);
        bVarA.a();
    }

    @Override // br.com.topaz.w.b.a
    public void a(m mVar) {
        o oVarB = br.com.topaz.w.a.b(this.a, mVar);
        oVarB.a(this);
        oVarB.a();
    }

    public void a() {
        Context context = this.a;
        c cVarA = br.com.topaz.s0.a.a(context, a.a(context));
        cVarA.a(this);
        cVarA.a();
    }

    public e(Context context) {
        this.a = context;
    }
}
