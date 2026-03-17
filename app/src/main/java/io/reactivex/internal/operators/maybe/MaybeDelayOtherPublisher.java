package io.reactivex.internal.operators.maybe;

import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeDelayOtherPublisher<T, U> extends AbstractMaybeWithUpstream<T, T> {
    final Publisher<U> FlutterError;

    public MaybeDelayOtherPublisher(MaybeSource<T> maybeSource, Publisher<U> publisher) {
        super(maybeSource);
        this.FlutterError = publisher;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.IsEnabledMessage.subscribe(new DelayMaybeObserver(maybeObserver, this.FlutterError));
    }

    static final class DelayMaybeObserver<T, U> implements MaybeObserver<T>, Disposable {
        Disposable ColorUtils;
        final OtherSubscriber<T> FlutterError;
        final Publisher<U> IsEnabledMessageCompanion;

        DelayMaybeObserver(MaybeObserver<? super T> maybeObserver, Publisher<U> publisher) {
            this.FlutterError = new OtherSubscriber<>(maybeObserver);
            this.IsEnabledMessageCompanion = publisher;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils.dispose();
            this.ColorUtils = DisposableHelper.DISPOSED;
            SubscriptionHelper.IsEnabledMessage(this.FlutterError);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError.get() == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
                this.ColorUtils = disposable;
                this.FlutterError.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.ColorUtils = DisposableHelper.DISPOSED;
            this.FlutterError.IsEnabledMessage = t;
            this.IsEnabledMessageCompanion.subscribe(this.FlutterError);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.ColorUtils = DisposableHelper.DISPOSED;
            this.FlutterError.IsEnabledMessageCompanion = th;
            this.IsEnabledMessageCompanion.subscribe(this.FlutterError);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.ColorUtils = DisposableHelper.DISPOSED;
            this.IsEnabledMessageCompanion.subscribe(this.FlutterError);
        }
    }

    static final class OtherSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {
        final MaybeObserver<? super T> ColorUtilsCompanion;
        T IsEnabledMessage;
        Throwable IsEnabledMessageCompanion;

        OtherSubscriber(MaybeObserver<? super T> maybeObserver) {
            this.ColorUtilsCompanion = maybeObserver;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.ColorUtils(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
            Subscription subscription = get();
            if (subscription != SubscriptionHelper.CANCELLED) {
                lazySet(SubscriptionHelper.CANCELLED);
                subscription.cancel();
                onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            Throwable th2 = this.IsEnabledMessageCompanion;
            if (th2 == null) {
                this.ColorUtilsCompanion.onError(th);
            } else {
                this.ColorUtilsCompanion.onError(new CompositeException(th2, th));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            Throwable th = this.IsEnabledMessageCompanion;
            if (th != null) {
                this.ColorUtilsCompanion.onError(th);
                return;
            }
            T t = this.IsEnabledMessage;
            if (t != null) {
                this.ColorUtilsCompanion.onSuccess(t);
            } else {
                this.ColorUtilsCompanion.onComplete();
            }
        }
    }
}
