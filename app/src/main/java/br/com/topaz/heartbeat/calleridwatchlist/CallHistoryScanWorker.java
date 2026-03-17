package br.com.topaz.heartbeat.calleridwatchlist;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import br.com.topaz.i.p;

/* JADX INFO: loaded from: classes6.dex */
public class CallHistoryScanWorker extends Worker {
    private final Context a;

    @Override // androidx.work.Worker
    public ListenableWorker.Result doWork() {
        new p().a(this.a);
        return ListenableWorker.Result.FlutterError();
    }

    public CallHistoryScanWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.a = context;
    }
}
