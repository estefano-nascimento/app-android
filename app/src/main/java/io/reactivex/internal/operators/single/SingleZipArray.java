package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.single.SingleMap;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleZipArray<T, R> extends Single<R> {
    final Function<? super Object[], ? extends R> ColorUtils;
    final SingleSource<? extends T>[] FlutterError;

    public SingleZipArray(SingleSource<? extends T>[] singleSourceArr, Function<? super Object[], ? extends R> function) {
        this.FlutterError = singleSourceArr;
        this.ColorUtils = function;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super R> singleObserver) {
        SingleSource<? extends T>[] singleSourceArr = this.FlutterError;
        int length = singleSourceArr.length;
        if (length == 1) {
            singleSourceArr[0].subscribe(new SingleMap.MapSingleObserver(singleObserver, new SingletonArrayFunc()));
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(singleObserver, length, this.ColorUtils);
        singleObserver.onSubscribe(zipCoordinator);
        for (int i = 0; i < length && !zipCoordinator.isDisposed(); i++) {
            SingleSource<? extends T> singleSource = singleSourceArr[i];
            if (singleSource == null) {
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
            singleSource.subscribe(zipCoordinator.ColorUtilsCompanion[i]);
        }
    }

    static final class ZipCoordinator<T, R> extends AtomicInteger implements Disposable {
        final ZipSingleObserver<T>[] ColorUtilsCompanion;
        final SingleObserver<? super R> FlutterError;
        final Object[] IsEnabledMessage;
        final Function<? super Object[], ? extends R> IsEnabledMessageCompanion;

        ZipCoordinator(SingleObserver<? super R> singleObserver, int i, Function<? super Object[], ? extends R> function) {
            super(i);
            this.FlutterError = singleObserver;
            this.IsEnabledMessageCompanion = function;
            ZipSingleObserver<T>[] zipSingleObserverArr = new ZipSingleObserver[i];
            for (int i2 = 0; i2 < i; i2++) {
                zipSingleObserverArr[i2] = new ZipSingleObserver<>(this, i2);
            }
            this.ColorUtilsCompanion = zipSingleObserverArr;
            this.IsEnabledMessage = new Object[i];
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() <= 0;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (getAndSet(0) > 0) {
                for (ZipSingleObserver<T> zipSingleObserver : this.ColorUtilsCompanion) {
                    DisposableHelper.IsEnabledMessage(zipSingleObserver);
                }
            }
        }

        void ColorUtils(int i) {
            ZipSingleObserver<T>[] zipSingleObserverArr = this.ColorUtilsCompanion;
            int length = zipSingleObserverArr.length;
            for (int i2 = 0; i2 < i; i2++) {
                DisposableHelper.IsEnabledMessage(zipSingleObserverArr[i2]);
            }
            while (true) {
                i++;
                if (i >= length) {
                    return;
                } else {
                    DisposableHelper.IsEnabledMessage(zipSingleObserverArr[i]);
                }
            }
        }
    }

    static final class ZipSingleObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T> {
        final ZipCoordinator<T, ?> ColorUtilsCompanion;
        final int IsEnabledMessageCompanion;

        ZipSingleObserver(ZipCoordinator<T, ?> zipCoordinator, int i) {
            this.ColorUtilsCompanion = zipCoordinator;
            this.IsEnabledMessageCompanion = i;
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            ZipCoordinator<T, ?> zipCoordinator = this.ColorUtilsCompanion;
            zipCoordinator.IsEnabledMessage[this.IsEnabledMessageCompanion] = t;
            if (zipCoordinator.decrementAndGet() == 0) {
                try {
                    zipCoordinator.FlutterError.onSuccess(ObjectHelper.ColorUtils(zipCoordinator.IsEnabledMessageCompanion.apply(zipCoordinator.IsEnabledMessage), "The zipper returned a null value"));
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    zipCoordinator.FlutterError.onError(th);
                }
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            ZipCoordinator<T, ?> zipCoordinator = this.ColorUtilsCompanion;
            int i = this.IsEnabledMessageCompanion;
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
            return (R) ObjectHelper.ColorUtils(SingleZipArray.this.ColorUtils.apply(new Object[]{t}), "The zipper returned a null value");
        }
    }
}
