package io.reactivex.internal.operators.observable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableWindowBoundarySelector<T, B, V> extends AbstractObservableWithUpstream<T, Observable<T>> {
    final Function<? super B, ? extends ObservableSource<V>> ColorUtils;
    final int IsEnabledMessage;
    final ObservableSource<B> IsEnabledMessageCompanion;

    public ObservableWindowBoundarySelector(ObservableSource<T> observableSource, ObservableSource<B> observableSource2, Function<? super B, ? extends ObservableSource<V>> function, int i) {
        super(observableSource);
        this.IsEnabledMessageCompanion = observableSource2;
        this.ColorUtils = function;
        this.IsEnabledMessage = i;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Observable<T>> observer) {
        this.FlutterError.subscribe(new WindowBoundaryMainObserver(new SerializedObserver(observer), this.IsEnabledMessageCompanion, this.ColorUtils, this.IsEnabledMessage));
    }

    static final class WindowBoundaryMainObserver<T, B, V> extends QueueDrainObserver<T, Object, Observable<T>> implements Disposable {
        Disposable ArtificialStackFrames;
        final ObservableSource<B> Messages_gKt;
        final Function<? super B, ? extends ObservableSource<V>> ToggleMessageCompanion;
        final AtomicReference<Disposable> WakelockPlusApi;
        final AtomicBoolean WakelockPlusApiCodec;
        final int WakelockPlusApiCompanion;
        final List<UnicastSubject<T>> WakelockPlusApiCompanionExternalSyntheticLambda0;
        final CompositeDisposable WakelockPlusApiCompanionExternalSyntheticLambda1;
        final AtomicLong WakelockPlusApiCompanioncodec2;

        @Override // io.reactivex.internal.observers.QueueDrainObserver, io.reactivex.internal.util.ObservableQueueDrain
        public final void FlutterError(Observer<? super Observable<T>> observer, Object obj) {
        }

        WindowBoundaryMainObserver(Observer<? super Observable<T>> observer, ObservableSource<B> observableSource, Function<? super B, ? extends ObservableSource<V>> function, int i) {
            super(observer, new MpscLinkedQueue());
            this.WakelockPlusApi = new AtomicReference<>();
            AtomicLong atomicLong = new AtomicLong();
            this.WakelockPlusApiCompanioncodec2 = atomicLong;
            this.WakelockPlusApiCodec = new AtomicBoolean();
            this.Messages_gKt = observableSource;
            this.ToggleMessageCompanion = function;
            this.WakelockPlusApiCompanion = i;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new CompositeDisposable();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new ArrayList();
            atomicLong.lazySet(1L);
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ArtificialStackFrames, disposable)) {
                this.ArtificialStackFrames = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
                if (this.WakelockPlusApiCodec.get()) {
                    return;
                }
                OperatorWindowBoundaryOpenObserver operatorWindowBoundaryOpenObserver = new OperatorWindowBoundaryOpenObserver(this);
                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApi, null, operatorWindowBoundaryOpenObserver)) {
                    this.Messages_gKt.subscribe(operatorWindowBoundaryOpenObserver);
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.FlutterError) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.ColorUtils = th;
            this.FlutterError = true;
            if (this.ToggleMessage.getAndIncrement() == 0) {
                IsEnabledMessage();
            }
            if (this.WakelockPlusApiCompanioncodec2.decrementAndGet() == 0) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.dispose();
            }
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            if (this.ToggleMessage.getAndIncrement() == 0) {
                IsEnabledMessage();
            }
            if (this.WakelockPlusApiCompanioncodec2.decrementAndGet() == 0) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.dispose();
            }
            this.IsEnabledMessageCompanion.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.WakelockPlusApiCodec.compareAndSet(false, true)) {
                DisposableHelper.IsEnabledMessage(this.WakelockPlusApi);
                if (this.WakelockPlusApiCompanioncodec2.decrementAndGet() == 0) {
                    this.ArtificialStackFrames.dispose();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.WakelockPlusApiCodec.get();
        }

        /* JADX WARN: Multi-variable type inference failed */
        final void IsEnabledMessage() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.IsEnabledMessage;
            Observer<? super V> observer = this.IsEnabledMessageCompanion;
            List<UnicastSubject<T>> list = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            int iAddAndGet = 1;
            while (true) {
                boolean z = this.FlutterError;
                Object objPoll = mpscLinkedQueue.poll();
                boolean z2 = objPoll == null;
                if (z && z2) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.dispose();
                    DisposableHelper.IsEnabledMessage(this.WakelockPlusApi);
                    Throwable th = this.ColorUtils;
                    if (th != null) {
                        Iterator<UnicastSubject<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th);
                        }
                    } else {
                        Iterator<UnicastSubject<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                    }
                    list.clear();
                    return;
                }
                if (!z2) {
                    if (objPoll instanceof WindowOperation) {
                        WindowOperation windowOperation = (WindowOperation) objPoll;
                        if (windowOperation.ColorUtilsCompanion != null) {
                            if (list.remove(windowOperation.ColorUtilsCompanion)) {
                                windowOperation.ColorUtilsCompanion.onComplete();
                                if (this.WakelockPlusApiCompanioncodec2.decrementAndGet() == 0) {
                                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.dispose();
                                    DisposableHelper.IsEnabledMessage(this.WakelockPlusApi);
                                    return;
                                }
                            } else {
                                continue;
                            }
                        } else if (!this.WakelockPlusApiCodec.get()) {
                            UnicastSubject<T> unicastSubjectIsEnabledMessage = UnicastSubject.IsEnabledMessage(this.WakelockPlusApiCompanion);
                            list.add(unicastSubjectIsEnabledMessage);
                            observer.onNext(unicastSubjectIsEnabledMessage);
                            try {
                                ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.ToggleMessageCompanion.apply(windowOperation.FlutterError), "The ObservableSource supplied is null");
                                OperatorWindowBoundaryCloseObserver operatorWindowBoundaryCloseObserver = new OperatorWindowBoundaryCloseObserver(this, unicastSubjectIsEnabledMessage);
                                if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(operatorWindowBoundaryCloseObserver)) {
                                    this.WakelockPlusApiCompanioncodec2.getAndIncrement();
                                    observableSource.subscribe(operatorWindowBoundaryCloseObserver);
                                }
                            } catch (Throwable th2) {
                                Exceptions.ColorUtils(th2);
                                this.WakelockPlusApiCodec.set(true);
                                observer.onError(th2);
                            }
                        }
                    } else {
                        Iterator<UnicastSubject<T>> it3 = list.iterator();
                        while (it3.hasNext()) {
                            it3.next().onNext(NotificationLite.ColorUtilsCompanion(objPoll));
                        }
                    }
                } else {
                    iAddAndGet = this.ToggleMessage.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ToggleMessage.get() == 0 && this.ToggleMessage.compareAndSet(0, 1)) {
                Iterator<UnicastSubject<T>> it = this.WakelockPlusApiCompanionExternalSyntheticLambda0.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t);
                }
                if (this.ToggleMessage.addAndGet(-1) == 0) {
                    return;
                }
            } else {
                this.IsEnabledMessage.offer((U) NotificationLite.IsEnabledMessageCompanion(t));
                if (this.ToggleMessage.getAndIncrement() != 0) {
                    return;
                }
            }
            IsEnabledMessage();
        }
    }

    static final class WindowOperation<T, B> {
        final UnicastSubject<T> ColorUtilsCompanion;
        final B FlutterError;

        WindowOperation(UnicastSubject<T> unicastSubject, B b) {
            this.ColorUtilsCompanion = unicastSubject;
            this.FlutterError = b;
        }
    }

    static final class OperatorWindowBoundaryOpenObserver<T, B> extends DisposableObserver<B> {
        final WindowBoundaryMainObserver<T, B, ?> FlutterError;

        OperatorWindowBoundaryOpenObserver(WindowBoundaryMainObserver<T, B, ?> windowBoundaryMainObserver) {
            this.FlutterError = windowBoundaryMainObserver;
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            WindowBoundaryMainObserver<T, B, ?> windowBoundaryMainObserver = this.FlutterError;
            windowBoundaryMainObserver.ArtificialStackFrames.dispose();
            windowBoundaryMainObserver.WakelockPlusApiCompanionExternalSyntheticLambda1.dispose();
            windowBoundaryMainObserver.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.FlutterError.onComplete();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public final void onNext(B b) {
            WindowBoundaryMainObserver<T, B, ?> windowBoundaryMainObserver = this.FlutterError;
            windowBoundaryMainObserver.IsEnabledMessage.offer((U) new WindowOperation(null, b));
            if (windowBoundaryMainObserver.ToggleMessage.getAndIncrement() == 0) {
                windowBoundaryMainObserver.IsEnabledMessage();
            }
        }
    }

    static final class OperatorWindowBoundaryCloseObserver<T, V> extends DisposableObserver<V> {
        boolean ColorUtils;
        final UnicastSubject<T> IsEnabledMessage;
        final WindowBoundaryMainObserver<T, ?, V> IsEnabledMessageCompanion;

        OperatorWindowBoundaryCloseObserver(WindowBoundaryMainObserver<T, ?, V> windowBoundaryMainObserver, UnicastSubject<T> unicastSubject) {
            this.IsEnabledMessageCompanion = windowBoundaryMainObserver;
            this.IsEnabledMessage = unicastSubject;
        }

        @Override // io.reactivex.Observer
        public final void onNext(V v) {
            dispose();
            onComplete();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.ColorUtils) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.ColorUtils = true;
            WindowBoundaryMainObserver<T, ?, V> windowBoundaryMainObserver = this.IsEnabledMessageCompanion;
            windowBoundaryMainObserver.ArtificialStackFrames.dispose();
            windowBoundaryMainObserver.WakelockPlusApiCompanionExternalSyntheticLambda1.dispose();
            windowBoundaryMainObserver.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            WindowBoundaryMainObserver<T, ?, V> windowBoundaryMainObserver = this.IsEnabledMessageCompanion;
            windowBoundaryMainObserver.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion(this);
            windowBoundaryMainObserver.IsEnabledMessage.offer((U) new WindowOperation(this.IsEnabledMessage, null));
            if (windowBoundaryMainObserver.ToggleMessage.getAndIncrement() == 0) {
                windowBoundaryMainObserver.IsEnabledMessage();
            }
        }
    }
}
