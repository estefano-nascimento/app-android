package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeFromFuture<T> extends Maybe<T> {
    final long ColorUtils;
    final TimeUnit ColorUtilsCompanion;
    final Future<? extends T> IsEnabledMessage;

    public MaybeFromFuture(Future<? extends T> future, long j, TimeUnit timeUnit) {
        this.IsEnabledMessage = future;
        this.ColorUtils = j;
        this.ColorUtilsCompanion = timeUnit;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        T t;
        Disposable disposableIsEnabledMessageCompanion = Disposables.IsEnabledMessageCompanion();
        maybeObserver.onSubscribe(disposableIsEnabledMessageCompanion);
        if (disposableIsEnabledMessageCompanion.isDisposed()) {
            return;
        }
        try {
            long j = this.ColorUtils;
            if (j <= 0) {
                t = this.IsEnabledMessage.get();
            } else {
                t = this.IsEnabledMessage.get(j, this.ColorUtilsCompanion);
            }
            if (disposableIsEnabledMessageCompanion.isDisposed()) {
                return;
            }
            if (t == null) {
                maybeObserver.onComplete();
            } else {
                maybeObserver.onSuccess(t);
            }
        } catch (Throwable th) {
            th = th;
            if (th instanceof ExecutionException) {
                th = th.getCause();
            }
            Exceptions.ColorUtils(th);
            if (disposableIsEnabledMessageCompanion.isDisposed()) {
                return;
            }
            maybeObserver.onError(th);
        }
    }
}
