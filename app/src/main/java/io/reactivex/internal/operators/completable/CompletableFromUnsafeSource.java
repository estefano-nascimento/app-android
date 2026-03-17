package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableFromUnsafeSource extends Completable {
    final CompletableSource IsEnabledMessageCompanion;

    public CompletableFromUnsafeSource(CompletableSource completableSource) {
        this.IsEnabledMessageCompanion = completableSource;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.IsEnabledMessageCompanion.subscribe(completableObserver);
    }
}
