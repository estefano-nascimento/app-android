package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableErrorSupplier extends Completable {
    final Callable<? extends Throwable> ColorUtils;

    public CompletableErrorSupplier(Callable<? extends Throwable> callable) {
        this.ColorUtils = callable;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        try {
            th = (Throwable) ObjectHelper.ColorUtils(this.ColorUtils.call(), "The error returned is null");
        } catch (Throwable th) {
            th = th;
            Exceptions.ColorUtils(th);
        }
        EmptyDisposable.IsEnabledMessageCompanion(th, completableObserver);
    }
}
