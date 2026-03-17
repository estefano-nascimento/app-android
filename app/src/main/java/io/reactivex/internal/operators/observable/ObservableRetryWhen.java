package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.SerializedSubject;
import io.reactivex.subjects.Subject;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableRetryWhen<T> extends AbstractObservableWithUpstream<T, T> {
    final Function<? super Observable<Throwable>, ? extends ObservableSource<?>> ColorUtils;

    public ObservableRetryWhen(ObservableSource<T> observableSource, Function<? super Observable<Throwable>, ? extends ObservableSource<?>> function) {
        super(observableSource);
        this.ColorUtils = function;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        SerializedSubject serializedSubject = new SerializedSubject(PublishSubject.IsEnabledMessage());
        try {
            ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.ColorUtils.apply(serializedSubject), "The handler returned a null ObservableSource");
            RepeatWhenObserver repeatWhenObserver = new RepeatWhenObserver(observer, serializedSubject, this.FlutterError);
            observer.onSubscribe(repeatWhenObserver);
            observableSource.subscribe(repeatWhenObserver.IsEnabledMessageCompanion);
            repeatWhenObserver.IsEnabledMessage();
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptyDisposable.ColorUtilsCompanion(th, observer);
        }
    }

    static final class RepeatWhenObserver<T> extends AtomicInteger implements Observer<T>, Disposable {
        final Subject<Throwable> ColorUtils;
        final Observer<? super T> ColorUtilsCompanion;
        volatile boolean IsEnabledMessage;
        final ObservableSource<T> Messages_gKt;
        final AtomicInteger ToggleMessage = new AtomicInteger();
        final AtomicThrowable FlutterError = new AtomicThrowable();
        final RepeatWhenObserver<T>.InnerRepeatObserver IsEnabledMessageCompanion = new InnerRepeatObserver();
        final AtomicReference<Disposable> WakelockPlusApiCompanion = new AtomicReference<>();

        RepeatWhenObserver(Observer<? super T> observer, Subject<Throwable> subject, ObservableSource<T> observableSource) {
            this.ColorUtilsCompanion = observer;
            this.ColorUtils = subject;
            this.Messages_gKt = observableSource;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanion, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            HalfSerializer.ColorUtilsCompanion(this.ColorUtilsCompanion, t, this, this.FlutterError);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            DisposableHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanion, null);
            this.IsEnabledMessage = false;
            this.ColorUtils.onNext(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
            HalfSerializer.ColorUtilsCompanion(this.ColorUtilsCompanion, this, this.FlutterError);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(this.WakelockPlusApiCompanion.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCompanion);
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
        }

        final void IsEnabledMessage() {
            if (this.ToggleMessage.getAndIncrement() == 0) {
                while (!isDisposed()) {
                    if (!this.IsEnabledMessage) {
                        this.IsEnabledMessage = true;
                        this.Messages_gKt.subscribe(this);
                    }
                    if (this.ToggleMessage.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        final class InnerRepeatObserver extends AtomicReference<Disposable> implements Observer<Object> {
            InnerRepeatObserver() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                RepeatWhenObserver repeatWhenObserver = RepeatWhenObserver.this;
                DisposableHelper.IsEnabledMessage(repeatWhenObserver.WakelockPlusApiCompanion);
                HalfSerializer.IsEnabledMessageCompanion(repeatWhenObserver.ColorUtilsCompanion, th, repeatWhenObserver, repeatWhenObserver.FlutterError);
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                RepeatWhenObserver repeatWhenObserver = RepeatWhenObserver.this;
                DisposableHelper.IsEnabledMessage(repeatWhenObserver.WakelockPlusApiCompanion);
                HalfSerializer.ColorUtilsCompanion(repeatWhenObserver.ColorUtilsCompanion, repeatWhenObserver, repeatWhenObserver.FlutterError);
            }

            @Override // io.reactivex.Observer
            public final void onNext(Object obj) {
                RepeatWhenObserver.this.IsEnabledMessage();
            }
        }
    }
}
