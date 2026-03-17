package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableDefer extends Completable {
    final Callable<? extends CompletableSource> ColorUtilsCompanion;

    public CompletableDefer(Callable<? extends CompletableSource> callable) {
        this.ColorUtilsCompanion = callable;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        try {
            ((CompletableSource) ObjectHelper.ColorUtils(this.ColorUtilsCompanion.call(), "The completableSupplier returned a null CompletableSource")).subscribe(completableObserver);
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptyDisposable.IsEnabledMessageCompanion(th, completableObserver);
        }
    }
}
