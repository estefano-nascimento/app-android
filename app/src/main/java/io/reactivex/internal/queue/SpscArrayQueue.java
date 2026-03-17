package io.reactivex.internal.queue;

import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.Pow2;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes5.dex */
public final class SpscArrayQueue<E> extends AtomicReferenceArray<E> implements SimplePlainQueue<E> {
    private static final Integer Messages_gKt = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    final AtomicLong ColorUtils;
    final AtomicLong ColorUtilsCompanion;
    long FlutterError;
    final int IsEnabledMessage;
    final int IsEnabledMessageCompanion;

    public SpscArrayQueue(int i) {
        super(Pow2.IsEnabledMessageCompanion(i));
        this.IsEnabledMessageCompanion = length() - 1;
        this.ColorUtils = new AtomicLong();
        this.ColorUtilsCompanion = new AtomicLong();
        this.IsEnabledMessage = Math.min(i / 4, Messages_gKt.intValue());
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(E e) {
        if (e == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        int i = this.IsEnabledMessageCompanion;
        long j = this.ColorUtils.get();
        int i2 = ((int) j) & i;
        if (j >= this.FlutterError) {
            long j2 = ((long) this.IsEnabledMessage) + j;
            if (get(i & ((int) j2)) == null) {
                this.FlutterError = j2;
            } else if (get(i2) != null) {
                return false;
            }
        }
        lazySet(i2, e);
        this.ColorUtils.lazySet(j + 1);
        return true;
    }

    @Override // io.reactivex.internal.fuseable.SimplePlainQueue, io.reactivex.internal.fuseable.SimpleQueue
    public final E poll() {
        long j = this.ColorUtilsCompanion.get();
        int i = ((int) j) & this.IsEnabledMessageCompanion;
        E e = get(i);
        if (e == null) {
            return null;
        }
        this.ColorUtilsCompanion.lazySet(j + 1);
        lazySet(i, null);
        return e;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean isEmpty() {
        return this.ColorUtils.get() == this.ColorUtilsCompanion.get();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }
}
