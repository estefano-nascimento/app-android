package io.reactivex.internal.operators.single;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleFromPublisher<T> extends Single<T> {
    final Publisher<? extends T> FlutterError;

    public SingleFromPublisher(Publisher<? extends T> publisher) {
        this.FlutterError = publisher;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.FlutterError.subscribe(new ToSingleObserver(singleObserver));
    }

    static final class ToSingleObserver<T> implements FlowableSubscriber<T>, Disposable {
        boolean ColorUtils;
        final SingleObserver<? super T> ColorUtilsCompanion;
        T FlutterError;
        volatile boolean IsEnabledMessage;
        Subscription IsEnabledMessageCompanion;

        ToSingleObserver(SingleObserver<? super T> singleObserver) {
            this.ColorUtilsCompanion = singleObserver;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.IsEnabledMessageCompanion, subscription)) {
                this.IsEnabledMessageCompanion = subscription;
                this.ColorUtilsCompanion.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ColorUtils) {
                return;
            }
            if (this.FlutterError == null) {
                this.FlutterError = t;
                return;
            }
            this.IsEnabledMessageCompanion.cancel();
            this.ColorUtils = true;
            this.FlutterError = null;
            this.ColorUtilsCompanion.onError(new IndexOutOfBoundsException("Too many elements in the Publisher"));
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtils) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.ColorUtils = true;
            this.FlutterError = null;
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            T t = this.FlutterError;
            this.FlutterError = null;
            if (t == null) {
                this.ColorUtilsCompanion.onError(new NoSuchElementException("The source Publisher is empty"));
            } else {
                this.ColorUtilsCompanion.onSuccess(t);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessage = true;
            this.IsEnabledMessageCompanion.cancel();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage;
        }
    }
}
