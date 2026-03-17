package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableError<T> extends Observable<T> {
    final Callable<? extends Throwable> IsEnabledMessage;

    public ObservableError(Callable<? extends Throwable> callable) {
        this.IsEnabledMessage = callable;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        try {
            th = (Throwable) ObjectHelper.ColorUtils(this.IsEnabledMessage.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th) {
            th = th;
            Exceptions.ColorUtils(th);
        }
        EmptyDisposable.ColorUtilsCompanion(th, observer);
    }
}
