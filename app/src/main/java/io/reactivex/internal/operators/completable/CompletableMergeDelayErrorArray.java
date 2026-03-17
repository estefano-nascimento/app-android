package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableMergeDelayErrorArray extends Completable {
    final CompletableSource[] ColorUtils;

    public CompletableMergeDelayErrorArray(CompletableSource[] completableSourceArr) {
        this.ColorUtils = completableSourceArr;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        AtomicInteger atomicInteger = new AtomicInteger(this.ColorUtils.length + 1);
        AtomicThrowable atomicThrowable = new AtomicThrowable();
        completableObserver.onSubscribe(compositeDisposable);
        for (CompletableSource completableSource : this.ColorUtils) {
            if (compositeDisposable.isDisposed()) {
                return;
            }
            if (completableSource != null) {
                completableSource.subscribe(new MergeInnerCompletableObserver(completableObserver, compositeDisposable, atomicThrowable, atomicInteger));
            } else {
                ExceptionHelper.IsEnabledMessageCompanion(atomicThrowable, new NullPointerException("A completable source is null"));
                atomicInteger.decrementAndGet();
            }
        }
        if (atomicInteger.decrementAndGet() == 0) {
            Throwable thColorUtils = ExceptionHelper.ColorUtils(atomicThrowable);
            if (thColorUtils == null) {
                completableObserver.onComplete();
            } else {
                completableObserver.onError(thColorUtils);
            }
        }
    }

    static final class MergeInnerCompletableObserver implements CompletableObserver {
        final CompositeDisposable ColorUtilsCompanion;
        final CompletableObserver FlutterError;
        final AtomicInteger IsEnabledMessage;
        final AtomicThrowable IsEnabledMessageCompanion;

        MergeInnerCompletableObserver(CompletableObserver completableObserver, CompositeDisposable compositeDisposable, AtomicThrowable atomicThrowable, AtomicInteger atomicInteger) {
            this.FlutterError = completableObserver;
            this.ColorUtilsCompanion = compositeDisposable;
            this.IsEnabledMessageCompanion = atomicThrowable;
            this.IsEnabledMessage = atomicInteger;
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            this.ColorUtilsCompanion.ColorUtilsCompanion(disposable);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            FlutterError();
        }

        private void FlutterError() {
            if (this.IsEnabledMessage.decrementAndGet() == 0) {
                Throwable thColorUtils = ExceptionHelper.ColorUtils(this.IsEnabledMessageCompanion);
                if (thColorUtils == null) {
                    this.FlutterError.onComplete();
                } else {
                    this.FlutterError.onError(thColorUtils);
                }
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, th)) {
                FlutterError();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }
    }
}
