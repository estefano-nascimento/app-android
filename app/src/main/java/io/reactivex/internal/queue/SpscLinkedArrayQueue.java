package io.reactivex.internal.queue;

import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.Pow2;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes5.dex */
public final class SpscLinkedArrayQueue<T> implements SimplePlainQueue<T> {
    static final int ColorUtilsCompanion = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    private static final Object WakelockPlusApi = new Object();
    AtomicReferenceArray<Object> ColorUtils;
    AtomicReferenceArray<Object> FlutterError;
    final int IsEnabledMessage;
    final AtomicLong IsEnabledMessageCompanion;
    int Messages_gKt;
    final AtomicLong ToggleMessage;
    long ToggleMessageCompanion;
    final int WakelockPlusApiCompanion;

    public SpscLinkedArrayQueue(int i) {
        AtomicLong atomicLong = new AtomicLong();
        this.ToggleMessage = atomicLong;
        this.IsEnabledMessageCompanion = new AtomicLong();
        int iIsEnabledMessageCompanion = Pow2.IsEnabledMessageCompanion(Math.max(8, i));
        int i2 = iIsEnabledMessageCompanion - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iIsEnabledMessageCompanion + 1);
        this.FlutterError = atomicReferenceArray;
        this.WakelockPlusApiCompanion = i2;
        this.Messages_gKt = Math.min(iIsEnabledMessageCompanion / 4, ColorUtilsCompanion);
        this.ColorUtils = atomicReferenceArray;
        this.IsEnabledMessage = i2;
        this.ToggleMessageCompanion = iIsEnabledMessageCompanion - 2;
        atomicLong.lazySet(0L);
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(T t) {
        if (t == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray<Object> atomicReferenceArray = this.FlutterError;
        long j = this.ToggleMessage.get();
        int i = this.WakelockPlusApiCompanion;
        int i2 = ((int) j) & i;
        if (j >= this.ToggleMessageCompanion) {
            long j2 = ((long) this.Messages_gKt) + j;
            if (atomicReferenceArray.get(((int) j2) & i) == null) {
                this.ToggleMessageCompanion = j2 - 1;
                atomicReferenceArray.lazySet(i2, t);
                this.ToggleMessage.lazySet(j + 1);
                return true;
            }
            long j3 = j + 1;
            if (atomicReferenceArray.get(((int) j3) & i) == null) {
                atomicReferenceArray.lazySet(i2, t);
                this.ToggleMessage.lazySet(j3);
                return true;
            }
            AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
            this.FlutterError = atomicReferenceArray2;
            this.ToggleMessageCompanion = (((long) i) + j) - 1;
            atomicReferenceArray2.lazySet(i2, t);
            atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
            atomicReferenceArray.lazySet(i2, WakelockPlusApi);
            this.ToggleMessage.lazySet(j3);
            return true;
        }
        atomicReferenceArray.lazySet(i2, t);
        this.ToggleMessage.lazySet(j + 1);
        return true;
    }

    @Override // io.reactivex.internal.fuseable.SimplePlainQueue, io.reactivex.internal.fuseable.SimpleQueue
    public final T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.ColorUtils;
        long j = this.IsEnabledMessageCompanion.get();
        int i = this.IsEnabledMessage;
        int i2 = ((int) j) & i;
        T t = (T) atomicReferenceArray.get(i2);
        boolean z = t == WakelockPlusApi;
        if (t != null && !z) {
            atomicReferenceArray.lazySet(i2, null);
            this.IsEnabledMessageCompanion.lazySet(j + 1);
            return t;
        }
        if (!z) {
            return null;
        }
        int i3 = i + 1;
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i3);
        atomicReferenceArray.lazySet(i3, null);
        this.ColorUtils = atomicReferenceArray2;
        T t2 = (T) atomicReferenceArray2.get(i2);
        if (t2 != null) {
            atomicReferenceArray2.lazySet(i2, null);
            this.IsEnabledMessageCompanion.lazySet(j + 1);
        }
        return t2;
    }

    public final T IsEnabledMessageCompanion() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.ColorUtils;
        long j = this.IsEnabledMessageCompanion.get();
        int i = this.IsEnabledMessage;
        int i2 = ((int) j) & i;
        T t = (T) atomicReferenceArray.get(i2);
        if (t != WakelockPlusApi) {
            return t;
        }
        int i3 = i + 1;
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i3);
        atomicReferenceArray.lazySet(i3, null);
        this.ColorUtils = atomicReferenceArray2;
        return (T) atomicReferenceArray2.get(i2);
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    public final int ColorUtilsCompanion() {
        long j = this.IsEnabledMessageCompanion.get();
        while (true) {
            long j2 = this.ToggleMessage.get();
            long j3 = this.IsEnabledMessageCompanion.get();
            if (j == j3) {
                return (int) (j2 - j3);
            }
            j = j3;
        }
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean isEmpty() {
        return this.ToggleMessage.get() == this.IsEnabledMessageCompanion.get();
    }

    public final boolean IsEnabledMessage(T t, T t2) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.FlutterError;
        long j = this.ToggleMessage.get();
        int i = this.WakelockPlusApiCompanion;
        long j2 = 2 + j;
        if (atomicReferenceArray.get(((int) j2) & i) != null) {
            AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
            this.FlutterError = atomicReferenceArray2;
            int i2 = ((int) j) & i;
            atomicReferenceArray2.lazySet(i2 + 1, t2);
            atomicReferenceArray2.lazySet(i2, t);
            atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
            atomicReferenceArray.lazySet(i2, WakelockPlusApi);
            this.ToggleMessage.lazySet(j2);
        } else {
            int i3 = ((int) j) & i;
            atomicReferenceArray.lazySet(i3 + 1, t2);
            atomicReferenceArray.lazySet(i3, t);
            this.ToggleMessage.lazySet(j2);
        }
        return true;
    }
}
