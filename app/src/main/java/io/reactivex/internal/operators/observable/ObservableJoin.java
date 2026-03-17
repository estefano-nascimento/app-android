package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.ObservableGroupJoin;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractObservableWithUpstream<TLeft, R> {
    final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> ColorUtils;
    final ObservableSource<? extends TRight> ColorUtilsCompanion;
    final Function<? super TRight, ? extends ObservableSource<TRightEnd>> IsEnabledMessage;
    final BiFunction<? super TLeft, ? super TRight, ? extends R> IsEnabledMessageCompanion;

    public ObservableJoin(ObservableSource<TLeft> observableSource, ObservableSource<? extends TRight> observableSource2, Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> function, Function<? super TRight, ? extends ObservableSource<TRightEnd>> function2, BiFunction<? super TLeft, ? super TRight, ? extends R> biFunction) {
        super(observableSource);
        this.ColorUtilsCompanion = observableSource2;
        this.ColorUtils = function;
        this.IsEnabledMessage = function2;
        this.IsEnabledMessageCompanion = biFunction;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        JoinDisposable joinDisposable = new JoinDisposable(observer, this.ColorUtils, this.IsEnabledMessage, this.IsEnabledMessageCompanion);
        observer.onSubscribe(joinDisposable);
        ObservableGroupJoin.LeftRightObserver leftRightObserver = new ObservableGroupJoin.LeftRightObserver(joinDisposable, true);
        joinDisposable.Messages_gKt.ColorUtilsCompanion(leftRightObserver);
        ObservableGroupJoin.LeftRightObserver leftRightObserver2 = new ObservableGroupJoin.LeftRightObserver(joinDisposable, false);
        joinDisposable.Messages_gKt.ColorUtilsCompanion(leftRightObserver2);
        this.FlutterError.subscribe(leftRightObserver);
        this.ColorUtilsCompanion.subscribe(leftRightObserver2);
    }

    static final class JoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Disposable, ObservableGroupJoin.JoinSupport {
        int CoroutineDebuggingKt;
        final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> ToggleMessageCompanion;
        volatile boolean WakelockPlusApi;
        final BiFunction<? super TLeft, ? super TRight, ? extends R> WakelockPlusApiCodec;
        final Observer<? super R> WakelockPlusApiCompanion;
        int WakelockPlusApiCompanionExternalSyntheticLambda0;
        final Function<? super TRight, ? extends ObservableSource<TRightEnd>> WakelockPlusApiCompanionExternalSyntheticLambda1;
        static final Integer ColorUtilsCompanion = 1;
        static final Integer IsEnabledMessageCompanion = 2;
        static final Integer FlutterError = 3;
        static final Integer ColorUtils = 4;
        final CompositeDisposable Messages_gKt = new CompositeDisposable();
        final SpscLinkedArrayQueue<Object> ArtificialStackFrames = new SpscLinkedArrayQueue<>(Observable.bufferSize());
        final Map<Integer, TLeft> WakelockPlusApiCompanioncodec2 = new LinkedHashMap();
        final Map<Integer, TRight> _CREATION = new LinkedHashMap();
        final AtomicReference<Throwable> ToggleMessage = new AtomicReference<>();
        final AtomicInteger IsEnabledMessage = new AtomicInteger(2);

        JoinDisposable(Observer<? super R> observer, Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> function, Function<? super TRight, ? extends ObservableSource<TRightEnd>> function2, BiFunction<? super TLeft, ? super TRight, ? extends R> biFunction) {
            this.WakelockPlusApiCompanion = observer;
            this.ToggleMessageCompanion = function;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = function2;
            this.WakelockPlusApiCodec = biFunction;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.WakelockPlusApi) {
                return;
            }
            this.WakelockPlusApi = true;
            this.Messages_gKt.dispose();
            if (getAndIncrement() == 0) {
                this.ArtificialStackFrames.clear();
            }
        }

        private void ColorUtilsCompanion(Observer<?> observer) {
            Throwable thColorUtils = ExceptionHelper.ColorUtils(this.ToggleMessage);
            this.WakelockPlusApiCompanioncodec2.clear();
            this._CREATION.clear();
            observer.onError(thColorUtils);
        }

        private void FlutterError() {
            if (getAndIncrement() != 0) {
                return;
            }
            SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.ArtificialStackFrames;
            Observer<? super R> observer = this.WakelockPlusApiCompanion;
            int iAddAndGet = 1;
            while (!this.WakelockPlusApi) {
                if (this.ToggleMessage.get() != null) {
                    spscLinkedArrayQueue.clear();
                    this.Messages_gKt.dispose();
                    ColorUtilsCompanion(observer);
                    return;
                }
                boolean z = this.IsEnabledMessage.get() == 0;
                Integer num = (Integer) spscLinkedArrayQueue.poll();
                boolean z2 = num == null;
                if (z && z2) {
                    this.WakelockPlusApiCompanioncodec2.clear();
                    this._CREATION.clear();
                    this.Messages_gKt.dispose();
                    observer.onComplete();
                    return;
                }
                if (!z2) {
                    Object objPoll = spscLinkedArrayQueue.poll();
                    if (num == ColorUtilsCompanion) {
                        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i + 1;
                        this.WakelockPlusApiCompanioncodec2.put(Integer.valueOf(i), (TLeft) objPoll);
                        try {
                            ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.ToggleMessageCompanion.apply(objPoll), "The leftEnd returned a null ObservableSource");
                            ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver = new ObservableGroupJoin.LeftRightEndObserver(this, true, i);
                            this.Messages_gKt.ColorUtilsCompanion(leftRightEndObserver);
                            observableSource.subscribe(leftRightEndObserver);
                            if (this.ToggleMessage.get() != null) {
                                spscLinkedArrayQueue.clear();
                                this.Messages_gKt.dispose();
                                ColorUtilsCompanion(observer);
                                return;
                            }
                            Iterator<TRight> it = this._CREATION.values().iterator();
                            while (it.hasNext()) {
                                try {
                                    observer.onNext((Object) ObjectHelper.ColorUtils(this.WakelockPlusApiCodec.apply(objPoll, it.next()), "The resultSelector returned a null value"));
                                } catch (Throwable th) {
                                    Exceptions.ColorUtils(th);
                                    ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessage, th);
                                    spscLinkedArrayQueue.clear();
                                    this.Messages_gKt.dispose();
                                    ColorUtilsCompanion(observer);
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            Exceptions.ColorUtils(th2);
                            ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessage, th2);
                            spscLinkedArrayQueue.clear();
                            this.Messages_gKt.dispose();
                            ColorUtilsCompanion(observer);
                            return;
                        }
                    } else if (num == IsEnabledMessageCompanion) {
                        int i2 = this.CoroutineDebuggingKt;
                        this.CoroutineDebuggingKt = i2 + 1;
                        this._CREATION.put(Integer.valueOf(i2), (TRight) objPoll);
                        try {
                            ObservableSource observableSource2 = (ObservableSource) ObjectHelper.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda1.apply(objPoll), "The rightEnd returned a null ObservableSource");
                            ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver2 = new ObservableGroupJoin.LeftRightEndObserver(this, false, i2);
                            this.Messages_gKt.ColorUtilsCompanion(leftRightEndObserver2);
                            observableSource2.subscribe(leftRightEndObserver2);
                            if (this.ToggleMessage.get() != null) {
                                spscLinkedArrayQueue.clear();
                                this.Messages_gKt.dispose();
                                ColorUtilsCompanion(observer);
                                return;
                            }
                            Iterator<TLeft> it2 = this.WakelockPlusApiCompanioncodec2.values().iterator();
                            while (it2.hasNext()) {
                                try {
                                    observer.onNext((Object) ObjectHelper.ColorUtils(this.WakelockPlusApiCodec.apply(it2.next(), objPoll), "The resultSelector returned a null value"));
                                } catch (Throwable th3) {
                                    Exceptions.ColorUtils(th3);
                                    ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessage, th3);
                                    spscLinkedArrayQueue.clear();
                                    this.Messages_gKt.dispose();
                                    ColorUtilsCompanion(observer);
                                    return;
                                }
                            }
                        } catch (Throwable th4) {
                            Exceptions.ColorUtils(th4);
                            ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessage, th4);
                            spscLinkedArrayQueue.clear();
                            this.Messages_gKt.dispose();
                            ColorUtilsCompanion(observer);
                            return;
                        }
                    } else if (num == FlutterError) {
                        ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver3 = (ObservableGroupJoin.LeftRightEndObserver) objPoll;
                        this.WakelockPlusApiCompanioncodec2.remove(Integer.valueOf(leftRightEndObserver3.IsEnabledMessage));
                        if (this.Messages_gKt.IsEnabledMessageCompanion(leftRightEndObserver3)) {
                            leftRightEndObserver3.dispose();
                        }
                    } else {
                        ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver4 = (ObservableGroupJoin.LeftRightEndObserver) objPoll;
                        this._CREATION.remove(Integer.valueOf(leftRightEndObserver4.IsEnabledMessage));
                        if (this.Messages_gKt.IsEnabledMessageCompanion(leftRightEndObserver4)) {
                            leftRightEndObserver4.dispose();
                        }
                    }
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            spscLinkedArrayQueue.clear();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        public final void ColorUtils(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessage, th)) {
                this.IsEnabledMessage.decrementAndGet();
                FlutterError();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        public final void IsEnabledMessage(ObservableGroupJoin.LeftRightObserver leftRightObserver) {
            this.Messages_gKt.IsEnabledMessageCompanion(leftRightObserver);
            this.IsEnabledMessage.decrementAndGet();
            FlutterError();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        public final void ColorUtils(boolean z, Object obj) {
            synchronized (this) {
                this.ArtificialStackFrames.IsEnabledMessage(z ? ColorUtilsCompanion : IsEnabledMessageCompanion, obj);
            }
            FlutterError();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        public final void FlutterError(boolean z, ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver) {
            synchronized (this) {
                this.ArtificialStackFrames.IsEnabledMessage(z ? FlutterError : ColorUtils, leftRightEndObserver);
            }
            FlutterError();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        public final void FlutterError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessage, th)) {
                FlutterError();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.WakelockPlusApi;
        }
    }
}
