package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableDetach extends Completable {
    final CompletableSource ColorUtilsCompanion;

    public CompletableDetach(CompletableSource completableSource) {
        this.ColorUtilsCompanion = completableSource;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.ColorUtilsCompanion.subscribe(new DetachCompletableObserver(completableObserver));
    }

    static final class DetachCompletableObserver implements CompletableObserver, Disposable {
        CompletableObserver ColorUtilsCompanion;
        Disposable IsEnabledMessageCompanion;

        DetachCompletableObserver(CompletableObserver completableObserver) {
            this.ColorUtilsCompanion = completableObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion = null;
            this.IsEnabledMessageCompanion.dispose();
            this.IsEnabledMessageCompanion = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion.isDisposed();
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessageCompanion, disposable)) {
                this.IsEnabledMessageCompanion = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion = DisposableHelper.DISPOSED;
            CompletableObserver completableObserver = this.ColorUtilsCompanion;
            if (completableObserver != null) {
                this.ColorUtilsCompanion = null;
                completableObserver.onError(th);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            this.IsEnabledMessageCompanion = DisposableHelper.DISPOSED;
            CompletableObserver completableObserver = this.ColorUtilsCompanion;
            if (completableObserver != null) {
                this.ColorUtilsCompanion = null;
                completableObserver.onComplete();
            }
        }
    }
}
