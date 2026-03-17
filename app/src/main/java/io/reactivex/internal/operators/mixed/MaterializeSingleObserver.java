package io.reactivex.internal.operators.mixed;

import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.Notification;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes5.dex */
public final class MaterializeSingleObserver<T> implements SingleObserver<T>, MaybeObserver<T>, CompletableObserver, Disposable {
    Disposable ColorUtils;
    final SingleObserver<? super Notification<T>> IsEnabledMessageCompanion;

    public MaterializeSingleObserver(SingleObserver<? super Notification<T>> singleObserver) {
        this.IsEnabledMessageCompanion = singleObserver;
    }

    @Override // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
            this.ColorUtils = disposable;
            this.IsEnabledMessageCompanion.onSubscribe(this);
        }
    }

    @Override // io.reactivex.MaybeObserver
    public final void onComplete() {
        this.IsEnabledMessageCompanion.onSuccess(Notification.createOnComplete());
    }

    @Override // io.reactivex.SingleObserver
    public final void onSuccess(T t) {
        this.IsEnabledMessageCompanion.onSuccess(Notification.createOnNext(t));
    }

    @Override // io.reactivex.SingleObserver
    public final void onError(Throwable th) {
        this.IsEnabledMessageCompanion.onSuccess(Notification.createOnError(th));
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.ColorUtils.isDisposed();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.ColorUtils.dispose();
    }
}
