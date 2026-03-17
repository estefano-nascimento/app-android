package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleAmb<T> extends Single<T> {
    private final Iterable<? extends SingleSource<? extends T>> FlutterError;
    private final SingleSource<? extends T>[] IsEnabledMessage;

    public SingleAmb(SingleSource<? extends T>[] singleSourceArr, Iterable<? extends SingleSource<? extends T>> iterable) {
        this.IsEnabledMessage = singleSourceArr;
        this.FlutterError = iterable;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        int length;
        SingleSource<? extends T>[] singleSourceArr = this.IsEnabledMessage;
        if (singleSourceArr == null) {
            singleSourceArr = new SingleSource[8];
            try {
                length = 0;
                for (SingleSource<? extends T> singleSource : this.FlutterError) {
                    if (singleSource == null) {
                        EmptyDisposable.FlutterError(new NullPointerException("One of the sources is null"), singleObserver);
                        return;
                    }
                    if (length == singleSourceArr.length) {
                        SingleSource<? extends T>[] singleSourceArr2 = new SingleSource[(length >> 2) + length];
                        System.arraycopy(singleSourceArr, 0, singleSourceArr2, 0, length);
                        singleSourceArr = singleSourceArr2;
                    }
                    singleSourceArr[length] = singleSource;
                    length++;
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                EmptyDisposable.FlutterError(th, singleObserver);
                return;
            }
        } else {
            length = singleSourceArr.length;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        singleObserver.onSubscribe(compositeDisposable);
        for (int i = 0; i < length; i++) {
            SingleSource<? extends T> singleSource2 = singleSourceArr[i];
            if (compositeDisposable.isDisposed()) {
                return;
            }
            if (singleSource2 == null) {
                compositeDisposable.dispose();
                NullPointerException nullPointerException = new NullPointerException("One of the sources is null");
                if (atomicBoolean.compareAndSet(false, true)) {
                    singleObserver.onError(nullPointerException);
                    return;
                } else {
                    RxJavaPlugins.IsEnabledMessageCompanion(nullPointerException);
                    return;
                }
            }
            singleSource2.subscribe(new AmbSingleObserver(singleObserver, compositeDisposable, atomicBoolean));
        }
    }

    static final class AmbSingleObserver<T> implements SingleObserver<T> {
        Disposable ColorUtils;
        final AtomicBoolean ColorUtilsCompanion;
        final SingleObserver<? super T> FlutterError;
        final CompositeDisposable IsEnabledMessageCompanion;

        AmbSingleObserver(SingleObserver<? super T> singleObserver, CompositeDisposable compositeDisposable, AtomicBoolean atomicBoolean) {
            this.FlutterError = singleObserver;
            this.IsEnabledMessageCompanion = compositeDisposable;
            this.ColorUtilsCompanion = atomicBoolean;
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            this.ColorUtils = disposable;
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            if (this.ColorUtilsCompanion.compareAndSet(false, true)) {
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this.ColorUtils);
                this.IsEnabledMessageCompanion.dispose();
                this.FlutterError.onSuccess(t);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion.compareAndSet(false, true)) {
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this.ColorUtils);
                this.IsEnabledMessageCompanion.dispose();
                this.FlutterError.onError(th);
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
