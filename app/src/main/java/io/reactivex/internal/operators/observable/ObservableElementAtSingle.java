package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableElementAtSingle<T> extends Single<T> implements FuseToObservable<T> {
    final long ColorUtils;
    final T ColorUtilsCompanion;
    final ObservableSource<T> IsEnabledMessage;

    public ObservableElementAtSingle(ObservableSource<T> observableSource, long j, T t) {
        this.IsEnabledMessage = observableSource;
        this.ColorUtils = j;
        this.ColorUtilsCompanion = t;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.IsEnabledMessage.subscribe(new ElementAtObserver(singleObserver, this.ColorUtils, this.ColorUtilsCompanion));
    }

    @Override // io.reactivex.internal.fuseable.FuseToObservable
    public final Observable<T> FlutterError() {
        return RxJavaPlugins.ColorUtils(new ObservableElementAt(this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion, true));
    }

    static final class ElementAtObserver<T> implements Observer<T>, Disposable {
        boolean ColorUtils;
        long ColorUtilsCompanion;
        final T FlutterError;
        final long IsEnabledMessage;
        final SingleObserver<? super T> IsEnabledMessageCompanion;
        Disposable Messages_gKt;

        ElementAtObserver(SingleObserver<? super T> singleObserver, long j, T t) {
            this.IsEnabledMessageCompanion = singleObserver;
            this.IsEnabledMessage = j;
            this.FlutterError = t;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.Messages_gKt, disposable)) {
                this.Messages_gKt = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.Messages_gKt.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.Messages_gKt.isDisposed();
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ColorUtils) {
                return;
            }
            long j = this.ColorUtilsCompanion;
            if (j != this.IsEnabledMessage) {
                this.ColorUtilsCompanion = j + 1;
                return;
            }
            this.ColorUtils = true;
            this.Messages_gKt.dispose();
            this.IsEnabledMessageCompanion.onSuccess(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.ColorUtils) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtils = true;
                this.IsEnabledMessageCompanion.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            T t = this.FlutterError;
            if (t != null) {
                this.IsEnabledMessageCompanion.onSuccess(t);
            } else {
                this.IsEnabledMessageCompanion.onError(new NoSuchElementException());
            }
        }
    }
}
