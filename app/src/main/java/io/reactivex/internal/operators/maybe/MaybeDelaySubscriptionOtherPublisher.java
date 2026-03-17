package io.reactivex.internal.operators.maybe;

import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeDelaySubscriptionOtherPublisher<T, U> extends AbstractMaybeWithUpstream<T, T> {
    final Publisher<U> ColorUtilsCompanion;

    public MaybeDelaySubscriptionOtherPublisher(MaybeSource<T> maybeSource, Publisher<U> publisher) {
        super(maybeSource);
        this.ColorUtilsCompanion = publisher;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.ColorUtilsCompanion.subscribe(new OtherSubscriber(maybeObserver, this.IsEnabledMessage));
    }

    static final class OtherSubscriber<T> implements FlowableSubscriber<Object>, Disposable {
        Subscription ColorUtils;
        final DelayMaybeObserver<T> ColorUtilsCompanion;
        MaybeSource<T> IsEnabledMessage;

        OtherSubscriber(MaybeObserver<? super T> maybeObserver, MaybeSource<T> maybeSource) {
            this.ColorUtilsCompanion = new DelayMaybeObserver<>(maybeObserver);
            this.IsEnabledMessage = maybeSource;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtils, subscription)) {
                this.ColorUtils = subscription;
                this.ColorUtilsCompanion.ColorUtils.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
            if (this.ColorUtils != SubscriptionHelper.CANCELLED) {
                this.ColorUtils.cancel();
                this.ColorUtils = SubscriptionHelper.CANCELLED;
                MaybeSource<T> maybeSource = this.IsEnabledMessage;
                this.IsEnabledMessage = null;
                maybeSource.subscribe(this.ColorUtilsCompanion);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtils != SubscriptionHelper.CANCELLED) {
                this.ColorUtils = SubscriptionHelper.CANCELLED;
                this.ColorUtilsCompanion.ColorUtils.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtils != SubscriptionHelper.CANCELLED) {
                this.ColorUtils = SubscriptionHelper.CANCELLED;
                MaybeSource<T> maybeSource = this.IsEnabledMessage;
                this.IsEnabledMessage = null;
                maybeSource.subscribe(this.ColorUtilsCompanion);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(this.ColorUtilsCompanion.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils.cancel();
            this.ColorUtils = SubscriptionHelper.CANCELLED;
            DisposableHelper.IsEnabledMessage(this.ColorUtilsCompanion);
        }
    }

    static final class DelayMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {
        final MaybeObserver<? super T> ColorUtils;

        DelayMaybeObserver(MaybeObserver<? super T> maybeObserver) {
            this.ColorUtils = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.ColorUtils.onSuccess(t);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.ColorUtils.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.ColorUtils.onComplete();
        }
    }
}
