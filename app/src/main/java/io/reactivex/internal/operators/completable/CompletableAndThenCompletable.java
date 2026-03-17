package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableAndThenCompletable extends Completable {
    final CompletableSource FlutterError;
    final CompletableSource IsEnabledMessage;

    public CompletableAndThenCompletable(CompletableSource completableSource, CompletableSource completableSource2) {
        this.FlutterError = completableSource;
        this.IsEnabledMessage = completableSource2;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.FlutterError.subscribe(new SourceObserver(completableObserver, this.IsEnabledMessage));
    }

    static final class SourceObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {
        final CompletableObserver ColorUtilsCompanion;
        final CompletableSource FlutterError;

        SourceObserver(CompletableObserver completableObserver, CompletableSource completableSource) {
            this.ColorUtilsCompanion = completableObserver;
            this.FlutterError = completableSource;
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.IsEnabledMessage(this, disposable)) {
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            this.FlutterError.subscribe(new NextObserver(this, this.ColorUtilsCompanion));
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }
    }

    static final class NextObserver implements CompletableObserver {
        final CompletableObserver ColorUtils;
        final AtomicReference<Disposable> FlutterError;

        public NextObserver(AtomicReference<Disposable> atomicReference, CompletableObserver completableObserver) {
            this.FlutterError = atomicReference;
            this.ColorUtils = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.ColorUtilsCompanion(this.FlutterError, disposable);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            this.ColorUtils.onComplete();
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            this.ColorUtils.onError(th);
        }
    }
}
