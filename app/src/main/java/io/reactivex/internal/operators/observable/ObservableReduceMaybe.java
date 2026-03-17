package io.reactivex.internal.operators.observable;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableReduceMaybe<T> extends Maybe<T> {
    final ObservableSource<T> ColorUtilsCompanion;
    final BiFunction<T, T, T> IsEnabledMessageCompanion;

    public ObservableReduceMaybe(ObservableSource<T> observableSource, BiFunction<T, T, T> biFunction) {
        this.ColorUtilsCompanion = observableSource;
        this.IsEnabledMessageCompanion = biFunction;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.ColorUtilsCompanion.subscribe(new ReduceObserver(maybeObserver, this.IsEnabledMessageCompanion));
    }

    static final class ReduceObserver<T> implements Observer<T>, Disposable {
        Disposable ColorUtils;
        T ColorUtilsCompanion;
        final BiFunction<T, T, T> FlutterError;
        final MaybeObserver<? super T> IsEnabledMessage;
        boolean IsEnabledMessageCompanion;

        ReduceObserver(MaybeObserver<? super T> maybeObserver, BiFunction<T, T, T> biFunction) {
            this.IsEnabledMessage = maybeObserver;
            this.FlutterError = biFunction;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
                this.ColorUtils = disposable;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            T t2 = this.ColorUtilsCompanion;
            if (t2 == null) {
                this.ColorUtilsCompanion = t;
                return;
            }
            try {
                this.ColorUtilsCompanion = (T) ObjectHelper.ColorUtils((Object) this.FlutterError.apply(t2, t), "The reducer returned a null value");
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ColorUtils.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.IsEnabledMessageCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.IsEnabledMessageCompanion = true;
            this.ColorUtilsCompanion = null;
            this.IsEnabledMessage.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = true;
            T t = this.ColorUtilsCompanion;
            this.ColorUtilsCompanion = null;
            if (t != null) {
                this.IsEnabledMessage.onSuccess(t);
            } else {
                this.IsEnabledMessage.onComplete();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils.isDisposed();
        }
    }
}
