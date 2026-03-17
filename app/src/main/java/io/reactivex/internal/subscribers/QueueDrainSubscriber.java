package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.QueueDrain;
import io.reactivex.internal.util.QueueDrainHelper;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public abstract class QueueDrainSubscriber<T, U, V> extends QueueDrainSubscriberPad4 implements FlowableSubscriber<T>, QueueDrain<U, V> {
    protected final Subscriber<? super V> ICustomTabsCallback;
    protected Throwable ICustomTabsCallbackDefault;
    public volatile boolean WakelockPlusApiCodec;
    protected volatile boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final SimplePlainQueue<U> _BOUNDARY;

    public boolean ColorUtilsCompanion(Subscriber<? super V> subscriber, U u) {
        return false;
    }

    public QueueDrainSubscriber(Subscriber<? super V> subscriber, SimplePlainQueue<U> simplePlainQueue) {
        this.ICustomTabsCallback = subscriber;
        this._BOUNDARY = simplePlainQueue;
    }

    @Override // io.reactivex.internal.util.QueueDrain
    public final int ColorUtilsCompanion(int i) {
        return this.CoroutineDebuggingKt.addAndGet(i);
    }

    @Override // io.reactivex.internal.util.QueueDrain
    public final long ToggleMessageCompanion() {
        return this._CREATION.get();
    }

    @Override // io.reactivex.internal.util.QueueDrain
    public final long WakelockPlusApi() {
        return this._CREATION.addAndGet(-1L);
    }

    protected final void ColorUtilsCompanion(U u, Disposable disposable) {
        Subscriber<? super V> subscriber = this.ICustomTabsCallback;
        SimplePlainQueue<U> simplePlainQueue = this._BOUNDARY;
        if (this.CoroutineDebuggingKt.get() == 0 && this.CoroutineDebuggingKt.compareAndSet(0, 1)) {
            long j = this._CREATION.get();
            if (j != 0) {
                if (ColorUtilsCompanion(subscriber, u) && j != Long.MAX_VALUE) {
                    this._CREATION.addAndGet(-1L);
                }
                if (this.CoroutineDebuggingKt.addAndGet(-1) == 0) {
                    return;
                }
            } else {
                disposable.dispose();
                subscriber.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            }
        } else {
            simplePlainQueue.offer(u);
            if (this.CoroutineDebuggingKt.getAndIncrement() != 0) {
                return;
            }
        }
        QueueDrainHelper.ColorUtils(simplePlainQueue, subscriber, false, disposable, this);
    }

    public final void ColorUtils(U u, boolean z, Disposable disposable) {
        Subscriber<? super V> subscriber = this.ICustomTabsCallback;
        SimplePlainQueue<U> simplePlainQueue = this._BOUNDARY;
        if (this.CoroutineDebuggingKt.get() == 0 && this.CoroutineDebuggingKt.compareAndSet(0, 1)) {
            long j = this._CREATION.get();
            if (j != 0) {
                if (simplePlainQueue.isEmpty()) {
                    if (ColorUtilsCompanion(subscriber, u) && j != Long.MAX_VALUE) {
                        this._CREATION.addAndGet(-1L);
                    }
                    if (this.CoroutineDebuggingKt.addAndGet(-1) == 0) {
                        return;
                    }
                } else {
                    simplePlainQueue.offer(u);
                }
            } else {
                this.WakelockPlusApiCodec = true;
                disposable.dispose();
                subscriber.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            }
        } else {
            simplePlainQueue.offer(u);
            if (this.CoroutineDebuggingKt.getAndIncrement() != 0) {
                return;
            }
        }
        QueueDrainHelper.ColorUtils(simplePlainQueue, subscriber, false, disposable, this);
    }

    @Override // io.reactivex.internal.util.QueueDrain
    public final Throwable ColorUtils() {
        return this.ICustomTabsCallbackDefault;
    }

    @Override // io.reactivex.internal.util.QueueDrain
    public final boolean IsEnabledMessage() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // io.reactivex.internal.util.QueueDrain
    public final boolean ColorUtilsCompanion() {
        return this.WakelockPlusApiCodec;
    }
}
