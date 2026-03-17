package io.reactivex.internal.observers;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ResumeSingleObserver<T> implements SingleObserver<T> {
    final AtomicReference<Disposable> ColorUtils;
    final SingleObserver<? super T> ColorUtilsCompanion;

    public ResumeSingleObserver(AtomicReference<Disposable> atomicReference, SingleObserver<? super T> singleObserver) {
        this.ColorUtils = atomicReference;
        this.ColorUtilsCompanion = singleObserver;
    }

    @Override // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable) {
        DisposableHelper.ColorUtilsCompanion(this.ColorUtils, disposable);
    }

    @Override // io.reactivex.SingleObserver
    public final void onSuccess(T t) {
        this.ColorUtilsCompanion.onSuccess(t);
    }

    @Override // io.reactivex.SingleObserver
    public final void onError(Throwable th) {
        this.ColorUtilsCompanion.onError(th);
    }
}
