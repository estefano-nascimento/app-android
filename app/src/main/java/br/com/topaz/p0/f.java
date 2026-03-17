package br.com.topaz.p0;

import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g;
import br.com.topaz.o.g0;
import br.com.topaz.o0.l;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private l a;
    private g0 b;
    private br.com.topaz.w0.d c;
    private OFDException d;

    public void a() {
        try {
            g gVarL = this.b.l();
            if (gVarL.d().c()) {
                String strA = gVarL.d().a();
                if (!gVarL.d().b() || (gVarL.d().b() && this.c.g())) {
                    c(strA);
                    d(strA);
                    a(strA);
                    b(strA);
                }
            }
        } catch (JsonSyntaxException | IOException | JSONException e) {
            this.d.b(e, "005");
        }
    }

    private void d(String str) {
        this.a.a(str, new b());
    }

    private void c(String str) {
        this.a.a(str, new a());
    }

    private void b(String str) {
        this.a.a(str, new d());
    }

    class a implements l.d {
        @Override // br.com.topaz.o0.l.d
        public void a(byte[] bArr) {
            f.this.b.b(bArr);
        }

        a() {
        }
    }

    class b implements l.e {
        @Override // br.com.topaz.o0.l.e
        public void a(byte[] bArr) {
            f.this.b.j(bArr);
        }

        b() {
        }
    }

    class c implements l.b {
        @Override // br.com.topaz.o0.l.b
        public void a(byte[] bArr) {
            f.this.b.a(bArr);
        }

        c() {
        }
    }

    class d implements l.c {
        @Override // br.com.topaz.o0.l.c
        public void a(byte[] bArr) {
            f.this.b.k(bArr);
        }

        d() {
        }
    }

    private void a(String str) {
        this.a.a(str, new c());
    }

    public f(l lVar, g0 g0Var, br.com.topaz.w0.d dVar) {
        this.c = dVar;
        this.b = g0Var;
        this.a = lVar;
        this.d = new OFDException(this.b);
    }
}
