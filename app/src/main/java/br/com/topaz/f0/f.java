package br.com.topaz.f0;

import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o0.l;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class f extends br.com.topaz.d1.a {
    private g0 b;
    private OFDException c;
    private l d;
    private br.com.topaz.w0.d e;

    class a implements l.a {
        @Override // br.com.topaz.o0.l.a
        public void a() {
        }

        @Override // br.com.topaz.o0.l.a
        public void a(byte[] bArr) {
        }

        @Override // br.com.topaz.o0.l.a
        public void b(byte[] bArr) {
            f.this.b.e(bArr);
        }

        a() {
        }
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            d dVarL = this.b.l().L();
            String strC = this.b.l().L().c();
            if (dVarL.f()) {
                if (!dVarL.e() || (dVarL.e() && this.e.g())) {
                    this.d.g(strC, new a());
                }
            }
        } catch (IOException | JSONException e) {
            this.c.b(e, "062");
        }
    }

    public f(br.com.topaz.x.a aVar, g0 g0Var, OFDException oFDException, l lVar, br.com.topaz.w0.d dVar) {
        super(aVar);
        this.b = g0Var;
        this.d = lVar;
        this.c = oFDException;
        this.e = dVar;
    }
}
