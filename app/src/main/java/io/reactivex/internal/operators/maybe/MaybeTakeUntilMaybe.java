package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class MaybeTakeUntilMaybe<T, U> extends AbstractMaybeWithUpstream<T, T> {
    final MaybeSource<U> ColorUtils;

    public MaybeTakeUntilMaybe(MaybeSource<T> maybeSource, MaybeSource<U> maybeSource2) {
        super(maybeSource);
        this.ColorUtils = maybeSource2;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        TakeUntilMainMaybeObserver takeUntilMainMaybeObserver = new TakeUntilMainMaybeObserver(maybeObserver);
        maybeObserver.onSubscribe(takeUntilMainMaybeObserver);
        this.ColorUtils.subscribe(takeUntilMainMaybeObserver.ColorUtils);
        this.IsEnabledMessage.subscribe(takeUntilMainMaybeObserver);
    }

    static final class TakeUntilMainMaybeObserver<T, U> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {
        final TakeUntilOtherMaybeObserver<U> ColorUtils = new TakeUntilOtherMaybeObserver<>(this);
        final MaybeObserver<? super T> ColorUtilsCompanion;

        TakeUntilMainMaybeObserver(MaybeObserver<? super T> maybeObserver) {
            this.ColorUtilsCompanion = maybeObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
            DisposableHelper.IsEnabledMessage(this.ColorUtils);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            DisposableHelper.IsEnabledMessage(this.ColorUtils);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.ColorUtilsCompanion.onSuccess(t);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            DisposableHelper.IsEnabledMessage(this.ColorUtils);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.ColorUtilsCompanion.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            DisposableHelper.IsEnabledMessage(this.ColorUtils);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.ColorUtilsCompanion.onComplete();
            }
        }

        static final class TakeUntilOtherMaybeObserver<U> extends AtomicReference<Disposable> implements MaybeObserver<U> {
            final TakeUntilMainMaybeObserver<?, U> IsEnabledMessage;

            TakeUntilOtherMaybeObserver(TakeUntilMainMaybeObserver<?, U> takeUntilMainMaybeObserver) {
                this.IsEnabledMessage = takeUntilMainMaybeObserver;
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onComplete() {
                TakeUntilMainMaybeObserver<?, U> takeUntilMainMaybeObserver = this.IsEnabledMessage;
                if (DisposableHelper.IsEnabledMessage(takeUntilMainMaybeObserver)) {
                    takeUntilMainMaybeObserver.ColorUtilsCompanion.onComplete();
                }
            }

            @Override // io.reactivex.MaybeObserver
            public final void onError(Throwable th) {
                TakeUntilMainMaybeObserver<?, U> takeUntilMainMaybeObserver = this.IsEnabledMessage;
                if (DisposableHelper.IsEnabledMessage(takeUntilMainMaybeObserver)) {
                    takeUntilMainMaybeObserver.ColorUtilsCompanion.onError(th);
                } else {
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSuccess(Object obj) {
                TakeUntilMainMaybeObserver<?, U> takeUntilMainMaybeObserver = this.IsEnabledMessage;
                if (DisposableHelper.IsEnabledMessage(takeUntilMainMaybeObserver)) {
                    takeUntilMainMaybeObserver.ColorUtilsCompanion.onComplete();
                }
            }
        }
    }
}
