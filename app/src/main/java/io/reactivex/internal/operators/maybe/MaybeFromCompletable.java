package io.reactivex.internal.operators.maybe;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.HasUpstreamCompletableSource;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeFromCompletable<T> extends Maybe<T> implements HasUpstreamCompletableSource {
    final CompletableSource FlutterError;

    public MaybeFromCompletable(CompletableSource completableSource) {
        this.FlutterError = completableSource;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.FlutterError.subscribe(new FromCompletableObserver(maybeObserver));
    }

    static final class FromCompletableObserver<T> implements CompletableObserver, Disposable {
        Disposable FlutterError;
        final MaybeObserver<? super T> IsEnabledMessage;

        FromCompletableObserver(MaybeObserver<? super T> maybeObserver) {
            this.IsEnabledMessage = maybeObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.FlutterError.dispose();
            this.FlutterError = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError.isDisposed();
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.FlutterError, disposable)) {
                this.FlutterError = disposable;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            this.FlutterError = DisposableHelper.DISPOSED;
            this.IsEnabledMessage.onComplete();
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            this.FlutterError = DisposableHelper.DISPOSED;
            this.IsEnabledMessage.onError(th);
        }
    }
}
