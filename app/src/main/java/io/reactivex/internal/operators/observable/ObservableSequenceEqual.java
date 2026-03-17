package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableSequenceEqual<T> extends Observable<Boolean> {
    final ObservableSource<? extends T> ColorUtilsCompanion;
    final BiPredicate<? super T, ? super T> FlutterError;
    final ObservableSource<? extends T> IsEnabledMessage;
    final int IsEnabledMessageCompanion;

    public ObservableSequenceEqual(ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, BiPredicate<? super T, ? super T> biPredicate, int i) {
        this.ColorUtilsCompanion = observableSource;
        this.IsEnabledMessage = observableSource2;
        this.FlutterError = biPredicate;
        this.IsEnabledMessageCompanion = i;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Boolean> observer) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(observer, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.FlutterError);
        observer.onSubscribe(equalCoordinator);
        EqualObserver<T>[] equalObserverArr = equalCoordinator.IsEnabledMessageCompanion;
        equalCoordinator.ColorUtils.subscribe(equalObserverArr[0]);
        equalCoordinator.ToggleMessageCompanion.subscribe(equalObserverArr[1]);
    }

    static final class EqualCoordinator<T> extends AtomicInteger implements Disposable {
        final ObservableSource<? extends T> ColorUtils;
        final BiPredicate<? super T, ? super T> ColorUtilsCompanion;
        volatile boolean FlutterError;
        final Observer<? super Boolean> IsEnabledMessage;
        final EqualObserver<T>[] IsEnabledMessageCompanion;
        T ToggleMessage;
        final ObservableSource<? extends T> ToggleMessageCompanion;
        T WakelockPlusApi;
        final ArrayCompositeDisposable WakelockPlusApiCompanion = new ArrayCompositeDisposable();

        EqualCoordinator(Observer<? super Boolean> observer, int i, ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, BiPredicate<? super T, ? super T> biPredicate) {
            this.IsEnabledMessage = observer;
            this.ColorUtils = observableSource;
            this.ToggleMessageCompanion = observableSource2;
            this.ColorUtilsCompanion = biPredicate;
            this.IsEnabledMessageCompanion = new EqualObserver[]{new EqualObserver<>(this, 0, i), new EqualObserver<>(this, 1, i)};
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            this.WakelockPlusApiCompanion.dispose();
            if (getAndIncrement() == 0) {
                EqualObserver<T>[] equalObserverArr = this.IsEnabledMessageCompanion;
                equalObserverArr[0].IsEnabledMessageCompanion.clear();
                equalObserverArr[1].IsEnabledMessageCompanion.clear();
            }
        }

        final void IsEnabledMessage() {
            Throwable th;
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            EqualObserver<T>[] equalObserverArr = this.IsEnabledMessageCompanion;
            EqualObserver<T> equalObserver = equalObserverArr[0];
            SpscLinkedArrayQueue<T> spscLinkedArrayQueue = equalObserver.IsEnabledMessageCompanion;
            EqualObserver<T> equalObserver2 = equalObserverArr[1];
            SpscLinkedArrayQueue<T> spscLinkedArrayQueue2 = equalObserver2.IsEnabledMessageCompanion;
            int iAddAndGet = 1;
            while (!this.FlutterError) {
                boolean z = equalObserver.ColorUtils;
                if (z && (th2 = equalObserver.ColorUtilsCompanion) != null) {
                    this.FlutterError = true;
                    spscLinkedArrayQueue.clear();
                    spscLinkedArrayQueue2.clear();
                    this.IsEnabledMessage.onError(th2);
                    return;
                }
                boolean z2 = equalObserver2.ColorUtils;
                if (z2 && (th = equalObserver2.ColorUtilsCompanion) != null) {
                    this.FlutterError = true;
                    spscLinkedArrayQueue.clear();
                    spscLinkedArrayQueue2.clear();
                    this.IsEnabledMessage.onError(th);
                    return;
                }
                if (this.ToggleMessage == null) {
                    this.ToggleMessage = spscLinkedArrayQueue.poll();
                }
                boolean z3 = this.ToggleMessage == null;
                if (this.WakelockPlusApi == null) {
                    this.WakelockPlusApi = spscLinkedArrayQueue2.poll();
                }
                T t = this.WakelockPlusApi;
                boolean z4 = t == null;
                if (z && z2 && z3 && z4) {
                    this.IsEnabledMessage.onNext(Boolean.TRUE);
                    this.IsEnabledMessage.onComplete();
                    return;
                }
                if (z && z2 && z3 != z4) {
                    this.FlutterError = true;
                    spscLinkedArrayQueue.clear();
                    spscLinkedArrayQueue2.clear();
                    this.IsEnabledMessage.onNext(Boolean.FALSE);
                    this.IsEnabledMessage.onComplete();
                    return;
                }
                if (!z3 && !z4) {
                    try {
                        if (!this.ColorUtilsCompanion.IsEnabledMessage(this.ToggleMessage, t)) {
                            this.FlutterError = true;
                            spscLinkedArrayQueue.clear();
                            spscLinkedArrayQueue2.clear();
                            this.IsEnabledMessage.onNext(Boolean.FALSE);
                            this.IsEnabledMessage.onComplete();
                            return;
                        }
                        this.ToggleMessage = null;
                        this.WakelockPlusApi = null;
                    } catch (Throwable th3) {
                        Exceptions.ColorUtils(th3);
                        this.FlutterError = true;
                        spscLinkedArrayQueue.clear();
                        spscLinkedArrayQueue2.clear();
                        this.IsEnabledMessage.onError(th3);
                        return;
                    }
                }
                if (z3 || z4) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            spscLinkedArrayQueue.clear();
            spscLinkedArrayQueue2.clear();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError;
        }
    }

    static final class EqualObserver<T> implements Observer<T> {
        volatile boolean ColorUtils;
        Throwable ColorUtilsCompanion;
        final int FlutterError;
        final EqualCoordinator<T> IsEnabledMessage;
        final SpscLinkedArrayQueue<T> IsEnabledMessageCompanion;

        EqualObserver(EqualCoordinator<T> equalCoordinator, int i, int i2) {
            this.IsEnabledMessage = equalCoordinator;
            this.FlutterError = i;
            this.IsEnabledMessageCompanion = new SpscLinkedArrayQueue<>(i2);
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            EqualCoordinator<T> equalCoordinator = this.IsEnabledMessage;
            equalCoordinator.WakelockPlusApiCompanion.FlutterError(this.FlutterError, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.IsEnabledMessageCompanion.offer(t);
            this.IsEnabledMessage.IsEnabledMessage();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion = th;
            this.ColorUtils = true;
            this.IsEnabledMessage.IsEnabledMessage();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.ColorUtils = true;
            this.IsEnabledMessage.IsEnabledMessage();
        }
    }
}
