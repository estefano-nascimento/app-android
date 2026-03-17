package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableMapNotification<T, R> extends AbstractObservableWithUpstream<T, ObservableSource<? extends R>> {
    final Function<? super T, ? extends ObservableSource<? extends R>> ColorUtils;
    final Callable<? extends ObservableSource<? extends R>> ColorUtilsCompanion;
    final Function<? super Throwable, ? extends ObservableSource<? extends R>> IsEnabledMessage;

    public ObservableMapNotification(ObservableSource<T> observableSource, Function<? super T, ? extends ObservableSource<? extends R>> function, Function<? super Throwable, ? extends ObservableSource<? extends R>> function2, Callable<? extends ObservableSource<? extends R>> callable) {
        super(observableSource);
        this.ColorUtils = function;
        this.IsEnabledMessage = function2;
        this.ColorUtilsCompanion = callable;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super ObservableSource<? extends R>> observer) {
        this.FlutterError.subscribe(new MapNotificationObserver(observer, this.ColorUtils, this.IsEnabledMessage, this.ColorUtilsCompanion));
    }

    static final class MapNotificationObserver<T, R> implements Observer<T>, Disposable {
        final Function<? super T, ? extends ObservableSource<? extends R>> ColorUtils;
        final Function<? super Throwable, ? extends ObservableSource<? extends R>> ColorUtilsCompanion;
        final Callable<? extends ObservableSource<? extends R>> FlutterError;
        final Observer<? super ObservableSource<? extends R>> IsEnabledMessage;
        Disposable IsEnabledMessageCompanion;

        MapNotificationObserver(Observer<? super ObservableSource<? extends R>> observer, Function<? super T, ? extends ObservableSource<? extends R>> function, Function<? super Throwable, ? extends ObservableSource<? extends R>> function2, Callable<? extends ObservableSource<? extends R>> callable) {
            this.IsEnabledMessage = observer;
            this.ColorUtils = function;
            this.ColorUtilsCompanion = function2;
            this.FlutterError = callable;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessageCompanion, disposable)) {
                this.IsEnabledMessageCompanion = disposable;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessageCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion.isDisposed();
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            try {
                this.IsEnabledMessage.onNext((ObservableSource) ObjectHelper.ColorUtils(this.ColorUtils.apply(t), "The onNext ObservableSource returned is null"));
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.IsEnabledMessage.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            try {
                this.IsEnabledMessage.onNext((ObservableSource) ObjectHelper.ColorUtils(this.ColorUtilsCompanion.apply(th), "The onError ObservableSource returned is null"));
                this.IsEnabledMessage.onComplete();
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.IsEnabledMessage.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            try {
                this.IsEnabledMessage.onNext((ObservableSource) ObjectHelper.ColorUtils(this.FlutterError.call(), "The onComplete ObservableSource returned is null"));
                this.IsEnabledMessage.onComplete();
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.IsEnabledMessage.onError(th);
            }
        }
    }
}
