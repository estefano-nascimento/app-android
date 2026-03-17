package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableToListSingle<T, U extends Collection<? super T>> extends Single<U> implements FuseToObservable<U> {
    final Callable<U> ColorUtilsCompanion;
    final ObservableSource<T> FlutterError;

    public ObservableToListSingle(ObservableSource<T> observableSource, int i) {
        this.FlutterError = observableSource;
        this.ColorUtilsCompanion = Functions.ColorUtilsCompanion(i);
    }

    public ObservableToListSingle(ObservableSource<T> observableSource, Callable<U> callable) {
        this.FlutterError = observableSource;
        this.ColorUtilsCompanion = callable;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super U> singleObserver) {
        try {
            this.FlutterError.subscribe(new ToListObserver(singleObserver, (Collection) ObjectHelper.ColorUtils(this.ColorUtilsCompanion.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptyDisposable.FlutterError(th, singleObserver);
        }
    }

    @Override // io.reactivex.internal.fuseable.FuseToObservable
    public final Observable<U> FlutterError() {
        return RxJavaPlugins.ColorUtils(new ObservableToList(this.FlutterError, this.ColorUtilsCompanion));
    }

    static final class ToListObserver<T, U extends Collection<? super T>> implements Observer<T>, Disposable {
        U ColorUtils;
        final SingleObserver<? super U> ColorUtilsCompanion;
        Disposable IsEnabledMessage;

        ToListObserver(SingleObserver<? super U> singleObserver, U u) {
            this.ColorUtilsCompanion = singleObserver;
            this.ColorUtils = u;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessage, disposable)) {
                this.IsEnabledMessage = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessage.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage.isDisposed();
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.ColorUtils.add(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtils = null;
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            U u = this.ColorUtils;
            this.ColorUtils = null;
            this.ColorUtilsCompanion.onSuccess(u);
        }
    }
}
