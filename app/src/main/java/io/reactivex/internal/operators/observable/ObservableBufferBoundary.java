package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableBufferBoundary<T, U extends Collection<? super T>, Open, Close> extends AbstractObservableWithUpstream<T, U> {
    final Function<? super Open, ? extends ObservableSource<? extends Close>> ColorUtils;
    final Callable<U> IsEnabledMessage;
    final ObservableSource<? extends Open> IsEnabledMessageCompanion;

    public ObservableBufferBoundary(ObservableSource<T> observableSource, ObservableSource<? extends Open> observableSource2, Function<? super Open, ? extends ObservableSource<? extends Close>> function, Callable<U> callable) {
        super(observableSource);
        this.IsEnabledMessageCompanion = observableSource2;
        this.ColorUtils = function;
        this.IsEnabledMessage = callable;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super U> observer) {
        BufferBoundaryObserver bufferBoundaryObserver = new BufferBoundaryObserver(observer, this.IsEnabledMessageCompanion, this.ColorUtils, this.IsEnabledMessage);
        observer.onSubscribe(bufferBoundaryObserver);
        this.FlutterError.subscribe(bufferBoundaryObserver);
    }

    static final class BufferBoundaryObserver<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements Observer<T>, Disposable {
        final Function<? super Open, ? extends ObservableSource<? extends Close>> ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final ObservableSource<? extends Open> FlutterError;
        final Callable<C> IsEnabledMessage;
        final Observer<? super C> ToggleMessage;
        volatile boolean WakelockPlusApi;
        long WakelockPlusApiCompanion;
        final SpscLinkedArrayQueue<C> WakelockPlusApiCompanioncodec2 = new SpscLinkedArrayQueue<>(Observable.bufferSize());
        final CompositeDisposable Messages_gKt = new CompositeDisposable();
        final AtomicReference<Disposable> WakelockPlusApiCodec = new AtomicReference<>();
        Map<Long, C> IsEnabledMessageCompanion = new LinkedHashMap();
        final AtomicThrowable ToggleMessageCompanion = new AtomicThrowable();

        BufferBoundaryObserver(Observer<? super C> observer, ObservableSource<? extends Open> observableSource, Function<? super Open, ? extends ObservableSource<? extends Close>> function, Callable<C> callable) {
            this.ToggleMessage = observer;
            this.IsEnabledMessage = callable;
            this.FlutterError = observableSource;
            this.ColorUtils = function;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCodec, disposable)) {
                BufferOpenObserver bufferOpenObserver = new BufferOpenObserver(this);
                this.Messages_gKt.ColorUtilsCompanion(bufferOpenObserver);
                this.FlutterError.subscribe(bufferOpenObserver);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            synchronized (this) {
                Map<Long, C> map = this.IsEnabledMessageCompanion;
                if (map == null) {
                    return;
                }
                Iterator<C> it = map.values().iterator();
                while (it.hasNext()) {
                    it.next().add(t);
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.Messages_gKt.dispose();
            synchronized (this) {
                Map<Long, C> map = this.IsEnabledMessageCompanion;
                if (map == null) {
                    return;
                }
                Iterator<C> it = map.values().iterator();
                while (it.hasNext()) {
                    this.WakelockPlusApiCompanioncodec2.offer(it.next());
                }
                this.IsEnabledMessageCompanion = null;
                this.WakelockPlusApi = true;
                FlutterError();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCodec)) {
                this.ColorUtilsCompanion = true;
                this.Messages_gKt.dispose();
                synchronized (this) {
                    this.IsEnabledMessageCompanion = null;
                }
                if (getAndIncrement() != 0) {
                    this.WakelockPlusApiCompanioncodec2.clear();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(this.WakelockPlusApiCodec.get());
        }

        final void FlutterError(BufferCloseObserver<T, C> bufferCloseObserver, long j) {
            boolean z;
            this.Messages_gKt.IsEnabledMessageCompanion(bufferCloseObserver);
            if (this.Messages_gKt.IsEnabledMessageCompanion() == 0) {
                DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCodec);
                z = true;
            } else {
                z = false;
            }
            synchronized (this) {
                Map<Long, C> map = this.IsEnabledMessageCompanion;
                if (map == null) {
                    return;
                }
                this.WakelockPlusApiCompanioncodec2.offer(map.remove(Long.valueOf(j)));
                if (z) {
                    this.WakelockPlusApi = true;
                }
                FlutterError();
            }
        }

        final void FlutterError() {
            if (getAndIncrement() != 0) {
                return;
            }
            Observer<? super C> observer = this.ToggleMessage;
            SpscLinkedArrayQueue<C> spscLinkedArrayQueue = this.WakelockPlusApiCompanioncodec2;
            int iAddAndGet = 1;
            while (!this.ColorUtilsCompanion) {
                boolean z = this.WakelockPlusApi;
                if (z && this.ToggleMessageCompanion.get() != null) {
                    spscLinkedArrayQueue.clear();
                    observer.onError(ExceptionHelper.ColorUtils(this.ToggleMessageCompanion));
                    return;
                }
                C cPoll = spscLinkedArrayQueue.poll();
                boolean z2 = cPoll == null;
                if (z && z2) {
                    observer.onComplete();
                    return;
                } else if (!z2) {
                    observer.onNext(cPoll);
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            spscLinkedArrayQueue.clear();
        }

        static final class BufferOpenObserver<Open> extends AtomicReference<Disposable> implements Observer<Open>, Disposable {
            final BufferBoundaryObserver<?, ?, Open, ?> IsEnabledMessageCompanion;

            BufferOpenObserver(BufferBoundaryObserver<?, ?, Open, ?> bufferBoundaryObserver) {
                this.IsEnabledMessageCompanion = bufferBoundaryObserver;
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.Observer
            public final void onNext(Open open) {
                BufferBoundaryObserver<?, ?, Open, ?> bufferBoundaryObserver = this.IsEnabledMessageCompanion;
                try {
                    Collection collection = (Collection) ObjectHelper.ColorUtils(bufferBoundaryObserver.IsEnabledMessage.call(), "The bufferSupplier returned a null Collection");
                    ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(bufferBoundaryObserver.ColorUtils.apply(open), "The bufferClose returned a null ObservableSource");
                    long j = bufferBoundaryObserver.WakelockPlusApiCompanion;
                    bufferBoundaryObserver.WakelockPlusApiCompanion = 1 + j;
                    synchronized (bufferBoundaryObserver) {
                        Map<Long, C> map = bufferBoundaryObserver.IsEnabledMessageCompanion;
                        if (map == null) {
                            return;
                        }
                        map.put(Long.valueOf(j), (C) collection);
                        BufferCloseObserver bufferCloseObserver = new BufferCloseObserver(bufferBoundaryObserver, j);
                        bufferBoundaryObserver.Messages_gKt.ColorUtilsCompanion(bufferCloseObserver);
                        observableSource.subscribe(bufferCloseObserver);
                    }
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    DisposableHelper.IsEnabledMessage(bufferBoundaryObserver.WakelockPlusApiCodec);
                    bufferBoundaryObserver.onError(th);
                }
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                lazySet(DisposableHelper.DISPOSED);
                BufferBoundaryObserver<?, ?, Open, ?> bufferBoundaryObserver = this.IsEnabledMessageCompanion;
                DisposableHelper.IsEnabledMessage(bufferBoundaryObserver.WakelockPlusApiCodec);
                bufferBoundaryObserver.Messages_gKt.IsEnabledMessageCompanion(this);
                bufferBoundaryObserver.onError(th);
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                lazySet(DisposableHelper.DISPOSED);
                BufferBoundaryObserver<?, ?, Open, ?> bufferBoundaryObserver = this.IsEnabledMessageCompanion;
                bufferBoundaryObserver.Messages_gKt.IsEnabledMessageCompanion(this);
                if (bufferBoundaryObserver.Messages_gKt.IsEnabledMessageCompanion() == 0) {
                    DisposableHelper.IsEnabledMessage(bufferBoundaryObserver.WakelockPlusApiCodec);
                    bufferBoundaryObserver.WakelockPlusApi = true;
                    bufferBoundaryObserver.FlutterError();
                }
            }

            @Override // io.reactivex.disposables.Disposable
            public final void dispose() {
                DisposableHelper.IsEnabledMessage(this);
            }

            @Override // io.reactivex.disposables.Disposable
            public final boolean isDisposed() {
                return get() == DisposableHelper.DISPOSED;
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessageCompanion, th)) {
                this.Messages_gKt.dispose();
                synchronized (this) {
                    this.IsEnabledMessageCompanion = null;
                }
                this.WakelockPlusApi = true;
                FlutterError();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }

    static final class BufferCloseObserver<T, C extends Collection<? super T>> extends AtomicReference<Disposable> implements Observer<Object>, Disposable {
        final long ColorUtilsCompanion;
        final BufferBoundaryObserver<T, C, ?, ?> FlutterError;

        BufferCloseObserver(BufferBoundaryObserver<T, C, ?, ?> bufferBoundaryObserver, long j) {
            this.FlutterError = bufferBoundaryObserver;
            this.ColorUtilsCompanion = j;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(Object obj) {
            Disposable disposable = get();
            if (disposable != DisposableHelper.DISPOSED) {
                lazySet(DisposableHelper.DISPOSED);
                disposable.dispose();
                this.FlutterError.FlutterError(this, this.ColorUtilsCompanion);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (get() != DisposableHelper.DISPOSED) {
                lazySet(DisposableHelper.DISPOSED);
                BufferBoundaryObserver<T, C, ?, ?> bufferBoundaryObserver = this.FlutterError;
                DisposableHelper.IsEnabledMessage(bufferBoundaryObserver.WakelockPlusApiCodec);
                bufferBoundaryObserver.Messages_gKt.IsEnabledMessageCompanion(this);
                bufferBoundaryObserver.onError(th);
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (get() != DisposableHelper.DISPOSED) {
                lazySet(DisposableHelper.DISPOSED);
                this.FlutterError.FlutterError(this, this.ColorUtilsCompanion);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }
    }
}
