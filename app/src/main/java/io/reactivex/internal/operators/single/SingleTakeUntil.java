package io.reactivex.internal.operators.single;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleTakeUntil<T, U> extends Single<T> {
    final SingleSource<T> ColorUtilsCompanion;
    final Publisher<U> FlutterError;

    public SingleTakeUntil(SingleSource<T> singleSource, Publisher<U> publisher) {
        this.ColorUtilsCompanion = singleSource;
        this.FlutterError = publisher;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        TakeUntilMainObserver takeUntilMainObserver = new TakeUntilMainObserver(singleObserver);
        singleObserver.onSubscribe(takeUntilMainObserver);
        this.FlutterError.subscribe(takeUntilMainObserver.ColorUtilsCompanion);
        this.ColorUtilsCompanion.subscribe(takeUntilMainObserver);
    }

    static final class TakeUntilMainObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable {
        final TakeUntilOtherSubscriber ColorUtilsCompanion = new TakeUntilOtherSubscriber(this);
        final SingleObserver<? super T> IsEnabledMessage;

        TakeUntilMainObserver(SingleObserver<? super T> singleObserver) {
            this.IsEnabledMessage = singleObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
            SubscriptionHelper.IsEnabledMessage(this.ColorUtilsCompanion);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        final void IsEnabledMessageCompanion(Throwable th) {
            Disposable andSet;
            if (get() != DisposableHelper.DISPOSED && (andSet = getAndSet(DisposableHelper.DISPOSED)) != DisposableHelper.DISPOSED) {
                if (andSet != null) {
                    andSet.dispose();
                }
                this.IsEnabledMessage.onError(th);
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            SubscriptionHelper.IsEnabledMessage(this.ColorUtilsCompanion);
            if (get() != DisposableHelper.DISPOSED && getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.IsEnabledMessage.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            SubscriptionHelper.IsEnabledMessage(this.ColorUtilsCompanion);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.IsEnabledMessage.onSuccess(t);
            }
        }
    }

    static final class TakeUntilOtherSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {
        final TakeUntilMainObserver<?> ColorUtils;

        TakeUntilOtherSubscriber(TakeUntilMainObserver<?> takeUntilMainObserver) {
            this.ColorUtils = takeUntilMainObserver;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.ColorUtils(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
            if (SubscriptionHelper.IsEnabledMessage(this)) {
                this.ColorUtils.IsEnabledMessageCompanion(new CancellationException());
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.ColorUtils.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (get() != SubscriptionHelper.CANCELLED) {
                lazySet(SubscriptionHelper.CANCELLED);
                this.ColorUtils.IsEnabledMessageCompanion(new CancellationException());
            }
        }
    }
}
