package io.ktor.utils.io.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001*B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0013J\r\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0013J\r\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0015J\r\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u0013J\u0015\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010!\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b#\u0010\u001fJ\u0015\u0010$\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b$\u0010\u001fJ\u0015\u0010%\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b%\u0010\"R\u0016\u0010&\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b(\u0010'R\u0016\u0010)\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'"}, d2 = {"Lio/ktor/utils/io/internal/RingBufferCapacity;", "", "", "totalCapacity", "<init>", "(I)V", "n", "", "completeRead", "pending", "", "completeReadOverflow", "(II)Ljava/lang/Void;", "remaining", "update", "(III)Ljava/lang/Void;", "completeWrite", "", "flush", "()Z", "forceLockForRelease", "()V", "isEmpty", "isFull", "resetForRead", "resetForWrite", "", "toString", "()Ljava/lang/String;", "tryLockForRelease", "tryReadAtLeast", "(I)I", "tryReadAtMost", "tryReadExact", "(I)Z", "tryWriteAtLeast", "tryWriteAtMost", "tryWriteExact", "availableForRead", "I", "availableForWrite", "pendingToFlush", "Companion"}, k = 1, mv = {1, 4, 1})
public final class RingBufferCapacity {
    private static final AtomicIntegerFieldUpdater<RingBufferCapacity> AvailableForRead;
    private static final AtomicIntegerFieldUpdater<RingBufferCapacity> AvailableForWrite;
    private static final AtomicIntegerFieldUpdater<RingBufferCapacity> PendingToFlush;
    public volatile int availableForRead;
    public volatile int availableForWrite;
    public volatile int pendingToFlush;
    private final int totalCapacity;

    public RingBufferCapacity(int i) {
        this.totalCapacity = i;
        this.availableForWrite = i;
    }

    public final int tryReadAtLeast(int n) {
        int i;
        AtomicIntegerFieldUpdater<RingBufferCapacity> atomicIntegerFieldUpdater = AvailableForRead;
        do {
            i = this.availableForRead;
            if (i < n) {
                return 0;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 0));
        return i;
    }

    public final boolean tryReadExact(int n) {
        int i;
        AtomicIntegerFieldUpdater<RingBufferCapacity> atomicIntegerFieldUpdater = AvailableForRead;
        do {
            i = this.availableForRead;
            if (i < n) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i - n));
        return true;
    }

    public final int tryReadAtMost(int n) {
        int i;
        int iMin;
        AtomicIntegerFieldUpdater<RingBufferCapacity> atomicIntegerFieldUpdater = AvailableForRead;
        do {
            i = this.availableForRead;
            iMin = Math.min(n, i);
            if (iMin == 0) {
                return 0;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i - iMin));
        return iMin;
    }

    public final int tryWriteAtLeast(int n) {
        int i;
        AtomicIntegerFieldUpdater<RingBufferCapacity> atomicIntegerFieldUpdater = AvailableForWrite;
        do {
            i = this.availableForWrite;
            if (i < n) {
                return 0;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 0));
        return i;
    }

    public final boolean tryWriteExact(int n) {
        int i;
        AtomicIntegerFieldUpdater<RingBufferCapacity> atomicIntegerFieldUpdater = AvailableForWrite;
        do {
            i = this.availableForWrite;
            if (i < n) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i - n));
        return true;
    }

    public final int tryWriteAtMost(int n) {
        int i;
        int iMin;
        AtomicIntegerFieldUpdater<RingBufferCapacity> atomicIntegerFieldUpdater = AvailableForWrite;
        do {
            i = this.availableForWrite;
            iMin = Math.min(n, i);
            if (iMin == 0) {
                return 0;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i - iMin));
        return iMin;
    }

    public final void completeRead(int n) {
        int i;
        int i2;
        int i3 = this.totalCapacity;
        AtomicIntegerFieldUpdater<RingBufferCapacity> atomicIntegerFieldUpdater = AvailableForWrite;
        do {
            i = this.availableForWrite;
            i2 = i + n;
            if (i2 > i3) {
                completeReadOverflow(i, i2, n);
                throw new KotlinNothingValueException();
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i2));
    }

    private final Void completeReadOverflow(int remaining, int update, int n) {
        StringBuilder sb = new StringBuilder("Completed read overflow: ");
        sb.append(remaining);
        sb.append(" + ");
        sb.append(n);
        sb.append(" = ");
        sb.append(update);
        sb.append(" > ");
        sb.append(this.totalCapacity);
        throw new IllegalArgumentException(sb.toString());
    }

    public final void completeWrite(int n) {
        int i;
        int i2;
        int i3 = this.totalCapacity;
        AtomicIntegerFieldUpdater<RingBufferCapacity> atomicIntegerFieldUpdater = PendingToFlush;
        do {
            i = this.pendingToFlush;
            i2 = i + n;
            if (i2 > i3) {
                completeReadOverflow(i, n);
                throw new KotlinNothingValueException();
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i2));
    }

    private final Void completeReadOverflow(int pending, int n) {
        StringBuilder sb = new StringBuilder("Complete write overflow: ");
        sb.append(pending);
        sb.append(" + ");
        sb.append(n);
        sb.append(" > ");
        sb.append(this.totalCapacity);
        throw new IllegalArgumentException(sb.toString());
    }

    public final boolean flush() {
        int i;
        int i2;
        AtomicIntegerFieldUpdater<RingBufferCapacity> atomicIntegerFieldUpdater = AvailableForRead;
        int andSet = PendingToFlush.getAndSet(this, 0);
        do {
            i = this.availableForRead;
            i2 = i + andSet;
            if (i == i2) {
                break;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i2));
        return i2 > 0;
    }

    public final boolean tryLockForRelease() {
        int i;
        AtomicIntegerFieldUpdater<RingBufferCapacity> atomicIntegerFieldUpdater = AvailableForWrite;
        do {
            i = this.availableForWrite;
            if (this.pendingToFlush > 0 || this.availableForRead > 0 || i != this.totalCapacity) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 0));
        return true;
    }

    public final void forceLockForRelease() {
        AvailableForWrite.getAndSet(this, 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RingBufferCapacity[read: ");
        sb.append(this.availableForRead);
        sb.append(", write: ");
        sb.append(this.availableForWrite);
        sb.append(", flush: ");
        sb.append(this.pendingToFlush);
        sb.append(", capacity: ");
        sb.append(this.totalCapacity);
        sb.append(" ]");
        return sb.toString();
    }

    static {
        AtomicIntegerFieldUpdater<RingBufferCapacity> atomicIntegerFieldUpdaterNewUpdater = AtomicIntegerFieldUpdater.newUpdater(RingBufferCapacity.class, RingBufferCapacity$Companion$AvailableForRead$1.INSTANCE.getName());
        Intrinsics.checkNotNullExpressionValue(atomicIntegerFieldUpdaterNewUpdater, "");
        AvailableForRead = atomicIntegerFieldUpdaterNewUpdater;
        AtomicIntegerFieldUpdater<RingBufferCapacity> atomicIntegerFieldUpdaterNewUpdater2 = AtomicIntegerFieldUpdater.newUpdater(RingBufferCapacity.class, RingBufferCapacity$Companion$AvailableForWrite$1.INSTANCE.getName());
        Intrinsics.checkNotNullExpressionValue(atomicIntegerFieldUpdaterNewUpdater2, "");
        AvailableForWrite = atomicIntegerFieldUpdaterNewUpdater2;
        AtomicIntegerFieldUpdater<RingBufferCapacity> atomicIntegerFieldUpdaterNewUpdater3 = AtomicIntegerFieldUpdater.newUpdater(RingBufferCapacity.class, RingBufferCapacity$Companion$PendingToFlush$1.INSTANCE.getName());
        Intrinsics.checkNotNullExpressionValue(atomicIntegerFieldUpdaterNewUpdater3, "");
        PendingToFlush = atomicIntegerFieldUpdaterNewUpdater3;
    }

    public final void resetForWrite() {
        this.availableForRead = 0;
        this.availableForWrite = this.totalCapacity;
        this.pendingToFlush = 0;
    }

    public final void resetForRead() {
        this.availableForRead = this.totalCapacity;
        this.availableForWrite = 0;
        this.pendingToFlush = 0;
    }

    public final boolean isFull() {
        return this.availableForWrite == 0;
    }

    public final boolean isEmpty() {
        return this.availableForWrite == this.totalCapacity;
    }
}
