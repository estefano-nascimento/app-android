package br.com.topaz.i1;

import android.content.Context;
import br.com.topaz.f1.i;
import br.com.topaz.f1.v;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.wrapper.IdentificatorImpl;
import br.com.topaz.o.n;
import br.com.topaz.o.o;
import br.com.topaz.o.u;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    public static String b(Context context) {
        b bVarA = a(context);
        StringBuilder sb = new StringBuilder();
        sb.append(bVarA.d());
        sb.append(bVarA.c());
        return new br.com.topaz.f1.b().a(new i().e(sb.toString().getBytes()));
    }

    public static b a(Context context) {
        v vVar = new v();
        u uVar = new u(context, vVar);
        MidCryptImpl midCryptImpl = new MidCryptImpl();
        return new IdentificatorImpl(context, new br.com.topaz.o.c(uVar, midCryptImpl, vVar, new o(new n(context), midCryptImpl, vVar)));
    }
}
