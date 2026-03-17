package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableOperator;
import io.reactivex.CompletableSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableLift extends Completable {
    final CompletableOperator ColorUtilsCompanion;
    final CompletableSource FlutterError;

    public CompletableLift(CompletableSource completableSource, CompletableOperator completableOperator) {
        this.FlutterError = completableSource;
        this.ColorUtilsCompanion = completableOperator;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        try {
            this.FlutterError.subscribe(this.ColorUtilsCompanion.apply(completableObserver));
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
