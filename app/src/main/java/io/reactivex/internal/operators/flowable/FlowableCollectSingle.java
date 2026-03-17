package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableCollectSingle<T, U> extends Single<U> implements FuseToFlowable<U> {
    final Callable<? extends U> ColorUtils;
    final Flowable<T> IsEnabledMessage;
    final BiConsumer<? super U, ? super T> IsEnabledMessageCompanion;

    public FlowableCollectSingle(Flowable<T> flowable, Callable<? extends U> callable, BiConsumer<? super U, ? super T> biConsumer) {
        this.IsEnabledMessage = flowable;
        this.ColorUtils = callable;
        this.IsEnabledMessageCompanion = biConsumer;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super U> singleObserver) {
        try {
            this.IsEnabledMessage.subscribe((FlowableSubscriber) new CollectSubscriber(singleObserver, ObjectHelper.ColorUtils(this.ColorUtils.call(), "The initialSupplier returned a null value"), this.IsEnabledMessageCompanion));
        } catch (Throwable th) {
            EmptyDisposable.FlutterError(th, singleObserver);
        }
    }

    @Override // io.reactivex.internal.fuseable.FuseToFlowable
    public final Flowable<U> ColorUtilsCompanion() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableCollect(this.IsEnabledMessage, this.ColorUtils, this.IsEnabledMessageCompanion));
    }

    static final class CollectSubscriber<T, U> implements FlowableSubscriber<T>, Disposable {
        final SingleObserver<? super U> ColorUtils;
        final BiConsumer<? super U, ? super T> ColorUtilsCompanion;
        Subscription FlutterError;
        boolean IsEnabledMessage;
        final U IsEnabledMessageCompanion;

        CollectSubscriber(SingleObserver<? super U> singleObserver, U u, BiConsumer<? super U, ? super T> biConsumer) {
            this.ColorUtils = singleObserver;
            this.ColorUtilsCompanion = biConsumer;
            this.IsEnabledMessageCompanion = u;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.FlutterError, subscription)) {
                this.FlutterError = subscription;
                this.ColorUtils.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.IsEnabledMessage) {
                return;
            }
            try {
                this.ColorUtilsCompanion.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, t);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.FlutterError.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.IsEnabledMessage = true;
            this.FlutterError = SubscriptionHelper.CANCELLED;
            this.ColorUtils.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            this.FlutterError = SubscriptionHelper.CANCELLED;
            this.ColorUtils.onSuccess(this.IsEnabledMessageCompanion);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.FlutterError.cancel();
            this.FlutterError = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError == SubscriptionHelper.CANCELLED;
        }
    }
}
