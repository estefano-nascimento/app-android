package br.com.topaz.i;

import android.content.Context;
import androidx.work.Data;
import androidx.work.ListenableWorker;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;

/* JADX INFO: loaded from: classes6.dex */
public class y {
    public ListenableWorker.Result a(Context context, Data data) {
        try {
            MidCryptImpl midCryptImpl = new MidCryptImpl();
            br.com.topaz.i1.b bVarA = br.com.topaz.i1.c.a(context);
            br.com.topaz.o.p pVarA = br.com.topaz.o.q.a(context);
            return new x(data, pVarA, new br.com.topaz.o.h0(context, midCryptImpl, bVarA, new br.com.topaz.f1.i(), new OFDException(pVarA))).a();
        } catch (Exception unused) {
            return ListenableWorker.Result.FlutterError();
        }
    }
}
