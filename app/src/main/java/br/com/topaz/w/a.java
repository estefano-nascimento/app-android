package br.com.topaz.w;

import android.content.Context;
import br.com.topaz.f1.s;
import br.com.topaz.f1.v;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.heartbeat.wrapper.DebugDetectionWrapper;
import br.com.topaz.heartbeat.wrapper.EmulatorDetectionWrapper;
import br.com.topaz.o.d0;
import br.com.topaz.o.e0;
import br.com.topaz.o.h0;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static o a;
    private static n b;

    public static p c(Context context, br.com.topaz.o.m mVar) {
        return new p(br.com.topaz.x.c.a(), context, mVar, br.com.topaz.o.q.a(context).l().f0(), br.com.topaz.u0.b.a(context));
    }

    public static o b(Context context, br.com.topaz.o.m mVar) {
        return a(context, mVar, new HashMap());
    }

    public static o a(Context context, br.com.topaz.o.m mVar, HashMap<String, String> map) {
        br.com.topaz.x.a aVarA = br.com.topaz.x.c.a();
        br.com.topaz.o0.d dVar = new br.com.topaz.o0.d();
        br.com.topaz.o.p pVarA = br.com.topaz.o.q.a(context);
        OFDException oFDException = new OFDException(pVarA);
        br.com.topaz.w0.e eVar = new br.com.topaz.w0.e(context, oFDException);
        s sVar = new s(oFDException);
        br.com.topaz.n.c cVar = new br.com.topaz.n.c();
        MidCryptImpl midCryptImpl = new MidCryptImpl();
        o oVar = new o(aVarA, mVar, dVar, pVarA, eVar, map, sVar, midCryptImpl, cVar, oFDException, new k(new v()), new f(oFDException, new br.com.topaz.q.a(context, oFDException), new br.com.topaz.q.e(context, pVarA, midCryptImpl, oFDException), new br.com.topaz.f1.o(new h0(context, midCryptImpl, br.com.topaz.i1.c.a(context), new br.com.topaz.f1.i(), oFDException), oFDException), sVar));
        a = oVar;
        return oVar;
    }

    public static n a(Context context, br.com.topaz.o.h hVar) {
        MidCryptImpl midCryptImpl = new MidCryptImpl();
        br.com.topaz.i1.b bVarA = br.com.topaz.i1.c.a(context);
        br.com.topaz.o.p pVarA = br.com.topaz.o.q.a(context);
        OFDException oFDException = new OFDException(pVarA);
        br.com.topaz.o0.b bVar = new br.com.topaz.o0.b();
        br.com.topaz.q.e eVar = new br.com.topaz.q.e(context, pVarA, midCryptImpl, oFDException);
        br.com.topaz.w0.e eVar2 = new br.com.topaz.w0.e(context, oFDException);
        HashMap map = new HashMap();
        map.put("root_path", new br.com.topaz.q.f());
        n nVar = new n(br.com.topaz.x.c.a(), hVar, bVarA, bVar, pVarA, map, eVar, new br.com.topaz.r.b(context), eVar2, midCryptImpl);
        b = nVar;
        return nVar;
    }

    public static b a(Context context, br.com.topaz.o.m mVar) {
        MidCryptImpl midCryptImpl = new MidCryptImpl();
        br.com.topaz.i1.b bVarA = br.com.topaz.i1.c.a(context);
        br.com.topaz.n.b bVar = new br.com.topaz.n.b(midCryptImpl, bVarA);
        br.com.topaz.f1.i iVar = new br.com.topaz.f1.i();
        br.com.topaz.o.p pVarA = br.com.topaz.o.q.a(context);
        OFDException oFDException = new OFDException(pVarA);
        String packageName = context.getPackageName();
        br.com.topaz.q.e eVar = new br.com.topaz.q.e(context, pVarA, midCryptImpl, oFDException);
        br.com.topaz.w0.e eVar2 = new br.com.topaz.w0.e(context, oFDException);
        HashMap map = new HashMap();
        br.com.topaz.c.b bVar2 = new br.com.topaz.c.b(context, pVarA);
        map.put("hardwareSerial", new br.com.topaz.q.c(bVar2));
        map.put("root_path", new br.com.topaz.q.f());
        map.put("su_command", new br.com.topaz.q.b());
        map.put("galaxyHardwareSerial", new br.com.topaz.q.g(bVar2));
        br.com.topaz.x.a aVarA = br.com.topaz.x.c.a();
        br.com.topaz.q.a aVar = new br.com.topaz.q.a(context, oFDException);
        new br.com.topaz.s.b(pVarA, bVar).a();
        br.com.topaz.p.c cVar = new br.com.topaz.p.c(new DebugDetectionWrapper());
        h0 h0Var = new h0(context, midCryptImpl, bVarA, iVar, oFDException);
        d0 d0Var = new d0(h0Var);
        return new b(aVarA, mVar, bVarA, pVarA, h0Var, eVar2, map, eVar, packageName, new br.com.topaz.r.b(context), oFDException, new br.com.topaz.f1.e(), new br.com.topaz.e1.b(context, oFDException), aVar, new br.com.topaz.f1.o(h0Var, oFDException), new br.com.topaz.u.a(pVarA, new EmulatorDetectionWrapper(), oFDException, h0Var), cVar, d0Var, new e0(pVarA, h0Var, oFDException, eVar, iVar));
    }
}
