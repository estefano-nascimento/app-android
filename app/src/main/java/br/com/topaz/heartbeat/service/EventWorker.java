package br.com.topaz.heartbeat.service;

import android.content.Context;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes2.dex */
public class EventWorker extends ListenableWorker {
    Context a;

    @Override // androidx.work.ListenableWorker
    public ListenableFuture<ListenableWorker.Result> startWork() {
        return CallbackToFutureAdapter.FlutterError(new a());
    }

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        super.onStopped();
    }

    class a implements CallbackToFutureAdapter.Resolver<ListenableWorker.Result> {
        @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
        public Object attachCompleter(CallbackToFutureAdapter.Completer<ListenableWorker.Result> completer) {
            try {
                EventWorker eventWorker = EventWorker.this;
                eventWorker.a(eventWorker.a);
            } catch (Error | Exception e) {
                System.err.println("OFDHB:055");
                completer.FlutterError(e);
            }
            return Boolean.valueOf(completer.FlutterError(ListenableWorker.Result.FlutterError()));
        }

        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context) {
        new br.com.topaz.v0.a().a(context.getApplicationContext());
    }

    public EventWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.a = context;
    }
}
