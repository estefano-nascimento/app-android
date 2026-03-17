package io.reactivex.subjects;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Observer;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class UnicastSubject<T> extends Subject<T> {
    volatile boolean ColorUtils;
    final AtomicReference<Observer<? super T>> ColorUtilsCompanion;
    final boolean FlutterError;
    volatile boolean IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    final AtomicReference<Runnable> Messages_gKt;
    final AtomicBoolean ToggleMessage;
    Throwable ToggleMessageCompanion;
    final SpscLinkedArrayQueue<T> WakelockPlusApi;
    final BasicIntQueueDisposable<T> WakelockPlusApiCompanion;

    @CheckReturnValue
    public static <T> UnicastSubject<T> IsEnabledMessageCompanion() {
        return new UnicastSubject<>(bufferSize());
    }

    @CheckReturnValue
    public static <T> UnicastSubject<T> IsEnabledMessage(int i) {
        return new UnicastSubject<>(i);
    }

    @CheckReturnValue
    public static <T> UnicastSubject<T> ColorUtilsCompanion(int i, Runnable runnable) {
        return new UnicastSubject<>(i, runnable);
    }

    private UnicastSubject(int i) {
        this.WakelockPlusApi = new SpscLinkedArrayQueue<>(ObjectHelper.IsEnabledMessageCompanion(i, "capacityHint"));
        this.Messages_gKt = new AtomicReference<>();
        this.FlutterError = true;
        this.ColorUtilsCompanion = new AtomicReference<>();
        this.ToggleMessage = new AtomicBoolean();
        this.WakelockPlusApiCompanion = new UnicastQueueDisposable();
    }

    private UnicastSubject(int i, Runnable runnable) {
        this.WakelockPlusApi = new SpscLinkedArrayQueue<>(ObjectHelper.IsEnabledMessageCompanion(i, "capacityHint"));
        this.Messages_gKt = new AtomicReference<>(ObjectHelper.ColorUtils(runnable, "onTerminate"));
        this.FlutterError = true;
        this.ColorUtilsCompanion = new AtomicReference<>();
        this.ToggleMessage = new AtomicBoolean();
        this.WakelockPlusApiCompanion = new UnicastQueueDisposable();
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        if (!this.ToggleMessage.get() && this.ToggleMessage.compareAndSet(false, true)) {
            observer.onSubscribe(this.WakelockPlusApiCompanion);
            this.ColorUtilsCompanion.lazySet(observer);
            if (this.ColorUtils) {
                this.ColorUtilsCompanion.lazySet(null);
                return;
            } else {
                FlutterError();
                return;
            }
        }
        EmptyDisposable.ColorUtilsCompanion(new IllegalStateException("Only a single observer allowed."), observer);
    }

    final void ColorUtilsCompanion() {
        Runnable runnable = this.Messages_gKt.get();
        if (runnable == null || !PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.Messages_gKt, runnable, null)) {
            return;
        }
        runnable.run();
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (this.IsEnabledMessage || this.ColorUtils) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t) {
        ObjectHelper.ColorUtils((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.IsEnabledMessage || this.ColorUtils) {
            return;
        }
        this.WakelockPlusApi.offer(t);
        FlutterError();
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        ObjectHelper.ColorUtils(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.IsEnabledMessage || this.ColorUtils) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            return;
        }
        this.ToggleMessageCompanion = th;
        this.IsEnabledMessage = true;
        ColorUtilsCompanion();
        FlutterError();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.IsEnabledMessage || this.ColorUtils) {
            return;
        }
        this.IsEnabledMessage = true;
        ColorUtilsCompanion();
        FlutterError();
    }

    private boolean FlutterError(SimpleQueue<T> simpleQueue, Observer<? super T> observer) {
        Throwable th = this.ToggleMessageCompanion;
        if (th == null) {
            return false;
        }
        this.ColorUtilsCompanion.lazySet(null);
        simpleQueue.clear();
        observer.onError(th);
        return true;
    }

    private void FlutterError() {
        if (this.WakelockPlusApiCompanion.getAndIncrement() != 0) {
            return;
        }
        Observer<? super T> observer = this.ColorUtilsCompanion.get();
        int iAddAndGet = 1;
        while (observer == null) {
            iAddAndGet = this.WakelockPlusApiCompanion.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                observer = this.ColorUtilsCompanion.get();
            }
        }
        if (this.IsEnabledMessageCompanion) {
            SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.WakelockPlusApi;
            boolean z = this.FlutterError;
            int iAddAndGet2 = 1;
            while (!this.ColorUtils) {
                boolean z2 = this.IsEnabledMessage;
                if ((!z) && z2 && FlutterError(spscLinkedArrayQueue, observer)) {
                    return;
                }
                observer.onNext(null);
                if (!z2) {
                    iAddAndGet2 = this.WakelockPlusApiCompanion.addAndGet(-iAddAndGet2);
                    if (iAddAndGet2 == 0) {
                        return;
                    }
                } else {
                    this.ColorUtilsCompanion.lazySet(null);
                    Throwable th = this.ToggleMessageCompanion;
                    if (th != null) {
                        observer.onError(th);
                        return;
                    } else {
                        observer.onComplete();
                        return;
                    }
                }
            }
            this.ColorUtilsCompanion.lazySet(null);
            spscLinkedArrayQueue.clear();
            return;
        }
        SpscLinkedArrayQueue<T> spscLinkedArrayQueue2 = this.WakelockPlusApi;
        boolean z3 = this.FlutterError;
        boolean z4 = true;
        int iAddAndGet3 = 1;
        while (!this.ColorUtils) {
            boolean z5 = this.IsEnabledMessage;
            T tPoll = this.WakelockPlusApi.poll();
            boolean z6 = tPoll == null;
            if (z5) {
                if ((!z3) && z4) {
                    if (FlutterError(spscLinkedArrayQueue2, observer)) {
                        return;
                    } else {
                        z4 = false;
                    }
                }
                if (z6) {
                    this.ColorUtilsCompanion.lazySet(null);
                    Throwable th2 = this.ToggleMessageCompanion;
                    if (th2 != null) {
                        observer.onError(th2);
                        return;
                    } else {
                        observer.onComplete();
                        return;
                    }
                }
            }
            if (!z6) {
                observer.onNext(tPoll);
            } else {
                iAddAndGet3 = this.WakelockPlusApiCompanion.addAndGet(-iAddAndGet3);
                if (iAddAndGet3 == 0) {
                    return;
                }
            }
        }
        this.ColorUtilsCompanion.lazySet(null);
        spscLinkedArrayQueue2.clear();
    }

    final class UnicastQueueDisposable extends BasicIntQueueDisposable<T> {
        UnicastQueueDisposable() {
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            UnicastSubject.this.IsEnabledMessageCompanion = true;
            return 2;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            return UnicastSubject.this.WakelockPlusApi.poll();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return UnicastSubject.this.WakelockPlusApi.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            UnicastSubject.this.WakelockPlusApi.clear();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (UnicastSubject.this.ColorUtils) {
                return;
            }
            UnicastSubject.this.ColorUtils = true;
            UnicastSubject.this.ColorUtilsCompanion();
            UnicastSubject.this.ColorUtilsCompanion.lazySet(null);
            if (UnicastSubject.this.WakelockPlusApiCompanion.getAndIncrement() == 0) {
                UnicastSubject.this.ColorUtilsCompanion.lazySet(null);
                UnicastSubject.this.WakelockPlusApi.clear();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return UnicastSubject.this.ColorUtils;
        }
    }
}
