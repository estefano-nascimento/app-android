package br.com.topaz.heartbeat.token;

import br.com.topaz.f1.u;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o.m;
import br.com.topaz.o0.d;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.google.gson.Gson;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class d extends br.com.topaz.d1.a {
    private b b;
    private m c;
    private br.com.topaz.o0.d d;
    private g0 e;
    private MidCryptImpl f;
    private OFDException g;
    private u h;

    public interface b {
        void onFailure(int i);

        void onSuccess();
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        b bVar;
        int i;
        try {
            br.com.topaz.c1.c cVarJ0 = this.e.l().j0();
            if (cVarJ0.l()) {
                String strB = this.f.b(new String(this.e.e(this.f.a(this.c.a().getBytes()))), cVarJ0.f());
                this.c.a("6", this.h.a(TsExtractor.TS_STREAM_TYPE_E_AC3));
                this.c.a(this.h.a(127), new br.com.topaz.c1.b(this.h).a(strB).b());
                String strC = this.f.c(c(), cVarJ0.g());
                HashMap<String, String> map = new HashMap<>();
                map.put("Content-Type", this.h.a(132));
                map.put(this.h.a(133), String.valueOf(cVarJ0.e()));
                map.put(this.h.a(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO), "1");
                this.d.b(cVarJ0.d(), map, strC, new a());
            }
        } catch (IOException e) {
            e = e;
            this.g.b(e, "040");
            bVar = this.b;
            i = 100;
            bVar.onFailure(i);
        } catch (NullPointerException e2) {
            this.g.b(e2, "048");
            bVar = this.b;
            i = 103;
            bVar.onFailure(i);
        } catch (JSONException e3) {
            e = e3;
            this.g.b(e, "040");
            bVar = this.b;
            i = 100;
            bVar.onFailure(i);
        }
    }

    public void a(b bVar) {
        this.b = bVar;
    }

    private String c() {
        return new Gson().toJson(this.c);
    }

    class a implements d.a {
        @Override // br.com.topaz.o0.d.a
        public void onFailure(int i) {
            d.this.e.a(d.this.f.a(d.this.c.a().getBytes()));
            d.this.b.onFailure(i);
        }

        @Override // br.com.topaz.o0.d.a
        public void a(int i, byte[] bArr) {
            d.this.e.a(d.this.f.a(d.this.c.a().getBytes()));
            d.this.b.onSuccess();
        }

        a() {
        }
    }

    public d(br.com.topaz.x.a aVar, m mVar, br.com.topaz.o0.d dVar, g0 g0Var, MidCryptImpl midCryptImpl, OFDException oFDException, u uVar) {
        super(aVar);
        this.c = mVar;
        this.d = dVar;
        this.e = g0Var;
        this.f = midCryptImpl;
        this.g = oFDException;
        this.h = uVar;
    }
}
