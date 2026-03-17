package io.reactivex.internal.operators.single;

import defpackage.ColorUtils;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleFromCallable<T> extends Single<T> {
    final Callable<? extends T> FlutterError;

    public SingleFromCallable(Callable<? extends T> callable) {
        this.FlutterError = callable;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        Disposable disposableIsEnabledMessageCompanion = Disposables.IsEnabledMessageCompanion();
        singleObserver.onSubscribe(disposableIsEnabledMessageCompanion);
        if (disposableIsEnabledMessageCompanion.isDisposed()) {
            return;
        }
        try {
            ColorUtils colorUtils = (Object) ObjectHelper.ColorUtils((Object) this.FlutterError.call(), "The callable returned a null value");
            if (disposableIsEnabledMessageCompanion.isDisposed()) {
                return;
            }
            singleObserver.onSuccess(colorUtils);
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            if (!disposableIsEnabledMessageCompanion.isDisposed()) {
                singleObserver.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }
    }
}
