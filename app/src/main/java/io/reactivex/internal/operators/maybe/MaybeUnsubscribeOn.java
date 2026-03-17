package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeUnsubscribeOn<T> extends AbstractMaybeWithUpstream<T, T> {
    final Scheduler ColorUtils;

    public MaybeUnsubscribeOn(MaybeSource<T> maybeSource, Scheduler scheduler) {
        super(maybeSource);
        this.ColorUtils = scheduler;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.IsEnabledMessage.subscribe(new UnsubscribeOnMaybeObserver(maybeObserver, this.ColorUtils));
    }

    static final class UnsubscribeOnMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable, Runnable {
        final MaybeObserver<? super T> ColorUtilsCompanion;
        Disposable IsEnabledMessage;
        final Scheduler IsEnabledMessageCompanion;

        UnsubscribeOnMaybeObserver(MaybeObserver<? super T> maybeObserver, Scheduler scheduler) {
            this.ColorUtilsCompanion = maybeObserver;
            this.IsEnabledMessageCompanion = scheduler;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            Disposable andSet = getAndSet(DisposableHelper.DISPOSED);
            if (andSet != DisposableHelper.DISPOSED) {
                this.IsEnabledMessage = andSet;
                this.IsEnabledMessageCompanion.scheduleDirect(this);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.IsEnabledMessage.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.IsEnabledMessage(this, disposable)) {
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.ColorUtilsCompanion.onSuccess(t);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.ColorUtilsCompanion.onComplete();
        }
    }
}
