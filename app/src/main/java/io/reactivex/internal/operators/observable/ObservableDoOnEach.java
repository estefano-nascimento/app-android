package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableDoOnEach<T> extends AbstractObservableWithUpstream<T, T> {
    final Action ColorUtils;
    final Consumer<? super T> ColorUtilsCompanion;
    final Action IsEnabledMessage;
    final Consumer<? super Throwable> IsEnabledMessageCompanion;

    public ObservableDoOnEach(ObservableSource<T> observableSource, Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, Action action2) {
        super(observableSource);
        this.ColorUtilsCompanion = consumer;
        this.IsEnabledMessageCompanion = consumer2;
        this.IsEnabledMessage = action;
        this.ColorUtils = action2;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new DoOnEachObserver(observer, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.ColorUtils));
    }

    static final class DoOnEachObserver<T> implements Observer<T>, Disposable {
        final Observer<? super T> ColorUtils;
        final Consumer<? super Throwable> ColorUtilsCompanion;
        final Action FlutterError;
        boolean IsEnabledMessage;
        final Action IsEnabledMessageCompanion;
        Disposable ToggleMessageCompanion;
        final Consumer<? super T> WakelockPlusApiCompanion;

        DoOnEachObserver(Observer<? super T> observer, Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, Action action2) {
            this.ColorUtils = observer;
            this.WakelockPlusApiCompanion = consumer;
            this.ColorUtilsCompanion = consumer2;
            this.FlutterError = action;
            this.IsEnabledMessageCompanion = action2;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ToggleMessageCompanion, disposable)) {
                this.ToggleMessageCompanion = disposable;
                this.ColorUtils.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ToggleMessageCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ToggleMessageCompanion.isDisposed();
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.IsEnabledMessage) {
                return;
            }
            try {
                this.WakelockPlusApiCompanion.accept(t);
                this.ColorUtils.onNext(t);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ToggleMessageCompanion.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.IsEnabledMessage = true;
            try {
                this.ColorUtilsCompanion.accept(th);
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                th = new CompositeException(th, th2);
            }
            this.ColorUtils.onError(th);
            try {
                this.IsEnabledMessageCompanion.run();
            } catch (Throwable th3) {
                Exceptions.ColorUtils(th3);
                RxJavaPlugins.IsEnabledMessageCompanion(th3);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.IsEnabledMessage) {
                return;
            }
            try {
                this.FlutterError.run();
                this.IsEnabledMessage = true;
                this.ColorUtils.onComplete();
                try {
                    this.IsEnabledMessageCompanion.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                onError(th2);
            }
        }
    }
}
