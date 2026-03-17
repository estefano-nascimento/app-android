package io.reactivex.internal.operators.observable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableWindowBoundarySupplier<T, B> extends AbstractObservableWithUpstream<T, Observable<T>> {
    final Callable<? extends ObservableSource<B>> ColorUtilsCompanion;
    final int IsEnabledMessageCompanion;

    public ObservableWindowBoundarySupplier(ObservableSource<T> observableSource, Callable<? extends ObservableSource<B>> callable, int i) {
        super(observableSource);
        this.ColorUtilsCompanion = callable;
        this.IsEnabledMessageCompanion = i;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Observable<T>> observer) {
        this.FlutterError.subscribe(new WindowBoundaryMainObserver(observer, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion));
    }

    static final class WindowBoundaryMainObserver<T, B> extends AtomicInteger implements Observer<T>, Disposable, Runnable {
        final int ColorUtils;
        volatile boolean FlutterError;
        final Callable<? extends ObservableSource<B>> Messages_gKt;
        final Observer<? super Observable<T>> ToggleMessageCompanion;
        UnicastSubject<T> WakelockPlusApiCompanionExternalSyntheticLambda1;
        Disposable WakelockPlusApiCompanioncodec2;
        static final WindowBoundaryInnerObserver<Object, Object> IsEnabledMessageCompanion = new WindowBoundaryInnerObserver<>(null);
        static final Object IsEnabledMessage = new Object();
        final AtomicReference<WindowBoundaryInnerObserver<T, B>> ColorUtilsCompanion = new AtomicReference<>();
        final AtomicInteger ArtificialStackFrames = new AtomicInteger(1);
        final MpscLinkedQueue<Object> ToggleMessage = new MpscLinkedQueue<>();
        final AtomicThrowable WakelockPlusApi = new AtomicThrowable();
        final AtomicBoolean WakelockPlusApiCompanion = new AtomicBoolean();

        WindowBoundaryMainObserver(Observer<? super Observable<T>> observer, int i, Callable<? extends ObservableSource<B>> callable) {
            this.ToggleMessageCompanion = observer;
            this.ColorUtils = i;
            this.Messages_gKt = callable;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApiCompanioncodec2, disposable)) {
                this.WakelockPlusApiCompanioncodec2 = disposable;
                this.ToggleMessageCompanion.onSubscribe(this);
                this.ToggleMessage.offer(IsEnabledMessage);
                FlutterError();
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.ToggleMessage.offer(t);
            FlutterError();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            IsEnabledMessage();
            if (ExceptionHelper.IsEnabledMessageCompanion(this.WakelockPlusApi, th)) {
                this.FlutterError = true;
                FlutterError();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            IsEnabledMessage();
            this.FlutterError = true;
            FlutterError();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.WakelockPlusApiCompanion.compareAndSet(false, true)) {
                IsEnabledMessage();
                if (this.ArtificialStackFrames.decrementAndGet() == 0) {
                    this.WakelockPlusApiCompanioncodec2.dispose();
                }
            }
        }

        private void IsEnabledMessage() {
            AtomicReference<WindowBoundaryInnerObserver<T, B>> atomicReference = this.ColorUtilsCompanion;
            WindowBoundaryInnerObserver<Object, Object> windowBoundaryInnerObserver = IsEnabledMessageCompanion;
            WindowBoundaryInnerObserver<T, B> andSet = atomicReference.getAndSet((WindowBoundaryInnerObserver<T, B>) windowBoundaryInnerObserver);
            if (andSet == null || andSet == windowBoundaryInnerObserver) {
                return;
            }
            andSet.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.WakelockPlusApiCompanion.get();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.ArtificialStackFrames.decrementAndGet() == 0) {
                this.WakelockPlusApiCompanioncodec2.dispose();
            }
        }

        final void FlutterError() {
            if (getAndIncrement() != 0) {
                return;
            }
            Observer<? super Observable<T>> observer = this.ToggleMessageCompanion;
            MpscLinkedQueue<Object> mpscLinkedQueue = this.ToggleMessage;
            AtomicThrowable atomicThrowable = this.WakelockPlusApi;
            int iAddAndGet = 1;
            while (this.ArtificialStackFrames.get() != 0) {
                UnicastSubject<T> unicastSubject = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                boolean z = this.FlutterError;
                if (z && atomicThrowable.get() != null) {
                    mpscLinkedQueue.clear();
                    Throwable thColorUtils = ExceptionHelper.ColorUtils(atomicThrowable);
                    if (unicastSubject != null) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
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
                            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
                            unicastSubject.onComplete();
                        }
                        observer.onComplete();
                        return;
                    }
                    if (unicastSubject != null) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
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
                } else if (objPoll != IsEnabledMessage) {
                    unicastSubject.onNext((T) objPoll);
                } else {
                    if (unicastSubject != null) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
                        unicastSubject.onComplete();
                    }
                    if (!this.WakelockPlusApiCompanion.get()) {
                        UnicastSubject<T> unicastSubjectColorUtilsCompanion = UnicastSubject.ColorUtilsCompanion(this.ColorUtils, this);
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = unicastSubjectColorUtilsCompanion;
                        this.ArtificialStackFrames.getAndIncrement();
                        try {
                            ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.Messages_gKt.call(), "The other Callable returned a null ObservableSource");
                            WindowBoundaryInnerObserver windowBoundaryInnerObserver = new WindowBoundaryInnerObserver(this);
                            if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtilsCompanion, null, windowBoundaryInnerObserver)) {
                                observableSource.subscribe(windowBoundaryInnerObserver);
                                observer.onNext(unicastSubjectColorUtilsCompanion);
                            }
                        } catch (Throwable th) {
                            Exceptions.ColorUtils(th);
                            ExceptionHelper.IsEnabledMessageCompanion(atomicThrowable, th);
                            this.FlutterError = true;
                        }
                    }
                }
            }
            mpscLinkedQueue.clear();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
        }
    }

    static final class WindowBoundaryInnerObserver<T, B> extends DisposableObserver<B> {
        final WindowBoundaryMainObserver<T, B> FlutterError;
        boolean IsEnabledMessage;

        WindowBoundaryInnerObserver(WindowBoundaryMainObserver<T, B> windowBoundaryMainObserver) {
            this.FlutterError = windowBoundaryMainObserver;
        }

        @Override // io.reactivex.Observer
        public final void onNext(B b) {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            dispose();
            WindowBoundaryMainObserver<T, B> windowBoundaryMainObserver = this.FlutterError;
            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(windowBoundaryMainObserver.ColorUtilsCompanion, this, null);
            windowBoundaryMainObserver.ToggleMessage.offer(WindowBoundaryMainObserver.IsEnabledMessage);
            windowBoundaryMainObserver.FlutterError();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.IsEnabledMessage = true;
            WindowBoundaryMainObserver<T, B> windowBoundaryMainObserver = this.FlutterError;
            windowBoundaryMainObserver.WakelockPlusApiCompanioncodec2.dispose();
            if (ExceptionHelper.IsEnabledMessageCompanion(windowBoundaryMainObserver.WakelockPlusApi, th)) {
                windowBoundaryMainObserver.FlutterError = true;
                windowBoundaryMainObserver.FlutterError();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            WindowBoundaryMainObserver<T, B> windowBoundaryMainObserver = this.FlutterError;
            windowBoundaryMainObserver.WakelockPlusApiCompanioncodec2.dispose();
            windowBoundaryMainObserver.FlutterError = true;
            windowBoundaryMainObserver.FlutterError();
        }
    }
}
