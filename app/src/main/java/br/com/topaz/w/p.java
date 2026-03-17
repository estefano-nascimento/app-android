package br.com.topaz.w;

import android.content.Context;
import br.com.topaz.w.b;
import br.com.topaz.w.o;
import com.dynatrace.android.agent.AdkSettings;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class p extends br.com.topaz.d1.a implements o.c, b.a {
    private final br.com.topaz.x.a b;
    private final Context c;
    private final br.com.topaz.o.m d;
    private final br.com.topaz.u0.f e;
    private final q f;
    private final br.com.topaz.u0.a g;

    @Override // br.com.topaz.w.o.c
    public void b() {
    }

    @Override // br.com.topaz.w.o.c
    public void e() {
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        if (this.e.f()) {
            a(AdkSettings.PLATFORM_TYPE_MOBILE);
            if (this.e.a() > 0) {
                c();
            } else {
                br.com.topaz.u0.h.a(this.c);
            }
        }
    }

    @Override // br.com.topaz.w.b.a
    public void a(br.com.topaz.o.m mVar) {
        b(mVar);
    }

    private void d() {
        try {
            br.com.topaz.o.p pVarA = br.com.topaz.o.q.a(this.c);
            new br.com.topaz.t0.g(this.b, pVarA, br.com.topaz.t0.c.a(this.c, pVarA), br.com.topaz.u0.b.a(this.c)).a();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void c(br.com.topaz.o.m mVar) {
        o oVarB = br.com.topaz.w.a.b(this.c, mVar);
        oVarB.a(this);
        oVarB.a(this.e.e());
        oVarB.a();
    }

    private void c() {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.schedule(new a(), this.e.a(), TimeUnit.MILLISECONDS);
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdown();
    }

    private void b(br.com.topaz.o.m mVar) {
        br.com.topaz.u0.e eVarB = this.g.b();
        if (eVarB != null && eVarB.a().size() > 0) {
            mVar.a(eVarB);
            this.g.a();
            c(mVar);
        }
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        try {
            if (!this.f.b(this.e.c(), this.e.d())) {
                if (str.equals(AdkSettings.PLATFORM_TYPE_MOBILE)) {
                    return;
                }
                br.com.topaz.u0.h.a(this.c);
                return;
            }
            br.com.topaz.o.m mVarB = this.d.b();
            mVarB.a("SS_DELAY", str);
            mVarB.a("6", "SS");
            b bVarA = br.com.topaz.w.a.a(this.c, mVarB);
            bVarA.a(this);
            bVarA.a();
            if (str.equals(AdkSettings.PLATFORM_TYPE_MOBILE)) {
                return;
            }
        } catch (Exception unused) {
            if (str.equals(AdkSettings.PLATFORM_TYPE_MOBILE)) {
                return;
            }
        } catch (Throwable th) {
            if (!str.equals(AdkSettings.PLATFORM_TYPE_MOBILE)) {
                br.com.topaz.u0.h.a(this.c);
            }
            throw th;
        }
        br.com.topaz.u0.h.a(this.c);
    }

    class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            p pVar = p.this;
            StringBuilder sb = new StringBuilder("");
            sb.append(p.this.e.a());
            pVar.a(sb.toString());
        }

        a() {
        }
    }

    public p(br.com.topaz.x.a aVar, Context context, br.com.topaz.o.m mVar, br.com.topaz.u0.f fVar, br.com.topaz.u0.a aVar2) {
        super(aVar);
        this.b = aVar;
        this.c = context;
        this.d = mVar;
        this.e = fVar;
        this.g = aVar2;
        this.f = new q(context, "ssspfod", "ttmmsdi");
    }
}
