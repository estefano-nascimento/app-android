package io.reactivex.internal.operators.single;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ResumeSingleObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleDelayWithObservable<T, U> extends Single<T> {
    final ObservableSource<U> ColorUtils;
    final SingleSource<T> IsEnabledMessageCompanion;

    public SingleDelayWithObservable(SingleSource<T> singleSource, ObservableSource<U> observableSource) {
        this.IsEnabledMessageCompanion = singleSource;
        this.ColorUtils = observableSource;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.ColorUtils.subscribe(new OtherSubscriber(singleObserver, this.IsEnabledMessageCompanion));
    }

    static final class OtherSubscriber<T, U> extends AtomicReference<Disposable> implements Observer<U>, Disposable {
        boolean ColorUtils;
        final SingleSource<T> IsEnabledMessage;
        final SingleObserver<? super T> IsEnabledMessageCompanion;

        OtherSubscriber(SingleObserver<? super T> singleObserver, SingleSource<T> singleSource) {
            this.IsEnabledMessageCompanion = singleObserver;
            this.IsEnabledMessage = singleSource;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.ColorUtils(this, disposable)) {
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(U u) {
            get().dispose();
            onComplete();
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
            this.IsEnabledMessage.subscribe(new ResumeSingleObserver(this, this.IsEnabledMessageCompanion));
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }
    }
}
