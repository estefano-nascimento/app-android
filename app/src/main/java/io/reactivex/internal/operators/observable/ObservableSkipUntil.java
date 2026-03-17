package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableSkipUntil<T, U> extends AbstractObservableWithUpstream<T, T> {
    final ObservableSource<U> ColorUtilsCompanion;

    public ObservableSkipUntil(ObservableSource<T> observableSource, ObservableSource<U> observableSource2) {
        super(observableSource);
        this.ColorUtilsCompanion = observableSource2;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        SerializedObserver serializedObserver = new SerializedObserver(observer);
        ArrayCompositeDisposable arrayCompositeDisposable = new ArrayCompositeDisposable();
        serializedObserver.onSubscribe(arrayCompositeDisposable);
        SkipUntilObserver skipUntilObserver = new SkipUntilObserver(serializedObserver, arrayCompositeDisposable);
        this.ColorUtilsCompanion.subscribe(new SkipUntil(arrayCompositeDisposable, skipUntilObserver, serializedObserver));
        this.FlutterError.subscribe(skipUntilObserver);
    }

    static final class SkipUntilObserver<T> implements Observer<T> {
        volatile boolean ColorUtils;
        final Observer<? super T> ColorUtilsCompanion;
        final ArrayCompositeDisposable FlutterError;
        boolean IsEnabledMessage;
        Disposable IsEnabledMessageCompanion;

        SkipUntilObserver(Observer<? super T> observer, ArrayCompositeDisposable arrayCompositeDisposable) {
            this.ColorUtilsCompanion = observer;
            this.FlutterError = arrayCompositeDisposable;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessageCompanion, disposable)) {
                this.IsEnabledMessageCompanion = disposable;
                this.FlutterError.FlutterError(0, disposable);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.IsEnabledMessage) {
                this.ColorUtilsCompanion.onNext(t);
            } else if (this.ColorUtils) {
                this.IsEnabledMessage = true;
                this.ColorUtilsCompanion.onNext(t);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.FlutterError.dispose();
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.FlutterError.dispose();
            this.ColorUtilsCompanion.onComplete();
        }
    }

    final class SkipUntil implements Observer<U> {
        final SerializedObserver<T> ColorUtils;
        final ArrayCompositeDisposable ColorUtilsCompanion;
        final SkipUntilObserver<T> IsEnabledMessage;
        Disposable IsEnabledMessageCompanion;

        SkipUntil(ArrayCompositeDisposable arrayCompositeDisposable, SkipUntilObserver<T> skipUntilObserver, SerializedObserver<T> serializedObserver) {
            this.ColorUtilsCompanion = arrayCompositeDisposable;
            this.IsEnabledMessage = skipUntilObserver;
            this.ColorUtils = serializedObserver;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessageCompanion, disposable)) {
                this.IsEnabledMessageCompanion = disposable;
                this.ColorUtilsCompanion.FlutterError(1, disposable);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(U u) {
            this.IsEnabledMessageCompanion.dispose();
            this.IsEnabledMessage.ColorUtils = true;
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.dispose();
            this.ColorUtils.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.IsEnabledMessage.ColorUtils = true;
        }
    }
}
