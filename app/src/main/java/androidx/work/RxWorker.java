package androidx.work;

import android.content.Context;
import androidx.work.impl.utils.SynchronousExecutor;
import androidx.work.impl.utils.futures.SettableFuture;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public abstract class RxWorker extends ListenableWorker {
    static final Executor ColorUtilsCompanion = new SynchronousExecutor();

    public RxWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    static class SingleFutureAdapter<T> implements SingleObserver<T>, Runnable {
        final SettableFuture<T> FlutterError;
        private Disposable IsEnabledMessageCompanion;

        SingleFutureAdapter() {
            SettableFuture<T> settableFutureColorUtilsCompanion = SettableFuture.ColorUtilsCompanion();
            this.FlutterError = settableFutureColorUtilsCompanion;
            settableFutureColorUtilsCompanion.addListener(this, RxWorker.ColorUtilsCompanion);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(T t) {
            this.FlutterError.ColorUtils(t);
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.FlutterError.IsEnabledMessage(th);
        }

        @Override // java.lang.Runnable
        public void run() {
            Disposable disposable;
            if (!this.FlutterError.isCancelled() || (disposable = this.IsEnabledMessageCompanion) == null) {
                return;
            }
            disposable.dispose();
        }

        @Override // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable) {
            this.IsEnabledMessageCompanion = disposable;
        }
    }
}
