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
public class e extends br.com.topaz.d1.a {
    private b b;
    private g0 c;
    private br.com.topaz.o0.d d;
    private OFDException e;
    private m f;
    private MidCryptImpl g;
    private u h;

    public interface b {
        void onFailure(int i);

        void onSuccess();
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            br.com.topaz.c1.c cVarJ0 = this.c.l().j0();
            this.f.a("6", this.h.a(136));
            HashMap<String, String> map = new HashMap<>();
            map.put("Content-Type", this.h.a(132));
            map.put(this.h.a(133), String.valueOf(cVarJ0.e()));
            map.put(this.h.a(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO), "1");
            this.d.b(cVarJ0.i(), map, this.g.c(c(), cVarJ0.g()), new a());
        } catch (IOException | JSONException e) {
            this.e.b(e, "047");
            this.b.onFailure(100);
        }
    }

    public void a(b bVar) {
        this.b = bVar;
    }

    private String c() {
        return new Gson().toJson(this.f);
    }

    class a implements d.a {
        @Override // br.com.topaz.o0.d.a
        public void onFailure(int i) {
            e.this.b.onFailure(i);
        }

        @Override // br.com.topaz.o0.d.a
        public void a(int i, byte[] bArr) {
            e.this.c.a(e.this.g.a(e.this.f.a().getBytes()), bArr);
            e.this.b.onSuccess();
        }

        a() {
        }
    }

    public e(br.com.topaz.x.a aVar, g0 g0Var, br.com.topaz.o0.d dVar, m mVar, MidCryptImpl midCryptImpl, OFDException oFDException, u uVar) {
        super(aVar);
        this.c = g0Var;
        this.d = dVar;
        this.e = oFDException;
        this.f = mVar;
        this.g = midCryptImpl;
        this.h = uVar;
    }
}
