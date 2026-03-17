package io.ktor.utils.io.core.internal;

import io.ktor.utils.io.core.AbstractInput;
import io.ktor.utils.io.core.AbstractOutput;
import io.ktor.utils.io.core.Buffer;
import io.ktor.utils.io.core.BytePacketBuilder;
import io.ktor.utils.io.core.ByteReadPacket;
import io.ktor.utils.io.core.Input;
import io.ktor.utils.io.core.InputKt;
import io.ktor.utils.io.core.InputPeekKt;
import io.ktor.utils.io.core.IoBuffer;
import io.ktor.utils.io.core.Output;
import io.ktor.utils.io.core.OutputKt;
import io.ktor.utils.io.core.PacketJVMKt;
import io.ktor.utils.io.core.StringsKt;
import java.io.EOFException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0012\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\t\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\t\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\b\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\t\u0010\f\u001a\u001b\u0010\r\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\f\u001a\u001b\u0010\u000f\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u000f\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\b\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0011\u001a\u001b\u0010\u0012\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u000b*\u00020\u000e2\u0006\u0010\b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u000b*\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u0007*\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0019\u001a\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u000b*\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0018\u001a\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u000b*\u00020\u000e2\u0006\u0010\b\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001b\u0010\u0014\u001a\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u0007*\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a%\u0010\u001e\u001a\u00020\u0007*\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00152\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a%\u0010\u001e\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00152\b\u0010\b\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u001e\u0010 \u001a\u001d\u0010!\u001a\u00020\u000b*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u001b\u0010#\u001a\u00020\u0015*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b#\u0010$\"\u001a\u0010&\u001a\u00020%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010'\u0012\u0004\b(\u0010)"}, d2 = {"Lio/ktor/utils/io/core/ByteReadPacket;", "Lio/ktor/utils/io/core/BytePacketBuilder;", "builder", "", "$unsafeAppend$", "(Lio/ktor/utils/io/core/ByteReadPacket;Lio/ktor/utils/io/core/BytePacketBuilder;)V", "Lio/ktor/utils/io/core/Output;", "Lio/ktor/utils/io/core/IoBuffer;", "current", "afterHeadWrite", "(Lio/ktor/utils/io/core/Output;Lio/ktor/utils/io/core/IoBuffer;)V", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "(Lio/ktor/utils/io/core/Output;Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "afterWriteHeadFallback", "Lio/ktor/utils/io/core/Input;", "completeReadHead", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/IoBuffer;)V", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "completeReadHeadFallback", "prepareNextReadHeadFallback", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "", "minSize", "prepareReadFirstHead", "(Lio/ktor/utils/io/core/Input;I)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "(Lio/ktor/utils/io/core/Input;I)Lio/ktor/utils/io/core/IoBuffer;", "prepareReadHeadFallback", "prepareReadNextHead", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/IoBuffer;)Lio/ktor/utils/io/core/IoBuffer;", "capacity", "prepareWriteHead", "(Lio/ktor/utils/io/core/Output;ILio/ktor/utils/io/core/IoBuffer;)Lio/ktor/utils/io/core/IoBuffer;", "(Lio/ktor/utils/io/core/Output;ILio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "prepareWriteHeadFallback", "(Lio/ktor/utils/io/core/Output;Lio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "unsafeAppend", "(Lio/ktor/utils/io/core/ByteReadPacket;Lio/ktor/utils/io/core/BytePacketBuilder;)I", "", "EmptyByteArray", "[B", "getEmptyByteArray$annotations", "()V"}, k = 2, mv = {1, 4, 1})
public final class UnsafeKt {
    public static final byte[] EmptyByteArray = new byte[0];

    public static /* synthetic */ void getEmptyByteArray$annotations() {
    }

    @DangerousInternalIoApi
    public static final void $unsafeAppend$(ByteReadPacket byteReadPacket, BytePacketBuilder bytePacketBuilder) {
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        Intrinsics.checkNotNullParameter(bytePacketBuilder, "");
        ChunkBuffer chunkBufferStealAll$ktor_io = bytePacketBuilder.stealAll$ktor_io();
        if (chunkBufferStealAll$ktor_io != null) {
            if (bytePacketBuilder.getSize() <= PacketJVMKt.getPACKET_MAX_COPY_SIZE() && chunkBufferStealAll$ktor_io.getNext() == null && byteReadPacket.tryWriteAppend$ktor_io(chunkBufferStealAll$ktor_io)) {
                bytePacketBuilder.afterBytesStolen$ktor_io();
            } else {
                byteReadPacket.append$ktor_io(chunkBufferStealAll$ktor_io);
            }
        }
    }

    public static final int unsafeAppend(ByteReadPacket byteReadPacket, BytePacketBuilder bytePacketBuilder) {
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        Intrinsics.checkNotNullParameter(bytePacketBuilder, "");
        int size = bytePacketBuilder.getSize();
        ChunkBuffer chunkBufferStealAll$ktor_io = bytePacketBuilder.stealAll$ktor_io();
        if (chunkBufferStealAll$ktor_io == null) {
            return 0;
        }
        if (size <= PacketJVMKt.getPACKET_MAX_COPY_SIZE() && chunkBufferStealAll$ktor_io.getNext() == null && byteReadPacket.tryWriteAppend$ktor_io(chunkBufferStealAll$ktor_io)) {
            bytePacketBuilder.afterBytesStolen$ktor_io();
            return size;
        }
        byteReadPacket.append$ktor_io(chunkBufferStealAll$ktor_io);
        return size;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ IoBuffer prepareReadFirstHead(Input input, int i) {
        Intrinsics.checkNotNullParameter(input, "");
        return (IoBuffer) m1863prepareReadFirstHead(input, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @DangerousInternalIoApi
    /* JADX INFO: renamed from: prepareReadFirstHead, reason: collision with other method in class */
    public static final ChunkBuffer m1863prepareReadFirstHead(Input input, int i) {
        Intrinsics.checkNotNullParameter(input, "");
        if (input instanceof AbstractInput) {
            return ((AbstractInput) input).prepareReadHead(i);
        }
        if (input instanceof ChunkBuffer) {
            Buffer buffer = (Buffer) input;
            if (buffer.getWritePosition() > buffer.getReadPosition()) {
                return (ChunkBuffer) input;
            }
            return null;
        }
        return prepareReadHeadFallback(input, i);
    }

    private static final ChunkBuffer prepareReadHeadFallback(Input input, int i) throws EOFException {
        if (input.isEmpty()) {
            return null;
        }
        ChunkBuffer chunkBufferBorrow = ChunkBuffer.INSTANCE.getPool().borrow();
        ChunkBuffer chunkBuffer = chunkBufferBorrow;
        int iMo1740peekTo1dgeIsk = (int) input.mo1740peekTo1dgeIsk(chunkBufferBorrow.getMemory(), chunkBufferBorrow.getWritePosition(), 0L, i, chunkBuffer.getLimit() - chunkBuffer.getWritePosition());
        chunkBufferBorrow.commitWritten(iMo1740peekTo1dgeIsk);
        if (iMo1740peekTo1dgeIsk >= i) {
            return chunkBufferBorrow;
        }
        StringsKt.prematureEndOfStream(i);
        throw new KotlinNothingValueException();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ void completeReadHead(Input input, IoBuffer ioBuffer) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        completeReadHead(input, (ChunkBuffer) ioBuffer);
    }

    @DangerousInternalIoApi
    public static final void completeReadHead(Input input, ChunkBuffer chunkBuffer) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(chunkBuffer, "");
        if (chunkBuffer == input) {
            return;
        }
        if (input instanceof AbstractInput) {
            ChunkBuffer chunkBuffer2 = chunkBuffer;
            if (chunkBuffer2.getWritePosition() <= chunkBuffer2.getReadPosition()) {
                ((AbstractInput) input).ensureNext(chunkBuffer);
                return;
            } else if (chunkBuffer2.getCapacity() - chunkBuffer2.getLimit() < 8) {
                ((AbstractInput) input).fixGapAfterRead(chunkBuffer);
                return;
            } else {
                ((AbstractInput) input).setHeadPosition(chunkBuffer.getReadPosition());
                return;
            }
        }
        completeReadHeadFallback(input, chunkBuffer);
    }

    private static final void completeReadHeadFallback(Input input, ChunkBuffer chunkBuffer) {
        ChunkBuffer chunkBuffer2 = chunkBuffer;
        InputKt.discardExact(input, (chunkBuffer.getCapacity() - (chunkBuffer2.getLimit() - chunkBuffer2.getWritePosition())) - (chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition()));
        chunkBuffer.release(ChunkBuffer.INSTANCE.getPool());
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ IoBuffer prepareReadNextHead(Input input, IoBuffer ioBuffer) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        return (IoBuffer) prepareReadNextHead(input, (ChunkBuffer) ioBuffer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @DangerousInternalIoApi
    public static final ChunkBuffer prepareReadNextHead(Input input, ChunkBuffer chunkBuffer) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(chunkBuffer, "");
        if (chunkBuffer == input) {
            Buffer buffer = (Buffer) input;
            if (buffer.getWritePosition() > buffer.getReadPosition()) {
                return (ChunkBuffer) input;
            }
            return null;
        }
        if (input instanceof AbstractInput) {
            return ((AbstractInput) input).ensureNextHead(chunkBuffer);
        }
        return prepareNextReadHeadFallback(input, chunkBuffer);
    }

    private static final ChunkBuffer prepareNextReadHeadFallback(Input input, ChunkBuffer chunkBuffer) {
        ChunkBuffer chunkBuffer2 = chunkBuffer;
        InputKt.discardExact(input, (chunkBuffer.getCapacity() - (chunkBuffer2.getLimit() - chunkBuffer2.getWritePosition())) - (chunkBuffer2.getWritePosition() - chunkBuffer2.getReadPosition()));
        chunkBuffer.resetForWrite();
        if (!input.isEmpty() && InputPeekKt.peekTo$default(input, chunkBuffer2, 0, 0, 0, 14, (Object) null) > 0) {
            return chunkBuffer;
        }
        chunkBuffer.release(ChunkBuffer.INSTANCE.getPool());
        return null;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ IoBuffer prepareWriteHead(Output output, int i, IoBuffer ioBuffer) {
        Intrinsics.checkNotNullParameter(output, "");
        ChunkBuffer chunkBufferPrepareWriteHead = prepareWriteHead(output, i, (ChunkBuffer) ioBuffer);
        if (chunkBufferPrepareWriteHead != null) {
            return (IoBuffer) chunkBufferPrepareWriteHead;
        }
        throw new NullPointerException("null cannot be cast to non-null type io.ktor.utils.io.core.IoBuffer");
    }

    @DangerousInternalIoApi
    public static final ChunkBuffer prepareWriteHead(Output output, int i, ChunkBuffer chunkBuffer) {
        Intrinsics.checkNotNullParameter(output, "");
        if (output instanceof AbstractOutput) {
            if (chunkBuffer != null) {
                ((AbstractOutput) output).afterHeadWrite();
            }
            return ((AbstractOutput) output).prepareWriteHead(i);
        }
        return prepareWriteHeadFallback(output, chunkBuffer);
    }

    private static final ChunkBuffer prepareWriteHeadFallback(Output output, ChunkBuffer chunkBuffer) {
        if (chunkBuffer != null) {
            OutputKt.writeFully$default(output, chunkBuffer, 0, 2, (Object) null);
            chunkBuffer.resetForWrite();
            return chunkBuffer;
        }
        return ChunkBuffer.INSTANCE.getPool().borrow();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ void afterHeadWrite(Output output, IoBuffer ioBuffer) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        afterHeadWrite(output, (ChunkBuffer) ioBuffer);
    }

    @DangerousInternalIoApi
    public static final void afterHeadWrite(Output output, ChunkBuffer chunkBuffer) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(chunkBuffer, "");
        if (output instanceof AbstractOutput) {
            ((AbstractOutput) output).afterHeadWrite();
        } else {
            afterWriteHeadFallback(output, chunkBuffer);
        }
    }

    private static final void afterWriteHeadFallback(Output output, ChunkBuffer chunkBuffer) {
        OutputKt.writeFully$default(output, chunkBuffer, 0, 2, (Object) null);
        chunkBuffer.release(ChunkBuffer.INSTANCE.getPool());
    }
}
