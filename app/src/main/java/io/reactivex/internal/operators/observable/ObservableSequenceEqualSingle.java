package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableSequenceEqualSingle<T> extends Single<Boolean> implements FuseToObservable<Boolean> {
    final int ColorUtils;
    final ObservableSource<? extends T> ColorUtilsCompanion;
    final BiPredicate<? super T, ? super T> FlutterError;
    final ObservableSource<? extends T> IsEnabledMessageCompanion;

    public ObservableSequenceEqualSingle(ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, BiPredicate<? super T, ? super T> biPredicate, int i) {
        this.ColorUtilsCompanion = observableSource;
        this.IsEnabledMessageCompanion = observableSource2;
        this.FlutterError = biPredicate;
        this.ColorUtils = i;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Boolean> singleObserver) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(singleObserver, this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.FlutterError);
        singleObserver.onSubscribe(equalCoordinator);
        EqualObserver<T>[] equalObserverArr = equalCoordinator.ColorUtils;
        equalCoordinator.IsEnabledMessage.subscribe(equalObserverArr[0]);
        equalCoordinator.ToggleMessageCompanion.subscribe(equalObserverArr[1]);
    }

    @Override // io.reactivex.internal.fuseable.FuseToObservable
    public final Observable<Boolean> FlutterError() {
        return RxJavaPlugins.ColorUtils(new ObservableSequenceEqual(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.FlutterError, this.ColorUtils));
    }

    static final class EqualCoordinator<T> extends AtomicInteger implements Disposable {
        final EqualObserver<T>[] ColorUtils;
        final BiPredicate<? super T, ? super T> ColorUtilsCompanion;
        final SingleObserver<? super Boolean> FlutterError;
        final ObservableSource<? extends T> IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        T ToggleMessage;
        final ObservableSource<? extends T> ToggleMessageCompanion;
        final ArrayCompositeDisposable WakelockPlusApi = new ArrayCompositeDisposable();
        T WakelockPlusApiCompanion;

        EqualCoordinator(SingleObserver<? super Boolean> singleObserver, int i, ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, BiPredicate<? super T, ? super T> biPredicate) {
            this.FlutterError = singleObserver;
            this.IsEnabledMessage = observableSource;
            this.ToggleMessageCompanion = observableSource2;
            this.ColorUtilsCompanion = biPredicate;
            this.ColorUtils = new EqualObserver[]{new EqualObserver<>(this, 0, i), new EqualObserver<>(this, 1, i)};
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = true;
            this.WakelockPlusApi.dispose();
            if (getAndIncrement() == 0) {
                EqualObserver<T>[] equalObserverArr = this.ColorUtils;
                equalObserverArr[0].FlutterError.clear();
                equalObserverArr[1].FlutterError.clear();
            }
        }

        final void FlutterError() {
            Throwable th;
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            EqualObserver<T>[] equalObserverArr = this.ColorUtils;
            EqualObserver<T> equalObserver = equalObserverArr[0];
            SpscLinkedArrayQueue<T> spscLinkedArrayQueue = equalObserver.FlutterError;
            EqualObserver<T> equalObserver2 = equalObserverArr[1];
            SpscLinkedArrayQueue<T> spscLinkedArrayQueue2 = equalObserver2.FlutterError;
            int iAddAndGet = 1;
            while (!this.IsEnabledMessageCompanion) {
                boolean z = equalObserver.IsEnabledMessageCompanion;
                if (z && (th2 = equalObserver.IsEnabledMessage) != null) {
                    this.IsEnabledMessageCompanion = true;
                    spscLinkedArrayQueue.clear();
                    spscLinkedArrayQueue2.clear();
                    this.FlutterError.onError(th2);
                    return;
                }
                boolean z2 = equalObserver2.IsEnabledMessageCompanion;
                if (z2 && (th = equalObserver2.IsEnabledMessage) != null) {
                    this.IsEnabledMessageCompanion = true;
                    spscLinkedArrayQueue.clear();
                    spscLinkedArrayQueue2.clear();
                    this.FlutterError.onError(th);
                    return;
                }
                if (this.ToggleMessage == null) {
                    this.ToggleMessage = spscLinkedArrayQueue.poll();
                }
                boolean z3 = this.ToggleMessage == null;
                if (this.WakelockPlusApiCompanion == null) {
                    this.WakelockPlusApiCompanion = spscLinkedArrayQueue2.poll();
                }
                T t = this.WakelockPlusApiCompanion;
                boolean z4 = t == null;
                if (z && z2 && z3 && z4) {
                    this.FlutterError.onSuccess(Boolean.TRUE);
                    return;
                }
                if (z && z2 && z3 != z4) {
                    this.IsEnabledMessageCompanion = true;
                    spscLinkedArrayQueue.clear();
                    spscLinkedArrayQueue2.clear();
                    this.FlutterError.onSuccess(Boolean.FALSE);
                    return;
                }
                if (!z3 && !z4) {
                    try {
                        if (!this.ColorUtilsCompanion.IsEnabledMessage(this.ToggleMessage, t)) {
                            this.IsEnabledMessageCompanion = true;
                            spscLinkedArrayQueue.clear();
                            spscLinkedArrayQueue2.clear();
                            this.FlutterError.onSuccess(Boolean.FALSE);
                            return;
                        }
                        this.ToggleMessage = null;
                        this.WakelockPlusApiCompanion = null;
                    } catch (Throwable th3) {
                        Exceptions.ColorUtils(th3);
                        this.IsEnabledMessageCompanion = true;
                        spscLinkedArrayQueue.clear();
                        spscLinkedArrayQueue2.clear();
                        this.FlutterError.onError(th3);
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
            return this.IsEnabledMessageCompanion;
        }
    }

    static final class EqualObserver<T> implements Observer<T> {
        final int ColorUtils;
        final EqualCoordinator<T> ColorUtilsCompanion;
        final SpscLinkedArrayQueue<T> FlutterError;
        Throwable IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;

        EqualObserver(EqualCoordinator<T> equalCoordinator, int i, int i2) {
            this.ColorUtilsCompanion = equalCoordinator;
            this.ColorUtils = i;
            this.FlutterError = new SpscLinkedArrayQueue<>(i2);
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            EqualCoordinator<T> equalCoordinator = this.ColorUtilsCompanion;
            equalCoordinator.WakelockPlusApi.FlutterError(this.ColorUtils, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.FlutterError.offer(t);
            this.ColorUtilsCompanion.FlutterError();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.IsEnabledMessage = th;
            this.IsEnabledMessageCompanion = true;
            this.ColorUtilsCompanion.FlutterError();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.IsEnabledMessageCompanion = true;
            this.ColorUtilsCompanion.FlutterError();
        }
    }
}
