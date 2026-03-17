package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableFlattenIterable<T, R> extends AbstractObservableWithUpstream<T, R> {
    final Function<? super T, ? extends Iterable<? extends R>> IsEnabledMessage;

    public ObservableFlattenIterable(ObservableSource<T> observableSource, Function<? super T, ? extends Iterable<? extends R>> function) {
        super(observableSource);
        this.IsEnabledMessage = function;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        this.FlutterError.subscribe(new FlattenIterableObserver(observer, this.IsEnabledMessage));
    }

    static final class FlattenIterableObserver<T, R> implements Observer<T>, Disposable {
        Disposable ColorUtils;
        final Function<? super T, ? extends Iterable<? extends R>> ColorUtilsCompanion;
        final Observer<? super R> IsEnabledMessageCompanion;

        FlattenIterableObserver(Observer<? super R> observer, Function<? super T, ? extends Iterable<? extends R>> function) {
            this.IsEnabledMessageCompanion = observer;
            this.ColorUtilsCompanion = function;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
                this.ColorUtils = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ColorUtils == DisposableHelper.DISPOSED) {
                return;
            }
            try {
                Iterator<? extends R> it = this.ColorUtilsCompanion.apply(t).iterator();
                Observer<? super R> observer = this.IsEnabledMessageCompanion;
                while (it.hasNext()) {
                    try {
                        try {
                            observer.onNext((Object) ObjectHelper.ColorUtils(it.next(), "The iterator returned a null value"));
                        } catch (Throwable th) {
                            Exceptions.ColorUtils(th);
                            this.ColorUtils.dispose();
                            onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        Exceptions.ColorUtils(th2);
                        this.ColorUtils.dispose();
                        onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                Exceptions.ColorUtils(th3);
                this.ColorUtils.dispose();
                onError(th3);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.ColorUtils == DisposableHelper.DISPOSED) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtils = DisposableHelper.DISPOSED;
                this.IsEnabledMessageCompanion.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ColorUtils == DisposableHelper.DISPOSED) {
                return;
            }
            this.ColorUtils = DisposableHelper.DISPOSED;
            this.IsEnabledMessageCompanion.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils.isDisposed();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils.dispose();
            this.ColorUtils = DisposableHelper.DISPOSED;
        }
    }
}
