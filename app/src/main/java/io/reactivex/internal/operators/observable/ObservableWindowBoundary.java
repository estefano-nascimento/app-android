package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableWindowBoundary<T, B> extends AbstractObservableWithUpstream<T, Observable<T>> {
    final ObservableSource<B> ColorUtilsCompanion;
    final int IsEnabledMessageCompanion;

    public ObservableWindowBoundary(ObservableSource<T> observableSource, ObservableSource<B> observableSource2, int i) {
        super(observableSource);
        this.ColorUtilsCompanion = observableSource2;
        this.IsEnabledMessageCompanion = i;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Observable<T>> observer) {
        WindowBoundaryMainObserver windowBoundaryMainObserver = new WindowBoundaryMainObserver(observer, this.IsEnabledMessageCompanion);
        observer.onSubscribe(windowBoundaryMainObserver);
        this.ColorUtilsCompanion.subscribe(windowBoundaryMainObserver.ColorUtilsCompanion);
        this.FlutterError.subscribe(windowBoundaryMainObserver);
    }

    static final class WindowBoundaryMainObserver<T, B> extends AtomicInteger implements Observer<T>, Disposable, Runnable {
        static final Object FlutterError = new Object();
        volatile boolean ColorUtils;
        final Observer<? super Observable<T>> IsEnabledMessage;
        final int IsEnabledMessageCompanion;
        UnicastSubject<T> ToggleMessage;
        final WindowBoundaryInnerObserver<T, B> ColorUtilsCompanion = new WindowBoundaryInnerObserver<>(this);
        final AtomicReference<Disposable> WakelockPlusApi = new AtomicReference<>();
        final AtomicInteger WakelockPlusApiCompanionExternalSyntheticLambda0 = new AtomicInteger(1);
        final MpscLinkedQueue<Object> ToggleMessageCompanion = new MpscLinkedQueue<>();
        final AtomicThrowable WakelockPlusApiCompanion = new AtomicThrowable();
        final AtomicBoolean Messages_gKt = new AtomicBoolean();

        WindowBoundaryMainObserver(Observer<? super Observable<T>> observer, int i) {
            this.IsEnabledMessage = observer;
            this.IsEnabledMessageCompanion = i;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.IsEnabledMessage(this.WakelockPlusApi, disposable)) {
                this.ToggleMessageCompanion.offer(FlutterError);
                IsEnabledMessageCompanion();
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.ToggleMessageCompanion.offer(t);
            IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.dispose();
            if (ExceptionHelper.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, th)) {
                this.ColorUtils = true;
                IsEnabledMessageCompanion();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.ColorUtilsCompanion.dispose();
            this.ColorUtils = true;
            IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.Messages_gKt.compareAndSet(false, true)) {
                this.ColorUtilsCompanion.dispose();
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.decrementAndGet() == 0) {
                    DisposableHelper.IsEnabledMessage(this.WakelockPlusApi);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.Messages_gKt.get();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.decrementAndGet() == 0) {
                DisposableHelper.IsEnabledMessage(this.WakelockPlusApi);
            }
        }

        final void IsEnabledMessageCompanion() {
            if (getAndIncrement() != 0) {
                return;
            }
            Observer<? super Observable<T>> observer = this.IsEnabledMessage;
            MpscLinkedQueue<Object> mpscLinkedQueue = this.ToggleMessageCompanion;
            AtomicThrowable atomicThrowable = this.WakelockPlusApiCompanion;
            int iAddAndGet = 1;
            while (this.WakelockPlusApiCompanionExternalSyntheticLambda0.get() != 0) {
                UnicastSubject<T> unicastSubject = this.ToggleMessage;
                boolean z = this.ColorUtils;
                if (z && atomicThrowable.get() != null) {
                    mpscLinkedQueue.clear();
                    Throwable thColorUtils = ExceptionHelper.ColorUtils(atomicThrowable);
                    if (unicastSubject != null) {
                        this.ToggleMessage = null;
                        unicastSubject.onError(thColorUtils);
                    }
                    observer.onError(thColorUtils);
                    return;
                }
                Object objPoll = mpscLinkedQueue.poll();
                boolean z2 = objPoll == null;
                if (z && z2) {
                    Throwable thColorUtils2 = ExceptionHelper.ColorUtils(atomicThrowable);
                    if (thColorUtils2 == null) {
                        if (unicastSubject != null) {
                            this.ToggleMessage = null;
                            unicastSubject.onComplete();
                        }
                        observer.onComplete();
                        return;
                    }
                    if (unicastSubject != null) {
                        this.ToggleMessage = null;
                        unicastSubject.onError(thColorUtils2);
                    }
                    observer.onError(thColorUtils2);
                    return;
                }
                if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (objPoll != FlutterError) {
                    unicastSubject.onNext((T) objPoll);
                } else {
                    if (unicastSubject != null) {
                        this.ToggleMessage = null;
                        unicastSubject.onComplete();
                    }
                    if (!this.Messages_gKt.get()) {
                        UnicastSubject<T> unicastSubjectColorUtilsCompanion = UnicastSubject.ColorUtilsCompanion(this.IsEnabledMessageCompanion, this);
                        this.ToggleMessage = unicastSubjectColorUtilsCompanion;
                        this.WakelockPlusApiCompanionExternalSyntheticLambda0.getAndIncrement();
                        observer.onNext(unicastSubjectColorUtilsCompanion);
                    }
                }
            }
            mpscLinkedQueue.clear();
            this.ToggleMessage = null;
        }
    }

    static final class WindowBoundaryInnerObserver<T, B> extends DisposableObserver<B> {
        boolean ColorUtilsCompanion;
        final WindowBoundaryMainObserver<T, B> IsEnabledMessage;

        WindowBoundaryInnerObserver(WindowBoundaryMainObserver<T, B> windowBoundaryMainObserver) {
            this.IsEnabledMessage = windowBoundaryMainObserver;
        }

        @Override // io.reactivex.Observer
        public final void onNext(B b) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            WindowBoundaryMainObserver<T, B> windowBoundaryMainObserver = this.IsEnabledMessage;
            windowBoundaryMainObserver.ToggleMessageCompanion.offer(WindowBoundaryMainObserver.FlutterError);
            windowBoundaryMainObserver.IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.ColorUtilsCompanion = true;
            WindowBoundaryMainObserver<T, B> windowBoundaryMainObserver = this.IsEnabledMessage;
            DisposableHelper.IsEnabledMessage(windowBoundaryMainObserver.WakelockPlusApi);
            if (ExceptionHelper.IsEnabledMessageCompanion(windowBoundaryMainObserver.WakelockPlusApiCompanion, th)) {
                windowBoundaryMainObserver.ColorUtils = true;
                windowBoundaryMainObserver.IsEnabledMessageCompanion();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            WindowBoundaryMainObserver<T, B> windowBoundaryMainObserver = this.IsEnabledMessage;
            DisposableHelper.IsEnabledMessage(windowBoundaryMainObserver.WakelockPlusApi);
            windowBoundaryMainObserver.ColorUtils = true;
            windowBoundaryMainObserver.IsEnabledMessageCompanion();
        }
    }
}
