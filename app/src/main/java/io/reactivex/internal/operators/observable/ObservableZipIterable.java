package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableZipIterable<T, U, V> extends Observable<V> {
    final BiFunction<? super T, ? super U, ? extends V> ColorUtils;
    final Observable<? extends T> FlutterError;
    final Iterable<U> IsEnabledMessage;

    public ObservableZipIterable(Observable<? extends T> observable, Iterable<U> iterable, BiFunction<? super T, ? super U, ? extends V> biFunction) {
        this.FlutterError = observable;
        this.IsEnabledMessage = iterable;
        this.ColorUtils = biFunction;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super V> observer) {
        try {
            Iterator it = (Iterator) ObjectHelper.ColorUtils(this.IsEnabledMessage.iterator(), "The iterator returned by other is null");
            try {
                if (!it.hasNext()) {
                    EmptyDisposable.FlutterError(observer);
                } else {
                    this.FlutterError.subscribe(new ZipIterableObserver(observer, it, this.ColorUtils));
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                EmptyDisposable.ColorUtilsCompanion(th, observer);
            }
        } catch (Throwable th2) {
            Exceptions.ColorUtils(th2);
            EmptyDisposable.ColorUtilsCompanion(th2, observer);
        }
    }

    static final class ZipIterableObserver<T, U, V> implements Observer<T>, Disposable {
        Disposable ColorUtils;
        final Iterator<U> ColorUtilsCompanion;
        final BiFunction<? super T, ? super U, ? extends V> FlutterError;
        final Observer<? super V> IsEnabledMessage;
        boolean IsEnabledMessageCompanion;

        ZipIterableObserver(Observer<? super V> observer, Iterator<U> it, BiFunction<? super T, ? super U, ? extends V> biFunction) {
            this.IsEnabledMessage = observer;
            this.ColorUtilsCompanion = it;
            this.FlutterError = biFunction;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
                this.ColorUtils = disposable;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils.isDisposed();
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            try {
                try {
                    this.IsEnabledMessage.onNext(ObjectHelper.ColorUtils(this.FlutterError.apply(t, ObjectHelper.ColorUtils(this.ColorUtilsCompanion.next(), "The iterator returned a null value")), "The zipper function returned a null value"));
                    try {
                        if (this.ColorUtilsCompanion.hasNext()) {
                            return;
                        }
                        this.IsEnabledMessageCompanion = true;
                        this.ColorUtils.dispose();
                        this.IsEnabledMessage.onComplete();
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        this.IsEnabledMessageCompanion = true;
                        this.ColorUtils.dispose();
                        this.IsEnabledMessage.onError(th);
                    }
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    this.IsEnabledMessageCompanion = true;
                    this.ColorUtils.dispose();
                    this.IsEnabledMessage.onError(th2);
                }
            } catch (Throwable th3) {
                Exceptions.ColorUtils(th3);
                this.IsEnabledMessageCompanion = true;
                this.ColorUtils.dispose();
                this.IsEnabledMessage.onError(th3);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.IsEnabledMessageCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.IsEnabledMessageCompanion = true;
                this.IsEnabledMessage.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = true;
            this.IsEnabledMessage.onComplete();
        }
    }
}
