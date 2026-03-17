package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractObservableWithUpstream<TLeft, R> {
    final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> ColorUtils;
    final Function<? super TRight, ? extends ObservableSource<TRightEnd>> ColorUtilsCompanion;
    final BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> IsEnabledMessage;
    final ObservableSource<? extends TRight> IsEnabledMessageCompanion;

    interface JoinSupport {
        void ColorUtils(Throwable th);

        void ColorUtils(boolean z, Object obj);

        void FlutterError(Throwable th);

        void FlutterError(boolean z, LeftRightEndObserver leftRightEndObserver);

        void IsEnabledMessage(LeftRightObserver leftRightObserver);
    }

    public ObservableGroupJoin(ObservableSource<TLeft> observableSource, ObservableSource<? extends TRight> observableSource2, Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> function, Function<? super TRight, ? extends ObservableSource<TRightEnd>> function2, BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> biFunction) {
        super(observableSource);
        this.IsEnabledMessageCompanion = observableSource2;
        this.ColorUtils = function;
        this.ColorUtilsCompanion = function2;
        this.IsEnabledMessage = biFunction;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        GroupJoinDisposable groupJoinDisposable = new GroupJoinDisposable(observer, this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessage);
        observer.onSubscribe(groupJoinDisposable);
        LeftRightObserver leftRightObserver = new LeftRightObserver(groupJoinDisposable, true);
        groupJoinDisposable.ToggleMessageCompanion.ColorUtilsCompanion(leftRightObserver);
        LeftRightObserver leftRightObserver2 = new LeftRightObserver(groupJoinDisposable, false);
        groupJoinDisposable.ToggleMessageCompanion.ColorUtilsCompanion(leftRightObserver2);
        this.FlutterError.subscribe(leftRightObserver);
        this.IsEnabledMessageCompanion.subscribe(leftRightObserver2);
    }

    static final class GroupJoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Disposable, JoinSupport {
        int ICustomTabsCallbackDefault;
        volatile boolean ToggleMessage;
        final Observer<? super R> WakelockPlusApi;
        final BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> WakelockPlusApiCodec;
        final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> WakelockPlusApiCompanion;
        int WakelockPlusApiCompanionExternalSyntheticLambda1;
        final Function<? super TRight, ? extends ObservableSource<TRightEnd>> WakelockPlusApiCompanioncodec2;
        static final Integer IsEnabledMessageCompanion = 1;
        static final Integer ColorUtils = 2;
        static final Integer ColorUtilsCompanion = 3;
        static final Integer FlutterError = 4;
        final CompositeDisposable ToggleMessageCompanion = new CompositeDisposable();
        final SpscLinkedArrayQueue<Object> WakelockPlusApiCompanionExternalSyntheticLambda0 = new SpscLinkedArrayQueue<>(Observable.bufferSize());
        final Map<Integer, UnicastSubject<TRight>> ArtificialStackFrames = new LinkedHashMap();
        final Map<Integer, TRight> _BOUNDARY = new LinkedHashMap();
        final AtomicReference<Throwable> Messages_gKt = new AtomicReference<>();
        final AtomicInteger IsEnabledMessage = new AtomicInteger(2);

        GroupJoinDisposable(Observer<? super R> observer, Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> function, Function<? super TRight, ? extends ObservableSource<TRightEnd>> function2, BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> biFunction) {
            this.WakelockPlusApi = observer;
            this.WakelockPlusApiCompanion = function;
            this.WakelockPlusApiCompanioncodec2 = function2;
            this.WakelockPlusApiCodec = biFunction;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.ToggleMessage) {
                return;
            }
            this.ToggleMessage = true;
            this.ToggleMessageCompanion.dispose();
            if (getAndIncrement() == 0) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.clear();
            }
        }

        private void IsEnabledMessage(Observer<?> observer) {
            Throwable thColorUtils = ExceptionHelper.ColorUtils(this.Messages_gKt);
            Iterator<UnicastSubject<TRight>> it = this.ArtificialStackFrames.values().iterator();
            while (it.hasNext()) {
                it.next().onError(thColorUtils);
            }
            this.ArtificialStackFrames.clear();
            this._BOUNDARY.clear();
            observer.onError(thColorUtils);
        }

        private void FlutterError() {
            if (getAndIncrement() != 0) {
                return;
            }
            SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Observer<? super R> observer = this.WakelockPlusApi;
            int iAddAndGet = 1;
            while (!this.ToggleMessage) {
                if (this.Messages_gKt.get() != null) {
                    spscLinkedArrayQueue.clear();
                    this.ToggleMessageCompanion.dispose();
                    IsEnabledMessage(observer);
                    return;
                }
                boolean z = this.IsEnabledMessage.get() == 0;
                Integer num = (Integer) spscLinkedArrayQueue.poll();
                boolean z2 = num == null;
                if (z && z2) {
                    Iterator<UnicastSubject<TRight>> it = this.ArtificialStackFrames.values().iterator();
                    while (it.hasNext()) {
                        it.next().onComplete();
                    }
                    this.ArtificialStackFrames.clear();
                    this._BOUNDARY.clear();
                    this.ToggleMessageCompanion.dispose();
                    observer.onComplete();
                    return;
                }
                if (!z2) {
                    Object objPoll = spscLinkedArrayQueue.poll();
                    if (num == IsEnabledMessageCompanion) {
                        UnicastSubject unicastSubjectIsEnabledMessageCompanion = UnicastSubject.IsEnabledMessageCompanion();
                        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i + 1;
                        this.ArtificialStackFrames.put(Integer.valueOf(i), (UnicastSubject<TRight>) unicastSubjectIsEnabledMessageCompanion);
                        try {
                            ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.WakelockPlusApiCompanion.apply(objPoll), "The leftEnd returned a null ObservableSource");
                            LeftRightEndObserver leftRightEndObserver = new LeftRightEndObserver(this, true, i);
                            this.ToggleMessageCompanion.ColorUtilsCompanion(leftRightEndObserver);
                            observableSource.subscribe(leftRightEndObserver);
                            if (this.Messages_gKt.get() != null) {
                                spscLinkedArrayQueue.clear();
                                this.ToggleMessageCompanion.dispose();
                                IsEnabledMessage(observer);
                                return;
                            }
                            try {
                                observer.onNext((Object) ObjectHelper.ColorUtils(this.WakelockPlusApiCodec.apply(objPoll, unicastSubjectIsEnabledMessageCompanion), "The resultSelector returned a null value"));
                                Iterator<TRight> it2 = this._BOUNDARY.values().iterator();
                                while (it2.hasNext()) {
                                    unicastSubjectIsEnabledMessageCompanion.onNext(it2.next());
                                }
                            } catch (Throwable th) {
                                Exceptions.ColorUtils(th);
                                ExceptionHelper.IsEnabledMessageCompanion(this.Messages_gKt, th);
                                spscLinkedArrayQueue.clear();
                                this.ToggleMessageCompanion.dispose();
                                IsEnabledMessage(observer);
                                return;
                            }
                        } catch (Throwable th2) {
                            Exceptions.ColorUtils(th2);
                            ExceptionHelper.IsEnabledMessageCompanion(this.Messages_gKt, th2);
                            spscLinkedArrayQueue.clear();
                            this.ToggleMessageCompanion.dispose();
                            IsEnabledMessage(observer);
                            return;
                        }
                    } else if (num == ColorUtils) {
                        int i2 = this.ICustomTabsCallbackDefault;
                        this.ICustomTabsCallbackDefault = i2 + 1;
                        this._BOUNDARY.put(Integer.valueOf(i2), (TRight) objPoll);
                        try {
                            ObservableSource observableSource2 = (ObservableSource) ObjectHelper.ColorUtils(this.WakelockPlusApiCompanioncodec2.apply(objPoll), "The rightEnd returned a null ObservableSource");
                            LeftRightEndObserver leftRightEndObserver2 = new LeftRightEndObserver(this, false, i2);
                            this.ToggleMessageCompanion.ColorUtilsCompanion(leftRightEndObserver2);
                            observableSource2.subscribe(leftRightEndObserver2);
                            if (this.Messages_gKt.get() != null) {
                                spscLinkedArrayQueue.clear();
                                this.ToggleMessageCompanion.dispose();
                                IsEnabledMessage(observer);
                                return;
                            } else {
                                Iterator<UnicastSubject<TRight>> it3 = this.ArtificialStackFrames.values().iterator();
                                while (it3.hasNext()) {
                                    it3.next().onNext(objPoll);
                                }
                            }
                        } catch (Throwable th3) {
                            Exceptions.ColorUtils(th3);
                            ExceptionHelper.IsEnabledMessageCompanion(this.Messages_gKt, th3);
                            spscLinkedArrayQueue.clear();
                            this.ToggleMessageCompanion.dispose();
                            IsEnabledMessage(observer);
                            return;
                        }
                    } else if (num == ColorUtilsCompanion) {
                        LeftRightEndObserver leftRightEndObserver3 = (LeftRightEndObserver) objPoll;
                        UnicastSubject<TRight> unicastSubjectRemove = this.ArtificialStackFrames.remove(Integer.valueOf(leftRightEndObserver3.IsEnabledMessage));
                        if (this.ToggleMessageCompanion.IsEnabledMessageCompanion(leftRightEndObserver3)) {
                            leftRightEndObserver3.dispose();
                        }
                        if (unicastSubjectRemove != null) {
                            unicastSubjectRemove.onComplete();
                        }
                    } else if (num == FlutterError) {
                        LeftRightEndObserver leftRightEndObserver4 = (LeftRightEndObserver) objPoll;
                        this._BOUNDARY.remove(Integer.valueOf(leftRightEndObserver4.IsEnabledMessage));
                        if (this.ToggleMessageCompanion.IsEnabledMessageCompanion(leftRightEndObserver4)) {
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
            if (ExceptionHelper.IsEnabledMessageCompanion(this.Messages_gKt, th)) {
                this.IsEnabledMessage.decrementAndGet();
                FlutterError();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        public final void IsEnabledMessage(LeftRightObserver leftRightObserver) {
            this.ToggleMessageCompanion.IsEnabledMessageCompanion(leftRightObserver);
            this.IsEnabledMessage.decrementAndGet();
            FlutterError();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        public final void ColorUtils(boolean z, Object obj) {
            synchronized (this) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(z ? IsEnabledMessageCompanion : ColorUtils, obj);
            }
            FlutterError();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        public final void FlutterError(boolean z, LeftRightEndObserver leftRightEndObserver) {
            synchronized (this) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(z ? ColorUtilsCompanion : FlutterError, leftRightEndObserver);
            }
            FlutterError();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        public final void FlutterError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.Messages_gKt, th)) {
                FlutterError();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ToggleMessage;
        }
    }

    static final class LeftRightObserver extends AtomicReference<Disposable> implements Observer<Object>, Disposable {
        final JoinSupport ColorUtilsCompanion;
        final boolean IsEnabledMessage;

        LeftRightObserver(JoinSupport joinSupport, boolean z) {
            this.ColorUtilsCompanion = joinSupport;
            this.IsEnabledMessage = z;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(Object obj) {
            this.ColorUtilsCompanion.ColorUtils(this.IsEnabledMessage, obj);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.ColorUtils(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.ColorUtilsCompanion.IsEnabledMessage(this);
        }
    }

    static final class LeftRightEndObserver extends AtomicReference<Disposable> implements Observer<Object>, Disposable {
        final boolean FlutterError;
        final int IsEnabledMessage;
        final JoinSupport IsEnabledMessageCompanion;

        LeftRightEndObserver(JoinSupport joinSupport, boolean z, int i) {
            this.IsEnabledMessageCompanion = joinSupport;
            this.FlutterError = z;
            this.IsEnabledMessage = i;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(Object obj) {
            if (DisposableHelper.IsEnabledMessage(this)) {
                this.IsEnabledMessageCompanion.FlutterError(this.FlutterError, this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.FlutterError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.IsEnabledMessageCompanion.FlutterError(this.FlutterError, this);
        }
    }
}
