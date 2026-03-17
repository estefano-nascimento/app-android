package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableReduceSeedSingle<T, R> extends Single<R> {
    final R ColorUtils;
    final Publisher<T> ColorUtilsCompanion;
    final BiFunction<R, ? super T, R> IsEnabledMessage;

    public FlowableReduceSeedSingle(Publisher<T> publisher, R r, BiFunction<R, ? super T, R> biFunction) {
        this.ColorUtilsCompanion = publisher;
        this.ColorUtils = r;
        this.IsEnabledMessage = biFunction;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super R> singleObserver) {
        this.ColorUtilsCompanion.subscribe(new ReduceSeedObserver(singleObserver, this.IsEnabledMessage, this.ColorUtils));
    }

    static final class ReduceSeedObserver<T, R> implements FlowableSubscriber<T>, Disposable {
        Subscription ColorUtils;
        final SingleObserver<? super R> FlutterError;
        R IsEnabledMessage;
        final BiFunction<R, ? super T, R> IsEnabledMessageCompanion;

        ReduceSeedObserver(SingleObserver<? super R> singleObserver, BiFunction<R, ? super T, R> biFunction, R r) {
            this.FlutterError = singleObserver;
            this.IsEnabledMessage = r;
            this.IsEnabledMessageCompanion = biFunction;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtils, subscription)) {
                this.ColorUtils = subscription;
                this.FlutterError.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            R r = this.IsEnabledMessage;
            if (r != null) {
                try {
                    this.IsEnabledMessage = (R) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.apply(r, t), "The reducer returned a null value");
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    this.ColorUtils.cancel();
                    onError(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage != null) {
                this.IsEnabledMessage = null;
                this.ColorUtils = SubscriptionHelper.CANCELLED;
                this.FlutterError.onError(th);
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            R r = this.IsEnabledMessage;
            if (r != null) {
                this.IsEnabledMessage = null;
                this.ColorUtils = SubscriptionHelper.CANCELLED;
                this.FlutterError.onSuccess(r);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils.cancel();
            this.ColorUtils = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils == SubscriptionHelper.CANCELLED;
        }
    }
}
