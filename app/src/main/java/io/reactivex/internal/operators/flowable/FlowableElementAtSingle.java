package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableElementAtSingle<T> extends Single<T> implements FuseToFlowable<T> {
    final long ColorUtils;
    final Flowable<T> IsEnabledMessage;
    final T IsEnabledMessageCompanion;

    public FlowableElementAtSingle(Flowable<T> flowable, long j, T t) {
        this.IsEnabledMessage = flowable;
        this.ColorUtils = j;
        this.IsEnabledMessageCompanion = t;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.IsEnabledMessage.subscribe((FlowableSubscriber) new ElementAtSubscriber(singleObserver, this.ColorUtils, this.IsEnabledMessageCompanion));
    }

    @Override // io.reactivex.internal.fuseable.FuseToFlowable
    public final Flowable<T> ColorUtilsCompanion() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableElementAt(this.IsEnabledMessage, this.ColorUtils, this.IsEnabledMessageCompanion, true));
    }

    static final class ElementAtSubscriber<T> implements FlowableSubscriber<T>, Disposable {
        final long ColorUtils;
        long ColorUtilsCompanion;
        boolean FlutterError;
        final SingleObserver<? super T> IsEnabledMessage;
        final T IsEnabledMessageCompanion;
        Subscription WakelockPlusApiCompanion;

        ElementAtSubscriber(SingleObserver<? super T> singleObserver, long j, T t) {
            this.IsEnabledMessage = singleObserver;
            this.ColorUtils = j;
            this.IsEnabledMessageCompanion = t;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanion, subscription)) {
                this.WakelockPlusApiCompanion = subscription;
                this.IsEnabledMessage.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.FlutterError) {
                return;
            }
            long j = this.ColorUtilsCompanion;
            if (j != this.ColorUtils) {
                this.ColorUtilsCompanion = j + 1;
                return;
            }
            this.FlutterError = true;
            this.WakelockPlusApiCompanion.cancel();
            this.WakelockPlusApiCompanion = SubscriptionHelper.CANCELLED;
            this.IsEnabledMessage.onSuccess(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.FlutterError) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.FlutterError = true;
            this.WakelockPlusApiCompanion = SubscriptionHelper.CANCELLED;
            this.IsEnabledMessage.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.WakelockPlusApiCompanion = SubscriptionHelper.CANCELLED;
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            T t = this.IsEnabledMessageCompanion;
            if (t != null) {
                this.IsEnabledMessage.onSuccess(t);
            } else {
                this.IsEnabledMessage.onError(new NoSuchElementException());
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.WakelockPlusApiCompanion.cancel();
            this.WakelockPlusApiCompanion = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.WakelockPlusApiCompanion == SubscriptionHelper.CANCELLED;
        }
    }
}
