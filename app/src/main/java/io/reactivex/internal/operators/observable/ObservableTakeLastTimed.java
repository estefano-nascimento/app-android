package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableTakeLastTimed<T> extends AbstractObservableWithUpstream<T, T> {
    final long ColorUtils;
    final int ColorUtilsCompanion;
    final boolean IsEnabledMessage;
    final Scheduler IsEnabledMessageCompanion;
    final TimeUnit Messages_gKt;
    final long ToggleMessageCompanion;

    public ObservableTakeLastTimed(ObservableSource<T> observableSource, long j, long j2, TimeUnit timeUnit, Scheduler scheduler, int i, boolean z) {
        super(observableSource);
        this.ColorUtils = j;
        this.ToggleMessageCompanion = j2;
        this.Messages_gKt = timeUnit;
        this.IsEnabledMessageCompanion = scheduler;
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessage = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new TakeLastTimedObserver(observer, this.ColorUtils, this.ToggleMessageCompanion, this.Messages_gKt, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage));
    }

    static final class TakeLastTimedObserver<T> extends AtomicBoolean implements Observer<T>, Disposable {
        final boolean ColorUtils;
        Throwable ColorUtilsCompanion;
        final long FlutterError;
        volatile boolean IsEnabledMessage;
        final Observer<? super T> IsEnabledMessageCompanion;
        final TimeUnit Messages_gKt;
        final SpscLinkedArrayQueue<Object> ToggleMessage;
        final long ToggleMessageCompanion;
        final Scheduler WakelockPlusApi;
        Disposable WakelockPlusApiCompanion;

        TakeLastTimedObserver(Observer<? super T> observer, long j, long j2, TimeUnit timeUnit, Scheduler scheduler, int i, boolean z) {
            this.IsEnabledMessageCompanion = observer;
            this.FlutterError = j;
            this.ToggleMessageCompanion = j2;
            this.Messages_gKt = timeUnit;
            this.WakelockPlusApi = scheduler;
            this.ToggleMessage = new SpscLinkedArrayQueue<>(i);
            this.ColorUtils = z;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApiCompanion, disposable)) {
                this.WakelockPlusApiCompanion = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.ToggleMessage;
            long jNow = this.WakelockPlusApi.now(this.Messages_gKt);
            long j = this.ToggleMessageCompanion;
            long j2 = this.FlutterError;
            boolean z = j2 == Long.MAX_VALUE;
            spscLinkedArrayQueue.IsEnabledMessage(Long.valueOf(jNow), t);
            while (!spscLinkedArrayQueue.isEmpty()) {
                if (((Long) spscLinkedArrayQueue.IsEnabledMessageCompanion()).longValue() > jNow - j && (z || (spscLinkedArrayQueue.ColorUtilsCompanion() >> 1) <= j2)) {
                    return;
                }
                spscLinkedArrayQueue.poll();
                spscLinkedArrayQueue.poll();
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion = th;
            ColorUtils();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            ColorUtils();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            this.WakelockPlusApiCompanion.dispose();
            if (compareAndSet(false, true)) {
                this.ToggleMessage.clear();
            }
        }

        private void ColorUtils() {
            Throwable th;
            if (compareAndSet(false, true)) {
                Observer<? super T> observer = this.IsEnabledMessageCompanion;
                SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.ToggleMessage;
                boolean z = this.ColorUtils;
                while (!this.IsEnabledMessage) {
                    if (!z && (th = this.ColorUtilsCompanion) != null) {
                        spscLinkedArrayQueue.clear();
                        observer.onError(th);
                        return;
                    }
                    Object objPoll = spscLinkedArrayQueue.poll();
                    if (objPoll == null) {
                        Throwable th2 = this.ColorUtilsCompanion;
                        if (th2 != null) {
                            observer.onError(th2);
                            return;
                        } else {
                            observer.onComplete();
                            return;
                        }
                    }
                    Object objPoll2 = spscLinkedArrayQueue.poll();
                    if (((Long) objPoll).longValue() >= this.WakelockPlusApi.now(this.Messages_gKt) - this.ToggleMessageCompanion) {
                        observer.onNext(objPoll2);
                    }
                }
                spscLinkedArrayQueue.clear();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage;
        }
    }
}
