package br.com.topaz.b1;

import br.com.topaz.heartbeat.crypto.MidCrypt;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o0.j;
import java.nio.charset.Charset;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends br.com.topaz.d1.a {
    private final String b;
    private final br.com.topaz.w.f c;
    private final f d;
    private final PreferenceStorage e;
    private final j f;
    private final MidCrypt g;
    private final OFDException h;
    private b i;

    public interface b {
        void onFailure(int i);

        void onSuccess();
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            if (this.d.e() != 1 && (this.d.e() != 3 || this.d.a().isEmpty())) {
                this.i.onFailure(1);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.e.p() < 0 || jCurrentTimeMillis > this.e.p() + ((long) this.d.d())) {
                this.e.v(jCurrentTimeMillis);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                HashMap<String, String> map = new HashMap<>();
                if (this.d.g()) {
                    map.put("x-u-id", this.g.a(String.valueOf(System.currentTimeMillis()).getBytes(Charset.defaultCharset())));
                    map.put("x-ct-id", "23");
                    this.c.a(map);
                }
                this.f.a(this.b, map, new C0096a(jCurrentTimeMillis2));
            }
        } catch (Exception e) {
            this.h.b(e, "223");
        }
    }

    public void a(b bVar) {
        this.i = bVar;
    }

    /* JADX INFO: renamed from: br.com.topaz.b1.a$a, reason: collision with other inner class name */
    class C0096a implements j.a {
        final /* synthetic */ long a;

        @Override // br.com.topaz.o0.j.a
        public void b(j.b bVar) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = new JSONObject(new String(bVar.b())).getLong("ts");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                a.this.e.d((j - jCurrentTimeMillis2) - ((jCurrentTimeMillis - this.a) / 2));
                a.this.e.k(System.currentTimeMillis());
            } catch (JSONException e) {
                a.this.h.b(e, "038");
            }
            a.this.i.onSuccess();
        }

        @Override // br.com.topaz.o0.j.a
        public void a(j.b bVar) {
            a.this.i.onFailure(bVar.c());
        }

        C0096a(long j) {
            this.a = j;
        }
    }

    public a(String str, br.com.topaz.w.f fVar, f fVar2, br.com.topaz.x.a aVar, PreferenceStorage preferenceStorage, j jVar, MidCrypt midCrypt, OFDException oFDException) {
        super(aVar);
        this.b = str;
        this.c = fVar;
        this.d = fVar2;
        this.e = preferenceStorage;
        this.f = jVar;
        this.g = midCrypt;
        this.h = oFDException;
    }
}
