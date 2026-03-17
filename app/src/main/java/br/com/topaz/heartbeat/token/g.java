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
public class g extends br.com.topaz.d1.a {
    private b b;
    private m c;
    private br.com.topaz.o0.d d;
    private g0 e;
    private MidCryptImpl f;
    private OFDException g;
    private u h;

    public interface b {
        void b();

        void b(int i);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            br.com.topaz.c1.c cVarJ0 = this.e.l().j0();
            if (cVarJ0.l()) {
                String strC = this.f.c(c(), cVarJ0.g());
                HashMap<String, String> map = new HashMap<>();
                map.put("Content-Type", this.h.a(132));
                map.put(this.h.a(133), String.valueOf(cVarJ0.e()));
                map.put(this.h.a(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO), "1");
                this.d.b(cVarJ0.h(), map, strC, new a());
            }
        } catch (IOException | JSONException e) {
            this.g.b(e, "041");
            this.b.b(100);
        }
    }

    class a implements d.a {
        @Override // br.com.topaz.o0.d.a
        public void onFailure(int i) {
            g.this.b.b(i);
        }

        @Override // br.com.topaz.o0.d.a
        public void a(int i, byte[] bArr) {
            g.this.b.b();
        }

        a() {
        }
    }

    public void a(b bVar) {
        this.b = bVar;
    }

    private String c() {
        return new Gson().toJson(this.c);
    }

    public g(br.com.topaz.x.a aVar, m mVar, br.com.topaz.o0.d dVar, g0 g0Var, MidCryptImpl midCryptImpl, OFDException oFDException, u uVar) {
        super(aVar);
        this.c = mVar;
        this.d = dVar;
        this.e = g0Var;
        this.f = midCryptImpl;
        this.g = oFDException;
        this.h = uVar;
    }
}
