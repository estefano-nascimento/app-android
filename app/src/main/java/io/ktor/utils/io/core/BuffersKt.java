package io.ktor.utils.io.core;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.DangerousInternalIoApi;
import io.ktor.utils.io.core.internal.UnsafeKt;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0014\u0010\u0006\u001a\u00020\u0005*\u00020\u0002H\u0080\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001c\u0010\n\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0080\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a$\u0010\r\u001a\u00020\f*\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0082\u0010¢\u0006\u0004\b\r\u0010\u0011\u001a\u0014\u0010\u0012\u001a\u00020\f*\u00020\fH\u0080\u0010¢\u0006\u0004\b\u0012\u0010\u000e\u001a8\u0010\u0016\u001a\u00020\u0014*\u00020\f2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00140\u0013H\u0080\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0014\u0010\u0019\u001a\u00020\u0018*\u00020\fH\u0080\u0010¢\u0006\u0004\b\u0019\u0010\u001a\u001a>\u0010$\u001a\u00020\u0002*\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0000ø\u0001\u0001¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010'\u001a\u00020&*\u00020\u001b2\b\b\u0002\u0010%\u001a\u00020\u0005¢\u0006\u0004\b'\u0010(\u001a$\u0010+\u001a\u00020\u0014*\u0004\u0018\u00010\f2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\f0)H\u0080\u0010¢\u0006\u0004\b+\u0010,\u001a!\u0010-\u001a\u00020\u0014*\u00020\u00002\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00000)H\u0000¢\u0006\u0004\b-\u0010.\u001a\u0013\u0010\u0003\u001a\u00020\u0002*\u00020\fH\u0007¢\u0006\u0004\b\u0003\u0010/\u001a\u001c\u0010\u0003\u001a\u00020\u0002*\u00020\f2\u0006\u00100\u001a\u00020\u0002H\u0082\u0010¢\u0006\u0004\b\u0003\u00101\u0082\u0002\u000b\n\u0005\b\u009920\u0001\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/core/IoBuffer;", "buffer", "", "remainingAll", "(Lio/ktor/utils/io/core/IoBuffer;)J", "", "coerceAtMostMaxInt", "(J)I", "", "message", "coerceAtMostMaxIntOrFail", "(JLjava/lang/String;)I", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "copyAll", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", TtmlNode.TAG_HEAD, "prev", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "findTail", "Lkotlin/Function1;", "", "block", "forEachChunk", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lkotlin/jvm/functions/Function1;)V", "", "isEmpty", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)Z", "Lio/ktor/utils/io/core/Buffer;", "Lio/ktor/utils/io/bits/Memory;", FirebaseAnalytics.Param.DESTINATION, "destinationOffset", "offset", "min", "max", "peekTo-xGV-KfY", "(Lio/ktor/utils/io/core/Buffer;Ljava/nio/ByteBuffer;JJJJ)J", "peekTo", "count", "", "readBytes", "(Lio/ktor/utils/io/core/Buffer;I)[B", "Lio/ktor/utils/io/pool/ObjectPool;", "pool", "releaseAll", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/pool/ObjectPool;)V", "releaseImpl", "(Lio/ktor/utils/io/core/IoBuffer;Lio/ktor/utils/io/pool/ObjectPool;)V", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)J", "n", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;J)J"}, k = 2, mv = {1, 4, 1})
public final class BuffersKt {
    public static final byte[] readBytes(Buffer buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "");
        if (i == 0) {
            return UnsafeKt.EmptyByteArray;
        }
        byte[] bArr = new byte[i];
        BufferPrimitivesKt.readFully$default(buffer, bArr, 0, 0, 6, (Object) null);
        return bArr;
    }

    public static final void releaseImpl(IoBuffer ioBuffer, ObjectPool<IoBuffer> objectPool) {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        Intrinsics.checkNotNullParameter(objectPool, "");
        if (ioBuffer.release$ktor_io()) {
            ChunkBuffer origin = ioBuffer.getOrigin();
            if (origin instanceof IoBuffer) {
                ioBuffer.unlink$ktor_io();
                ((IoBuffer) origin).release(objectPool);
            } else {
                objectPool.recycle(ioBuffer);
            }
        }
    }

    public static final void releaseAll(ChunkBuffer chunkBuffer, ObjectPool<ChunkBuffer> objectPool) {
        while (true) {
            Intrinsics.checkNotNullParameter(objectPool, "");
            if (chunkBuffer == null) {
                return;
            }
            ChunkBuffer chunkBufferCleanNext = chunkBuffer.cleanNext();
            chunkBuffer.release(objectPool);
            chunkBuffer = chunkBufferCleanNext;
        }
    }

    public static final void forEachChunk(ChunkBuffer chunkBuffer, Function1<? super ChunkBuffer, Unit> function1) {
        Intrinsics.checkNotNullParameter(chunkBuffer, "");
        Intrinsics.checkNotNullParameter(function1, "");
        do {
            function1.invoke(chunkBuffer);
            chunkBuffer = chunkBuffer.getNext();
        } while (chunkBuffer != null);
    }

    public static final ChunkBuffer copyAll(ChunkBuffer chunkBuffer) {
        Intrinsics.checkNotNullParameter(chunkBuffer, "");
        ChunkBuffer chunkBufferMakeView = chunkBuffer.makeView();
        ChunkBuffer next = chunkBuffer.getNext();
        return next != null ? copyAll(next, chunkBufferMakeView, chunkBufferMakeView) : chunkBufferMakeView;
    }

    private static final ChunkBuffer copyAll(ChunkBuffer chunkBuffer, ChunkBuffer chunkBuffer2, ChunkBuffer chunkBuffer3) {
        while (true) {
            ChunkBuffer chunkBufferMakeView = chunkBuffer.makeView();
            chunkBuffer3.setNext(chunkBufferMakeView);
            chunkBuffer = chunkBuffer.getNext();
            if (chunkBuffer == null) {
                return chunkBuffer2;
            }
            chunkBuffer3 = chunkBufferMakeView;
        }
    }

    public static final ChunkBuffer findTail(ChunkBuffer chunkBuffer) {
        while (true) {
            Intrinsics.checkNotNullParameter(chunkBuffer, "");
            ChunkBuffer next = chunkBuffer.getNext();
            if (next == null) {
                return chunkBuffer;
            }
            chunkBuffer = next;
        }
    }

    @DangerousInternalIoApi
    public static final long remainingAll(ChunkBuffer chunkBuffer) {
        Intrinsics.checkNotNullParameter(chunkBuffer, "");
        return remainingAll(chunkBuffer, 0L);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ long remainingAll(IoBuffer ioBuffer) {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        return remainingAll((ChunkBuffer) ioBuffer);
    }

    private static final long remainingAll(ChunkBuffer chunkBuffer, long j) {
        do {
            ChunkBuffer chunkBuffer2 = chunkBuffer;
            j += (long) (chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition());
            chunkBuffer = chunkBuffer.getNext();
        } while (chunkBuffer != null);
        return j;
    }

    public static final boolean isEmpty(ChunkBuffer chunkBuffer) {
        do {
            Intrinsics.checkNotNullParameter(chunkBuffer, "");
            ChunkBuffer chunkBuffer2 = chunkBuffer;
            if (chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition() > 0) {
                return false;
            }
            chunkBuffer = chunkBuffer.getNext();
        } while (chunkBuffer != null);
        return true;
    }

    public static final int coerceAtMostMaxInt(long j) {
        return (int) Math.min(j, 2147483647L);
    }

    public static final int coerceAtMostMaxIntOrFail(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        if (j <= 2147483647L) {
            return (int) j;
        }
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ byte[] readBytes$default(Buffer buffer, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = buffer.getWritePosition() - buffer.getReadPosition();
        }
        return readBytes(buffer, i);
    }

    /* JADX INFO: renamed from: peekTo-xGV-KfY, reason: not valid java name */
    public static final long m1783peekToxGVKfY(Buffer buffer, ByteBuffer byteBuffer, long j, long j2, long j3, long j4) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        long jMin = Math.min(((long) byteBuffer.limit()) - j, Math.min(j4, buffer.getWritePosition() - buffer.getReadPosition()));
        Memory.m1595copyToiAfECsU(buffer.getMemory(), byteBuffer, ((long) buffer.getReadPosition()) + j2, jMin, j);
        return jMin;
    }
}
