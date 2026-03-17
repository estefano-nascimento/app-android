package br.com.topaz.b1;

import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o0.d;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class g extends br.com.topaz.d1.a {
    private b b;
    private g0 c;
    private PreferenceStorage d;
    private br.com.topaz.o0.d e;
    private OFDException f;

    public interface b {
        void onFailure(int i);

        void onSuccess();
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            br.com.topaz.c1.c cVarJ0 = this.c.l().j0();
            if (cVarJ0.l()) {
                this.e.a(cVarJ0.k(), (HashMap<String, String>) null, (String) null, new a(System.currentTimeMillis()));
            }
        } catch (IOException | JSONException e) {
            this.f.b(e, "037");
        }
    }

    public void a(b bVar) {
        this.b = bVar;
    }

    class a implements d.a {
        final /* synthetic */ long a;

        @Override // br.com.topaz.o0.d.a
        public void onFailure(int i) {
            g.this.b.onFailure(i);
        }

        @Override // br.com.topaz.o0.d.a
        public void a(int i, byte[] bArr) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = new JSONObject(new String(bArr)).getLong("ts");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                g.this.d.d((j - jCurrentTimeMillis2) - ((jCurrentTimeMillis - this.a) / 2));
                g.this.d.k(System.currentTimeMillis());
            } catch (JSONException e) {
                g.this.f.b(e, "038");
            }
            g.this.b.onSuccess();
        }

        a(long j) {
            this.a = j;
        }
    }

    public g(br.com.topaz.x.a aVar, g0 g0Var, PreferenceStorage preferenceStorage, br.com.topaz.o0.d dVar, OFDException oFDException) {
        super(aVar);
        this.c = g0Var;
        this.d = preferenceStorage;
        this.e = dVar;
        this.f = oFDException;
    }
}
