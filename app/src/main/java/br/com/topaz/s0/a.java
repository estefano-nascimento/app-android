package br.com.topaz.s0;

import android.content.Context;
import br.com.topaz.heartbeat.sensors.f;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import br.com.topaz.w0.e;
import br.com.topaz.x.c;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static f b(Context context, br.com.topaz.heartbeat.sensors.a aVar) {
        return new f(c.a(), q.a(context), aVar);
    }

    public static br.com.topaz.heartbeat.sensors.c a(Context context, br.com.topaz.heartbeat.sensors.a aVar) {
        br.com.topaz.x.a aVarA = c.a();
        p pVarA = q.a(context);
        return new br.com.topaz.heartbeat.sensors.c(aVarA, pVarA, new e(context, new OFDException(pVarA)), aVar);
    }
}
