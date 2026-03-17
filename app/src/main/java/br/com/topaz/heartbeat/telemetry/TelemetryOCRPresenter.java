package br.com.topaz.heartbeat.telemetry;

import android.content.Context;
import br.com.topaz.a1.d;
import br.com.topaz.a1.e;
import br.com.topaz.a1.f;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import com.adobe.marketing.mobile.internal.migration.MigrationConstants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class TelemetryOCRPresenter implements br.com.topaz.a1.a {
    private Context a;
    private e b;
    private d c;
    private br.com.topaz.q.e d;

    public void e() {
        if (a()) {
            return;
        }
        this.b.e(System.currentTimeMillis() - this.b.a());
    }

    public void d() {
        if (a()) {
            return;
        }
        this.b.a(this.d.s());
        this.b.g(System.currentTimeMillis());
    }

    public void c() {
        if (a()) {
            return;
        }
        this.b.f(System.currentTimeMillis());
    }

    public void a(boolean z, HashMap<String, Object> map) {
        if (a()) {
            return;
        }
        this.b.b("OCR_FILES");
        if (z) {
            this.b.b("OCR_LIVE");
        }
        HashMap<String, Object> map2 = new HashMap<>();
        for (String str : map.keySet()) {
            if (str.contains("USER_PARAM") || str.equals(MigrationConstants.V5.Target.SESSION_ID)) {
                map2.put(str, map.get(str));
            }
        }
        this.b.b(map2);
    }

    @Override // br.com.topaz.a1.a
    public void a(HashMap<String, Object> map) {
        try {
            Object obj = map.get("rtdbs");
            Object obj2 = map.get("rtdhs");
            Object obj3 = map.get("rtdrt");
            if ((obj instanceof Long) && (obj2 instanceof Long) && (obj3 instanceof Long)) {
                a(((Long) obj).longValue(), ((Long) obj2).longValue(), ((Long) obj3).longValue());
            }
        } catch (Exception unused) {
            OFDException.a("197");
        }
    }

    public void a(long j, long j2, long j3) {
        if (a()) {
            return;
        }
        this.b.a(j);
        this.b.c(j2);
        this.b.d(j3);
    }

    public void a(long j, int i) {
        if (a()) {
            return;
        }
        this.b.a(i);
        e eVar = this.b;
        eVar.b(j - eVar.b());
        b();
    }

    public void a(int i) {
        this.b.b(i);
    }

    private void b() {
        new f(this.a, this.c.a()).a(this.b);
    }

    private boolean a() {
        d dVar = this.c;
        return dVar == null || !dVar.b();
    }

    public TelemetryOCRPresenter(Context context, e eVar, br.com.topaz.q.e eVar2, g0 g0Var) {
        this.a = context;
        this.b = eVar;
        this.d = eVar2;
        try {
            this.c = g0Var.l().M().q();
        } catch (Exception unused) {
            this.c = new d();
        }
    }
}
