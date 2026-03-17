package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableCollectSingle<T, U> extends Single<U> implements FuseToObservable<U> {
    final ObservableSource<T> ColorUtilsCompanion;
    final BiConsumer<? super U, ? super T> IsEnabledMessage;
    final Callable<? extends U> IsEnabledMessageCompanion;

    public ObservableCollectSingle(ObservableSource<T> observableSource, Callable<? extends U> callable, BiConsumer<? super U, ? super T> biConsumer) {
        this.ColorUtilsCompanion = observableSource;
        this.IsEnabledMessageCompanion = callable;
        this.IsEnabledMessage = biConsumer;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super U> singleObserver) {
        try {
            this.ColorUtilsCompanion.subscribe(new CollectObserver(singleObserver, ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.call(), "The initialSupplier returned a null value"), this.IsEnabledMessage));
        } catch (Throwable th) {
            EmptyDisposable.FlutterError(th, singleObserver);
        }
    }

    @Override // io.reactivex.internal.fuseable.FuseToObservable
    public final Observable<U> FlutterError() {
        return RxJavaPlugins.ColorUtils(new ObservableCollect(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.IsEnabledMessage));
    }

    static final class CollectObserver<T, U> implements Observer<T>, Disposable {
        final SingleObserver<? super U> ColorUtils;
        Disposable ColorUtilsCompanion;
        final BiConsumer<? super U, ? super T> FlutterError;
        final U IsEnabledMessage;
        boolean IsEnabledMessageCompanion;

        CollectObserver(SingleObserver<? super U> singleObserver, U u, BiConsumer<? super U, ? super T> biConsumer) {
            this.ColorUtils = singleObserver;
            this.FlutterError = biConsumer;
            this.IsEnabledMessage = u;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtilsCompanion, disposable)) {
                this.ColorUtilsCompanion = disposable;
                this.ColorUtils.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion.isDisposed();
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            try {
                this.FlutterError.IsEnabledMessageCompanion(this.IsEnabledMessage, t);
            } catch (Throwable th) {
                this.ColorUtilsCompanion.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.IsEnabledMessageCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.IsEnabledMessageCompanion = true;
                this.ColorUtils.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = true;
            this.ColorUtils.onSuccess(this.IsEnabledMessage);
        }
    }
}
