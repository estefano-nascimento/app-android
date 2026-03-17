package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableElementAt<T> extends AbstractObservableWithUpstream<T, T> {
    final boolean ColorUtils;
    final T ColorUtilsCompanion;
    final long IsEnabledMessageCompanion;

    public ObservableElementAt(ObservableSource<T> observableSource, long j, T t, boolean z) {
        super(observableSource);
        this.IsEnabledMessageCompanion = j;
        this.ColorUtilsCompanion = t;
        this.ColorUtils = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new ElementAtObserver(observer, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.ColorUtils));
    }

    static final class ElementAtObserver<T> implements Observer<T>, Disposable {
        final T ColorUtils;
        boolean ColorUtilsCompanion;
        final Observer<? super T> FlutterError;
        final boolean IsEnabledMessage;
        long IsEnabledMessageCompanion;
        Disposable WakelockPlusApi;
        final long WakelockPlusApiCompanion;

        ElementAtObserver(Observer<? super T> observer, long j, T t, boolean z) {
            this.FlutterError = observer;
            this.WakelockPlusApiCompanion = j;
            this.ColorUtils = t;
            this.IsEnabledMessage = z;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApi, disposable)) {
                this.WakelockPlusApi = disposable;
                this.FlutterError.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.WakelockPlusApi.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.WakelockPlusApi.isDisposed();
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            long j = this.IsEnabledMessageCompanion;
            if (j != this.WakelockPlusApiCompanion) {
                this.IsEnabledMessageCompanion = j + 1;
                return;
            }
            this.ColorUtilsCompanion = true;
            this.WakelockPlusApi.dispose();
            this.FlutterError.onNext(t);
            this.FlutterError.onComplete();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtilsCompanion = true;
                this.FlutterError.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            T t = this.ColorUtils;
            if (t == null && this.IsEnabledMessage) {
                this.FlutterError.onError(new NoSuchElementException());
                return;
            }
            if (t != null) {
                this.FlutterError.onNext(t);
            }
            this.FlutterError.onComplete();
        }
    }
}
