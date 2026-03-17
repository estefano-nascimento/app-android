package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableError extends Completable {
    final Throwable IsEnabledMessageCompanion;

    public CompletableError(Throwable th) {
        this.IsEnabledMessageCompanion = th;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        EmptyDisposable.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, completableObserver);
    }
}
