package io.reactivex.internal.operators.observable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableBufferTimed<T, U extends Collection<? super T>> extends AbstractObservableWithUpstream<T, U> {
    final int ColorUtils;
    final Callable<U> ColorUtilsCompanion;
    final Scheduler IsEnabledMessage;
    final boolean IsEnabledMessageCompanion;
    final TimeUnit ToggleMessage;
    final long ToggleMessageCompanion;
    final long WakelockPlusApiCompanion;

    public ObservableBufferTimed(ObservableSource<T> observableSource, long j, long j2, TimeUnit timeUnit, Scheduler scheduler, Callable<U> callable, int i, boolean z) {
        super(observableSource);
        this.WakelockPlusApiCompanion = j;
        this.ToggleMessageCompanion = j2;
        this.ToggleMessage = timeUnit;
        this.IsEnabledMessage = scheduler;
        this.ColorUtilsCompanion = callable;
        this.ColorUtils = i;
        this.IsEnabledMessageCompanion = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super U> observer) {
        if (this.WakelockPlusApiCompanion == this.ToggleMessageCompanion && this.ColorUtils == Integer.MAX_VALUE) {
            this.FlutterError.subscribe(new BufferExactUnboundedObserver(new SerializedObserver(observer), this.ColorUtilsCompanion, this.WakelockPlusApiCompanion, this.ToggleMessage, this.IsEnabledMessage));
            return;
        }
        Scheduler.Worker workerCreateWorker = this.IsEnabledMessage.createWorker();
        if (this.WakelockPlusApiCompanion == this.ToggleMessageCompanion) {
            this.FlutterError.subscribe(new BufferExactBoundedObserver(new SerializedObserver(observer), this.ColorUtilsCompanion, this.WakelockPlusApiCompanion, this.ToggleMessage, this.ColorUtils, this.IsEnabledMessageCompanion, workerCreateWorker));
        } else {
            this.FlutterError.subscribe(new BufferSkipBoundedObserver(new SerializedObserver(observer), this.ColorUtilsCompanion, this.WakelockPlusApiCompanion, this.ToggleMessageCompanion, this.ToggleMessage, workerCreateWorker));
        }
    }

    static final class BufferExactUnboundedObserver<T, U extends Collection<? super T>> extends QueueDrainObserver<T, U, U> implements Runnable, Disposable {
        U Messages_gKt;
        final AtomicReference<Disposable> ToggleMessageCompanion;
        final Scheduler WakelockPlusApi;
        final long WakelockPlusApiCodec;
        final Callable<U> WakelockPlusApiCompanion;
        final TimeUnit WakelockPlusApiCompanionExternalSyntheticLambda0;
        Disposable WakelockPlusApiCompanioncodec2;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.internal.observers.QueueDrainObserver, io.reactivex.internal.util.ObservableQueueDrain
        public final /* synthetic */ void FlutterError(Observer observer, Object obj) {
            this.IsEnabledMessageCompanion.onNext((Collection) obj);
        }

        BufferExactUnboundedObserver(Observer<? super U> observer, Callable<U> callable, long j, TimeUnit timeUnit, Scheduler scheduler) {
            super(observer, new MpscLinkedQueue());
            this.ToggleMessageCompanion = new AtomicReference<>();
            this.WakelockPlusApiCompanion = callable;
            this.WakelockPlusApiCodec = j;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = timeUnit;
            this.WakelockPlusApi = scheduler;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApiCompanioncodec2, disposable)) {
                this.WakelockPlusApiCompanioncodec2 = disposable;
                try {
                    this.Messages_gKt = (U) ObjectHelper.ColorUtils(this.WakelockPlusApiCompanion.call(), "The buffer supplied is null");
                    this.IsEnabledMessageCompanion.onSubscribe(this);
                    if (this.ColorUtilsCompanion) {
                        return;
                    }
                    Scheduler scheduler = this.WakelockPlusApi;
                    long j = this.WakelockPlusApiCodec;
                    Disposable disposableSchedulePeriodicallyDirect = scheduler.schedulePeriodicallyDirect(this, j, j, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                    if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ToggleMessageCompanion, null, disposableSchedulePeriodicallyDirect)) {
                        return;
                    }
                    disposableSchedulePeriodicallyDirect.dispose();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    dispose();
                    EmptyDisposable.ColorUtilsCompanion(th, this.IsEnabledMessageCompanion);
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            synchronized (this) {
                U u = this.Messages_gKt;
                if (u == null) {
                    return;
                }
                u.add(t);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            synchronized (this) {
                this.Messages_gKt = null;
            }
            this.IsEnabledMessageCompanion.onError(th);
            DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            U u;
            synchronized (this) {
                u = this.Messages_gKt;
                this.Messages_gKt = null;
            }
            if (u != null) {
                this.IsEnabledMessage.offer(u);
                this.FlutterError = true;
                if (this.ToggleMessage.getAndIncrement() == 0) {
                    QueueDrainHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, this.IsEnabledMessageCompanion, false, null, this);
                }
            }
            DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion);
            this.WakelockPlusApiCompanioncodec2.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ToggleMessageCompanion.get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public final void run() {
            U u;
            try {
                U u2 = (U) ObjectHelper.ColorUtils(this.WakelockPlusApiCompanion.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    u = this.Messages_gKt;
                    if (u != null) {
                        this.Messages_gKt = u2;
                    }
                }
                if (u == null) {
                    DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion);
                } else {
                    ColorUtilsCompanion(u, this);
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.IsEnabledMessageCompanion.onError(th);
                dispose();
            }
        }
    }

    static final class BufferSkipBoundedObserver<T, U extends Collection<? super T>> extends QueueDrainObserver<T, U, U> implements Runnable, Disposable {
        final Scheduler.Worker ArtificialStackFrames;
        final long Messages_gKt;
        final long ToggleMessageCompanion;
        final List<U> WakelockPlusApi;
        Disposable WakelockPlusApiCodec;
        final Callable<U> WakelockPlusApiCompanion;
        final TimeUnit WakelockPlusApiCompanioncodec2;

        @Override // io.reactivex.internal.observers.QueueDrainObserver, io.reactivex.internal.util.ObservableQueueDrain
        public final /* synthetic */ void FlutterError(Observer observer, Object obj) {
            observer.onNext((Collection) obj);
        }

        BufferSkipBoundedObserver(Observer<? super U> observer, Callable<U> callable, long j, long j2, TimeUnit timeUnit, Scheduler.Worker worker) {
            super(observer, new MpscLinkedQueue());
            this.WakelockPlusApiCompanion = callable;
            this.ToggleMessageCompanion = j;
            this.Messages_gKt = j2;
            this.WakelockPlusApiCompanioncodec2 = timeUnit;
            this.ArtificialStackFrames = worker;
            this.WakelockPlusApi = new LinkedList();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApiCodec, disposable)) {
                this.WakelockPlusApiCodec = disposable;
                try {
                    Collection collection = (Collection) ObjectHelper.ColorUtils(this.WakelockPlusApiCompanion.call(), "The buffer supplied is null");
                    this.WakelockPlusApi.add((U) collection);
                    this.IsEnabledMessageCompanion.onSubscribe(this);
                    Scheduler.Worker worker = this.ArtificialStackFrames;
                    long j = this.Messages_gKt;
                    worker.schedulePeriodically(this, j, j, this.WakelockPlusApiCompanioncodec2);
                    this.ArtificialStackFrames.schedule(new RemoveFromBufferEmit(collection), this.ToggleMessageCompanion, this.WakelockPlusApiCompanioncodec2);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    disposable.dispose();
                    EmptyDisposable.ColorUtilsCompanion(th, this.IsEnabledMessageCompanion);
                    this.ArtificialStackFrames.dispose();
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            synchronized (this) {
                Iterator<U> it = this.WakelockPlusApi.iterator();
                while (it.hasNext()) {
                    it.next().add(t);
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.FlutterError = true;
            synchronized (this) {
                this.WakelockPlusApi.clear();
            }
            this.IsEnabledMessageCompanion.onError(th);
            this.ArtificialStackFrames.dispose();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public final void onComplete() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.WakelockPlusApi);
                this.WakelockPlusApi.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.IsEnabledMessage.offer((U) ((Collection) it.next()));
            }
            this.FlutterError = true;
            if (this.ToggleMessage.getAndIncrement() == 0) {
                QueueDrainHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, this.IsEnabledMessageCompanion, false, this.ArtificialStackFrames, this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            synchronized (this) {
                this.WakelockPlusApi.clear();
            }
            this.WakelockPlusApiCodec.dispose();
            this.ArtificialStackFrames.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public final void run() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            try {
                Collection collection = (Collection) ObjectHelper.ColorUtils(this.WakelockPlusApiCompanion.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    if (this.ColorUtilsCompanion) {
                        return;
                    }
                    this.WakelockPlusApi.add((U) collection);
                    this.ArtificialStackFrames.schedule(new RemoveFromBuffer(collection), this.ToggleMessageCompanion, this.WakelockPlusApiCompanioncodec2);
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.IsEnabledMessageCompanion.onError(th);
                dispose();
            }
        }

        final class RemoveFromBuffer implements Runnable {
            private final U FlutterError;

            RemoveFromBuffer(U u) {
                this.FlutterError = u;
            }

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (BufferSkipBoundedObserver.this) {
                    BufferSkipBoundedObserver.this.WakelockPlusApi.remove(this.FlutterError);
                }
                BufferSkipBoundedObserver bufferSkipBoundedObserver = BufferSkipBoundedObserver.this;
                bufferSkipBoundedObserver.FlutterError(this.FlutterError, false, bufferSkipBoundedObserver.ArtificialStackFrames);
            }
        }

        final class RemoveFromBufferEmit implements Runnable {
            private final U IsEnabledMessage;

            RemoveFromBufferEmit(U u) {
                this.IsEnabledMessage = u;
            }

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (BufferSkipBoundedObserver.this) {
                    BufferSkipBoundedObserver.this.WakelockPlusApi.remove(this.IsEnabledMessage);
                }
                BufferSkipBoundedObserver bufferSkipBoundedObserver = BufferSkipBoundedObserver.this;
                bufferSkipBoundedObserver.FlutterError(this.IsEnabledMessage, false, bufferSkipBoundedObserver.ArtificialStackFrames);
            }
        }
    }

    static final class BufferExactBoundedObserver<T, U extends Collection<? super T>> extends QueueDrainObserver<T, U, U> implements Runnable, Disposable {
        long ArtificialStackFrames;
        U Messages_gKt;
        long ToggleMessageCompanion;
        final Callable<U> WakelockPlusApi;
        final boolean WakelockPlusApiCodec;
        final int WakelockPlusApiCompanion;
        final long WakelockPlusApiCompanionExternalSyntheticLambda0;
        final TimeUnit WakelockPlusApiCompanionExternalSyntheticLambda1;
        Disposable WakelockPlusApiCompanioncodec2;
        Disposable _BOUNDARY;
        final Scheduler.Worker _CREATION;

        @Override // io.reactivex.internal.observers.QueueDrainObserver, io.reactivex.internal.util.ObservableQueueDrain
        public final /* synthetic */ void FlutterError(Observer observer, Object obj) {
            observer.onNext((Collection) obj);
        }

        BufferExactBoundedObserver(Observer<? super U> observer, Callable<U> callable, long j, TimeUnit timeUnit, int i, boolean z, Scheduler.Worker worker) {
            super(observer, new MpscLinkedQueue());
            this.WakelockPlusApi = callable;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = j;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = timeUnit;
            this.WakelockPlusApiCompanion = i;
            this.WakelockPlusApiCodec = z;
            this._CREATION = worker;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this._BOUNDARY, disposable)) {
                this._BOUNDARY = disposable;
                try {
                    this.Messages_gKt = (U) ObjectHelper.ColorUtils(this.WakelockPlusApi.call(), "The buffer supplied is null");
                    this.IsEnabledMessageCompanion.onSubscribe(this);
                    Scheduler.Worker worker = this._CREATION;
                    long j = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    this.WakelockPlusApiCompanioncodec2 = worker.schedulePeriodically(this, j, j, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    disposable.dispose();
                    EmptyDisposable.ColorUtilsCompanion(th, this.IsEnabledMessageCompanion);
                    this._CREATION.dispose();
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            synchronized (this) {
                U u = this.Messages_gKt;
                if (u == null) {
                    return;
                }
                u.add(t);
                if (u.size() < this.WakelockPlusApiCompanion) {
                    return;
                }
                this.Messages_gKt = null;
                this.ArtificialStackFrames++;
                if (this.WakelockPlusApiCodec) {
                    this.WakelockPlusApiCompanioncodec2.dispose();
                }
                FlutterError(u, false, this);
                try {
                    U u2 = (U) ObjectHelper.ColorUtils(this.WakelockPlusApi.call(), "The buffer supplied is null");
                    synchronized (this) {
                        this.Messages_gKt = u2;
                        this.ToggleMessageCompanion++;
                    }
                    if (this.WakelockPlusApiCodec) {
                        Scheduler.Worker worker = this._CREATION;
                        long j = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        this.WakelockPlusApiCompanioncodec2 = worker.schedulePeriodically(this, j, j, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                    }
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    this.IsEnabledMessageCompanion.onError(th);
                    dispose();
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            synchronized (this) {
                this.Messages_gKt = null;
            }
            this.IsEnabledMessageCompanion.onError(th);
            this._CREATION.dispose();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            U u;
            this._CREATION.dispose();
            synchronized (this) {
                u = this.Messages_gKt;
                this.Messages_gKt = null;
            }
            if (u != null) {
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
            this._BOUNDARY.dispose();
            this._CREATION.dispose();
            synchronized (this) {
                this.Messages_gKt = null;
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                U u = (U) ObjectHelper.ColorUtils(this.WakelockPlusApi.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    U u2 = this.Messages_gKt;
                    if (u2 != null && this.ArtificialStackFrames == this.ToggleMessageCompanion) {
                        this.Messages_gKt = u;
                        FlutterError(u2, false, this);
                    }
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                dispose();
                this.IsEnabledMessageCompanion.onError(th);
            }
        }
    }
}
