package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class MaybeTimer extends Maybe<Long> {
    final Scheduler ColorUtilsCompanion;
    final TimeUnit FlutterError;
    final long IsEnabledMessageCompanion;

    public MaybeTimer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        this.IsEnabledMessageCompanion = j;
        this.FlutterError = timeUnit;
        this.ColorUtilsCompanion = scheduler;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super Long> maybeObserver) {
        TimerDisposable timerDisposable = new TimerDisposable(maybeObserver);
        maybeObserver.onSubscribe(timerDisposable);
        DisposableHelper.ColorUtilsCompanion(timerDisposable, this.ColorUtilsCompanion.scheduleDirect(timerDisposable, this.IsEnabledMessageCompanion, this.FlutterError));
    }

    static final class TimerDisposable extends AtomicReference<Disposable> implements Disposable, Runnable {
        final MaybeObserver<? super Long> ColorUtilsCompanion;

        TimerDisposable(MaybeObserver<? super Long> maybeObserver) {
            this.ColorUtilsCompanion = maybeObserver;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.ColorUtilsCompanion.onSuccess(0L);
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
