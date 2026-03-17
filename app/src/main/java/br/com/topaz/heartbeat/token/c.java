package br.com.topaz.heartbeat.token;

import br.com.topaz.f1.u;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o.m;
import br.com.topaz.o0.d;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.google.gson.Gson;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class c extends br.com.topaz.d1.a {
    private b b;
    private m c;
    private br.com.topaz.o0.d d;
    private g0 e;
    private PreferenceStorage f;
    private br.com.topaz.c1.a g;
    private MidCryptImpl h;
    private OFDException i;
    private u j;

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
                br.com.topaz.c1.b bVarA = new br.com.topaz.c1.b(this.j).a(this.h.b(new String(this.e.e(this.h.a(this.c.a().getBytes()))), cVarJ0.f()));
                String strA = this.g.a(bVarA.e(), (System.currentTimeMillis() + this.f.r0()) / 1000, bVarA.c(), bVarA.a(), bVarA.d());
                this.c.a("6", this.j.a(126));
                this.c.a(this.j.a(127), bVarA.b());
                this.c.a(this.j.a(128), strA);
                this.c.a(this.j.a(TsExtractor.TS_STREAM_TYPE_AC3), Integer.valueOf(bVarA.c()));
                this.c.a(this.j.a(TsExtractor.TS_STREAM_TYPE_HDMV_DTS), Integer.valueOf(bVarA.a()));
                this.c.a(this.j.a(131), Boolean.valueOf(bVarA.d()));
                long jR0 = this.f.r0();
                if (jR0 != 0) {
                    this.c.a(this.j.a(209), Long.valueOf(jR0));
                }
                String strC = this.h.c(c(), cVarJ0.g());
                HashMap<String, String> map = new HashMap<>();
                map.put("Content-Type", this.j.a(132));
                map.put(this.j.a(133), String.valueOf(cVarJ0.e()));
                map.put(this.j.a(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO), "1");
                this.d.b(cVarJ0.c(), map, strC, new a());
            }
        } catch (IOException e) {
            e = e;
            this.i.b(e, "044");
            bVar = this.b;
            i = 100;
            bVar.onFailure(i);
        } catch (IllegalArgumentException e2) {
            this.i.b(e2, "067");
            bVar = this.b;
            i = 101;
            bVar.onFailure(i);
        } catch (InvalidKeyException e3) {
            e = e3;
            this.i.b(e, "044");
            bVar = this.b;
            i = 100;
            bVar.onFailure(i);
        } catch (NoSuchAlgorithmException e4) {
            e = e4;
            this.i.b(e, "044");
            bVar = this.b;
            i = 100;
            bVar.onFailure(i);
        } catch (JSONException e5) {
            e = e5;
            this.i.b(e, "044");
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
            if (i == 423) {
                c.this.e.a(c.this.h.a(c.this.c.a().getBytes()));
            }
            c.this.b.onFailure(i);
        }

        @Override // br.com.topaz.o0.d.a
        public void a(int i, byte[] bArr) {
            if (i == 202) {
                c.this.e.a(c.this.h.a(c.this.c.a().getBytes()), bArr);
                c.this.b.onSuccess();
            }
            c.this.f.u(System.currentTimeMillis());
            c.this.b.onSuccess();
        }

        a() {
        }
    }

    public c(br.com.topaz.x.a aVar, m mVar, br.com.topaz.o0.d dVar, g0 g0Var, PreferenceStorage preferenceStorage, br.com.topaz.c1.a aVar2, MidCryptImpl midCryptImpl, OFDException oFDException, u uVar) {
        super(aVar);
        this.c = mVar;
        this.d = dVar;
        this.e = g0Var;
        this.f = preferenceStorage;
        this.g = aVar2;
        this.h = midCryptImpl;
        this.i = oFDException;
        this.j = uVar;
    }
}
