package br.com.topaz.o;

import android.content.Context;
import br.com.topaz.heartbeat.crypto.FileDecryption;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;

/* JADX INFO: loaded from: classes2.dex */
public class q {
    public static p a(Context context) {
        MidCryptImpl midCryptImpl = new MidCryptImpl();
        br.com.topaz.f1.v vVar = new br.com.topaz.f1.v();
        br.com.topaz.i1.b bVarA = br.com.topaz.i1.c.a(context);
        return new p(context, new FileDecryption(), new br.com.topaz.f1.g(midCryptImpl, new br.com.topaz.f1.b(), bVarA), vVar, midCryptImpl, bVarA, new n(context));
    }
}
