package io.reactivex.internal.subscriptions;

import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public class DeferredScalarSubscription<T> extends BasicIntQueueSubscription<T> {
    protected T ArtificialStackFrames;
    protected final Subscriber<? super T> Messages_gKt;

    public DeferredScalarSubscription(Subscriber<? super T> subscriber) {
        this.Messages_gKt = subscriber;
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        T t;
        if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
            do {
                int i = get();
                if ((i & (-2)) != 0) {
                    return;
                }
                if (i == 1) {
                    if (!compareAndSet(1, 3) || (t = this.ArtificialStackFrames) == null) {
                        return;
                    }
                    this.ArtificialStackFrames = null;
                    Subscriber<? super T> subscriber = this.Messages_gKt;
                    subscriber.onNext(t);
                    if (get() != 4) {
                        subscriber.onComplete();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(0, 2));
        }
    }

    public final void ColorUtils(T t) {
        int i = get();
        while (i != 8) {
            if ((i & (-3)) != 0) {
                return;
            }
            if (i == 2) {
                lazySet(3);
                Subscriber<? super T> subscriber = this.Messages_gKt;
                subscriber.onNext(t);
                if (get() != 4) {
                    subscriber.onComplete();
                    return;
                }
                return;
            }
            this.ArtificialStackFrames = t;
            if (compareAndSet(0, 1)) {
                return;
            }
            i = get();
            if (i == 4) {
                this.ArtificialStackFrames = null;
                return;
            }
        }
        this.ArtificialStackFrames = t;
        lazySet(16);
        Subscriber<? super T> subscriber2 = this.Messages_gKt;
        subscriber2.onNext(t);
        if (get() != 4) {
            subscriber2.onComplete();
        }
    }

    @Override // io.reactivex.internal.fuseable.QueueFuseable
    public final int ColorUtilsCompanion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final T poll() {
        if (get() != 16) {
            return null;
        }
        lazySet(32);
        T t = this.ArtificialStackFrames;
        this.ArtificialStackFrames = null;
        return t;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final void clear() {
        lazySet(32);
        this.ArtificialStackFrames = null;
    }

    public void cancel() {
        set(4);
        this.ArtificialStackFrames = null;
    }
}
