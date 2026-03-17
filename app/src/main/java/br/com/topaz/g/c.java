package br.com.topaz.g;

import android.os.Build;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.o.g0;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private final PreferenceStorage a;
    private g0 b;
    private e c = new e();

    public void e() {
        if (d()) {
            return;
        }
        try {
            this.c.b(c().a());
        } catch (Exception unused) {
            b();
        }
    }

    private boolean d() {
        return !c().c() || Build.VERSION.SDK_INT < 24;
    }

    private d c() {
        try {
            return this.b.l().f();
        } catch (Exception unused) {
            return new d();
        }
    }

    private void b() {
        if (d()) {
            return;
        }
        try {
            this.c.a(c().a());
            a(2);
        } catch (Exception unused) {
            a();
        }
    }

    private void a(int i) {
        try {
            a aVarK0 = this.a.k0();
            aVarK0.a(i, this.b.l().f().b());
            this.a.a(aVarK0);
        } catch (Exception unused) {
        }
    }

    private void a() {
        b bVarA = this.a.k0().a();
        if (bVarA == null || bVarA.a() != 5) {
            a(5);
        }
    }

    public c(g0 g0Var, PreferenceStorage preferenceStorage) {
        this.b = g0Var;
        this.a = preferenceStorage;
    }
}
