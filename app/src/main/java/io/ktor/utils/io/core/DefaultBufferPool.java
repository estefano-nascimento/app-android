package io.ktor.utils.io.core;

import io.ktor.utils.io.bits.Allocator;
import io.ktor.utils.io.bits.DefaultAllocator;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.pool.DefaultPool;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014"}, d2 = {"Lio/ktor/utils/io/core/DefaultBufferPool;", "Lio/ktor/utils/io/pool/DefaultPool;", "Lio/ktor/utils/io/core/IoBuffer;", "", "bufferSize", "capacity", "Lio/ktor/utils/io/bits/Allocator;", "allocator", "<init>", "(IILio/ktor/utils/io/bits/Allocator;)V", "instance", "clearInstance", "(Lio/ktor/utils/io/core/IoBuffer;)Lio/ktor/utils/io/core/IoBuffer;", "", "disposeInstance", "(Lio/ktor/utils/io/core/IoBuffer;)V", "produceInstance", "()Lio/ktor/utils/io/core/IoBuffer;", "validateInstance", "Lio/ktor/utils/io/bits/Allocator;", "I"}, k = 1, mv = {1, 4, 1})
public final class DefaultBufferPool extends DefaultPool<IoBuffer> {
    private final Allocator allocator;
    private final int bufferSize;

    public /* synthetic */ DefaultBufferPool(int i, int i2, DefaultAllocator defaultAllocator, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 4096 : i, (i3 & 2) != 0 ? 1000 : i2, (i3 & 4) != 0 ? DefaultAllocator.INSTANCE : defaultAllocator);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultBufferPool(int i, int i2, Allocator allocator) {
        super(i2);
        Intrinsics.checkNotNullParameter(allocator, "");
        this.bufferSize = i;
        this.allocator = allocator;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.ktor.utils.io.pool.DefaultPool
    public final IoBuffer produceInstance() {
        return new IoBuffer(this.allocator.mo1585allocSK3TCg8(this.bufferSize), null, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.ktor.utils.io.pool.DefaultPool
    public final void disposeInstance(IoBuffer instance) {
        Intrinsics.checkNotNullParameter(instance, "");
        this.allocator.mo1587free3GNKZMM(instance.getMemory());
        super.disposeInstance(instance);
        instance.unlink$ktor_io();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.ktor.utils.io.pool.DefaultPool
    public final void validateInstance(IoBuffer instance) {
        Intrinsics.checkNotNullParameter(instance, "");
        super.validateInstance(instance);
        if (instance == IoBuffer.INSTANCE.getEmpty()) {
            throw new IllegalStateException("IoBuffer.Empty couldn't be recycled".toString());
        }
        if (instance == IoBuffer.INSTANCE.getEmpty()) {
            throw new IllegalStateException("Empty instance couldn't be recycled".toString());
        }
        if (instance == Buffer.INSTANCE.getEmpty()) {
            throw new IllegalStateException("Empty instance couldn't be recycled".toString());
        }
        if (instance == ChunkBuffer.INSTANCE.getEmpty()) {
            throw new IllegalStateException("Empty instance couldn't be recycled".toString());
        }
        if (instance.getRefCount() != 0) {
            throw new IllegalStateException("Unable to clear buffer: it is still in use.".toString());
        }
        if (instance.getNext() != null) {
            throw new IllegalStateException("Recycled instance shouldn't be a part of a chain.".toString());
        }
        if (instance.getOrigin() != null) {
            throw new IllegalStateException("Recycled instance shouldn't be a view or another buffer.".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.ktor.utils.io.pool.DefaultPool
    public final IoBuffer clearInstance(IoBuffer instance) {
        Intrinsics.checkNotNullParameter(instance, "");
        IoBuffer ioBuffer = (IoBuffer) super.clearInstance(instance);
        ioBuffer.unpark$ktor_io();
        ioBuffer.reset();
        return ioBuffer;
    }

    public DefaultBufferPool() {
        this(0, 0, null, 7, null);
    }
}
