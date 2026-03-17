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
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableCombineLatest<T, R> extends Observable<R> {
    final Iterable<? extends ObservableSource<? extends T>> ColorUtils;
    final boolean ColorUtilsCompanion;
    final Function<? super Object[], ? extends R> FlutterError;
    final ObservableSource<? extends T>[] IsEnabledMessage;
    final int IsEnabledMessageCompanion;

    public ObservableCombineLatest(ObservableSource<? extends T>[] observableSourceArr, Iterable<? extends ObservableSource<? extends T>> iterable, Function<? super Object[], ? extends R> function, int i, boolean z) {
        this.IsEnabledMessage = observableSourceArr;
        this.ColorUtils = iterable;
        this.FlutterError = function;
        this.IsEnabledMessageCompanion = i;
        this.ColorUtilsCompanion = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        int length;
        ObservableSource<? extends T>[] observableSourceArr = this.IsEnabledMessage;
        if (observableSourceArr == null) {
            observableSourceArr = new Observable[8];
            length = 0;
            for (ObservableSource<? extends T> observableSource : this.ColorUtils) {
                if (length == observableSourceArr.length) {
                    ObservableSource<? extends T>[] observableSourceArr2 = new ObservableSource[(length >> 2) + length];
                    System.arraycopy(observableSourceArr, 0, observableSourceArr2, 0, length);
                    observableSourceArr = observableSourceArr2;
                }
                observableSourceArr[length] = observableSource;
                length++;
            }
        } else {
            length = observableSourceArr.length;
        }
        int i = length;
        if (i == 0) {
            EmptyDisposable.FlutterError(observer);
            return;
        }
        LatestCoordinator latestCoordinator = new LatestCoordinator(observer, this.FlutterError, i, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
        CombinerObserver<T, R>[] combinerObserverArr = latestCoordinator.ToggleMessage;
        int length2 = combinerObserverArr.length;
        latestCoordinator.Messages_gKt.onSubscribe(latestCoordinator);
        for (int i2 = 0; i2 < length2 && !latestCoordinator.ToggleMessageCompanion && !latestCoordinator.IsEnabledMessage; i2++) {
            observableSourceArr[i2].subscribe(combinerObserverArr[i2]);
        }
    }

    static final class LatestCoordinator<T, R> extends AtomicInteger implements Disposable {
        int ColorUtils;
        int ColorUtilsCompanion;
        final boolean FlutterError;
        volatile boolean IsEnabledMessage;
        final Function<? super Object[], ? extends R> IsEnabledMessageCompanion;
        final Observer<? super R> Messages_gKt;
        final CombinerObserver<T, R>[] ToggleMessage;
        volatile boolean ToggleMessageCompanion;
        Object[] WakelockPlusApi;
        final AtomicThrowable WakelockPlusApiCompanion = new AtomicThrowable();
        final SpscLinkedArrayQueue<Object[]> WakelockPlusApiCompanionExternalSyntheticLambda0;

        LatestCoordinator(Observer<? super R> observer, Function<? super Object[], ? extends R> function, int i, int i2, boolean z) {
            this.Messages_gKt = observer;
            this.IsEnabledMessageCompanion = function;
            this.FlutterError = z;
            this.WakelockPlusApi = new Object[i];
            CombinerObserver<T, R>[] combinerObserverArr = new CombinerObserver[i];
            for (int i3 = 0; i3 < i; i3++) {
                combinerObserverArr[i3] = new CombinerObserver<>(this, i3);
            }
            this.ToggleMessage = combinerObserverArr;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new SpscLinkedArrayQueue<>(i2);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            for (CombinerObserver<T, R> combinerObserver : this.ToggleMessage) {
                DisposableHelper.IsEnabledMessage(combinerObserver);
            }
            if (getAndIncrement() == 0) {
                SpscLinkedArrayQueue<Object[]> spscLinkedArrayQueue = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                synchronized (this) {
                    this.WakelockPlusApi = null;
                }
                spscLinkedArrayQueue.clear();
            }
        }

        final void IsEnabledMessageCompanion() {
            if (getAndIncrement() != 0) {
                return;
            }
            SpscLinkedArrayQueue<Object[]> spscLinkedArrayQueue = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Observer<? super R> observer = this.Messages_gKt;
            boolean z = this.FlutterError;
            int iAddAndGet = 1;
            while (!this.IsEnabledMessage) {
                int i = 0;
                if (!z && this.WakelockPlusApiCompanion.get() != null) {
                    CombinerObserver<T, R>[] combinerObserverArr = this.ToggleMessage;
                    int length = combinerObserverArr.length;
                    while (i < length) {
                        DisposableHelper.IsEnabledMessage(combinerObserverArr[i]);
                        i++;
                    }
                    synchronized (this) {
                        this.WakelockPlusApi = null;
                    }
                    spscLinkedArrayQueue.clear();
                    observer.onError(ExceptionHelper.ColorUtils(this.WakelockPlusApiCompanion));
                    return;
                }
                boolean z2 = this.ToggleMessageCompanion;
                Object[] objArrPoll = spscLinkedArrayQueue.poll();
                boolean z3 = objArrPoll == null;
                if (z2 && z3) {
                    synchronized (this) {
                        this.WakelockPlusApi = null;
                    }
                    spscLinkedArrayQueue.clear();
                    Throwable thColorUtils = ExceptionHelper.ColorUtils(this.WakelockPlusApiCompanion);
                    if (thColorUtils == null) {
                        observer.onComplete();
                        return;
                    } else {
                        observer.onError(thColorUtils);
                        return;
                    }
                }
                if (!z3) {
                    try {
                        observer.onNext((Object) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.apply(objArrPoll), "The combiner returned a null value"));
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        ExceptionHelper.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, th);
                        CombinerObserver<T, R>[] combinerObserverArr2 = this.ToggleMessage;
                        int length2 = combinerObserverArr2.length;
                        while (i < length2) {
                            DisposableHelper.IsEnabledMessage(combinerObserverArr2[i]);
                            i++;
                        }
                        synchronized (this) {
                            this.WakelockPlusApi = null;
                            spscLinkedArrayQueue.clear();
                            observer.onError(ExceptionHelper.ColorUtils(this.WakelockPlusApiCompanion));
                            return;
                        }
                    }
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            synchronized (this) {
                this.WakelockPlusApi = null;
            }
            spscLinkedArrayQueue.clear();
        }

        final void ColorUtils(int i, T t) {
            boolean z;
            synchronized (this) {
                Object[] objArr = this.WakelockPlusApi;
                if (objArr == null) {
                    return;
                }
                Object obj = objArr[i];
                int i2 = this.ColorUtilsCompanion;
                if (obj == null) {
                    i2++;
                    this.ColorUtilsCompanion = i2;
                }
                objArr[i] = t;
                if (i2 == objArr.length) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.offer((Object[]) objArr.clone());
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    IsEnabledMessageCompanion();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage;
        }
    }

    static final class CombinerObserver<T, R> extends AtomicReference<Disposable> implements Observer<T> {
        final LatestCoordinator<T, R> IsEnabledMessage;
        final int IsEnabledMessageCompanion;

        CombinerObserver(LatestCoordinator<T, R> latestCoordinator, int i) {
            this.IsEnabledMessage = latestCoordinator;
            this.IsEnabledMessageCompanion = i;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.IsEnabledMessage.ColorUtils(this.IsEnabledMessageCompanion, t);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x002a A[Catch: all -> 0x0030, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x0012, B:11:0x0018, B:16:0x0022, B:18:0x002a), top: B:32:0x0012 }] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0033  */
        @Override // io.reactivex.Observer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onError(java.lang.Throwable r6) {
            /*
                r5 = this;
                io.reactivex.internal.operators.observable.ObservableCombineLatest$LatestCoordinator<T, R> r0 = r5.IsEnabledMessage
                int r1 = r5.IsEnabledMessageCompanion
                io.reactivex.internal.util.AtomicThrowable r2 = r0.WakelockPlusApiCompanion
                boolean r2 = io.reactivex.internal.util.ExceptionHelper.IsEnabledMessageCompanion(r2, r6)
                if (r2 == 0) goto L44
                boolean r6 = r0.FlutterError
                r2 = 0
                if (r6 == 0) goto L33
                monitor-enter(r0)
                java.lang.Object[] r6 = r0.WakelockPlusApi     // Catch: java.lang.Throwable -> L30
                if (r6 != 0) goto L18
                monitor-exit(r0)
                return
            L18:
                r1 = r6[r1]     // Catch: java.lang.Throwable -> L30
                r3 = 1
                if (r1 != 0) goto L1f
                r1 = r3
                goto L20
            L1f:
                r1 = r2
            L20:
                if (r1 != 0) goto L2a
                int r4 = r0.ColorUtils     // Catch: java.lang.Throwable -> L30
                int r4 = r4 + r3
                r0.ColorUtils = r4     // Catch: java.lang.Throwable -> L30
                int r6 = r6.length     // Catch: java.lang.Throwable -> L30
                if (r4 != r6) goto L2c
            L2a:
                r0.ToggleMessageCompanion = r3     // Catch: java.lang.Throwable -> L30
            L2c:
                monitor-exit(r0)
                if (r1 == 0) goto L40
                goto L33
            L30:
                r6 = move-exception
                monitor-exit(r0)
                throw r6
            L33:
                io.reactivex.internal.operators.observable.ObservableCombineLatest$CombinerObserver<T, R>[] r6 = r0.ToggleMessage
                int r1 = r6.length
            L36:
                if (r2 >= r1) goto L40
                r3 = r6[r2]
                io.reactivex.internal.disposables.DisposableHelper.IsEnabledMessage(r3)
                int r2 = r2 + 1
                goto L36
            L40:
                r0.IsEnabledMessageCompanion()
                return
            L44:
                io.reactivex.plugins.RxJavaPlugins.IsEnabledMessageCompanion(r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableCombineLatest.CombinerObserver.onError(java.lang.Throwable):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0023  */
        @Override // io.reactivex.Observer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onComplete() {
            /*
                r6 = this;
                io.reactivex.internal.operators.observable.ObservableCombineLatest$LatestCoordinator<T, R> r0 = r6.IsEnabledMessage
                int r1 = r6.IsEnabledMessageCompanion
                monitor-enter(r0)
                java.lang.Object[] r2 = r0.WakelockPlusApi     // Catch: java.lang.Throwable -> L34
                if (r2 != 0) goto Lb
                monitor-exit(r0)
                return
            Lb:
                r1 = r2[r1]     // Catch: java.lang.Throwable -> L34
                r3 = 0
                r4 = 1
                if (r1 != 0) goto L13
                r1 = r4
                goto L14
            L13:
                r1 = r3
            L14:
                if (r1 != 0) goto L1e
                int r5 = r0.ColorUtils     // Catch: java.lang.Throwable -> L34
                int r5 = r5 + r4
                r0.ColorUtils = r5     // Catch: java.lang.Throwable -> L34
                int r2 = r2.length     // Catch: java.lang.Throwable -> L34
                if (r5 != r2) goto L20
            L1e:
                r0.ToggleMessageCompanion = r4     // Catch: java.lang.Throwable -> L34
            L20:
                monitor-exit(r0)
                if (r1 == 0) goto L30
                io.reactivex.internal.operators.observable.ObservableCombineLatest$CombinerObserver<T, R>[] r1 = r0.ToggleMessage
                int r2 = r1.length
            L26:
                if (r3 >= r2) goto L30
                r4 = r1[r3]
                io.reactivex.internal.disposables.DisposableHelper.IsEnabledMessage(r4)
                int r3 = r3 + 1
                goto L26
            L30:
                r0.IsEnabledMessageCompanion()
                return
            L34:
                r1 = move-exception
                monitor-exit(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableCombineLatest.CombinerObserver.onComplete():void");
        }
    }
}
