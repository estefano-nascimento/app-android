package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableBufferBoundarySupplier<T, U extends Collection<? super T>, B> extends AbstractObservableWithUpstream<T, U> {
    final Callable<U> IsEnabledMessage;
    final Callable<? extends ObservableSource<B>> IsEnabledMessageCompanion;

    public ObservableBufferBoundarySupplier(ObservableSource<T> observableSource, Callable<? extends ObservableSource<B>> callable, Callable<U> callable2) {
        super(observableSource);
        this.IsEnabledMessageCompanion = callable;
        this.IsEnabledMessage = callable2;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super U> observer) {
        this.FlutterError.subscribe(new BufferBoundarySupplierObserver(new SerializedObserver(observer), this.IsEnabledMessage, this.IsEnabledMessageCompanion));
    }

    static final class BufferBoundarySupplierObserver<T, U extends Collection<? super T>, B> extends QueueDrainObserver<T, U, U> implements Observer<T>, Disposable {
        final Callable<U> Messages_gKt;
        final AtomicReference<Disposable> ToggleMessageCompanion;
        final Callable<? extends ObservableSource<B>> WakelockPlusApi;
        U WakelockPlusApiCompanion;
        Disposable WakelockPlusApiCompanionExternalSyntheticLambda0;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.internal.observers.QueueDrainObserver, io.reactivex.internal.util.ObservableQueueDrain
        public final /* synthetic */ void FlutterError(Observer observer, Object obj) {
            this.IsEnabledMessageCompanion.onNext((Collection) obj);
        }

        BufferBoundarySupplierObserver(Observer<? super U> observer, Callable<U> callable, Callable<? extends ObservableSource<B>> callable2) {
            super(observer, new MpscLinkedQueue());
            this.ToggleMessageCompanion = new AtomicReference<>();
            this.Messages_gKt = callable;
            this.WakelockPlusApi = callable2;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0, disposable)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = disposable;
                Observer<? super V> observer = this.IsEnabledMessageCompanion;
                try {
                    this.WakelockPlusApiCompanion = (U) ObjectHelper.ColorUtils(this.Messages_gKt.call(), "The buffer supplied is null");
                    try {
                        ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.WakelockPlusApi.call(), "The boundary ObservableSource supplied is null");
                        BufferBoundaryObserver bufferBoundaryObserver = new BufferBoundaryObserver(this);
                        this.ToggleMessageCompanion.set(bufferBoundaryObserver);
                        observer.onSubscribe(this);
                        if (this.ColorUtilsCompanion) {
                            return;
                        }
                        observableSource.subscribe(bufferBoundaryObserver);
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        this.ColorUtilsCompanion = true;
                        disposable.dispose();
                        EmptyDisposable.ColorUtilsCompanion(th, observer);
                    }
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    this.ColorUtilsCompanion = true;
                    disposable.dispose();
                    EmptyDisposable.ColorUtilsCompanion(th2, observer);
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            synchronized (this) {
                U u = this.WakelockPlusApiCompanion;
                if (u == null) {
                    return;
                }
                u.add(t);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            dispose();
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            synchronized (this) {
                U u = this.WakelockPlusApiCompanion;
                if (u == null) {
                    return;
                }
                this.WakelockPlusApiCompanion = null;
                this.IsEnabledMessage.offer(u);
                this.FlutterError = true;
                if (this.ToggleMessage.getAndIncrement() == 0) {
                    QueueDrainHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, this.IsEnabledMessageCompanion, false, this, this);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.dispose();
            DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion);
            if (this.ToggleMessage.getAndIncrement() == 0) {
                this.IsEnabledMessage.clear();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion;
        }

        final void IsEnabledMessage() {
            try {
                U u = (U) ObjectHelper.ColorUtils(this.Messages_gKt.call(), "The buffer supplied is null");
                try {
                    ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.WakelockPlusApi.call(), "The boundary ObservableSource supplied is null");
                    BufferBoundaryObserver bufferBoundaryObserver = new BufferBoundaryObserver(this);
                    if (DisposableHelper.ColorUtilsCompanion(this.ToggleMessageCompanion, bufferBoundaryObserver)) {
                        synchronized (this) {
                            U u2 = this.WakelockPlusApiCompanion;
                            if (u2 == null) {
                                return;
                            }
                            this.WakelockPlusApiCompanion = u;
                            observableSource.subscribe(bufferBoundaryObserver);
                            ColorUtilsCompanion(u2, this);
                        }
                    }
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    this.ColorUtilsCompanion = true;
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.dispose();
                    this.IsEnabledMessageCompanion.onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                dispose();
                this.IsEnabledMessageCompanion.onError(th2);
            }
        }
    }

    static final class BufferBoundaryObserver<T, U extends Collection<? super T>, B> extends DisposableObserver<B> {
        boolean ColorUtilsCompanion;
        final BufferBoundarySupplierObserver<T, U, B> FlutterError;

        BufferBoundaryObserver(BufferBoundarySupplierObserver<T, U, B> bufferBoundarySupplierObserver) {
            this.FlutterError = bufferBoundarySupplierObserver;
        }

        @Override // io.reactivex.Observer
        public final void onNext(B b) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            dispose();
            this.FlutterError.IsEnabledMessage();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtilsCompanion = true;
                this.FlutterError.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            this.FlutterError.IsEnabledMessage();
        }
    }
}
