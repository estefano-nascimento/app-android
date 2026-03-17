package io.ktor.utils.io.core;

import com.adobe.marketing.mobile.internal.CoreConstants;
import io.ktor.http.ContentDisposition;
import io.ktor.utils.io.bits.DefaultAllocator;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.pool.ObjectPool;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a@\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\b\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a:\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\n\u001a\u00020\t2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\b\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u000b\u001a@\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\f0\u00012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\b\u0005H\u0080\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\b\"\u0014\u0010\u000e\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"&\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00018\u0001X\u0080\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b\u009920\u0001"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/Buffer;", "pool", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "withBuffer", "(Lio/ktor/utils/io/pool/ObjectPool;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", ContentDisposition.Parameters.Size, "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "withChunkBuffer", "DEFAULT_BUFFER_SIZE", "I", "Lio/ktor/utils/io/core/IoBuffer;", "DefaultChunkedBufferPool", "Lio/ktor/utils/io/pool/ObjectPool;", "getDefaultChunkedBufferPool", "()Lio/ktor/utils/io/pool/ObjectPool;", "getDefaultChunkedBufferPool$annotations", "()V"}, k = 2, mv = {1, 4, 1})
public final class BufferFactoryKt {
    public static final int DEFAULT_BUFFER_SIZE = 4096;
    private static final ObjectPool<IoBuffer> DefaultChunkedBufferPool = new DefaultBufferPool(0, 0, null, 7, null);

    public static /* synthetic */ void getDefaultChunkedBufferPool$annotations() {
    }

    @ExperimentalIoApi
    public static final <R> R withBuffer(int i, Function1<? super Buffer, ? extends R> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        return function1.invoke(new Buffer(DefaultAllocator.INSTANCE.mo1585allocSK3TCg8(i), null));
    }

    @ExperimentalIoApi
    public static final <R> R withBuffer(ObjectPool<Buffer> objectPool, Function1<? super Buffer, ? extends R> function1) {
        Intrinsics.checkNotNullParameter(objectPool, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Buffer bufferBorrow = objectPool.borrow();
        try {
            return function1.invoke(bufferBorrow);
        } finally {
            InlineMarker.finallyStart(1);
            objectPool.recycle(bufferBorrow);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final <R> R withChunkBuffer(ObjectPool<ChunkBuffer> objectPool, Function1<? super ChunkBuffer, ? extends R> function1) {
        Intrinsics.checkNotNullParameter(objectPool, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ChunkBuffer chunkBufferBorrow = objectPool.borrow();
        try {
            return function1.invoke(chunkBufferBorrow);
        } finally {
            InlineMarker.finallyStart(1);
            chunkBufferBorrow.release(objectPool);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final ObjectPool<IoBuffer> getDefaultChunkedBufferPool() {
        return DefaultChunkedBufferPool;
    }
}
