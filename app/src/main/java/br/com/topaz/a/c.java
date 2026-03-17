package br.com.topaz.a;

import android.content.Context;
import br.com.topaz.b0.f;
import br.com.topaz.f.e;
import br.com.topaz.f.f;
import br.com.topaz.f.h;
import br.com.topaz.f1.i;
import br.com.topaz.f1.v;
import br.com.topaz.heartbeat.Antipharming;
import br.com.topaz.heartbeat.CurrentLocationCallback;
import br.com.topaz.heartbeat.StartCallback;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g;
import br.com.topaz.o.h0;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final AtomicBoolean a = new AtomicBoolean(false);

    private static void c(Context context) {
        br.com.topaz.x.a aVarA = br.com.topaz.x.c.a();
        p pVarA = q.a(context);
        new e(context, new h(aVarA, pVarA, new f(), new br.com.topaz.f.d(), new OFDException(pVarA)), new br.com.topaz.f.c(new v())).a();
    }

    public static boolean b(Context context) {
        return new br.com.topaz.q.a(context, new OFDException(q.a(context))).i();
    }

    public static void a(String str) {
        g.e(str);
    }

    public static void a(Context context, HashMap<String, String> map, CurrentLocationCallback currentLocationCallback) {
        if (a.getAndSet(true)) {
            currentLocationCallback.onFailure(br.com.topaz.b0.d.PROCESSING_IN_PROGRESS.a());
            return;
        }
        br.com.topaz.r.b bVar = new br.com.topaz.r.b(context);
        p pVarA = q.a(context);
        MidCryptImpl midCryptImpl = new MidCryptImpl();
        br.com.topaz.f1.b bVar2 = new br.com.topaz.f1.b();
        br.com.topaz.f1.d dVar = new br.com.topaz.f1.d(midCryptImpl, bVar2);
        OFDException oFDException = new OFDException(pVarA);
        new br.com.topaz.b0.f(new br.com.topaz.b0.h(br.com.topaz.x.c.a(), context, pVarA, dVar, bVar2, bVar, new br.com.topaz.w0.e(context, oFDException), oFDException, new br.com.topaz.b0.b(), map)).a(new a(currentLocationCallback));
    }

    public static void a(Context context, String str, StartCallback startCallback) {
        new br.com.topaz.p0.a(context, startCallback).a(str);
        c(context);
        Antipharming.verify(context);
        new d().a(context.getApplicationContext());
    }

    class a implements f.b {
        final /* synthetic */ CurrentLocationCallback a;

        @Override // br.com.topaz.b0.f.b
        public void onFailure(int i) {
            this.a.onFailure(i);
            c.a.set(false);
        }

        @Override // br.com.topaz.b0.f.b
        public void a(String str) {
            this.a.onSuccess(str);
            c.a.set(false);
        }

        a(CurrentLocationCallback currentLocationCallback) {
            this.a = currentLocationCallback;
        }
    }

    public static String a(Context context, String str) {
        return br.com.topaz.i1.e.a(context, new v()).a(str);
    }

    public static String a(Context context, int i) {
        MidCryptImpl midCryptImpl = new MidCryptImpl();
        br.com.topaz.i1.b bVarA = br.com.topaz.i1.c.a(context);
        p pVarA = q.a(context);
        return new br.com.topaz.i0.b(bVarA, new br.com.topaz.r.b(context), new br.com.topaz.q.e(context, pVarA, midCryptImpl, new OFDException(pVarA)), new br.com.topaz.q.f(), new br.com.topaz.q.b()).a(i);
    }

    public static String a(Context context) {
        MidCryptImpl midCryptImpl = new MidCryptImpl();
        br.com.topaz.i1.b bVarA = br.com.topaz.i1.c.a(context);
        p pVarA = q.a(context);
        OFDException oFDException = new OFDException(pVarA);
        return new br.com.topaz.z0.b(midCryptImpl, new br.com.topaz.f1.b(), pVarA, bVarA, oFDException, new h0(context, midCryptImpl, bVarA, new i(), oFDException)).a();
    }
}
