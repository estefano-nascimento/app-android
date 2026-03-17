package io.reactivex.internal.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class SubscriberCompletableObserver<T> implements CompletableObserver, Subscription {
    Disposable ColorUtilsCompanion;
    final Subscriber<? super T> FlutterError;

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
    }

    public SubscriberCompletableObserver(Subscriber<? super T> subscriber) {
        this.FlutterError = subscriber;
    }

    @Override // io.reactivex.CompletableObserver
    public final void onComplete() {
        this.FlutterError.onComplete();
    }

    @Override // io.reactivex.CompletableObserver
    public final void onError(Throwable th) {
        this.FlutterError.onError(th);
    }

    @Override // io.reactivex.CompletableObserver
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.FlutterError(this.ColorUtilsCompanion, disposable)) {
            this.ColorUtilsCompanion = disposable;
            this.FlutterError.onSubscribe(this);
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        this.ColorUtilsCompanion.dispose();
    }
}
