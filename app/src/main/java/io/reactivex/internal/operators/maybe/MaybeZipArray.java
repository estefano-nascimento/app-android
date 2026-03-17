package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.maybe.MaybeMap;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeZipArray<T, R> extends Maybe<R> {
    final MaybeSource<? extends T>[] ColorUtils;
    final Function<? super Object[], ? extends R> FlutterError;

    public MaybeZipArray(MaybeSource<? extends T>[] maybeSourceArr, Function<? super Object[], ? extends R> function) {
        this.ColorUtils = maybeSourceArr;
        this.FlutterError = function;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super R> maybeObserver) {
        MaybeSource<? extends T>[] maybeSourceArr = this.ColorUtils;
        int length = maybeSourceArr.length;
        if (length == 1) {
            maybeSourceArr[0].subscribe(new MaybeMap.MapMaybeObserver(maybeObserver, new SingletonArrayFunc()));
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(maybeObserver, length, this.FlutterError);
        maybeObserver.onSubscribe(zipCoordinator);
        for (int i = 0; i < length && !zipCoordinator.isDisposed(); i++) {
            MaybeSource<? extends T> maybeSource = maybeSourceArr[i];
            if (maybeSource == null) {
                NullPointerException nullPointerException = new NullPointerException("One of the sources is null");
                if (zipCoordinator.getAndSet(0) > 0) {
                    zipCoordinator.ColorUtils(i);
                    zipCoordinator.FlutterError.onError(nullPointerException);
                    return;
                } else {
                    RxJavaPlugins.IsEnabledMessageCompanion(nullPointerException);
                    return;
                }
            }
            maybeSource.subscribe(zipCoordinator.ColorUtilsCompanion[i]);
        }
    }

    static final class ZipCoordinator<T, R> extends AtomicInteger implements Disposable {
        final ZipMaybeObserver<T>[] ColorUtilsCompanion;
        final MaybeObserver<? super R> FlutterError;
        final Object[] IsEnabledMessage;
        final Function<? super Object[], ? extends R> IsEnabledMessageCompanion;

        ZipCoordinator(MaybeObserver<? super R> maybeObserver, int i, Function<? super Object[], ? extends R> function) {
            super(i);
            this.FlutterError = maybeObserver;
            this.IsEnabledMessageCompanion = function;
            ZipMaybeObserver<T>[] zipMaybeObserverArr = new ZipMaybeObserver[i];
            for (int i2 = 0; i2 < i; i2++) {
                zipMaybeObserverArr[i2] = new ZipMaybeObserver<>(this, i2);
            }
            this.ColorUtilsCompanion = zipMaybeObserverArr;
            this.IsEnabledMessage = new Object[i];
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() <= 0;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (getAndSet(0) > 0) {
                for (ZipMaybeObserver<T> zipMaybeObserver : this.ColorUtilsCompanion) {
                    DisposableHelper.IsEnabledMessage(zipMaybeObserver);
                }
            }
        }

        final void ColorUtils(int i) {
            ZipMaybeObserver<T>[] zipMaybeObserverArr = this.ColorUtilsCompanion;
            int length = zipMaybeObserverArr.length;
            for (int i2 = 0; i2 < i; i2++) {
                DisposableHelper.IsEnabledMessage(zipMaybeObserverArr[i2]);
            }
            while (true) {
                i++;
                if (i >= length) {
                    return;
                } else {
                    DisposableHelper.IsEnabledMessage(zipMaybeObserverArr[i]);
                }
            }
        }
    }

    static final class ZipMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {
        final int ColorUtilsCompanion;
        final ZipCoordinator<T, ?> IsEnabledMessage;

        ZipMaybeObserver(ZipCoordinator<T, ?> zipCoordinator, int i) {
            this.IsEnabledMessage = zipCoordinator;
            this.ColorUtilsCompanion = i;
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            ZipCoordinator<T, ?> zipCoordinator = this.IsEnabledMessage;
            zipCoordinator.IsEnabledMessage[this.ColorUtilsCompanion] = t;
            if (zipCoordinator.decrementAndGet() == 0) {
                try {
                    zipCoordinator.FlutterError.onSuccess(ObjectHelper.ColorUtils(zipCoordinator.IsEnabledMessageCompanion.apply(zipCoordinator.IsEnabledMessage), "The zipper returned a null value"));
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    zipCoordinator.FlutterError.onError(th);
                }
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            ZipCoordinator<T, ?> zipCoordinator = this.IsEnabledMessage;
            int i = this.ColorUtilsCompanion;
            if (zipCoordinator.getAndSet(0) > 0) {
                zipCoordinator.ColorUtils(i);
                zipCoordinator.FlutterError.onComplete();
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            ZipCoordinator<T, ?> zipCoordinator = this.IsEnabledMessage;
            int i = this.ColorUtilsCompanion;
            if (zipCoordinator.getAndSet(0) > 0) {
                zipCoordinator.ColorUtils(i);
                zipCoordinator.FlutterError.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }
    }

    final class SingletonArrayFunc implements Function<T, R> {
        SingletonArrayFunc() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.Object[]] */
        @Override // io.reactivex.functions.Function
        public final R apply(T t) throws Exception {
            return (R) ObjectHelper.ColorUtils(MaybeZipArray.this.FlutterError.apply(new Object[]{t}), "The zipper returned a null value");
        }
    }
}
