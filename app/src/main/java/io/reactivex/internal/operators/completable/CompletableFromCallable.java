package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableFromCallable extends Completable {
    final Callable<?> FlutterError;

    public CompletableFromCallable(Callable<?> callable) {
        this.FlutterError = callable;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        Disposable disposableIsEnabledMessageCompanion = Disposables.IsEnabledMessageCompanion();
        completableObserver.onSubscribe(disposableIsEnabledMessageCompanion);
        try {
            this.FlutterError.call();
            if (disposableIsEnabledMessageCompanion.isDisposed()) {
                return;
            }
            completableObserver.onComplete();
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            if (!disposableIsEnabledMessageCompanion.isDisposed()) {
                completableObserver.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }
    }
}
