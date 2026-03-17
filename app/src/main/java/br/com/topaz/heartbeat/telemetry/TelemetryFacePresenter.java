package br.com.topaz.heartbeat.telemetry;

import android.content.Context;
import br.com.topaz.a1.b;
import br.com.topaz.a1.c;
import br.com.topaz.a1.d;
import br.com.topaz.a1.f;
import br.com.topaz.o.g0;
import br.com.topaz.q.e;
import com.adobe.marketing.mobile.internal.migration.MigrationConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class TelemetryFacePresenter {
    private Context a;
    private b b;
    private d c;
    private e d;
    private c e;
    private f f;
    private long g;
    private boolean h;

    public void d() {
        if (a()) {
            return;
        }
        this.e.a(System.currentTimeMillis() - this.g);
        this.b.a(this.e);
    }

    public void c() {
        if (a() || this.h) {
            return;
        }
        this.h = true;
        this.b.a(this.d.s());
        this.b.e(System.currentTimeMillis());
    }

    public void a(boolean z, Map<String, String> map) {
        if (a()) {
            return;
        }
        this.b.b(z ? "FACE_LIVENESS" : "FACE_BASE");
        HashMap<String, Object> map2 = new HashMap<>();
        for (String str : map.keySet()) {
            if (str.contains("USER_PARAM") || str.equals(MigrationConstants.V5.Target.SESSION_ID)) {
                map2.put(str, map.get(str));
            }
        }
        this.b.b(map2);
    }

    public void a(String str) {
        if (a()) {
            return;
        }
        this.e = new c(str);
        this.g = System.currentTimeMillis();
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
        this.h = false;
        this.b.a(i);
        b bVar = this.b;
        bVar.b(j - bVar.a());
        b();
    }

    private void b() {
        this.f.a(this.b);
    }

    private boolean a() {
        d dVar = this.c;
        return dVar == null || !dVar.b();
    }

    public TelemetryFacePresenter(Context context, b bVar, e eVar, g0 g0Var, f fVar) {
        this.a = context;
        this.b = bVar;
        this.d = eVar;
        this.f = fVar;
        try {
            this.c = g0Var.l().z().b();
        } catch (Exception unused) {
        }
    }
}
