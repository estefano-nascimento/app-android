package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableMergeArray extends Completable {
    final CompletableSource[] ColorUtils;

    public CompletableMergeArray(CompletableSource[] completableSourceArr) {
        this.ColorUtils = completableSourceArr;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        InnerCompletableObserver innerCompletableObserver = new InnerCompletableObserver(completableObserver, new AtomicBoolean(), compositeDisposable, this.ColorUtils.length + 1);
        completableObserver.onSubscribe(compositeDisposable);
        for (CompletableSource completableSource : this.ColorUtils) {
            if (compositeDisposable.isDisposed()) {
                return;
            }
            if (completableSource == null) {
                compositeDisposable.dispose();
                innerCompletableObserver.onError(new NullPointerException("A completable source is null"));
                return;
            }
            completableSource.subscribe(innerCompletableObserver);
        }
        innerCompletableObserver.onComplete();
    }

    static final class InnerCompletableObserver extends AtomicInteger implements CompletableObserver {
        final AtomicBoolean ColorUtilsCompanion;
        final CompositeDisposable FlutterError;
        final CompletableObserver IsEnabledMessage;

        InnerCompletableObserver(CompletableObserver completableObserver, AtomicBoolean atomicBoolean, CompositeDisposable compositeDisposable, int i) {
            this.IsEnabledMessage = completableObserver;
            this.ColorUtilsCompanion = atomicBoolean;
            this.FlutterError = compositeDisposable;
            lazySet(i);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            this.FlutterError.ColorUtilsCompanion(disposable);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            this.FlutterError.dispose();
            if (this.ColorUtilsCompanion.compareAndSet(false, true)) {
                this.IsEnabledMessage.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            if (decrementAndGet() == 0 && this.ColorUtilsCompanion.compareAndSet(false, true)) {
                this.IsEnabledMessage.onComplete();
            }
        }
    }
}
