package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableUsing<T, D> extends Observable<T> {
    final Consumer<? super D> ColorUtils;
    final Function<? super D, ? extends ObservableSource<? extends T>> ColorUtilsCompanion;
    final boolean FlutterError;
    final Callable<? extends D> IsEnabledMessageCompanion;

    public ObservableUsing(Callable<? extends D> callable, Function<? super D, ? extends ObservableSource<? extends T>> function, Consumer<? super D> consumer, boolean z) {
        this.IsEnabledMessageCompanion = callable;
        this.ColorUtilsCompanion = function;
        this.ColorUtils = consumer;
        this.FlutterError = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        try {
            D dCall = this.IsEnabledMessageCompanion.call();
            try {
                ((ObservableSource) ObjectHelper.ColorUtils(this.ColorUtilsCompanion.apply(dCall), "The sourceSupplier returned a null ObservableSource")).subscribe(new UsingObserver(observer, dCall, this.ColorUtils, this.FlutterError));
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                try {
                    this.ColorUtils.accept(dCall);
                    EmptyDisposable.ColorUtilsCompanion(th, observer);
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    EmptyDisposable.ColorUtilsCompanion(new CompositeException(th, th2), observer);
                }
            }
        } catch (Throwable th3) {
            Exceptions.ColorUtils(th3);
            EmptyDisposable.ColorUtilsCompanion(th3, observer);
        }
    }

    static final class UsingObserver<T, D> extends AtomicBoolean implements Observer<T>, Disposable {
        final Consumer<? super D> ColorUtils;
        Disposable ColorUtilsCompanion;
        final boolean FlutterError;
        final D IsEnabledMessage;
        final Observer<? super T> IsEnabledMessageCompanion;

        UsingObserver(Observer<? super T> observer, D d, Consumer<? super D> consumer, boolean z) {
            this.IsEnabledMessageCompanion = observer;
            this.IsEnabledMessage = d;
            this.ColorUtils = consumer;
            this.FlutterError = z;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtilsCompanion, disposable)) {
                this.ColorUtilsCompanion = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.IsEnabledMessageCompanion.onNext(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.FlutterError) {
                if (compareAndSet(false, true)) {
                    try {
                        this.ColorUtils.accept(this.IsEnabledMessage);
                    } catch (Throwable th2) {
                        Exceptions.ColorUtils(th2);
                        th = new CompositeException(th, th2);
                    }
                }
                this.ColorUtilsCompanion.dispose();
                this.IsEnabledMessageCompanion.onError(th);
                return;
            }
            this.IsEnabledMessageCompanion.onError(th);
            this.ColorUtilsCompanion.dispose();
            ColorUtils();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.FlutterError) {
                if (compareAndSet(false, true)) {
                    try {
                        this.ColorUtils.accept(this.IsEnabledMessage);
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        this.IsEnabledMessageCompanion.onError(th);
                        return;
                    }
                }
                this.ColorUtilsCompanion.dispose();
                this.IsEnabledMessageCompanion.onComplete();
                return;
            }
            this.IsEnabledMessageCompanion.onComplete();
            this.ColorUtilsCompanion.dispose();
            ColorUtils();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            ColorUtils();
            this.ColorUtilsCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get();
        }

        private void ColorUtils() {
            if (compareAndSet(false, true)) {
                try {
                    this.ColorUtils.accept(this.IsEnabledMessage);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
        }
    }
}
