package br.com.topaz.heartbeat.calleridwatchlist;

import android.content.Context;
import androidx.work.Data;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import br.com.topaz.f1.i;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.i.f;
import br.com.topaz.i.w;
import br.com.topaz.i1.b;
import br.com.topaz.i1.c;
import br.com.topaz.o.h0;
import br.com.topaz.o.p;
import br.com.topaz.o.q;

/* JADX INFO: loaded from: classes6.dex */
public class CallHistoryWorker extends Worker {
    private final Context a;

    @Override // androidx.work.Worker
    public ListenableWorker.Result doWork() {
        try {
            MidCryptImpl midCryptImpl = new MidCryptImpl();
            b bVarA = c.a(this.a);
            br.com.topaz.n.b bVar = new br.com.topaz.n.b(midCryptImpl, bVarA);
            p pVarA = q.a(this.a);
            OFDException oFDException = new OFDException(pVarA);
            f fVar = new f(pVarA, bVar, oFDException, new h0(this.a, midCryptImpl, bVarA, new i(), oFDException), new w(this.a, oFDException));
            Object obj = getInputData().IsEnabledMessageCompanion.get("a");
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = getInputData().IsEnabledMessageCompanion.get("s");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = getInputData().IsEnabledMessageCompanion.get("n");
            String str3 = obj3 instanceof String ? (String) obj3 : null;
            Data inputData = getInputData();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object obj4 = inputData.IsEnabledMessageCompanion.get("t");
            fVar.a(str, str2, str3, obj4 instanceof Long ? ((Long) obj4).longValue() : jCurrentTimeMillis);
            return ListenableWorker.Result.FlutterError();
        } catch (Exception unused) {
            return ListenableWorker.Result.FlutterError();
        }
    }

    public CallHistoryWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.a = context;
    }
}
