package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.observers.InnerQueuedObserver;
import io.reactivex.internal.observers.InnerQueuedObserverSupport;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableConcatMapEager<T, R> extends AbstractObservableWithUpstream<T, R> {
    final int ColorUtils;
    final ErrorMode ColorUtilsCompanion;
    final int IsEnabledMessage;
    final Function<? super T, ? extends ObservableSource<? extends R>> IsEnabledMessageCompanion;

    public ObservableConcatMapEager(ObservableSource<T> observableSource, Function<? super T, ? extends ObservableSource<? extends R>> function, ErrorMode errorMode, int i, int i2) {
        super(observableSource);
        this.IsEnabledMessageCompanion = function;
        this.ColorUtilsCompanion = errorMode;
        this.IsEnabledMessage = i;
        this.ColorUtils = i2;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        this.FlutterError.subscribe(new ConcatMapEagerMainObserver(observer, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion));
    }

    static final class ConcatMapEagerMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable, InnerQueuedObserverSupport<R> {
        int ArtificialStackFrames;
        int ColorUtils;
        volatile boolean ColorUtilsCompanion;
        volatile boolean FlutterError;
        InnerQueuedObserver<R> IsEnabledMessage;
        final Observer<? super R> IsEnabledMessageCompanion;
        final Function<? super T, ? extends ObservableSource<? extends R>> ToggleMessage;
        final int WakelockPlusApi;
        SimpleQueue<T> WakelockPlusApiCodec;
        final ErrorMode WakelockPlusApiCompanion;
        final int WakelockPlusApiCompanionExternalSyntheticLambda0;
        Disposable WakelockPlusApiCompanioncodec2;
        final AtomicThrowable ToggleMessageCompanion = new AtomicThrowable();
        final ArrayDeque<InnerQueuedObserver<R>> Messages_gKt = new ArrayDeque<>();

        ConcatMapEagerMainObserver(Observer<? super R> observer, Function<? super T, ? extends ObservableSource<? extends R>> function, int i, int i2, ErrorMode errorMode) {
            this.IsEnabledMessageCompanion = observer;
            this.ToggleMessage = function;
            this.WakelockPlusApi = i;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i2;
            this.WakelockPlusApiCompanion = errorMode;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApiCompanioncodec2, disposable)) {
                this.WakelockPlusApiCompanioncodec2 = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int iColorUtilsCompanion = queueDisposable.ColorUtilsCompanion(3);
                    if (iColorUtilsCompanion == 1) {
                        this.ArtificialStackFrames = iColorUtilsCompanion;
                        this.WakelockPlusApiCodec = queueDisposable;
                        this.FlutterError = true;
                        this.IsEnabledMessageCompanion.onSubscribe(this);
                        IsEnabledMessage();
                        return;
                    }
                    if (iColorUtilsCompanion == 2) {
                        this.ArtificialStackFrames = iColorUtilsCompanion;
                        this.WakelockPlusApiCodec = queueDisposable;
                        this.IsEnabledMessageCompanion.onSubscribe(this);
                        return;
                    }
                }
                this.WakelockPlusApiCodec = new SpscLinkedArrayQueue(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ArtificialStackFrames == 0) {
                this.WakelockPlusApiCodec.offer(t);
            }
            IsEnabledMessage();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.FlutterError = true;
            IsEnabledMessage();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            this.WakelockPlusApiCompanioncodec2.dispose();
            if (getAndIncrement() == 0) {
                do {
                    this.WakelockPlusApiCodec.clear();
                    ColorUtilsCompanion();
                } while (decrementAndGet() != 0);
            }
        }

        private void ColorUtilsCompanion() {
            InnerQueuedObserver<R> innerQueuedObserver = this.IsEnabledMessage;
            if (innerQueuedObserver != null) {
                innerQueuedObserver.dispose();
            }
            while (true) {
                InnerQueuedObserver<R> innerQueuedObserverPoll = this.Messages_gKt.poll();
                if (innerQueuedObserverPoll == null) {
                    return;
                } else {
                    innerQueuedObserverPoll.dispose();
                }
            }
        }

        @Override // io.reactivex.internal.observers.InnerQueuedObserverSupport
        public final void IsEnabledMessage() {
            R rPoll;
            boolean z;
            if (getAndIncrement() != 0) {
                return;
            }
            SimpleQueue<T> simpleQueue = this.WakelockPlusApiCodec;
            ArrayDeque<InnerQueuedObserver<R>> arrayDeque = this.Messages_gKt;
            Observer<? super R> observer = this.IsEnabledMessageCompanion;
            ErrorMode errorMode = this.WakelockPlusApiCompanion;
            int iAddAndGet = 1;
            while (true) {
                int i = this.ColorUtils;
                while (i != this.WakelockPlusApi) {
                    if (this.ColorUtilsCompanion) {
                        simpleQueue.clear();
                        ColorUtilsCompanion();
                        return;
                    }
                    if (errorMode == ErrorMode.IMMEDIATE && this.ToggleMessageCompanion.get() != null) {
                        simpleQueue.clear();
                        ColorUtilsCompanion();
                        observer.onError(ExceptionHelper.ColorUtils(this.ToggleMessageCompanion));
                        return;
                    }
                    try {
                        T tPoll = simpleQueue.poll();
                        if (tPoll == null) {
                            break;
                        }
                        ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.ToggleMessage.apply(tPoll), "The mapper returned a null ObservableSource");
                        InnerQueuedObserver<R> innerQueuedObserver = new InnerQueuedObserver<>(this, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                        arrayDeque.offer(innerQueuedObserver);
                        observableSource.subscribe(innerQueuedObserver);
                        i++;
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        this.WakelockPlusApiCompanioncodec2.dispose();
                        simpleQueue.clear();
                        ColorUtilsCompanion();
                        ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessageCompanion, th);
                        observer.onError(ExceptionHelper.ColorUtils(this.ToggleMessageCompanion));
                        return;
                    }
                }
                this.ColorUtils = i;
                if (this.ColorUtilsCompanion) {
                    simpleQueue.clear();
                    ColorUtilsCompanion();
                    return;
                }
                if (errorMode == ErrorMode.IMMEDIATE && this.ToggleMessageCompanion.get() != null) {
                    simpleQueue.clear();
                    ColorUtilsCompanion();
                    observer.onError(ExceptionHelper.ColorUtils(this.ToggleMessageCompanion));
                    return;
                }
                InnerQueuedObserver<R> innerQueuedObserver2 = this.IsEnabledMessage;
                if (innerQueuedObserver2 == null) {
                    if (errorMode == ErrorMode.BOUNDARY && this.ToggleMessageCompanion.get() != null) {
                        simpleQueue.clear();
                        ColorUtilsCompanion();
                        observer.onError(ExceptionHelper.ColorUtils(this.ToggleMessageCompanion));
                        return;
                    }
                    boolean z2 = this.FlutterError;
                    InnerQueuedObserver<R> innerQueuedObserverPoll = arrayDeque.poll();
                    boolean z3 = innerQueuedObserverPoll == null;
                    if (z2 && z3) {
                        if (this.ToggleMessageCompanion.get() != null) {
                            simpleQueue.clear();
                            ColorUtilsCompanion();
                            observer.onError(ExceptionHelper.ColorUtils(this.ToggleMessageCompanion));
                            return;
                        }
                        observer.onComplete();
                        return;
                    }
                    if (!z3) {
                        this.IsEnabledMessage = innerQueuedObserverPoll;
                    }
                    innerQueuedObserver2 = innerQueuedObserverPoll;
                }
                if (innerQueuedObserver2 != null) {
                    SimpleQueue<R> simpleQueue2 = innerQueuedObserver2.IsEnabledMessage;
                    while (!this.ColorUtilsCompanion) {
                        boolean z4 = innerQueuedObserver2.FlutterError;
                        if (errorMode == ErrorMode.IMMEDIATE && this.ToggleMessageCompanion.get() != null) {
                            simpleQueue.clear();
                            ColorUtilsCompanion();
                            observer.onError(ExceptionHelper.ColorUtils(this.ToggleMessageCompanion));
                            return;
                        }
                        try {
                            rPoll = simpleQueue2.poll();
                            z = rPoll == null;
                        } catch (Throwable th2) {
                            Exceptions.ColorUtils(th2);
                            ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessageCompanion, th2);
                            this.IsEnabledMessage = null;
                            this.ColorUtils--;
                        }
                        if (z4 && z) {
                            this.IsEnabledMessage = null;
                            this.ColorUtils--;
                        } else if (!z) {
                            observer.onNext(rPoll);
                        }
                    }
                    simpleQueue.clear();
                    ColorUtilsCompanion();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.observers.InnerQueuedObserverSupport
        public final void IsEnabledMessageCompanion(InnerQueuedObserver<R> innerQueuedObserver) {
            innerQueuedObserver.FlutterError = true;
            IsEnabledMessage();
        }

        @Override // io.reactivex.internal.observers.InnerQueuedObserverSupport
        public final void ColorUtilsCompanion(InnerQueuedObserver<R> innerQueuedObserver, Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessageCompanion, th)) {
                if (this.WakelockPlusApiCompanion == ErrorMode.IMMEDIATE) {
                    this.WakelockPlusApiCompanioncodec2.dispose();
                }
                innerQueuedObserver.FlutterError = true;
                IsEnabledMessage();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.internal.observers.InnerQueuedObserverSupport
        public final void IsEnabledMessageCompanion(InnerQueuedObserver<R> innerQueuedObserver, R r) {
            innerQueuedObserver.IsEnabledMessage.offer(r);
            IsEnabledMessage();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessageCompanion, th)) {
                this.FlutterError = true;
                IsEnabledMessage();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion;
        }
    }
}
