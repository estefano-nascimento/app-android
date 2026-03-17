package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableAmb<T> extends Observable<T> {
    final ObservableSource<? extends T>[] FlutterError;
    final Iterable<? extends ObservableSource<? extends T>> IsEnabledMessageCompanion;

    public ObservableAmb(ObservableSource<? extends T>[] observableSourceArr, Iterable<? extends ObservableSource<? extends T>> iterable) {
        this.FlutterError = observableSourceArr;
        this.IsEnabledMessageCompanion = iterable;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        int length;
        ObservableSource<? extends T>[] observableSourceArr = this.FlutterError;
        if (observableSourceArr == null) {
            observableSourceArr = new Observable[8];
            try {
                length = 0;
                for (ObservableSource<? extends T> observableSource : this.IsEnabledMessageCompanion) {
                    if (observableSource == null) {
                        EmptyDisposable.ColorUtilsCompanion(new NullPointerException("One of the sources is null"), observer);
                        return;
                    }
                    if (length == observableSourceArr.length) {
                        ObservableSource<? extends T>[] observableSourceArr2 = new ObservableSource[(length >> 2) + length];
                        System.arraycopy(observableSourceArr, 0, observableSourceArr2, 0, length);
                        observableSourceArr = observableSourceArr2;
                    }
                    observableSourceArr[length] = observableSource;
                    length++;
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                EmptyDisposable.ColorUtilsCompanion(th, observer);
                return;
            }
        } else {
            length = observableSourceArr.length;
        }
        if (length == 0) {
            EmptyDisposable.FlutterError(observer);
            return;
        }
        if (length == 1) {
            observableSourceArr[0].subscribe(observer);
            return;
        }
        AmbCoordinator ambCoordinator = new AmbCoordinator(observer, length);
        AmbInnerObserver<T>[] ambInnerObserverArr = ambCoordinator.ColorUtilsCompanion;
        int length2 = ambInnerObserverArr.length;
        int i = 0;
        while (i < length2) {
            int i2 = i + 1;
            ambInnerObserverArr[i] = new AmbInnerObserver<>(ambCoordinator, i2, ambCoordinator.IsEnabledMessageCompanion);
            i = i2;
        }
        ambCoordinator.ColorUtils.lazySet(0);
        ambCoordinator.IsEnabledMessageCompanion.onSubscribe(ambCoordinator);
        for (int i3 = 0; i3 < length2 && ambCoordinator.ColorUtils.get() == 0; i3++) {
            observableSourceArr[i3].subscribe(ambInnerObserverArr[i3]);
        }
    }

    static final class AmbCoordinator<T> implements Disposable {
        final AtomicInteger ColorUtils = new AtomicInteger();
        final AmbInnerObserver<T>[] ColorUtilsCompanion;
        final Observer<? super T> IsEnabledMessageCompanion;

        AmbCoordinator(Observer<? super T> observer, int i) {
            this.IsEnabledMessageCompanion = observer;
            this.ColorUtilsCompanion = new AmbInnerObserver[i];
        }

        public final boolean ColorUtilsCompanion(int i) {
            int i2 = this.ColorUtils.get();
            int i3 = 0;
            if (i2 != 0) {
                return i2 == i;
            }
            if (!this.ColorUtils.compareAndSet(0, i)) {
                return false;
            }
            AmbInnerObserver<T>[] ambInnerObserverArr = this.ColorUtilsCompanion;
            int length = ambInnerObserverArr.length;
            while (i3 < length) {
                int i4 = i3 + 1;
                if (i4 != i) {
                    DisposableHelper.IsEnabledMessage(ambInnerObserverArr[i3]);
                }
                i3 = i4;
            }
            return true;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.ColorUtils.get() != -1) {
                this.ColorUtils.lazySet(-1);
                for (AmbInnerObserver<T> ambInnerObserver : this.ColorUtilsCompanion) {
                    DisposableHelper.IsEnabledMessage(ambInnerObserver);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils.get() == -1;
        }
    }

    static final class AmbInnerObserver<T> extends AtomicReference<Disposable> implements Observer<T> {
        final int ColorUtils;
        final AmbCoordinator<T> ColorUtilsCompanion;
        final Observer<? super T> IsEnabledMessage;
        boolean IsEnabledMessageCompanion;

        AmbInnerObserver(AmbCoordinator<T> ambCoordinator, int i, Observer<? super T> observer) {
            this.ColorUtilsCompanion = ambCoordinator;
            this.ColorUtils = i;
            this.IsEnabledMessage = observer;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.IsEnabledMessageCompanion) {
                this.IsEnabledMessage.onNext(t);
            } else if (this.ColorUtilsCompanion.ColorUtilsCompanion(this.ColorUtils)) {
                this.IsEnabledMessageCompanion = true;
                this.IsEnabledMessage.onNext(t);
            } else {
                get().dispose();
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.IsEnabledMessageCompanion) {
                this.IsEnabledMessage.onError(th);
            } else if (this.ColorUtilsCompanion.ColorUtilsCompanion(this.ColorUtils)) {
                this.IsEnabledMessageCompanion = true;
                this.IsEnabledMessage.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion) {
                this.IsEnabledMessage.onComplete();
            } else if (this.ColorUtilsCompanion.ColorUtilsCompanion(this.ColorUtils)) {
                this.IsEnabledMessageCompanion = true;
                this.IsEnabledMessage.onComplete();
            }
        }
    }
}
