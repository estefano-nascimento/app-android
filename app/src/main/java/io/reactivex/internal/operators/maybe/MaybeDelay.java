package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class MaybeDelay<T> extends AbstractMaybeWithUpstream<T, T> {
    final Scheduler ColorUtils;
    final long ColorUtilsCompanion;
    final TimeUnit IsEnabledMessageCompanion;

    public MaybeDelay(MaybeSource<T> maybeSource, long j, TimeUnit timeUnit, Scheduler scheduler) {
        super(maybeSource);
        this.ColorUtilsCompanion = j;
        this.IsEnabledMessageCompanion = timeUnit;
        this.ColorUtils = scheduler;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.IsEnabledMessage.subscribe(new DelayMaybeObserver(maybeObserver, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.ColorUtils));
    }

    static final class DelayMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable, Runnable {
        Throwable ColorUtils;
        final TimeUnit ColorUtilsCompanion;
        final Scheduler FlutterError;
        final MaybeObserver<? super T> IsEnabledMessage;
        final long IsEnabledMessageCompanion;
        T WakelockPlusApiCompanion;

        DelayMaybeObserver(MaybeObserver<? super T> maybeObserver, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.IsEnabledMessage = maybeObserver;
            this.IsEnabledMessageCompanion = j;
            this.ColorUtilsCompanion = timeUnit;
            this.FlutterError = scheduler;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th = this.ColorUtils;
            if (th != null) {
                this.IsEnabledMessage.onError(th);
                return;
            }
            T t = this.WakelockPlusApiCompanion;
            if (t != null) {
                this.IsEnabledMessage.onSuccess(t);
            } else {
                this.IsEnabledMessage.onComplete();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.IsEnabledMessage(this, disposable)) {
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.WakelockPlusApiCompanion = t;
            DisposableHelper.ColorUtilsCompanion(this, this.FlutterError.scheduleDirect(this, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion));
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.ColorUtils = th;
            DisposableHelper.ColorUtilsCompanion(this, this.FlutterError.scheduleDirect(this, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion));
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            DisposableHelper.ColorUtilsCompanion(this, this.FlutterError.scheduleDirect(this, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion));
        }
    }
}
