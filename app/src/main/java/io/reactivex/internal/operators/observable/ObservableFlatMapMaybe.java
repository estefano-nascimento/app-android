package io.reactivex.internal.operators.observable;

import defpackage.ColorUtils;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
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
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableFlatMapMaybe<T, R> extends AbstractObservableWithUpstream<T, R> {
    final Function<? super T, ? extends MaybeSource<? extends R>> ColorUtils;
    final boolean IsEnabledMessageCompanion;

    public ObservableFlatMapMaybe(ObservableSource<T> observableSource, Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z) {
        super(observableSource);
        this.ColorUtils = function;
        this.IsEnabledMessageCompanion = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        this.FlutterError.subscribe(new FlatMapMaybeObserver(observer, this.ColorUtils, this.IsEnabledMessageCompanion));
    }

    static final class FlatMapMaybeObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
        volatile boolean ColorUtilsCompanion;
        final boolean FlutterError;
        final Observer<? super R> IsEnabledMessage;
        Disposable ToggleMessageCompanion;
        final Function<? super T, ? extends MaybeSource<? extends R>> WakelockPlusApi;
        final CompositeDisposable Messages_gKt = new CompositeDisposable();
        final AtomicThrowable IsEnabledMessageCompanion = new AtomicThrowable();
        final AtomicInteger ColorUtils = new AtomicInteger(1);
        final AtomicReference<SpscLinkedArrayQueue<R>> WakelockPlusApiCompanion = new AtomicReference<>();

        FlatMapMaybeObserver(Observer<? super R> observer, Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z) {
            this.IsEnabledMessage = observer;
            this.WakelockPlusApi = function;
            this.FlutterError = z;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ToggleMessageCompanion, disposable)) {
                this.ToggleMessageCompanion = disposable;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            try {
                MaybeSource maybeSource = (MaybeSource) ObjectHelper.ColorUtils(this.WakelockPlusApi.apply(t), "The mapper returned a null MaybeSource");
                this.ColorUtils.getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (this.ColorUtilsCompanion || !this.Messages_gKt.ColorUtilsCompanion(innerObserver)) {
                    return;
                }
                maybeSource.subscribe(innerObserver);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ToggleMessageCompanion.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtils.decrementAndGet();
            if (ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, th)) {
                if (!this.FlutterError) {
                    this.Messages_gKt.dispose();
                }
                if (getAndIncrement() == 0) {
                    IsEnabledMessage();
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.ColorUtils.decrementAndGet();
            if (getAndIncrement() == 0) {
                IsEnabledMessage();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion = true;
            this.ToggleMessageCompanion.dispose();
            this.Messages_gKt.dispose();
        }

        final void IsEnabledMessage() {
            Observer<? super R> observer = this.IsEnabledMessage;
            AtomicInteger atomicInteger = this.ColorUtils;
            AtomicReference<SpscLinkedArrayQueue<R>> atomicReference = this.WakelockPlusApiCompanion;
            int iAddAndGet = 1;
            while (!this.ColorUtilsCompanion) {
                if (this.FlutterError || this.IsEnabledMessageCompanion.get() == null) {
                    boolean z = atomicInteger.get() == 0;
                    SpscLinkedArrayQueue<R> spscLinkedArrayQueue = atomicReference.get();
                    ColorUtils colorUtilsPoll = spscLinkedArrayQueue != null ? spscLinkedArrayQueue.poll() : null;
                    boolean z2 = colorUtilsPoll == null;
                    if (z && z2) {
                        Throwable thColorUtils = ExceptionHelper.ColorUtils(this.IsEnabledMessageCompanion);
                        if (thColorUtils != null) {
                            observer.onError(thColorUtils);
                            return;
                        } else {
                            observer.onComplete();
                            return;
                        }
                    }
                    if (!z2) {
                        observer.onNext(colorUtilsPoll);
                    } else {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                } else {
                    Throwable thColorUtils2 = ExceptionHelper.ColorUtils(this.IsEnabledMessageCompanion);
                    SpscLinkedArrayQueue<R> spscLinkedArrayQueue2 = this.WakelockPlusApiCompanion.get();
                    if (spscLinkedArrayQueue2 != null) {
                        spscLinkedArrayQueue2.clear();
                    }
                    observer.onError(thColorUtils2);
                    return;
                }
            }
            SpscLinkedArrayQueue<R> spscLinkedArrayQueue3 = this.WakelockPlusApiCompanion.get();
            if (spscLinkedArrayQueue3 != null) {
                spscLinkedArrayQueue3.clear();
            }
        }

        final class InnerObserver extends AtomicReference<Disposable> implements MaybeObserver<R>, Disposable {
            InnerObserver() {
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            /* JADX WARN: Removed duplicated region for block: B:42:? A[SYNTHETIC] */
            @Override // io.reactivex.MaybeObserver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onSuccess(R r5) {
                /*
                    r4 = this;
                    io.reactivex.internal.operators.observable.ObservableFlatMapMaybe$FlatMapMaybeObserver r0 = io.reactivex.internal.operators.observable.ObservableFlatMapMaybe.FlatMapMaybeObserver.this
                    io.reactivex.disposables.CompositeDisposable r1 = r0.Messages_gKt
                    r1.IsEnabledMessageCompanion(r4)
                    int r1 = r0.get()
                    if (r1 != 0) goto L50
                    r1 = 0
                    r2 = 1
                    boolean r3 = r0.compareAndSet(r1, r2)
                    if (r3 == 0) goto L50
                    io.reactivex.Observer<? super R> r3 = r0.IsEnabledMessage
                    r3.onNext(r5)
                    java.util.concurrent.atomic.AtomicInteger r5 = r0.ColorUtils
                    int r5 = r5.decrementAndGet()
                    if (r5 != 0) goto L23
                    r1 = r2
                L23:
                    java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.queue.SpscLinkedArrayQueue<R>> r5 = r0.WakelockPlusApiCompanion
                    java.lang.Object r5 = r5.get()
                    io.reactivex.internal.queue.SpscLinkedArrayQueue r5 = (io.reactivex.internal.queue.SpscLinkedArrayQueue) r5
                    if (r1 == 0) goto L49
                    if (r5 == 0) goto L35
                    boolean r5 = r5.isEmpty()
                    if (r5 == 0) goto L49
                L35:
                    io.reactivex.internal.util.AtomicThrowable r5 = r0.IsEnabledMessageCompanion
                    java.lang.Throwable r5 = io.reactivex.internal.util.ExceptionHelper.ColorUtils(r5)
                    if (r5 == 0) goto L43
                    io.reactivex.Observer<? super R> r0 = r0.IsEnabledMessage
                    r0.onError(r5)
                    return
                L43:
                    io.reactivex.Observer<? super R> r5 = r0.IsEnabledMessage
                    r5.onComplete()
                    return
                L49:
                    int r5 = r0.decrementAndGet()
                    if (r5 != 0) goto L7d
                    return
                L50:
                    java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.queue.SpscLinkedArrayQueue<R>> r1 = r0.WakelockPlusApiCompanion
                    java.lang.Object r1 = r1.get()
                    io.reactivex.internal.queue.SpscLinkedArrayQueue r1 = (io.reactivex.internal.queue.SpscLinkedArrayQueue) r1
                    if (r1 == 0) goto L5b
                    goto L6d
                L5b:
                    io.reactivex.internal.queue.SpscLinkedArrayQueue r1 = new io.reactivex.internal.queue.SpscLinkedArrayQueue
                    int r2 = io.reactivex.Observable.bufferSize()
                    r1.<init>(r2)
                    java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.queue.SpscLinkedArrayQueue<R>> r2 = r0.WakelockPlusApiCompanion
                    r3 = 0
                    boolean r2 = androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(r2, r3, r1)
                    if (r2 == 0) goto L50
                L6d:
                    monitor-enter(r1)
                    r1.offer(r5)     // Catch: java.lang.Throwable -> L81
                    monitor-exit(r1)
                    java.util.concurrent.atomic.AtomicInteger r5 = r0.ColorUtils
                    r5.decrementAndGet()
                    int r5 = r0.getAndIncrement()
                    if (r5 != 0) goto L80
                L7d:
                    r0.IsEnabledMessage()
                L80:
                    return
                L81:
                    r5 = move-exception
                    monitor-exit(r1)
                    throw r5
                */
                throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableFlatMapMaybe.FlatMapMaybeObserver.InnerObserver.onSuccess(java.lang.Object):void");
            }

            @Override // io.reactivex.MaybeObserver
            public final void onError(Throwable th) {
                FlatMapMaybeObserver flatMapMaybeObserver = FlatMapMaybeObserver.this;
                flatMapMaybeObserver.Messages_gKt.IsEnabledMessageCompanion(this);
                if (ExceptionHelper.IsEnabledMessageCompanion(flatMapMaybeObserver.IsEnabledMessageCompanion, th)) {
                    if (!flatMapMaybeObserver.FlutterError) {
                        flatMapMaybeObserver.ToggleMessageCompanion.dispose();
                        flatMapMaybeObserver.Messages_gKt.dispose();
                    }
                    flatMapMaybeObserver.ColorUtils.decrementAndGet();
                    if (flatMapMaybeObserver.getAndIncrement() == 0) {
                        flatMapMaybeObserver.IsEnabledMessage();
                        return;
                    }
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onComplete() {
                FlatMapMaybeObserver flatMapMaybeObserver = FlatMapMaybeObserver.this;
                flatMapMaybeObserver.Messages_gKt.IsEnabledMessageCompanion(this);
                if (flatMapMaybeObserver.get() == 0) {
                    if (flatMapMaybeObserver.compareAndSet(0, 1)) {
                        boolean z = flatMapMaybeObserver.ColorUtils.decrementAndGet() == 0;
                        SpscLinkedArrayQueue<R> spscLinkedArrayQueue = flatMapMaybeObserver.WakelockPlusApiCompanion.get();
                        if (!z || (spscLinkedArrayQueue != null && !spscLinkedArrayQueue.isEmpty())) {
                            if (flatMapMaybeObserver.decrementAndGet() != 0) {
                                flatMapMaybeObserver.IsEnabledMessage();
                                return;
                            }
                            return;
                        } else {
                            Throwable thColorUtils = ExceptionHelper.ColorUtils(flatMapMaybeObserver.IsEnabledMessageCompanion);
                            if (thColorUtils != null) {
                                flatMapMaybeObserver.IsEnabledMessage.onError(thColorUtils);
                                return;
                            } else {
                                flatMapMaybeObserver.IsEnabledMessage.onComplete();
                                return;
                            }
                        }
                    }
                }
                flatMapMaybeObserver.ColorUtils.decrementAndGet();
                if (flatMapMaybeObserver.getAndIncrement() == 0) {
                    flatMapMaybeObserver.IsEnabledMessage();
                }
            }

            @Override // io.reactivex.disposables.Disposable
            public final boolean isDisposed() {
                return DisposableHelper.FlutterError(get());
            }

            @Override // io.reactivex.disposables.Disposable
            public final void dispose() {
                DisposableHelper.IsEnabledMessage(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion;
        }
    }
}
