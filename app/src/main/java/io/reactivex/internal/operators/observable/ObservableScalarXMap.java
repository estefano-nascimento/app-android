package io.reactivex.internal.operators.observable;

import defpackage.ColorUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableScalarXMap {
    private ObservableScalarXMap() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, R> boolean ColorUtilsCompanion(ObservableSource<T> observableSource, Observer<? super R> observer, Function<? super T, ? extends ObservableSource<? extends R>> function) {
        if (!(observableSource instanceof Callable)) {
            return false;
        }
        try {
            ColorUtils colorUtils = (Object) ((Callable) observableSource).call();
            if (colorUtils == null) {
                EmptyDisposable.FlutterError(observer);
                return true;
            }
            try {
                ObservableSource observableSource2 = (ObservableSource) ObjectHelper.ColorUtils(function.apply(colorUtils), "The mapper returned a null ObservableSource");
                if (observableSource2 instanceof Callable) {
                    try {
                        Object objCall = ((Callable) observableSource2).call();
                        if (objCall == null) {
                            EmptyDisposable.FlutterError(observer);
                            return true;
                        }
                        ScalarDisposable scalarDisposable = new ScalarDisposable(observer, objCall);
                        observer.onSubscribe(scalarDisposable);
                        scalarDisposable.run();
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        EmptyDisposable.ColorUtilsCompanion(th, observer);
                        return true;
                    }
                } else {
                    observableSource2.subscribe(observer);
                }
                return true;
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                EmptyDisposable.ColorUtilsCompanion(th2, observer);
                return true;
            }
        } catch (Throwable th3) {
            Exceptions.ColorUtils(th3);
            EmptyDisposable.ColorUtilsCompanion(th3, observer);
            return true;
        }
    }

    public static <T, U> Observable<U> ColorUtilsCompanion(T t, Function<? super T, ? extends ObservableSource<? extends U>> function) {
        return RxJavaPlugins.ColorUtils(new ScalarXMapObservable(t, function));
    }

    static final class ScalarXMapObservable<T, R> extends Observable<R> {
        final T FlutterError;
        final Function<? super T, ? extends ObservableSource<? extends R>> IsEnabledMessage;

        ScalarXMapObservable(T t, Function<? super T, ? extends ObservableSource<? extends R>> function) {
            this.FlutterError = t;
            this.IsEnabledMessage = function;
        }

        @Override // io.reactivex.Observable
        public final void subscribeActual(Observer<? super R> observer) {
            try {
                ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.IsEnabledMessage.apply(this.FlutterError), "The mapper returned a null ObservableSource");
                if (observableSource instanceof Callable) {
                    try {
                        Object objCall = ((Callable) observableSource).call();
                        if (objCall == null) {
                            EmptyDisposable.FlutterError(observer);
                            return;
                        }
                        ScalarDisposable scalarDisposable = new ScalarDisposable(observer, objCall);
                        observer.onSubscribe(scalarDisposable);
                        scalarDisposable.run();
                        return;
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        EmptyDisposable.ColorUtilsCompanion(th, observer);
                        return;
                    }
                }
                observableSource.subscribe(observer);
            } catch (Throwable th2) {
                EmptyDisposable.ColorUtilsCompanion(th2, observer);
            }
        }
    }

    public static final class ScalarDisposable<T> extends AtomicInteger implements QueueDisposable<T>, Runnable {
        final T FlutterError;
        final Observer<? super T> IsEnabledMessageCompanion;

        public ScalarDisposable(Observer<? super T> observer, T t) {
            this.IsEnabledMessageCompanion = observer;
            this.FlutterError = t;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean offer(T t) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.FlutterError;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return get() != 1;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            lazySet(3);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            set(3);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() == 3;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            lazySet(1);
            return 1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                this.IsEnabledMessageCompanion.onNext(this.FlutterError);
                if (get() == 2) {
                    lazySet(3);
                    this.IsEnabledMessageCompanion.onComplete();
                }
            }
        }
    }
}
