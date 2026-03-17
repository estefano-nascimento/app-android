package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeNever extends Maybe<Object> {
    public static final MaybeNever IsEnabledMessageCompanion = new MaybeNever();

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super Object> maybeObserver) {
        maybeObserver.onSubscribe(EmptyDisposable.NEVER);
    }
}
