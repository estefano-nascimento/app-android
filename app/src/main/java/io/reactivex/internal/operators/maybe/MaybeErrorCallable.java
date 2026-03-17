package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeErrorCallable<T> extends Maybe<T> {
    final Callable<? extends Throwable> IsEnabledMessageCompanion;

    public MaybeErrorCallable(Callable<? extends Throwable> callable) {
        this.IsEnabledMessageCompanion = callable;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        maybeObserver.onSubscribe(Disposables.ColorUtilsCompanion());
        try {
            th = (Throwable) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th) {
            th = th;
            Exceptions.ColorUtils(th);
        }
        maybeObserver.onError(th);
    }
}
