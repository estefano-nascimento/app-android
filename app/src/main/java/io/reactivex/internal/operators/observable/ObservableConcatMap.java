package io.reactivex.internal.operators.observable;

import defpackage.ColorUtils;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableConcatMap<T, U> extends AbstractObservableWithUpstream<T, U> {
    final ErrorMode ColorUtilsCompanion;
    final int IsEnabledMessage;
    final Function<? super T, ? extends ObservableSource<? extends U>> IsEnabledMessageCompanion;

    public ObservableConcatMap(ObservableSource<T> observableSource, Function<? super T, ? extends ObservableSource<? extends U>> function, int i, ErrorMode errorMode) {
        super(observableSource);
        this.IsEnabledMessageCompanion = function;
        this.ColorUtilsCompanion = errorMode;
        this.IsEnabledMessage = Math.max(8, i);
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super U> observer) {
        if (ObservableScalarXMap.ColorUtilsCompanion(this.FlutterError, observer, this.IsEnabledMessageCompanion)) {
            return;
        }
        if (this.ColorUtilsCompanion == ErrorMode.IMMEDIATE) {
            this.FlutterError.subscribe(new SourceObserver(new SerializedObserver(observer), this.IsEnabledMessageCompanion, this.IsEnabledMessage));
        } else {
            this.FlutterError.subscribe(new ConcatMapDelayErrorObserver(observer, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.ColorUtilsCompanion == ErrorMode.END));
        }
    }

    static final class SourceObserver<T, U> extends AtomicInteger implements Observer<T>, Disposable {
        final int ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final Observer<? super U> FlutterError;
        volatile boolean IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        Disposable Messages_gKt;
        final Function<? super T, ? extends ObservableSource<? extends U>> ToggleMessage;
        final InnerObserver<U> ToggleMessageCompanion;
        SimpleQueue<T> WakelockPlusApi;
        int WakelockPlusApiCompanion;

        SourceObserver(Observer<? super U> observer, Function<? super T, ? extends ObservableSource<? extends U>> function, int i) {
            this.FlutterError = observer;
            this.ToggleMessage = function;
            this.ColorUtils = i;
            this.ToggleMessageCompanion = new InnerObserver<>(observer, this);
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.Messages_gKt, disposable)) {
                this.Messages_gKt = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int iColorUtilsCompanion = queueDisposable.ColorUtilsCompanion(3);
                    if (iColorUtilsCompanion == 1) {
                        this.WakelockPlusApiCompanion = iColorUtilsCompanion;
                        this.WakelockPlusApi = queueDisposable;
                        this.ColorUtilsCompanion = true;
                        this.FlutterError.onSubscribe(this);
                        ColorUtilsCompanion();
                        return;
                    }
                    if (iColorUtilsCompanion == 2) {
                        this.WakelockPlusApiCompanion = iColorUtilsCompanion;
                        this.WakelockPlusApi = queueDisposable;
                        this.FlutterError.onSubscribe(this);
                        return;
                    }
                }
                this.WakelockPlusApi = new SpscLinkedArrayQueue(this.ColorUtils);
                this.FlutterError.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            if (this.WakelockPlusApiCompanion == 0) {
                this.WakelockPlusApi.offer(t);
            }
            ColorUtilsCompanion();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.ColorUtilsCompanion = true;
            dispose();
            this.FlutterError.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            ColorUtilsCompanion();
        }

        final void ColorUtilsCompanion() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!this.IsEnabledMessageCompanion) {
                if (!this.IsEnabledMessage) {
                    boolean z = this.ColorUtilsCompanion;
                    try {
                        T tPoll = this.WakelockPlusApi.poll();
                        boolean z2 = tPoll == null;
                        if (z && z2) {
                            this.IsEnabledMessageCompanion = true;
                            this.FlutterError.onComplete();
                            return;
                        } else if (!z2) {
                            try {
                                ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.ToggleMessage.apply(tPoll), "The mapper returned a null ObservableSource");
                                this.IsEnabledMessage = true;
                                observableSource.subscribe(this.ToggleMessageCompanion);
                            } catch (Throwable th) {
                                Exceptions.ColorUtils(th);
                                dispose();
                                this.WakelockPlusApi.clear();
                                this.FlutterError.onError(th);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        Exceptions.ColorUtils(th2);
                        dispose();
                        this.WakelockPlusApi.clear();
                        this.FlutterError.onError(th2);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.WakelockPlusApi.clear();
        }

        static final class InnerObserver<U> extends AtomicReference<Disposable> implements Observer<U> {
            final SourceObserver<?, ?> IsEnabledMessage;
            final Observer<? super U> IsEnabledMessageCompanion;

            InnerObserver(Observer<? super U> observer, SourceObserver<?, ?> sourceObserver) {
                this.IsEnabledMessageCompanion = observer;
                this.IsEnabledMessage = sourceObserver;
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.ColorUtilsCompanion(this, disposable);
            }

            @Override // io.reactivex.Observer
            public final void onNext(U u) {
                this.IsEnabledMessageCompanion.onNext(u);
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                this.IsEnabledMessage.dispose();
                this.IsEnabledMessageCompanion.onError(th);
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                SourceObserver<?, ?> sourceObserver = this.IsEnabledMessage;
                sourceObserver.IsEnabledMessage = false;
                sourceObserver.ColorUtilsCompanion();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessageCompanion = true;
            DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion);
            this.Messages_gKt.dispose();
            if (getAndIncrement() == 0) {
                this.WakelockPlusApi.clear();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion;
        }
    }

    static final class ConcatMapDelayErrorObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
        volatile boolean ColorUtils;
        final Observer<? super R> ColorUtilsCompanion;
        volatile boolean FlutterError;
        final int IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        int Messages_gKt;
        final Function<? super T, ? extends ObservableSource<? extends R>> ToggleMessage;
        SimpleQueue<T> ToggleMessageCompanion;
        final DelayErrorInnerObserver<R> WakelockPlusApi;
        Disposable WakelockPlusApiCodec;
        final AtomicThrowable WakelockPlusApiCompanion = new AtomicThrowable();
        final boolean WakelockPlusApiCompanionExternalSyntheticLambda0;

        ConcatMapDelayErrorObserver(Observer<? super R> observer, Function<? super T, ? extends ObservableSource<? extends R>> function, int i, boolean z) {
            this.ColorUtilsCompanion = observer;
            this.ToggleMessage = function;
            this.IsEnabledMessage = i;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = z;
            this.WakelockPlusApi = new DelayErrorInnerObserver<>(observer, this);
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApiCodec, disposable)) {
                this.WakelockPlusApiCodec = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int iColorUtilsCompanion = queueDisposable.ColorUtilsCompanion(3);
                    if (iColorUtilsCompanion == 1) {
                        this.Messages_gKt = iColorUtilsCompanion;
                        this.ToggleMessageCompanion = queueDisposable;
                        this.FlutterError = true;
                        this.ColorUtilsCompanion.onSubscribe(this);
                        IsEnabledMessageCompanion();
                        return;
                    }
                    if (iColorUtilsCompanion == 2) {
                        this.Messages_gKt = iColorUtilsCompanion;
                        this.ToggleMessageCompanion = queueDisposable;
                        this.ColorUtilsCompanion.onSubscribe(this);
                        return;
                    }
                }
                this.ToggleMessageCompanion = new SpscLinkedArrayQueue(this.IsEnabledMessage);
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.Messages_gKt == 0) {
                this.ToggleMessageCompanion.offer(t);
            }
            IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.FlutterError = true;
            IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils = true;
            this.WakelockPlusApiCodec.dispose();
            DisposableHelper.IsEnabledMessage(this.WakelockPlusApi);
        }

        final void IsEnabledMessageCompanion() {
            if (getAndIncrement() != 0) {
                return;
            }
            Observer<? super R> observer = this.ColorUtilsCompanion;
            SimpleQueue<T> simpleQueue = this.ToggleMessageCompanion;
            AtomicThrowable atomicThrowable = this.WakelockPlusApiCompanion;
            while (true) {
                if (!this.IsEnabledMessageCompanion) {
                    if (this.ColorUtils) {
                        simpleQueue.clear();
                        return;
                    }
                    if (!this.WakelockPlusApiCompanionExternalSyntheticLambda0 && atomicThrowable.get() != null) {
                        simpleQueue.clear();
                        this.ColorUtils = true;
                        observer.onError(ExceptionHelper.ColorUtils(atomicThrowable));
                        return;
                    }
                    boolean z = this.FlutterError;
                    try {
                        T tPoll = simpleQueue.poll();
                        boolean z2 = tPoll == null;
                        if (z && z2) {
                            this.ColorUtils = true;
                            Throwable thColorUtils = ExceptionHelper.ColorUtils(atomicThrowable);
                            if (thColorUtils != null) {
                                observer.onError(thColorUtils);
                                return;
                            } else {
                                observer.onComplete();
                                return;
                            }
                        }
                        if (!z2) {
                            try {
                                ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.ToggleMessage.apply(tPoll), "The mapper returned a null ObservableSource");
                                if (observableSource instanceof Callable) {
                                    try {
                                        ColorUtils colorUtils = (Object) ((Callable) observableSource).call();
                                        if (colorUtils != null && !this.ColorUtils) {
                                            observer.onNext(colorUtils);
                                        }
                                    } catch (Throwable th) {
                                        Exceptions.ColorUtils(th);
                                        ExceptionHelper.IsEnabledMessageCompanion(atomicThrowable, th);
                                    }
                                } else {
                                    this.IsEnabledMessageCompanion = true;
                                    observableSource.subscribe(this.WakelockPlusApi);
                                }
                            } catch (Throwable th2) {
                                Exceptions.ColorUtils(th2);
                                this.ColorUtils = true;
                                this.WakelockPlusApiCodec.dispose();
                                simpleQueue.clear();
                                ExceptionHelper.IsEnabledMessageCompanion(atomicThrowable, th2);
                                observer.onError(ExceptionHelper.ColorUtils(atomicThrowable));
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        Exceptions.ColorUtils(th3);
                        this.ColorUtils = true;
                        this.WakelockPlusApiCodec.dispose();
                        ExceptionHelper.IsEnabledMessageCompanion(atomicThrowable, th3);
                        observer.onError(ExceptionHelper.ColorUtils(atomicThrowable));
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        static final class DelayErrorInnerObserver<R> extends AtomicReference<Disposable> implements Observer<R> {
            final Observer<? super R> ColorUtilsCompanion;
            final ConcatMapDelayErrorObserver<?, R> IsEnabledMessage;

            DelayErrorInnerObserver(Observer<? super R> observer, ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver) {
                this.ColorUtilsCompanion = observer;
                this.IsEnabledMessage = concatMapDelayErrorObserver;
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.ColorUtilsCompanion(this, disposable);
            }

            @Override // io.reactivex.Observer
            public final void onNext(R r) {
                this.ColorUtilsCompanion.onNext(r);
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.IsEnabledMessage;
                if (ExceptionHelper.IsEnabledMessageCompanion(concatMapDelayErrorObserver.WakelockPlusApiCompanion, th)) {
                    if (!concatMapDelayErrorObserver.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                        concatMapDelayErrorObserver.WakelockPlusApiCodec.dispose();
                    }
                    concatMapDelayErrorObserver.IsEnabledMessageCompanion = false;
                    concatMapDelayErrorObserver.IsEnabledMessageCompanion();
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.IsEnabledMessage;
                concatMapDelayErrorObserver.IsEnabledMessageCompanion = false;
                concatMapDelayErrorObserver.IsEnabledMessageCompanion();
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, th)) {
                this.FlutterError = true;
                IsEnabledMessageCompanion();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils;
        }
    }
}
