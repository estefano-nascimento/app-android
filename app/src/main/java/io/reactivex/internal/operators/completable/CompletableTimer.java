package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableTimer extends Completable {
    final TimeUnit ColorUtilsCompanion;
    final long FlutterError;
    final Scheduler IsEnabledMessage;

    public CompletableTimer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        this.FlutterError = j;
        this.ColorUtilsCompanion = timeUnit;
        this.IsEnabledMessage = scheduler;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        TimerDisposable timerDisposable = new TimerDisposable(completableObserver);
        completableObserver.onSubscribe(timerDisposable);
        DisposableHelper.ColorUtilsCompanion(timerDisposable, this.IsEnabledMessage.scheduleDirect(timerDisposable, this.FlutterError, this.ColorUtilsCompanion));
    }

    static final class TimerDisposable extends AtomicReference<Disposable> implements Disposable, Runnable {
        final CompletableObserver IsEnabledMessage;

        TimerDisposable(CompletableObserver completableObserver) {
            this.IsEnabledMessage = completableObserver;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.IsEnabledMessage.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }
    }
}
