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
public final class ObservableRepeatWhen<T> extends AbstractObservableWithUpstream<T, T> {
    final Function<? super Observable<Object>, ? extends ObservableSource<?>> IsEnabledMessage;

    public ObservableRepeatWhen(ObservableSource<T> observableSource, Function<? super Observable<Object>, ? extends ObservableSource<?>> function) {
        super(observableSource);
        this.IsEnabledMessage = function;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        SerializedSubject serializedSubject = new SerializedSubject(PublishSubject.IsEnabledMessage());
        try {
            ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.IsEnabledMessage.apply(serializedSubject), "The handler returned a null ObservableSource");
            RepeatWhenObserver repeatWhenObserver = new RepeatWhenObserver(observer, serializedSubject, this.FlutterError);
            observer.onSubscribe(repeatWhenObserver);
            observableSource.subscribe(repeatWhenObserver.FlutterError);
            repeatWhenObserver.FlutterError();
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptyDisposable.ColorUtilsCompanion(th, observer);
        }
    }

    static final class RepeatWhenObserver<T> extends AtomicInteger implements Observer<T>, Disposable {
        volatile boolean ColorUtils;
        final Observer<? super T> ColorUtilsCompanion;
        final Subject<Object> IsEnabledMessageCompanion;
        final ObservableSource<T> ToggleMessage;
        final AtomicInteger ToggleMessageCompanion = new AtomicInteger();
        final AtomicThrowable IsEnabledMessage = new AtomicThrowable();
        final RepeatWhenObserver<T>.InnerRepeatObserver FlutterError = new InnerRepeatObserver();
        final AtomicReference<Disposable> Messages_gKt = new AtomicReference<>();

        RepeatWhenObserver(Observer<? super T> observer, Subject<Object> subject, ObservableSource<T> observableSource) {
            this.ColorUtilsCompanion = observer;
            this.IsEnabledMessageCompanion = subject;
            this.ToggleMessage = observableSource;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this.Messages_gKt, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            HalfSerializer.ColorUtilsCompanion(this.ColorUtilsCompanion, t, this, this.IsEnabledMessage);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            DisposableHelper.IsEnabledMessage(this.FlutterError);
            HalfSerializer.IsEnabledMessageCompanion(this.ColorUtilsCompanion, th, this, this.IsEnabledMessage);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            DisposableHelper.ColorUtilsCompanion(this.Messages_gKt, null);
            this.ColorUtils = false;
            this.IsEnabledMessageCompanion.onNext(0);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(this.Messages_gKt.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this.Messages_gKt);
            DisposableHelper.IsEnabledMessage(this.FlutterError);
        }

        final void FlutterError() {
            if (this.ToggleMessageCompanion.getAndIncrement() == 0) {
                while (!isDisposed()) {
                    if (!this.ColorUtils) {
                        this.ColorUtils = true;
                        this.ToggleMessage.subscribe(this);
                    }
                    if (this.ToggleMessageCompanion.decrementAndGet() == 0) {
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
                DisposableHelper.IsEnabledMessage(repeatWhenObserver.Messages_gKt);
                HalfSerializer.IsEnabledMessageCompanion(repeatWhenObserver.ColorUtilsCompanion, th, repeatWhenObserver, repeatWhenObserver.IsEnabledMessage);
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                RepeatWhenObserver repeatWhenObserver = RepeatWhenObserver.this;
                DisposableHelper.IsEnabledMessage(repeatWhenObserver.Messages_gKt);
                HalfSerializer.ColorUtilsCompanion(repeatWhenObserver.ColorUtilsCompanion, repeatWhenObserver, repeatWhenObserver.IsEnabledMessage);
            }

            @Override // io.reactivex.Observer
            public final void onNext(Object obj) {
                RepeatWhenObserver.this.FlutterError();
            }
        }
    }
}
