package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableFromAction extends Completable {
    final Action ColorUtilsCompanion;

    public CompletableFromAction(Action action) {
        this.ColorUtilsCompanion = action;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        Disposable disposableIsEnabledMessageCompanion = Disposables.IsEnabledMessageCompanion();
        completableObserver.onSubscribe(disposableIsEnabledMessageCompanion);
        try {
            this.ColorUtilsCompanion.run();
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
