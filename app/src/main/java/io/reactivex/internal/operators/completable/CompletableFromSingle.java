package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableFromSingle<T> extends Completable {
    final SingleSource<T> IsEnabledMessage;

    public CompletableFromSingle(SingleSource<T> singleSource) {
        this.IsEnabledMessage = singleSource;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.IsEnabledMessage.subscribe(new CompletableFromSingleObserver(completableObserver));
    }

    static final class CompletableFromSingleObserver<T> implements SingleObserver<T> {
        final CompletableObserver IsEnabledMessageCompanion;

        CompletableFromSingleObserver(CompletableObserver completableObserver) {
            this.IsEnabledMessageCompanion = completableObserver;
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            this.IsEnabledMessageCompanion.onSubscribe(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            this.IsEnabledMessageCompanion.onComplete();
        }
    }
}
