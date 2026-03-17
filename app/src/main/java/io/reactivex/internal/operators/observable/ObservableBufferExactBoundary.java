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
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableBufferExactBoundary<T, U extends Collection<? super T>, B> extends AbstractObservableWithUpstream<T, U> {
    final Callable<U> ColorUtilsCompanion;
    final ObservableSource<B> IsEnabledMessage;

    public ObservableBufferExactBoundary(ObservableSource<T> observableSource, ObservableSource<B> observableSource2, Callable<U> callable) {
        super(observableSource);
        this.IsEnabledMessage = observableSource2;
        this.ColorUtilsCompanion = callable;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super U> observer) {
        this.FlutterError.subscribe(new BufferExactBoundaryObserver(new SerializedObserver(observer), this.ColorUtilsCompanion, this.IsEnabledMessage));
    }

    static final class BufferExactBoundaryObserver<T, U extends Collection<? super T>, B> extends QueueDrainObserver<T, U, U> implements Observer<T>, Disposable {
        Disposable ArtificialStackFrames;
        final ObservableSource<B> Messages_gKt;
        Disposable ToggleMessageCompanion;
        U WakelockPlusApi;
        final Callable<U> WakelockPlusApiCompanion;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.internal.observers.QueueDrainObserver, io.reactivex.internal.util.ObservableQueueDrain
        public final /* synthetic */ void FlutterError(Observer observer, Object obj) {
            this.IsEnabledMessageCompanion.onNext((Collection) obj);
        }

        BufferExactBoundaryObserver(Observer<? super U> observer, Callable<U> callable, ObservableSource<B> observableSource) {
            super(observer, new MpscLinkedQueue());
            this.WakelockPlusApiCompanion = callable;
            this.Messages_gKt = observableSource;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ArtificialStackFrames, disposable)) {
                this.ArtificialStackFrames = disposable;
                try {
                    this.WakelockPlusApi = (U) ObjectHelper.ColorUtils(this.WakelockPlusApiCompanion.call(), "The buffer supplied is null");
                    BufferBoundaryObserver bufferBoundaryObserver = new BufferBoundaryObserver(this);
                    this.ToggleMessageCompanion = bufferBoundaryObserver;
                    this.IsEnabledMessageCompanion.onSubscribe(this);
                    if (this.ColorUtilsCompanion) {
                        return;
                    }
                    this.Messages_gKt.subscribe(bufferBoundaryObserver);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    this.ColorUtilsCompanion = true;
                    disposable.dispose();
                    EmptyDisposable.ColorUtilsCompanion(th, this.IsEnabledMessageCompanion);
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            synchronized (this) {
                U u = this.WakelockPlusApi;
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
                U u = this.WakelockPlusApi;
                if (u == null) {
                    return;
                }
                this.WakelockPlusApi = null;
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
            this.ToggleMessageCompanion.dispose();
            this.ArtificialStackFrames.dispose();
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
                U u = (U) ObjectHelper.ColorUtils(this.WakelockPlusApiCompanion.call(), "The buffer supplied is null");
                synchronized (this) {
                    U u2 = this.WakelockPlusApi;
                    if (u2 == null) {
                        return;
                    }
                    this.WakelockPlusApi = u;
                    ColorUtilsCompanion(u2, this);
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                dispose();
                this.IsEnabledMessageCompanion.onError(th);
            }
        }
    }

    static final class BufferBoundaryObserver<T, U extends Collection<? super T>, B> extends DisposableObserver<B> {
        final BufferExactBoundaryObserver<T, U, B> IsEnabledMessage;

        BufferBoundaryObserver(BufferExactBoundaryObserver<T, U, B> bufferExactBoundaryObserver) {
            this.IsEnabledMessage = bufferExactBoundaryObserver;
        }

        @Override // io.reactivex.Observer
        public final void onNext(B b) {
            this.IsEnabledMessage.IsEnabledMessage();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.IsEnabledMessage.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.IsEnabledMessage.onComplete();
        }
    }
}
