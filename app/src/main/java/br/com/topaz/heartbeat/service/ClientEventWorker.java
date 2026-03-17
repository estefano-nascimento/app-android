package br.com.topaz.heartbeat.service;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import br.com.topaz.k.b;

/* JADX INFO: loaded from: classes2.dex */
public class ClientEventWorker extends Worker {
    Context a;

    @Override // androidx.work.Worker
    public ListenableWorker.Result doWork() {
        try {
            a(this.a);
            return ListenableWorker.Result.FlutterError();
        } catch (Error | Exception unused) {
            System.out.println("OFDHB:052");
            return ListenableWorker.Result.ColorUtilsCompanion();
        }
    }

    private void a(Context context) {
        new b().a(context.getApplicationContext());
    }

    public ClientEventWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.a = context;
    }
}
