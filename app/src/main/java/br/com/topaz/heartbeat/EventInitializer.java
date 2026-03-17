package br.com.topaz.heartbeat;

import android.content.Context;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.h;
import br.com.topaz.o.m;
import br.com.topaz.w.d;
import br.com.topaz.w.g;
import br.com.topaz.x.c;

/* JADX INFO: loaded from: classes6.dex */
public class EventInitializer implements d {
    private final Context a;
    private final m b = new m();
    private final h c = new h();

    @Override // br.com.topaz.w.d
    public void a() {
    }

    @Override // br.com.topaz.w.d
    public void b() {
    }

    @Override // br.com.topaz.w.d
    public void c() {
    }

    @Override // br.com.topaz.w.d
    public void d() {
    }

    public void e() {
        try {
            new g(c.a(), this.a, this.b, this.c, this).a();
        } catch (Error | Exception unused) {
            OFDException.a("297");
        }
    }

    public void a(String str, Object obj) {
        this.b.a(str, obj);
        this.c.a(str, String.valueOf(obj));
    }

    public EventInitializer(Context context) {
        this.a = context;
    }
}
