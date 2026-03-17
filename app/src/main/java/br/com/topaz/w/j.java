package br.com.topaz.w;

import android.content.Context;
import br.com.topaz.w.b;
import br.com.topaz.w.o;

/* JADX INFO: loaded from: classes2.dex */
public class j implements i, b.a, o.c {
    private final Context a;

    @Override // br.com.topaz.w.o.c
    public void b() {
    }

    @Override // br.com.topaz.w.o.c
    public void e() {
    }

    @Override // br.com.topaz.w.i
    public void b(br.com.topaz.o.m mVar) {
        b bVarA = a.a(this.a, mVar);
        bVarA.a(this);
        bVarA.a();
    }

    @Override // br.com.topaz.w.b.a
    public void a(br.com.topaz.o.m mVar) {
        try {
            o oVarB = a.b(this.a, mVar);
            oVarB.a(this);
            oVarB.a();
        } catch (Exception unused) {
        }
    }

    public j(Context context) {
        this.a = context;
    }
}
