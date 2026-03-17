package io.reactivex.internal.operators.mixed;

import defpackage.ColorUtils;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.MaybeSource;
import io.reactivex.Observer;
import io.reactivex.SingleSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.maybe.MaybeToObservable;
import io.reactivex.internal.operators.single.SingleToObservable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
final class ScalarXMapZHelper {
    private ScalarXMapZHelper() {
        throw new IllegalStateException("No instances!");
    }

    static <T> boolean ColorUtilsCompanion(Object obj, Function<? super T, ? extends CompletableSource> function, CompletableObserver completableObserver) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            ColorUtils colorUtils = (Object) ((Callable) obj).call();
            CompletableSource completableSource = colorUtils != null ? (CompletableSource) ObjectHelper.ColorUtils(function.apply(colorUtils), "The mapper returned a null CompletableSource") : null;
            if (completableSource == null) {
                EmptyDisposable.IsEnabledMessage(completableObserver);
            } else {
                completableSource.subscribe(completableObserver);
            }
            return true;
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptyDisposable.IsEnabledMessageCompanion(th, completableObserver);
            return true;
        }
    }

    static <T, R> boolean IsEnabledMessage(Object obj, Function<? super T, ? extends MaybeSource<? extends R>> function, Observer<? super R> observer) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            ColorUtils colorUtils = (Object) ((Callable) obj).call();
            MaybeSource maybeSource = colorUtils != null ? (MaybeSource) ObjectHelper.ColorUtils(function.apply(colorUtils), "The mapper returned a null MaybeSource") : null;
            if (maybeSource == null) {
                EmptyDisposable.FlutterError(observer);
            } else {
                maybeSource.subscribe(MaybeToObservable.IsEnabledMessageCompanion(observer));
            }
            return true;
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptyDisposable.ColorUtilsCompanion(th, observer);
            return true;
        }
    }

    static <T, R> boolean IsEnabledMessageCompanion(Object obj, Function<? super T, ? extends SingleSource<? extends R>> function, Observer<? super R> observer) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            ColorUtils colorUtils = (Object) ((Callable) obj).call();
            SingleSource singleSource = colorUtils != null ? (SingleSource) ObjectHelper.ColorUtils(function.apply(colorUtils), "The mapper returned a null SingleSource") : null;
            if (singleSource == null) {
                EmptyDisposable.FlutterError(observer);
            } else {
                singleSource.subscribe(SingleToObservable.FlutterError(observer));
            }
            return true;
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptyDisposable.ColorUtilsCompanion(th, observer);
            return true;
        }
    }
}
