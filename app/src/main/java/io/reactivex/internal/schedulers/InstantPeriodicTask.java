package io.reactivex.internal.schedulers;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
final class InstantPeriodicTask implements Callable<Void>, Disposable {
    static final FutureTask<Void> IsEnabledMessage = new FutureTask<>(Functions.ToggleMessage, null);
    final ExecutorService FlutterError;
    Thread IsEnabledMessageCompanion;
    final Runnable WakelockPlusApi;
    final AtomicReference<Future<?>> ColorUtilsCompanion = new AtomicReference<>();
    final AtomicReference<Future<?>> ColorUtils = new AtomicReference<>();

    InstantPeriodicTask(Runnable runnable, ExecutorService executorService) {
        this.WakelockPlusApi = runnable;
        this.FlutterError = executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public Void call() throws Exception {
        this.IsEnabledMessageCompanion = Thread.currentThread();
        try {
            this.WakelockPlusApi.run();
            Future futureSubmit = this.FlutterError.submit(this);
            while (true) {
                Future<?> future = this.ColorUtils.get();
                if (future == IsEnabledMessage) {
                    futureSubmit.cancel(this.IsEnabledMessageCompanion != Thread.currentThread());
                } else if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtils, future, futureSubmit)) {
                    break;
                }
            }
            this.IsEnabledMessageCompanion = null;
        } catch (Throwable th) {
            this.IsEnabledMessageCompanion = null;
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
        return null;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        AtomicReference<Future<?>> atomicReference = this.ColorUtilsCompanion;
        FutureTask<Void> futureTask = IsEnabledMessage;
        Future<?> andSet = atomicReference.getAndSet(futureTask);
        if (andSet != null && andSet != futureTask) {
            andSet.cancel(this.IsEnabledMessageCompanion != Thread.currentThread());
        }
        Future<?> andSet2 = this.ColorUtils.getAndSet(futureTask);
        if (andSet2 == null || andSet2 == futureTask) {
            return;
        }
        andSet2.cancel(this.IsEnabledMessageCompanion != Thread.currentThread());
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.ColorUtilsCompanion.get() == IsEnabledMessage;
    }

    final void IsEnabledMessageCompanion(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.ColorUtilsCompanion.get();
            if (future2 == IsEnabledMessage) {
                future.cancel(this.IsEnabledMessageCompanion != Thread.currentThread());
                return;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtilsCompanion, future2, future));
    }
}
