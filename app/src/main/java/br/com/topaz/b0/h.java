package br.com.topaz.b0;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.r.a;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes6.dex */
public class h extends br.com.topaz.d1.a {
    private final Context b;
    private final g0 c;
    private final br.com.topaz.f1.d d;
    private final br.com.topaz.f1.b e;
    private final br.com.topaz.r.a f;
    private final br.com.topaz.w0.d g;
    private final OFDException h;
    private final b i;
    private final HashMap<String, String> j;
    private final ReentrantReadWriteLock.ReadLock k;
    private a l;
    private int m;
    private int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f4o;
    private g p;
    private Looper q;

    public interface a {
        void a(String str);

        void onFailure(int i);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            this.i.a(System.currentTimeMillis());
            br.com.topaz.b0.a aVarC = c();
            if (aVarC == br.com.topaz.b0.a.MISSING_CONFIGURATION) {
                a(d.MISSING_CONFIGURATION.a());
                return;
            }
            if (aVarC == br.com.topaz.b0.a.GEO_LOCATION_DISABLED) {
                a(d.FEATURE_DISABLED.a());
                return;
            }
            if (!a(this.j)) {
                a(d.INVALID_PARAMS.a());
                return;
            }
            if (!this.f.c()) {
                a(d.LOCATION_SERVICE_DISABLED.a());
                return;
            }
            this.i.a(this.n);
            int i = this.n;
            c cVar = c.ALL;
            if (i == cVar.a() || this.n == c.WIFI.a()) {
                if (!h()) {
                    a(d.MISSING_WIFI_PERMISSION.a());
                    return;
                } else {
                    if (!i()) {
                        a(d.MISSING_GPS_PERMISSION.a());
                        return;
                    }
                    j jVar = new j();
                    jVar.b(this.g.i());
                    jVar.a(this.g.k());
                    this.i.a(jVar);
                }
            }
            if (this.n != cVar.a() && this.n != c.GPS.a()) {
                f();
                return;
            }
            d();
        } catch (Exception e) {
            a(d.UNKNOWN_ERROR.a());
            this.h.b(e, "204");
        }
    }

    public void a(String str) {
        synchronized (this) {
            a aVar = this.l;
            if (aVar != null) {
                aVar.a(str);
                this.l = null;
            }
        }
    }

    public void a(a aVar) {
        this.l = aVar;
    }

    public void a(int i) {
        synchronized (this) {
            a aVar = this.l;
            if (aVar != null) {
                aVar.onFailure(i);
                this.l = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        try {
            if (Looper.myLooper() == null) {
                Looper.prepare();
            }
            this.q = Looper.myLooper();
            if (this.n == c.ALL.a() || this.n == c.GPS.a()) {
                if (!i()) {
                    a(d.MISSING_GPS_PERMISSION.a());
                    return;
                }
                final i iVar = new i();
                this.f.a(new a.InterfaceC0129a() { // from class: br.com.topaz.b0.h$$ExternalSyntheticLambda1
                    @Override // br.com.topaz.r.a.InterfaceC0129a
                    public final void a() {
                        this.f$0.a(iVar);
                    }
                });
                new Handler(this.q).postDelayed(new Runnable() { // from class: br.com.topaz.b0.h$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.j();
                    }
                }, this.m);
                Looper.loop();
            }
            f();
        } catch (Exception e) {
            this.h.b(e, "208");
            a(d.GPS_REQUEST_FAILURE.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() {
        if (this.k.tryLock()) {
            this.f4o = true;
            this.f.d();
            Looper looper = this.q;
            if (looper != null) {
                looper.quit();
            }
            this.k.unlock();
        }
    }

    private boolean i() {
        return this.b.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    private boolean h() {
        return this.b.getPackageManager().checkPermission("android.permission.ACCESS_WIFI_STATE", this.b.getPackageName()) == 0;
    }

    private String g() {
        try {
            String strA = this.d.a(this.i.b(), this.p.b());
            StringBuilder sb = new StringBuilder("1_|_");
            sb.append(this.p.c());
            sb.append("_|_");
            sb.append(strA);
            this.i.a(this.e.a(sb.toString().getBytes()));
            return this.i.a();
        } catch (Exception e) {
            this.h.b(e, "206");
            a(d.UNKNOWN_ERROR.a());
            return "";
        }
    }

    private void f() {
        if (this.f4o) {
            a(d.REACHED_TIMEOUT.a());
        } else {
            a(g());
        }
    }

    private void d() {
        new Thread(new Runnable() { // from class: br.com.topaz.b0.h$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.k();
            }
        }).start();
    }

    private br.com.topaz.b0.a c() {
        try {
            g gVarF = this.c.l().F();
            this.p = gVarF;
            return gVarF.d() ? br.com.topaz.b0.a.GEO_LOCATION_ENABLED : br.com.topaz.b0.a.GEO_LOCATION_DISABLED;
        } catch (Exception unused) {
            return br.com.topaz.b0.a.MISSING_CONFIGURATION;
        }
    }

    private boolean a(HashMap<String, String> map) {
        try {
            e eVar = e.TIMEOUT;
            if (!map.containsKey(eVar.a()) && !map.containsKey(e.DATA_OPTION.a())) {
                return false;
            }
            this.m = Math.max(Integer.parseInt((String) Objects.requireNonNull(map.get(eVar.a()))), this.p.a());
            this.n = Integer.parseInt((String) Objects.requireNonNull(map.get(e.DATA_OPTION.a())));
            c[] cVarArrValues = c.values();
            int length = cVarArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    this.n = 0;
                    break;
                }
                if (this.n == cVarArrValues[i].a()) {
                    break;
                }
                i++;
            }
            if (this.m != 0) {
                return this.n != 0;
            }
            return false;
        } catch (Exception e) {
            this.h.b(e, "205");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(i iVar) {
        if (this.k.tryLock()) {
            iVar.b(this.f.b());
            iVar.c(this.f.e());
            iVar.a(this.f.i());
            iVar.d(this.f.a());
            this.i.a(iVar);
            Looper looper = this.q;
            if (looper != null) {
                looper.quit();
            }
            this.k.unlock();
        }
    }

    public h(br.com.topaz.x.a aVar, Context context, g0 g0Var, br.com.topaz.f1.d dVar, br.com.topaz.f1.b bVar, br.com.topaz.r.a aVar2, br.com.topaz.w0.d dVar2, OFDException oFDException, b bVar2, HashMap<String, String> map) {
        super(aVar);
        this.k = new ReentrantReadWriteLock().readLock();
        this.f4o = false;
        this.b = context;
        this.c = g0Var;
        this.d = dVar;
        this.e = bVar;
        this.f = aVar2;
        this.g = dVar2;
        this.h = oFDException;
        this.i = bVar2;
        this.j = map;
    }
}
