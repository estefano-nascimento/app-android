package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableToListSingle<T, U extends Collection<? super T>> extends Single<U> implements FuseToFlowable<U> {
    final Flowable<T> ColorUtilsCompanion;
    final Callable<U> IsEnabledMessage;

    public FlowableToListSingle(Flowable<T> flowable) {
        this(flowable, ArrayListSupplier.ColorUtilsCompanion());
    }

    public FlowableToListSingle(Flowable<T> flowable, Callable<U> callable) {
        this.ColorUtilsCompanion = flowable;
        this.IsEnabledMessage = callable;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super U> singleObserver) {
        try {
            this.ColorUtilsCompanion.subscribe((FlowableSubscriber) new ToListSubscriber(singleObserver, (Collection) ObjectHelper.ColorUtils(this.IsEnabledMessage.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptyDisposable.FlutterError(th, singleObserver);
        }
    }

    @Override // io.reactivex.internal.fuseable.FuseToFlowable
    public final Flowable<U> ColorUtilsCompanion() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableToList(this.ColorUtilsCompanion, this.IsEnabledMessage));
    }

    static final class ToListSubscriber<T, U extends Collection<? super T>> implements FlowableSubscriber<T>, Disposable {
        Subscription ColorUtilsCompanion;
        U FlutterError;
        final SingleObserver<? super U> IsEnabledMessageCompanion;

        ToListSubscriber(SingleObserver<? super U> singleObserver, U u) {
            this.IsEnabledMessageCompanion = singleObserver;
            this.FlutterError = u;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtilsCompanion, subscription)) {
                this.ColorUtilsCompanion = subscription;
                this.IsEnabledMessageCompanion.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.FlutterError.add(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.FlutterError = null;
            this.ColorUtilsCompanion = SubscriptionHelper.CANCELLED;
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ColorUtilsCompanion = SubscriptionHelper.CANCELLED;
            this.IsEnabledMessageCompanion.onSuccess(this.FlutterError);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion.cancel();
            this.ColorUtilsCompanion = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion == SubscriptionHelper.CANCELLED;
        }
    }
}
