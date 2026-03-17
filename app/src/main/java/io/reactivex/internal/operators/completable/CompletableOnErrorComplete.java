package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableOnErrorComplete extends Completable {
    final Predicate<? super Throwable> FlutterError;
    final CompletableSource IsEnabledMessage;

    public CompletableOnErrorComplete(CompletableSource completableSource, Predicate<? super Throwable> predicate) {
        this.IsEnabledMessage = completableSource;
        this.FlutterError = predicate;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.IsEnabledMessage.subscribe(new OnError(completableObserver));
    }

    final class OnError implements CompletableObserver {
        private final CompletableObserver ColorUtilsCompanion;

        OnError(CompletableObserver completableObserver) {
            this.ColorUtilsCompanion = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            this.ColorUtilsCompanion.onComplete();
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            try {
                if (CompletableOnErrorComplete.this.FlutterError.test(th)) {
                    this.ColorUtilsCompanion.onComplete();
                } else {
                    this.ColorUtilsCompanion.onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.ColorUtilsCompanion.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            this.ColorUtilsCompanion.onSubscribe(disposable);
        }
    }
}
