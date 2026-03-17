package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableSampleWithObservable<T> extends AbstractObservableWithUpstream<T, T> {
    final boolean ColorUtils;
    final ObservableSource<?> IsEnabledMessage;

    public ObservableSampleWithObservable(ObservableSource<T> observableSource, ObservableSource<?> observableSource2, boolean z) {
        super(observableSource);
        this.IsEnabledMessage = observableSource2;
        this.ColorUtils = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        SerializedObserver serializedObserver = new SerializedObserver(observer);
        if (this.ColorUtils) {
            this.FlutterError.subscribe(new SampleMainEmitLast(serializedObserver, this.IsEnabledMessage));
        } else {
            this.FlutterError.subscribe(new SampleMainNoLast(serializedObserver, this.IsEnabledMessage));
        }
    }

    static abstract class SampleMainObserver<T> extends AtomicReference<T> implements Observer<T>, Disposable {
        final ObservableSource<?> ColorUtils;
        final AtomicReference<Disposable> FlutterError = new AtomicReference<>();
        final Observer<? super T> IsEnabledMessageCompanion;
        Disposable ToggleMessageCompanion;

        abstract void ColorUtils();

        abstract void IsEnabledMessageCompanion();

        SampleMainObserver(Observer<? super T> observer, ObservableSource<?> observableSource) {
            this.IsEnabledMessageCompanion = observer;
            this.ColorUtils = observableSource;
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ToggleMessageCompanion, disposable)) {
                this.ToggleMessageCompanion = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
                if (this.FlutterError.get() == null) {
                    this.ColorUtils.subscribe(new SamplerObserver(this));
                }
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(T t) {
            lazySet(t);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            DisposableHelper.IsEnabledMessage(this.FlutterError);
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            DisposableHelper.IsEnabledMessage(this.FlutterError);
            IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.IsEnabledMessage(this.FlutterError);
            this.ToggleMessageCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.FlutterError.get() == DisposableHelper.DISPOSED;
        }
    }

    static final class SamplerObserver<T> implements Observer<Object> {
        final SampleMainObserver<T> ColorUtils;

        SamplerObserver(SampleMainObserver<T> sampleMainObserver) {
            this.ColorUtils = sampleMainObserver;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this.ColorUtils.FlutterError, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(Object obj) {
            this.ColorUtils.ColorUtils();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            SampleMainObserver<T> sampleMainObserver = this.ColorUtils;
            sampleMainObserver.ToggleMessageCompanion.dispose();
            sampleMainObserver.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            SampleMainObserver<T> sampleMainObserver = this.ColorUtils;
            sampleMainObserver.ToggleMessageCompanion.dispose();
            sampleMainObserver.IsEnabledMessageCompanion();
        }
    }

    static final class SampleMainNoLast<T> extends SampleMainObserver<T> {
        SampleMainNoLast(Observer<? super T> observer, ObservableSource<?> observableSource) {
            super(observer, observableSource);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        final void IsEnabledMessageCompanion() {
            this.IsEnabledMessageCompanion.onComplete();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        final void ColorUtils() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.IsEnabledMessageCompanion.onNext(andSet);
            }
        }
    }

    static final class SampleMainEmitLast<T> extends SampleMainObserver<T> {
        final AtomicInteger ColorUtilsCompanion;
        volatile boolean IsEnabledMessage;

        SampleMainEmitLast(Observer<? super T> observer, ObservableSource<?> observableSource) {
            super(observer, observableSource);
            this.ColorUtilsCompanion = new AtomicInteger();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        final void IsEnabledMessageCompanion() {
            this.IsEnabledMessage = true;
            if (this.ColorUtilsCompanion.getAndIncrement() == 0) {
                T andSet = getAndSet(null);
                if (andSet != null) {
                    this.IsEnabledMessageCompanion.onNext(andSet);
                }
                this.IsEnabledMessageCompanion.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        final void ColorUtils() {
            if (this.ColorUtilsCompanion.getAndIncrement() == 0) {
                do {
                    boolean z = this.IsEnabledMessage;
                    T andSet = getAndSet(null);
                    if (andSet != null) {
                        this.IsEnabledMessageCompanion.onNext(andSet);
                    }
                    if (z) {
                        this.IsEnabledMessageCompanion.onComplete();
                        return;
                    }
                } while (this.ColorUtilsCompanion.decrementAndGet() != 0);
            }
        }
    }
}
