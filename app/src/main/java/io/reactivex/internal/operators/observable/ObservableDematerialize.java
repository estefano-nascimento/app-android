package io.reactivex.internal.operators.observable;

import io.reactivex.Notification;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableDematerialize<T, R> extends AbstractObservableWithUpstream<T, R> {
    final Function<? super T, ? extends Notification<R>> IsEnabledMessageCompanion;

    public ObservableDematerialize(ObservableSource<T> observableSource, Function<? super T, ? extends Notification<R>> function) {
        super(observableSource);
        this.IsEnabledMessageCompanion = function;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        this.FlutterError.subscribe(new DematerializeObserver(observer, this.IsEnabledMessageCompanion));
    }

    static final class DematerializeObserver<T, R> implements Observer<T>, Disposable {
        final Function<? super T, ? extends Notification<R>> ColorUtils;
        Disposable ColorUtilsCompanion;
        boolean FlutterError;
        final Observer<? super R> IsEnabledMessageCompanion;

        DematerializeObserver(Observer<? super R> observer, Function<? super T, ? extends Notification<R>> function) {
            this.IsEnabledMessageCompanion = observer;
            this.ColorUtils = function;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtilsCompanion, disposable)) {
                this.ColorUtilsCompanion = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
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

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.FlutterError) {
                if (t instanceof Notification) {
                    Notification notification = (Notification) t;
                    if (notification.isOnError()) {
                        RxJavaPlugins.IsEnabledMessageCompanion(notification.getError());
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                Notification notification2 = (Notification) ObjectHelper.ColorUtils(this.ColorUtils.apply(t), "The selector returned a null Notification");
                if (notification2.isOnError()) {
                    this.ColorUtilsCompanion.dispose();
                    onError(notification2.getError());
                } else if (notification2.isOnComplete()) {
                    this.ColorUtilsCompanion.dispose();
                    onComplete();
                } else {
                    this.IsEnabledMessageCompanion.onNext((Object) notification2.getValue());
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ColorUtilsCompanion.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.FlutterError) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.FlutterError = true;
                this.IsEnabledMessageCompanion.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            this.IsEnabledMessageCompanion.onComplete();
        }
    }
}
