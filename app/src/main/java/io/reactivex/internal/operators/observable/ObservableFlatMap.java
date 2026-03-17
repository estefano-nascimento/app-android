package io.reactivex.internal.operators.observable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableFlatMap<T, U> extends AbstractObservableWithUpstream<T, U> {
    final Function<? super T, ? extends ObservableSource<? extends U>> ColorUtils;
    final int ColorUtilsCompanion;
    final int IsEnabledMessage;
    final boolean IsEnabledMessageCompanion;

    public ObservableFlatMap(ObservableSource<T> observableSource, Function<? super T, ? extends ObservableSource<? extends U>> function, boolean z, int i, int i2) {
        super(observableSource);
        this.ColorUtils = function;
        this.IsEnabledMessageCompanion = z;
        this.IsEnabledMessage = i;
        this.ColorUtilsCompanion = i2;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super U> observer) {
        if (ObservableScalarXMap.ColorUtilsCompanion(this.FlutterError, observer, this.ColorUtils)) {
            return;
        }
        this.FlutterError.subscribe(new MergeObserver(observer, this.ColorUtils, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.ColorUtilsCompanion));
    }

    static final class MergeObserver<T, U> extends AtomicInteger implements Disposable, Observer<T> {
        Queue<ObservableSource<? extends U>> ArtificialStackFrames;
        final int ColorUtilsCompanion;
        long CoroutineDebuggingKt;
        volatile boolean FlutterError;
        final boolean IsEnabledMessage;
        final AtomicThrowable Messages_gKt = new AtomicThrowable();
        int ToggleMessage;
        volatile boolean ToggleMessageCompanion;
        final Observer<? super U> WakelockPlusApi;
        final Function<? super T, ? extends ObservableSource<? extends U>> WakelockPlusApiCodec;
        long WakelockPlusApiCompanion;
        final AtomicReference<InnerObserver<?, ?>[]> WakelockPlusApiCompanionExternalSyntheticLambda0;
        volatile SimplePlainQueue<U> WakelockPlusApiCompanionExternalSyntheticLambda1;
        final int WakelockPlusApiCompanioncodec2;
        int _BOUNDARY;
        Disposable _CREATION;
        static final InnerObserver<?, ?>[] IsEnabledMessageCompanion = new InnerObserver[0];
        static final InnerObserver<?, ?>[] ColorUtils = new InnerObserver[0];

        MergeObserver(Observer<? super U> observer, Function<? super T, ? extends ObservableSource<? extends U>> function, boolean z, int i, int i2) {
            this.WakelockPlusApi = observer;
            this.WakelockPlusApiCodec = function;
            this.IsEnabledMessage = z;
            this.WakelockPlusApiCompanioncodec2 = i;
            this.ColorUtilsCompanion = i2;
            if (i != Integer.MAX_VALUE) {
                this.ArtificialStackFrames = new ArrayDeque(i);
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new AtomicReference<>(IsEnabledMessageCompanion);
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this._CREATION, disposable)) {
                this._CREATION = disposable;
                this.WakelockPlusApi.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ToggleMessageCompanion) {
                return;
            }
            try {
                ObservableSource<? extends U> observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.WakelockPlusApiCodec.apply(t), "The mapper returned a null ObservableSource");
                if (this.WakelockPlusApiCompanioncodec2 != Integer.MAX_VALUE) {
                    synchronized (this) {
                        int i = this._BOUNDARY;
                        if (i == this.WakelockPlusApiCompanioncodec2) {
                            this.ArtificialStackFrames.offer(observableSource);
                            return;
                        }
                        this._BOUNDARY = i + 1;
                    }
                }
                ColorUtilsCompanion(observableSource);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this._CREATION.dispose();
                onError(th);
            }
        }

        private void ColorUtilsCompanion(ObservableSource<? extends U> observableSource) {
            boolean z;
            while (observableSource instanceof Callable) {
                if (!ColorUtils((Callable) observableSource) || this.WakelockPlusApiCompanioncodec2 == Integer.MAX_VALUE) {
                    return;
                }
                synchronized (this) {
                    observableSource = this.ArtificialStackFrames.poll();
                    if (observableSource == null) {
                        z = true;
                        this._BOUNDARY--;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    if (getAndIncrement() == 0) {
                        IsEnabledMessageCompanion();
                        return;
                    }
                    return;
                }
            }
            long j = this.CoroutineDebuggingKt;
            this.CoroutineDebuggingKt = 1 + j;
            InnerObserver<T, U> innerObserver = new InnerObserver<>(this, j);
            if (ColorUtils(innerObserver)) {
                observableSource.subscribe(innerObserver);
            }
        }

        private boolean ColorUtils(InnerObserver<T, U> innerObserver) {
            InnerObserver<?, ?>[] innerObserverArr;
            InnerObserver[] innerObserverArr2;
            do {
                innerObserverArr = this.WakelockPlusApiCompanionExternalSyntheticLambda0.get();
                if (innerObserverArr != ColorUtils) {
                    int length = innerObserverArr.length;
                    innerObserverArr2 = new InnerObserver[length + 1];
                    System.arraycopy(innerObserverArr, 0, innerObserverArr2, 0, length);
                    innerObserverArr2[length] = innerObserver;
                } else {
                    DisposableHelper.IsEnabledMessage(innerObserver);
                    return false;
                }
            } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda0, innerObserverArr, innerObserverArr2));
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void IsEnabledMessage(InnerObserver<T, U> innerObserver) {
            InnerObserver<?, ?>[] innerObserverArr;
            InnerObserver<?, ?>[] innerObserverArr2;
            do {
                innerObserverArr = this.WakelockPlusApiCompanionExternalSyntheticLambda0.get();
                int length = innerObserverArr.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (innerObserverArr[i] == innerObserver) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    innerObserverArr2 = IsEnabledMessageCompanion;
                } else {
                    InnerObserver<?, ?>[] innerObserverArr3 = new InnerObserver[length - 1];
                    System.arraycopy(innerObserverArr, 0, innerObserverArr3, 0, i);
                    System.arraycopy(innerObserverArr, i + 1, innerObserverArr3, i, (length - i) - 1);
                    innerObserverArr2 = innerObserverArr3;
                }
            } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda0, innerObserverArr, innerObserverArr2));
        }

        private boolean ColorUtils(Callable<? extends U> callable) {
            try {
                U uCall = callable.call();
                if (uCall == null) {
                    return true;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.WakelockPlusApi.onNext(uCall);
                    if (decrementAndGet() == 0) {
                        return true;
                    }
                } else {
                    SimplePlainQueue<U> spscArrayQueue = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    if (spscArrayQueue == null) {
                        if (this.WakelockPlusApiCompanioncodec2 == Integer.MAX_VALUE) {
                            spscArrayQueue = new SpscLinkedArrayQueue<>(this.ColorUtilsCompanion);
                        } else {
                            spscArrayQueue = new SpscArrayQueue<>(this.WakelockPlusApiCompanioncodec2);
                        }
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = spscArrayQueue;
                    }
                    if (!spscArrayQueue.offer(uCall)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return true;
                    }
                    if (getAndIncrement() != 0) {
                        return false;
                    }
                }
                IsEnabledMessageCompanion();
                return true;
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                ExceptionHelper.IsEnabledMessageCompanion(this.Messages_gKt, th);
                if (getAndIncrement() == 0) {
                    IsEnabledMessageCompanion();
                }
                return true;
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.ToggleMessageCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            if (ExceptionHelper.IsEnabledMessageCompanion(this.Messages_gKt, th)) {
                this.ToggleMessageCompanion = true;
                if (getAndIncrement() == 0) {
                    IsEnabledMessageCompanion();
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            Throwable thColorUtils;
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            if (!IsEnabledMessage() || (thColorUtils = ExceptionHelper.ColorUtils(this.Messages_gKt)) == null || thColorUtils == ExceptionHelper.IsEnabledMessage) {
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(thColorUtils);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:117:0x00e7 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:130:0x00ef A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:80:0x00e8  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x00ee A[PHI: r4
          0x00ee: PHI (r4v5 int) = (r4v3 int), (r4v6 int) binds: [B:70:0x00cd, B:82:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void IsEnabledMessageCompanion() {
            /*
                Method dump skipped, instruction units count: 295
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableFlatMap.MergeObserver.IsEnabledMessageCompanion():void");
        }

        private boolean ColorUtilsCompanion() {
            if (this.FlutterError) {
                return true;
            }
            Throwable th = this.Messages_gKt.get();
            if (this.IsEnabledMessage || th == null) {
                return false;
            }
            IsEnabledMessage();
            Throwable thColorUtils = ExceptionHelper.ColorUtils(this.Messages_gKt);
            if (thColorUtils != ExceptionHelper.IsEnabledMessage) {
                this.WakelockPlusApi.onError(thColorUtils);
            }
            return true;
        }

        final boolean IsEnabledMessage() {
            InnerObserver<?, ?>[] andSet;
            this._CREATION.dispose();
            InnerObserver<?, ?>[] innerObserverArr = this.WakelockPlusApiCompanionExternalSyntheticLambda0.get();
            InnerObserver<?, ?>[] innerObserverArr2 = ColorUtils;
            if (innerObserverArr == innerObserverArr2 || (andSet = this.WakelockPlusApiCompanionExternalSyntheticLambda0.getAndSet(innerObserverArr2)) == innerObserverArr2) {
                return false;
            }
            for (InnerObserver<?, ?> innerObserver : andSet) {
                DisposableHelper.IsEnabledMessage(innerObserver);
            }
            return true;
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ToggleMessageCompanion) {
                return;
            }
            this.ToggleMessageCompanion = true;
            if (getAndIncrement() == 0) {
                IsEnabledMessageCompanion();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError;
        }
    }

    static final class InnerObserver<T, U> extends AtomicReference<Disposable> implements Observer<U> {
        volatile boolean ColorUtils;
        int ColorUtilsCompanion;
        final long FlutterError;
        final MergeObserver<T, U> IsEnabledMessage;
        volatile SimpleQueue<U> IsEnabledMessageCompanion;

        InnerObserver(MergeObserver<T, U> mergeObserver, long j) {
            this.FlutterError = j;
            this.IsEnabledMessage = mergeObserver;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.IsEnabledMessage(this, disposable) && (disposable instanceof QueueDisposable)) {
                QueueDisposable queueDisposable = (QueueDisposable) disposable;
                int iColorUtilsCompanion = queueDisposable.ColorUtilsCompanion(7);
                if (iColorUtilsCompanion != 1) {
                    if (iColorUtilsCompanion == 2) {
                        this.ColorUtilsCompanion = iColorUtilsCompanion;
                        this.IsEnabledMessageCompanion = queueDisposable;
                        return;
                    }
                    return;
                }
                this.ColorUtilsCompanion = iColorUtilsCompanion;
                this.IsEnabledMessageCompanion = queueDisposable;
                this.ColorUtils = true;
                MergeObserver<T, U> mergeObserver = this.IsEnabledMessage;
                if (mergeObserver.getAndIncrement() == 0) {
                    mergeObserver.IsEnabledMessageCompanion();
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage.Messages_gKt, th)) {
                if (!this.IsEnabledMessage.IsEnabledMessage) {
                    this.IsEnabledMessage.IsEnabledMessage();
                }
                this.ColorUtils = true;
                MergeObserver<T, U> mergeObserver = this.IsEnabledMessage;
                if (mergeObserver.getAndIncrement() == 0) {
                    mergeObserver.IsEnabledMessageCompanion();
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.ColorUtils = true;
            MergeObserver<T, U> mergeObserver = this.IsEnabledMessage;
            if (mergeObserver.getAndIncrement() == 0) {
                mergeObserver.IsEnabledMessageCompanion();
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(U u) {
            if (this.ColorUtilsCompanion != 0) {
                MergeObserver<T, U> mergeObserver = this.IsEnabledMessage;
                if (mergeObserver.getAndIncrement() == 0) {
                    mergeObserver.IsEnabledMessageCompanion();
                    return;
                }
                return;
            }
            MergeObserver<T, U> mergeObserver2 = this.IsEnabledMessage;
            if (mergeObserver2.get() == 0 && mergeObserver2.compareAndSet(0, 1)) {
                mergeObserver2.WakelockPlusApi.onNext(u);
                if (mergeObserver2.decrementAndGet() == 0) {
                    return;
                }
            } else {
                SimpleQueue spscLinkedArrayQueue = this.IsEnabledMessageCompanion;
                if (spscLinkedArrayQueue == null) {
                    spscLinkedArrayQueue = new SpscLinkedArrayQueue(mergeObserver2.ColorUtilsCompanion);
                    this.IsEnabledMessageCompanion = spscLinkedArrayQueue;
                }
                spscLinkedArrayQueue.offer(u);
                if (mergeObserver2.getAndIncrement() != 0) {
                    return;
                }
            }
            mergeObserver2.IsEnabledMessageCompanion();
        }
    }
}
