package br.com.topaz.heartbeat.calleridwatchlist;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import br.com.topaz.i.y;

/* JADX INFO: loaded from: classes6.dex */
public class InsertCallHistoryItemWorker extends Worker {
    private final Context a;

    @Override // androidx.work.Worker
    public ListenableWorker.Result doWork() {
        return new y().a(this.a, getInputData());
    }

    public InsertCallHistoryItemWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.a = context;
    }
}
