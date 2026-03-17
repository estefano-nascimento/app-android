package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableReduceMaybe<T> extends Maybe<T> implements HasUpstreamPublisher<T>, FuseToFlowable<T> {
    final Flowable<T> FlutterError;
    final BiFunction<T, T, T> IsEnabledMessageCompanion;

    public FlowableReduceMaybe(Flowable<T> flowable, BiFunction<T, T, T> biFunction) {
        this.FlutterError = flowable;
        this.IsEnabledMessageCompanion = biFunction;
    }

    @Override // io.reactivex.internal.fuseable.FuseToFlowable
    public final Flowable<T> ColorUtilsCompanion() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableReduce(this.FlutterError, this.IsEnabledMessageCompanion));
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.FlutterError.subscribe((FlowableSubscriber) new ReduceSubscriber(maybeObserver, this.IsEnabledMessageCompanion));
    }

    static final class ReduceSubscriber<T> implements FlowableSubscriber<T>, Disposable {
        boolean ColorUtils;
        Subscription ColorUtilsCompanion;
        T FlutterError;
        final BiFunction<T, T, T> IsEnabledMessage;
        final MaybeObserver<? super T> IsEnabledMessageCompanion;

        ReduceSubscriber(MaybeObserver<? super T> maybeObserver, BiFunction<T, T, T> biFunction) {
            this.IsEnabledMessageCompanion = maybeObserver;
            this.IsEnabledMessage = biFunction;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion.cancel();
            this.ColorUtils = true;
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
            if (this.ColorUtils) {
                return;
            }
            T t2 = this.FlutterError;
            if (t2 == null) {
                this.FlutterError = t;
                return;
            }
            try {
                this.FlutterError = (T) ObjectHelper.ColorUtils((Object) this.IsEnabledMessage.apply(t2, t), "The reducer returned a null value");
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ColorUtilsCompanion.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtils) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtils = true;
                this.IsEnabledMessageCompanion.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            T t = this.FlutterError;
            if (t != null) {
                this.IsEnabledMessageCompanion.onSuccess(t);
            } else {
                this.IsEnabledMessageCompanion.onComplete();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils;
        }
    }
}
