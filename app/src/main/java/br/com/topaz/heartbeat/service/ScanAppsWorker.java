package br.com.topaz.heartbeat.service;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import br.com.topaz.a.d;

/* JADX INFO: loaded from: classes2.dex */
public class ScanAppsWorker extends Worker {
    Context a;

    @Override // androidx.work.Worker
    public ListenableWorker.Result doWork() {
        try {
            a(this.a);
            return ListenableWorker.Result.FlutterError();
        } catch (Error | Exception unused) {
            System.out.println("OFDHB:053");
            return ListenableWorker.Result.ColorUtilsCompanion();
        }
    }

    private void a(Context context) {
        new d().a(context.getApplicationContext());
    }

    public ScanAppsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.a = context;
    }
}
