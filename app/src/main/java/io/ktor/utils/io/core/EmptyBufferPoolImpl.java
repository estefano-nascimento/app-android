package io.ktor.utils.io.core;

import io.ktor.utils.io.pool.NoPoolImpl;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/utils/io/core/EmptyBufferPoolImpl;", "Lio/ktor/utils/io/pool/NoPoolImpl;", "Lio/ktor/utils/io/core/IoBuffer;", "<init>", "()V", "borrow", "()Lio/ktor/utils/io/core/IoBuffer;"}, k = 1, mv = {1, 4, 1})
public final class EmptyBufferPoolImpl extends NoPoolImpl<IoBuffer> {
    public static final EmptyBufferPoolImpl INSTANCE = new EmptyBufferPoolImpl();

    private EmptyBufferPoolImpl() {
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final IoBuffer borrow() {
        return IoBuffer.INSTANCE.getEmpty();
    }
}
