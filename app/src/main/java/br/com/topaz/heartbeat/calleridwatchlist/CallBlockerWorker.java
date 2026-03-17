package br.com.topaz.heartbeat.calleridwatchlist;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import br.com.topaz.i.e0;

/* JADX INFO: loaded from: classes6.dex */
public class CallBlockerWorker extends Worker {
    private final Context a;

    @Override // androidx.work.Worker
    public ListenableWorker.Result doWork() {
        try {
            Object obj = getInputData().IsEnabledMessageCompanion.get("vc");
            if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
                new e0(this.a).a();
            }
            return ListenableWorker.Result.FlutterError();
        } catch (Exception unused) {
            return ListenableWorker.Result.FlutterError();
        }
    }

    public CallBlockerWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.a = context;
    }
}
