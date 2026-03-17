package br.com.topaz.v0;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.m;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import br.com.topaz.r.a;
import br.com.topaz.w.b;
import br.com.topaz.w.o;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class a implements o.c, b.a {
    private static boolean b = false;
    private Context a;

    @Override // br.com.topaz.w.o.c
    public void b() {
    }

    @Override // br.com.topaz.w.o.c
    public void e() {
    }

    @Override // br.com.topaz.w.b.a
    public void a(m mVar) {
        o oVarB = br.com.topaz.w.a.b(this.a, mVar);
        oVarB.a(this);
        oVarB.a();
    }

    public void a(Context context) {
        int iG;
        this.a = context;
        p pVarA = q.a(context);
        try {
            iG = pVarA.l().G();
        } catch (IOException | JSONException e) {
            new OFDException(pVarA).b(e, "016");
            iG = 0;
        }
        b = false;
        br.com.topaz.r.b bVar = new br.com.topaz.r.b(context);
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        Looper looperMyLooper = Looper.myLooper();
        bVar.a(new C0133a(context));
        new Handler(looperMyLooper).postDelayed(new b(context, bVar), iG * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context) {
        synchronized (this) {
            if (b) {
                return;
            }
            m mVar = new m();
            mVar.a("6", "HB");
            mVar.a("7", "4.31.0.1579451");
            br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(context, mVar);
            bVarA.a(this);
            bVarA.a();
            b = true;
        }
    }

    /* JADX INFO: renamed from: br.com.topaz.v0.a$a, reason: collision with other inner class name */
    class C0133a implements a.InterfaceC0129a {
        final /* synthetic */ Context a;

        @Override // br.com.topaz.r.a.InterfaceC0129a
        public void a() {
            a.this.b(this.a);
        }

        C0133a(Context context) {
            this.a = context;
        }
    }

    class b implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ br.com.topaz.r.a b;

        @Override // java.lang.Runnable
        public void run() {
            a.this.b(this.a);
            this.b.d();
        }

        b(Context context, br.com.topaz.r.a aVar) {
            this.a = context;
            this.b = aVar;
        }
    }
}
