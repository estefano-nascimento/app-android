package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableFromObservable<T> extends Flowable<T> {
    private final Observable<T> FlutterError;

    public FlowableFromObservable(Observable<T> observable) {
        this.FlutterError = observable;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.FlutterError.subscribe(new SubscriberObserver(subscriber));
    }

    static final class SubscriberObserver<T> implements Observer<T>, Subscription {
        final Subscriber<? super T> FlutterError;
        Disposable IsEnabledMessageCompanion;

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
        }

        SubscriberObserver(Subscriber<? super T> subscriber) {
            this.FlutterError = subscriber;
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.FlutterError.onComplete();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.FlutterError.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.FlutterError.onNext(t);
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            this.IsEnabledMessageCompanion = disposable;
            this.FlutterError.onSubscribe(this);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.IsEnabledMessageCompanion.dispose();
        }
    }
}
