package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableWithLatestFromMany<T, R> extends AbstractObservableWithUpstream<T, R> {
    final Iterable<? extends ObservableSource<?>> ColorUtils;
    final Function<? super Object[], R> IsEnabledMessage;
    final ObservableSource<?>[] IsEnabledMessageCompanion;

    public ObservableWithLatestFromMany(ObservableSource<T> observableSource, ObservableSource<?>[] observableSourceArr, Function<? super Object[], R> function) {
        super(observableSource);
        this.IsEnabledMessageCompanion = observableSourceArr;
        this.ColorUtils = null;
        this.IsEnabledMessage = function;
    }

    public ObservableWithLatestFromMany(ObservableSource<T> observableSource, Iterable<? extends ObservableSource<?>> iterable, Function<? super Object[], R> function) {
        super(observableSource);
        this.IsEnabledMessageCompanion = null;
        this.ColorUtils = iterable;
        this.IsEnabledMessage = function;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        int length;
        ObservableSource<?>[] observableSourceArr = this.IsEnabledMessageCompanion;
        if (observableSourceArr == null) {
            observableSourceArr = new ObservableSource[8];
            try {
                length = 0;
                for (ObservableSource<?> observableSource : this.ColorUtils) {
                    if (length == observableSourceArr.length) {
                        observableSourceArr = (ObservableSource[]) Arrays.copyOf(observableSourceArr, (length >> 1) + length);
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
            new ObservableMap(this.FlutterError, new SingletonArrayFunc()).subscribeActual(observer);
            return;
        }
        WithLatestFromObserver withLatestFromObserver = new WithLatestFromObserver(observer, this.IsEnabledMessage, length);
        observer.onSubscribe(withLatestFromObserver);
        WithLatestInnerObserver[] withLatestInnerObserverArr = withLatestFromObserver.IsEnabledMessageCompanion;
        AtomicReference<Disposable> atomicReference = withLatestFromObserver.ToggleMessageCompanion;
        for (int i = 0; i < length && !DisposableHelper.FlutterError(atomicReference.get()) && !withLatestFromObserver.ColorUtils; i++) {
            observableSourceArr[i].subscribe(withLatestInnerObserverArr[i]);
        }
        this.FlutterError.subscribe(withLatestFromObserver);
    }

    static final class WithLatestFromObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
        volatile boolean ColorUtils;
        final AtomicThrowable ColorUtilsCompanion;
        final Function<? super Object[], R> FlutterError;
        final Observer<? super R> IsEnabledMessage;
        final WithLatestInnerObserver[] IsEnabledMessageCompanion;
        final AtomicReferenceArray<Object> Messages_gKt;
        final AtomicReference<Disposable> ToggleMessageCompanion;

        WithLatestFromObserver(Observer<? super R> observer, Function<? super Object[], R> function, int i) {
            this.IsEnabledMessage = observer;
            this.FlutterError = function;
            WithLatestInnerObserver[] withLatestInnerObserverArr = new WithLatestInnerObserver[i];
            for (int i2 = 0; i2 < i; i2++) {
                withLatestInnerObserverArr[i2] = new WithLatestInnerObserver(this, i2);
            }
            this.IsEnabledMessageCompanion = withLatestInnerObserverArr;
            this.Messages_gKt = new AtomicReferenceArray<>(i);
            this.ToggleMessageCompanion = new AtomicReference<>();
            this.ColorUtilsCompanion = new AtomicThrowable();
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ColorUtils) {
                return;
            }
            AtomicReferenceArray<Object> atomicReferenceArray = this.Messages_gKt;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[length + 1];
            int i = 0;
            objArr[0] = t;
            while (i < length) {
                Object obj = atomicReferenceArray.get(i);
                if (obj == null) {
                    return;
                }
                i++;
                objArr[i] = obj;
            }
            try {
                HalfSerializer.ColorUtilsCompanion(this.IsEnabledMessage, ObjectHelper.ColorUtils(this.FlutterError.apply(objArr), "combiner returned a null value"), this, this.ColorUtilsCompanion);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.ColorUtils) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.ColorUtils = true;
            WithLatestInnerObserver[] withLatestInnerObserverArr = this.IsEnabledMessageCompanion;
            for (int i = 0; i < withLatestInnerObserverArr.length; i++) {
                if (i != -1) {
                    DisposableHelper.IsEnabledMessage(withLatestInnerObserverArr[i]);
                }
            }
            HalfSerializer.IsEnabledMessageCompanion(this.IsEnabledMessage, th, this, this.ColorUtilsCompanion);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            WithLatestInnerObserver[] withLatestInnerObserverArr = this.IsEnabledMessageCompanion;
            for (int i = 0; i < withLatestInnerObserverArr.length; i++) {
                if (i != -1) {
                    DisposableHelper.IsEnabledMessage(withLatestInnerObserverArr[i]);
                }
            }
            HalfSerializer.ColorUtilsCompanion(this.IsEnabledMessage, this, this.ColorUtilsCompanion);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(this.ToggleMessageCompanion.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion);
            for (WithLatestInnerObserver withLatestInnerObserver : this.IsEnabledMessageCompanion) {
                DisposableHelper.IsEnabledMessage(withLatestInnerObserver);
            }
        }
    }

    static final class WithLatestInnerObserver extends AtomicReference<Disposable> implements Observer<Object> {
        final WithLatestFromObserver<?, ?> ColorUtils;
        final int FlutterError;
        boolean IsEnabledMessageCompanion;

        WithLatestInnerObserver(WithLatestFromObserver<?, ?> withLatestFromObserver, int i) {
            this.ColorUtils = withLatestFromObserver;
            this.FlutterError = i;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(Object obj) {
            if (!this.IsEnabledMessageCompanion) {
                this.IsEnabledMessageCompanion = true;
            }
            WithLatestFromObserver<?, ?> withLatestFromObserver = this.ColorUtils;
            withLatestFromObserver.Messages_gKt.set(this.FlutterError, obj);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            WithLatestFromObserver<?, ?> withLatestFromObserver = this.ColorUtils;
            int i = this.FlutterError;
            withLatestFromObserver.ColorUtils = true;
            DisposableHelper.IsEnabledMessage(withLatestFromObserver.ToggleMessageCompanion);
            WithLatestInnerObserver[] withLatestInnerObserverArr = withLatestFromObserver.IsEnabledMessageCompanion;
            for (int i2 = 0; i2 < withLatestInnerObserverArr.length; i2++) {
                if (i2 != i) {
                    DisposableHelper.IsEnabledMessage(withLatestInnerObserverArr[i2]);
                }
            }
            HalfSerializer.IsEnabledMessageCompanion(withLatestFromObserver.IsEnabledMessage, th, withLatestFromObserver, withLatestFromObserver.ColorUtilsCompanion);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            WithLatestFromObserver<?, ?> withLatestFromObserver = this.ColorUtils;
            int i = this.FlutterError;
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            withLatestFromObserver.ColorUtils = true;
            WithLatestInnerObserver[] withLatestInnerObserverArr = withLatestFromObserver.IsEnabledMessageCompanion;
            for (int i2 = 0; i2 < withLatestInnerObserverArr.length; i2++) {
                if (i2 != i) {
                    DisposableHelper.IsEnabledMessage(withLatestInnerObserverArr[i2]);
                }
            }
            HalfSerializer.ColorUtilsCompanion(withLatestFromObserver.IsEnabledMessage, withLatestFromObserver, withLatestFromObserver.ColorUtilsCompanion);
        }
    }

    final class SingletonArrayFunc implements Function<T, R> {
        SingletonArrayFunc() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.Object[]] */
        @Override // io.reactivex.functions.Function
        public final R apply(T t) throws Exception {
            return (R) ObjectHelper.ColorUtils(ObservableWithLatestFromMany.this.IsEnabledMessage.apply(new Object[]{t}), "The combiner returned a null value");
        }
    }
}
