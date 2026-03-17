package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableDoFinally<T> extends AbstractObservableWithUpstream<T, T> {
    final Action IsEnabledMessage;

    public ObservableDoFinally(ObservableSource<T> observableSource, Action action) {
        super(observableSource);
        this.IsEnabledMessage = action;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new DoFinallyObserver(observer, this.IsEnabledMessage));
    }

    static final class DoFinallyObserver<T> extends BasicIntQueueDisposable<T> implements Observer<T> {
        QueueDisposable<T> ColorUtils;
        Disposable ColorUtilsCompanion;
        final Action FlutterError;
        boolean IsEnabledMessage;
        final Observer<? super T> IsEnabledMessageCompanion;

        DoFinallyObserver(Observer<? super T> observer, Action action) {
            this.IsEnabledMessageCompanion = observer;
            this.FlutterError = action;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtilsCompanion, disposable)) {
                this.ColorUtilsCompanion = disposable;
                if (disposable instanceof QueueDisposable) {
                    this.ColorUtils = (QueueDisposable) disposable;
                }
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.IsEnabledMessageCompanion.onNext(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.onError(th);
            if (compareAndSet(0, 1)) {
                try {
                    this.FlutterError.run();
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    RxJavaPlugins.IsEnabledMessageCompanion(th2);
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.IsEnabledMessageCompanion.onComplete();
            if (compareAndSet(0, 1)) {
                try {
                    this.FlutterError.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion.dispose();
            if (compareAndSet(0, 1)) {
                try {
                    this.FlutterError.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion.isDisposed();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            QueueDisposable<T> queueDisposable = this.ColorUtils;
            if (queueDisposable == null || (i & 4) != 0) {
                return 0;
            }
            int iColorUtilsCompanion = queueDisposable.ColorUtilsCompanion(i);
            if (iColorUtilsCompanion != 0) {
                this.IsEnabledMessage = iColorUtilsCompanion == 1;
            }
            return iColorUtilsCompanion;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.ColorUtils.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.ColorUtils.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            T tPoll = this.ColorUtils.poll();
            if (tPoll == null && this.IsEnabledMessage && compareAndSet(0, 1)) {
                try {
                    this.FlutterError.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
            return tPoll;
        }
    }
}
