package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableCollect<T, U> extends AbstractObservableWithUpstream<T, U> {
    final BiConsumer<? super U, ? super T> ColorUtilsCompanion;
    final Callable<? extends U> IsEnabledMessage;

    public ObservableCollect(ObservableSource<T> observableSource, Callable<? extends U> callable, BiConsumer<? super U, ? super T> biConsumer) {
        super(observableSource);
        this.IsEnabledMessage = callable;
        this.ColorUtilsCompanion = biConsumer;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super U> observer) {
        try {
            this.FlutterError.subscribe(new CollectObserver(observer, ObjectHelper.ColorUtils(this.IsEnabledMessage.call(), "The initialSupplier returned a null value"), this.ColorUtilsCompanion));
        } catch (Throwable th) {
            EmptyDisposable.ColorUtilsCompanion(th, observer);
        }
    }

    static final class CollectObserver<T, U> implements Observer<T>, Disposable {
        final U ColorUtils;
        boolean ColorUtilsCompanion;
        final Observer<? super U> FlutterError;
        Disposable IsEnabledMessage;
        final BiConsumer<? super U, ? super T> IsEnabledMessageCompanion;

        CollectObserver(Observer<? super U> observer, U u, BiConsumer<? super U, ? super T> biConsumer) {
            this.FlutterError = observer;
            this.IsEnabledMessageCompanion = biConsumer;
            this.ColorUtils = u;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessage, disposable)) {
                this.IsEnabledMessage = disposable;
                this.FlutterError.onSubscribe(this);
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
            if (this.ColorUtilsCompanion) {
                return;
            }
            try {
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this.ColorUtils, t);
            } catch (Throwable th) {
                this.IsEnabledMessage.dispose();
                onError(th);
            }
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
            this.FlutterError.onNext(this.ColorUtils);
            this.FlutterError.onComplete();
        }
    }
}
