package io.reactivex.internal.operators.observable;

import io.reactivex.Notification;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableMaterialize<T> extends AbstractObservableWithUpstream<T, Notification<T>> {
    public ObservableMaterialize(ObservableSource<T> observableSource) {
        super(observableSource);
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Notification<T>> observer) {
        this.FlutterError.subscribe(new MaterializeObserver(observer));
    }

    static final class MaterializeObserver<T> implements Observer<T>, Disposable {
        final Observer<? super Notification<T>> ColorUtils;
        Disposable IsEnabledMessageCompanion;

        MaterializeObserver(Observer<? super Notification<T>> observer) {
            this.ColorUtils = observer;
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
            this.ColorUtils.onNext(Notification.createOnNext(t));
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtils.onNext(Notification.createOnError(th));
            this.ColorUtils.onComplete();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.ColorUtils.onNext(Notification.createOnComplete());
            this.ColorUtils.onComplete();
        }
    }
}
