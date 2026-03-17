package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableTake<T> extends AbstractObservableWithUpstream<T, T> {
    final long ColorUtils;

    public ObservableTake(ObservableSource<T> observableSource, long j) {
        super(observableSource);
        this.ColorUtils = j;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new TakeObserver(observer, this.ColorUtils));
    }

    static final class TakeObserver<T> implements Observer<T>, Disposable {
        long ColorUtilsCompanion;
        boolean FlutterError;
        final Observer<? super T> IsEnabledMessage;
        Disposable IsEnabledMessageCompanion;

        TakeObserver(Observer<? super T> observer, long j) {
            this.IsEnabledMessage = observer;
            this.ColorUtilsCompanion = j;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessageCompanion, disposable)) {
                this.IsEnabledMessageCompanion = disposable;
                if (this.ColorUtilsCompanion == 0) {
                    this.FlutterError = true;
                    disposable.dispose();
                    EmptyDisposable.FlutterError(this.IsEnabledMessage);
                    return;
                }
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.FlutterError) {
                return;
            }
            long j = this.ColorUtilsCompanion;
            long j2 = j - 1;
            this.ColorUtilsCompanion = j2;
            if (j > 0) {
                boolean z = j2 == 0;
                this.IsEnabledMessage.onNext(t);
                if (z) {
                    onComplete();
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.FlutterError) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.FlutterError = true;
            this.IsEnabledMessageCompanion.dispose();
            this.IsEnabledMessage.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            this.IsEnabledMessageCompanion.dispose();
            this.IsEnabledMessage.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessageCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion.isDisposed();
        }
    }
}
