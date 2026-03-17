package io.reactivex.internal.subscribers;

/* JADX INFO: loaded from: classes11.dex */
public final class BlockingLastSubscriber<T> extends BlockingBaseSubscriber<T> {
    @Override // org.reactivestreams.Subscriber
    public final void onNext(T t) {
        this.FlutterError = t;
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable th) {
        this.FlutterError = null;
        this.IsEnabledMessage = th;
        countDown();
    }
}
