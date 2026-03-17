package br.com.topaz.b1;

import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o0.d;
import java.io.IOException;
import java.util.Calendar;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d extends br.com.topaz.d1.a {
    private g0 b;
    private PreferenceStorage c;
    private br.com.topaz.o0.d d;
    private br.com.topaz.f1.e e;
    private OFDException f;

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            br.com.topaz.c1.c cVarJ0 = this.b.l().j0();
            if (cVarJ0.l() && a(this.c.h(), cVarJ0.j())) {
                this.d.a(cVarJ0.k(), (HashMap<String, String>) null, (String) null, new a(System.currentTimeMillis()));
            }
        } catch (IOException | JSONException e) {
            this.f.b(e, "037");
        }
    }

    class a implements d.a {
        final /* synthetic */ long a;

        @Override // br.com.topaz.o0.d.a
        public void onFailure(int i) {
        }

        @Override // br.com.topaz.o0.d.a
        public void a(int i, byte[] bArr) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = new JSONObject(new String(bArr)).getLong("ts");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                d.this.c.d((j - jCurrentTimeMillis2) - ((jCurrentTimeMillis - this.a) / 2));
                d.this.c.k(System.currentTimeMillis());
            } catch (JSONException e) {
                d.this.f.b(e, "038");
            }
        }

        a(long j) {
            this.a = j;
        }
    }

    private boolean a(long j, long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j + (j2 * 1000));
        return this.e.a(calendar);
    }

    public d(br.com.topaz.x.a aVar, g0 g0Var, PreferenceStorage preferenceStorage, br.com.topaz.o0.d dVar, br.com.topaz.f1.e eVar, OFDException oFDException) {
        super(aVar);
        this.b = g0Var;
        this.c = preferenceStorage;
        this.d = dVar;
        this.e = eVar;
        this.f = oFDException;
    }
}
