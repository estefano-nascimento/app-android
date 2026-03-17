package io.reactivex.internal.observers;

/* JADX INFO: loaded from: classes11.dex */
public final class BlockingLastObserver<T> extends BlockingBaseObserver<T> {
    @Override // io.reactivex.Observer
    public final void onNext(T t) {
        this.IsEnabledMessageCompanion = t;
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.IsEnabledMessageCompanion = null;
        this.ColorUtils = th;
        countDown();
    }
}
