package io.reactivex.internal.operators.mixed;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleFlatMapObservable<T, R> extends Observable<R> {
    final SingleSource<T> ColorUtilsCompanion;
    final Function<? super T, ? extends ObservableSource<? extends R>> FlutterError;

    public SingleFlatMapObservable(SingleSource<T> singleSource, Function<? super T, ? extends ObservableSource<? extends R>> function) {
        this.ColorUtilsCompanion = singleSource;
        this.FlutterError = function;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        FlatMapObserver flatMapObserver = new FlatMapObserver(observer, this.FlutterError);
        observer.onSubscribe(flatMapObserver);
        this.ColorUtilsCompanion.subscribe(flatMapObserver);
    }

    static final class FlatMapObserver<T, R> extends AtomicReference<Disposable> implements Observer<R>, SingleObserver<T>, Disposable {
        final Function<? super T, ? extends ObservableSource<? extends R>> ColorUtilsCompanion;
        final Observer<? super R> FlutterError;

        FlatMapObserver(Observer<? super R> observer, Function<? super T, ? extends ObservableSource<? extends R>> function) {
            this.FlutterError = observer;
            this.ColorUtilsCompanion = function;
        }

        @Override // io.reactivex.Observer
        public final void onNext(R r) {
            this.FlutterError.onNext(r);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.FlutterError.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.FlutterError.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.ColorUtilsCompanion(this, disposable);
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            try {
                ((ObservableSource) ObjectHelper.ColorUtils(this.ColorUtilsCompanion.apply(t), "The mapper returned a null Publisher")).subscribe(this);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.FlutterError.onError(th);
            }
        }
    }
}
