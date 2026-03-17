package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposables;

/* JADX INFO: loaded from: classes5.dex */
public final class MaybeError<T> extends Maybe<T> {
    final Throwable FlutterError;

    public MaybeError(Throwable th) {
        this.FlutterError = th;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        maybeObserver.onSubscribe(Disposables.ColorUtilsCompanion());
        maybeObserver.onError(this.FlutterError);
    }
}
