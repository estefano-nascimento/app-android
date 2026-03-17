package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableSkipLastTimed<T> extends AbstractObservableWithUpstream<T, T> {
    final int ColorUtils;
    final long ColorUtilsCompanion;
    final boolean IsEnabledMessage;
    final Scheduler IsEnabledMessageCompanion;
    final TimeUnit WakelockPlusApi;

    public ObservableSkipLastTimed(ObservableSource<T> observableSource, long j, TimeUnit timeUnit, Scheduler scheduler, int i, boolean z) {
        super(observableSource);
        this.ColorUtilsCompanion = j;
        this.WakelockPlusApi = timeUnit;
        this.IsEnabledMessageCompanion = scheduler;
        this.ColorUtils = i;
        this.IsEnabledMessage = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new SkipLastTimedObserver(observer, this.ColorUtilsCompanion, this.WakelockPlusApi, this.IsEnabledMessageCompanion, this.ColorUtils, this.IsEnabledMessage));
    }

    static final class SkipLastTimedObserver<T> extends AtomicInteger implements Observer<T>, Disposable {
        volatile boolean ColorUtils;
        final boolean ColorUtilsCompanion;
        volatile boolean FlutterError;
        Throwable IsEnabledMessage;
        final Observer<? super T> IsEnabledMessageCompanion;
        Disposable Messages_gKt;
        final SpscLinkedArrayQueue<Object> ToggleMessage;
        final TimeUnit ToggleMessageCompanion;
        final long WakelockPlusApi;
        final Scheduler WakelockPlusApiCompanion;

        SkipLastTimedObserver(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler scheduler, int i, boolean z) {
            this.IsEnabledMessageCompanion = observer;
            this.WakelockPlusApi = j;
            this.ToggleMessageCompanion = timeUnit;
            this.WakelockPlusApiCompanion = scheduler;
            this.ToggleMessage = new SpscLinkedArrayQueue<>(i);
            this.ColorUtilsCompanion = z;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.Messages_gKt, disposable)) {
                this.Messages_gKt = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.ToggleMessage.IsEnabledMessage(Long.valueOf(this.WakelockPlusApiCompanion.now(this.ToggleMessageCompanion)), t);
            IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.IsEnabledMessage = th;
            this.FlutterError = true;
            IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.FlutterError = true;
            IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            this.Messages_gKt.dispose();
            if (getAndIncrement() == 0) {
                this.ToggleMessage.clear();
            }
        }

        private void IsEnabledMessageCompanion() {
            if (getAndIncrement() != 0) {
                return;
            }
            Observer<? super T> observer = this.IsEnabledMessageCompanion;
            SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.ToggleMessage;
            boolean z = this.ColorUtilsCompanion;
            TimeUnit timeUnit = this.ToggleMessageCompanion;
            Scheduler scheduler = this.WakelockPlusApiCompanion;
            long j = this.WakelockPlusApi;
            int iAddAndGet = 1;
            while (!this.ColorUtils) {
                boolean z2 = this.FlutterError;
                Long l = (Long) spscLinkedArrayQueue.IsEnabledMessageCompanion();
                boolean z3 = l == null;
                long jNow = scheduler.now(timeUnit);
                if (!z3 && l.longValue() > jNow - j) {
                    z3 = true;
                }
                if (z2) {
                    if (!z) {
                        Throwable th = this.IsEnabledMessage;
                        if (th != null) {
                            this.ToggleMessage.clear();
                            observer.onError(th);
                            return;
                        } else if (z3) {
                            observer.onComplete();
                            return;
                        }
                    } else if (z3) {
                        Throwable th2 = this.IsEnabledMessage;
                        if (th2 != null) {
                            observer.onError(th2);
                            return;
                        } else {
                            observer.onComplete();
                            return;
                        }
                    }
                }
                if (!z3) {
                    spscLinkedArrayQueue.poll();
                    observer.onNext(spscLinkedArrayQueue.poll());
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            this.ToggleMessage.clear();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils;
        }
    }
}
