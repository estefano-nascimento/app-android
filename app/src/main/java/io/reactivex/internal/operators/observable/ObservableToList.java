package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableToList<T, U extends Collection<? super T>> extends AbstractObservableWithUpstream<T, U> {
    final Callable<U> IsEnabledMessageCompanion;

    public ObservableToList(ObservableSource<T> observableSource) {
        super(observableSource);
        this.IsEnabledMessageCompanion = Functions.ColorUtilsCompanion(16);
    }

    public ObservableToList(ObservableSource<T> observableSource, Callable<U> callable) {
        super(observableSource);
        this.IsEnabledMessageCompanion = callable;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super U> observer) {
        try {
            this.FlutterError.subscribe(new ToListObserver(observer, (Collection) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptyDisposable.ColorUtilsCompanion(th, observer);
        }
    }

    static final class ToListObserver<T, U extends Collection<? super T>> implements Observer<T>, Disposable {
        final Observer<? super U> ColorUtils;
        U ColorUtilsCompanion;
        Disposable IsEnabledMessageCompanion;

        ToListObserver(Observer<? super U> observer, U u) {
            this.ColorUtils = observer;
            this.ColorUtilsCompanion = u;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessageCompanion, disposable)) {
                this.IsEnabledMessageCompanion = disposable;
                this.ColorUtils.onSubscribe(this);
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
            this.ColorUtilsCompanion.add(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion = null;
            this.ColorUtils.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            U u = this.ColorUtilsCompanion;
            this.ColorUtilsCompanion = null;
            this.ColorUtils.onNext(u);
            this.ColorUtils.onComplete();
        }
    }
}
