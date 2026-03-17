package io.reactivex.internal.schedulers;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.schedulers.SchedulerRunnableIntrospection;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractDirectTask extends AtomicReference<Future<?>> implements Disposable, SchedulerRunnableIntrospection {
    protected static final FutureTask<Void> ColorUtils = new FutureTask<>(Functions.ToggleMessage, null);
    protected static final FutureTask<Void> IsEnabledMessageCompanion = new FutureTask<>(Functions.ToggleMessage, null);
    protected final Runnable FlutterError;
    protected Thread IsEnabledMessage;

    AbstractDirectTask(Runnable runnable) {
        this.FlutterError = runnable;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future == ColorUtils || future == (futureTask = IsEnabledMessageCompanion) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.IsEnabledMessage != Thread.currentThread());
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        Future<?> future = get();
        return future == ColorUtils || future == IsEnabledMessageCompanion;
    }

    public final void IsEnabledMessage(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == ColorUtils) {
                return;
            }
            if (future2 == IsEnabledMessageCompanion) {
                future.cancel(this.IsEnabledMessage != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }
}
