package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeFromAction<T> extends Maybe<T> implements Callable<T> {
    final Action IsEnabledMessage;

    public MaybeFromAction(Action action) {
        this.IsEnabledMessage = action;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        Disposable disposableIsEnabledMessageCompanion = Disposables.IsEnabledMessageCompanion();
        maybeObserver.onSubscribe(disposableIsEnabledMessageCompanion);
        if (disposableIsEnabledMessageCompanion.isDisposed()) {
            return;
        }
        try {
            this.IsEnabledMessage.run();
            if (disposableIsEnabledMessageCompanion.isDisposed()) {
                return;
            }
            maybeObserver.onComplete();
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            if (!disposableIsEnabledMessageCompanion.isDisposed()) {
                maybeObserver.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public final T call() throws Exception {
        this.IsEnabledMessage.run();
        return null;
    }
}
