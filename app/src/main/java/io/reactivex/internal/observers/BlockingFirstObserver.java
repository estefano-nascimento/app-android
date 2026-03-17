package io.reactivex.internal.observers;

/* JADX INFO: loaded from: classes11.dex */
public final class BlockingFirstObserver<T> extends BlockingBaseObserver<T> {
    @Override // io.reactivex.Observer
    public final void onNext(T t) {
        if (this.IsEnabledMessageCompanion == null) {
            this.IsEnabledMessageCompanion = t;
            this.FlutterError.dispose();
            countDown();
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.IsEnabledMessageCompanion == null) {
            this.ColorUtils = th;
        }
        countDown();
    }
}
