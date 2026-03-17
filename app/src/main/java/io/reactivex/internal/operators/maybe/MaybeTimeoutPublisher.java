package io.reactivex.internal.operators.maybe;

import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeTimeoutPublisher<T, U> extends AbstractMaybeWithUpstream<T, T> {
    final MaybeSource<? extends T> ColorUtilsCompanion;
    final Publisher<U> IsEnabledMessageCompanion;

    public MaybeTimeoutPublisher(MaybeSource<T> maybeSource, Publisher<U> publisher, MaybeSource<? extends T> maybeSource2) {
        super(maybeSource);
        this.IsEnabledMessageCompanion = publisher;
        this.ColorUtilsCompanion = maybeSource2;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        TimeoutMainMaybeObserver timeoutMainMaybeObserver = new TimeoutMainMaybeObserver(maybeObserver, this.ColorUtilsCompanion);
        maybeObserver.onSubscribe(timeoutMainMaybeObserver);
        this.IsEnabledMessageCompanion.subscribe(timeoutMainMaybeObserver.FlutterError);
        this.IsEnabledMessage.subscribe(timeoutMainMaybeObserver);
    }

    static final class TimeoutMainMaybeObserver<T, U> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {
        final TimeoutFallbackMaybeObserver<T> ColorUtils;
        final MaybeSource<? extends T> ColorUtilsCompanion;
        final TimeoutOtherMaybeObserver<T, U> FlutterError = new TimeoutOtherMaybeObserver<>(this);
        final MaybeObserver<? super T> IsEnabledMessageCompanion;

        TimeoutMainMaybeObserver(MaybeObserver<? super T> maybeObserver, MaybeSource<? extends T> maybeSource) {
            this.IsEnabledMessageCompanion = maybeObserver;
            this.ColorUtilsCompanion = maybeSource;
            this.ColorUtils = maybeSource != null ? new TimeoutFallbackMaybeObserver<>(maybeObserver) : null;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
            SubscriptionHelper.IsEnabledMessage(this.FlutterError);
            TimeoutFallbackMaybeObserver<T> timeoutFallbackMaybeObserver = this.ColorUtils;
            if (timeoutFallbackMaybeObserver != null) {
                DisposableHelper.IsEnabledMessage(timeoutFallbackMaybeObserver);
            }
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
            SubscriptionHelper.IsEnabledMessage(this.FlutterError);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.IsEnabledMessageCompanion.onSuccess(t);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            SubscriptionHelper.IsEnabledMessage(this.FlutterError);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.IsEnabledMessageCompanion.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            SubscriptionHelper.IsEnabledMessage(this.FlutterError);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.IsEnabledMessageCompanion.onComplete();
            }
        }

        public final void ColorUtilsCompanion() {
            if (DisposableHelper.IsEnabledMessage(this)) {
                MaybeSource<? extends T> maybeSource = this.ColorUtilsCompanion;
                if (maybeSource == null) {
                    this.IsEnabledMessageCompanion.onError(new TimeoutException());
                } else {
                    maybeSource.subscribe(this.ColorUtils);
                }
            }
        }
    }

    static final class TimeoutOtherMaybeObserver<T, U> extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {
        final TimeoutMainMaybeObserver<T, U> IsEnabledMessage;

        TimeoutOtherMaybeObserver(TimeoutMainMaybeObserver<T, U> timeoutMainMaybeObserver) {
            this.IsEnabledMessage = timeoutMainMaybeObserver;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.ColorUtils(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
            get().cancel();
            this.IsEnabledMessage.ColorUtilsCompanion();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessage.ColorUtilsCompanion();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            TimeoutMainMaybeObserver<T, U> timeoutMainMaybeObserver = this.IsEnabledMessage;
            if (DisposableHelper.IsEnabledMessage(timeoutMainMaybeObserver)) {
                timeoutMainMaybeObserver.IsEnabledMessageCompanion.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }
    }

    static final class TimeoutFallbackMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {
        final MaybeObserver<? super T> IsEnabledMessageCompanion;

        TimeoutFallbackMaybeObserver(MaybeObserver<? super T> maybeObserver) {
            this.IsEnabledMessageCompanion = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.IsEnabledMessageCompanion.onSuccess(t);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.IsEnabledMessageCompanion.onComplete();
        }
    }
}
