package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableConcatArray extends Completable {
    final CompletableSource[] ColorUtils;

    public CompletableConcatArray(CompletableSource[] completableSourceArr) {
        this.ColorUtils = completableSourceArr;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        ConcatInnerObserver concatInnerObserver = new ConcatInnerObserver(completableObserver, this.ColorUtils);
        completableObserver.onSubscribe(concatInnerObserver.ColorUtilsCompanion);
        concatInnerObserver.IsEnabledMessageCompanion();
    }

    static final class ConcatInnerObserver extends AtomicInteger implements CompletableObserver {
        final CompletableSource[] ColorUtils;
        final SequentialDisposable ColorUtilsCompanion = new SequentialDisposable();
        int FlutterError;
        final CompletableObserver IsEnabledMessageCompanion;

        ConcatInnerObserver(CompletableObserver completableObserver, CompletableSource[] completableSourceArr) {
            this.IsEnabledMessageCompanion = completableObserver;
            this.ColorUtils = completableSourceArr;
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            IsEnabledMessageCompanion();
        }

        final void IsEnabledMessageCompanion() {
            if (!this.ColorUtilsCompanion.isDisposed() && getAndIncrement() == 0) {
                CompletableSource[] completableSourceArr = this.ColorUtils;
                while (!this.ColorUtilsCompanion.isDisposed()) {
                    int i = this.FlutterError;
                    this.FlutterError = i + 1;
                    if (i == completableSourceArr.length) {
                        this.IsEnabledMessageCompanion.onComplete();
                        return;
                    } else {
                        completableSourceArr[i].subscribe(this);
                        if (decrementAndGet() == 0) {
                            return;
                        }
                    }
                }
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.ColorUtilsCompanion(this.ColorUtilsCompanion, disposable);
        }
    }
}
