package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.schedulers.Timed;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableTimeInterval<T> extends AbstractObservableWithUpstream<T, Timed<T>> {
    final Scheduler ColorUtilsCompanion;
    final TimeUnit IsEnabledMessageCompanion;

    public ObservableTimeInterval(ObservableSource<T> observableSource, TimeUnit timeUnit, Scheduler scheduler) {
        super(observableSource);
        this.ColorUtilsCompanion = scheduler;
        this.IsEnabledMessageCompanion = timeUnit;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Timed<T>> observer) {
        this.FlutterError.subscribe(new TimeIntervalObserver(observer, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion));
    }

    static final class TimeIntervalObserver<T> implements Observer<T>, Disposable {
        final Scheduler ColorUtils;
        Disposable ColorUtilsCompanion;
        long FlutterError;
        final TimeUnit IsEnabledMessage;
        final Observer<? super Timed<T>> IsEnabledMessageCompanion;

        TimeIntervalObserver(Observer<? super Timed<T>> observer, TimeUnit timeUnit, Scheduler scheduler) {
            this.IsEnabledMessageCompanion = observer;
            this.ColorUtils = scheduler;
            this.IsEnabledMessage = timeUnit;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtilsCompanion, disposable)) {
                this.ColorUtilsCompanion = disposable;
                this.FlutterError = this.ColorUtils.now(this.IsEnabledMessage);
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

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            long jNow = this.ColorUtils.now(this.IsEnabledMessage);
            long j = this.FlutterError;
            this.FlutterError = jNow;
            this.IsEnabledMessageCompanion.onNext(new Timed(t, jNow - j, this.IsEnabledMessage));
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.IsEnabledMessageCompanion.onComplete();
        }
    }
}
