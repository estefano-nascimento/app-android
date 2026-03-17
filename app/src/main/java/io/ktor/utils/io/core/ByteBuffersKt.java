package io.ktor.utils.io.core;

import io.ktor.http.ContentDisposition;
import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\b\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\n\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\f\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0013\u001a\u00020\u0012*\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0013\u0010\u0015\u001a\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0013\u0010\u0016\u001a\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0013\u0010\u0017\u001a$\u0010\u001a\u001a\u00020\u0001*\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0001H\u0082\u0010¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0019\u0010\u001d\u001a\u00020\u0001*\u00020\t2\u0006\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u001e\u001a@\u0010!\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00012\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u001fH\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b!\u0010\"\u001a@\u0010!\u001a\u00020\u0003*\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00012\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u001fH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b!\u0010#\u001a3\u0010!\u001a\u00020\u0003*\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00012\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u001fH\u0087\bø\u0001\u0000¢\u0006\u0004\b!\u0010$\u001a\u0019\u0010%\u001a\u00020\u0001*\u00020\t2\u0006\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b%\u0010\u001e\u001a\u0013\u0010&\u001a\u00020\u0012*\u00020\rH\u0000¢\u0006\u0004\b&\u0010'\u001a@\u0010(\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00012\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u001fH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b(\u0010)\u001a@\u0010*\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00012\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u001fH\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b*\u0010+\u001a\u001b\u0010-\u001a\u00020\u0003*\u00020\u00062\u0006\u0010,\u001a\u00020\u0012H\u0007¢\u0006\u0004\b-\u0010.\u0082\u0002\u0007\n\u0005\b\u009920\u0001"}, d2 = {"Lio/ktor/utils/io/core/AbstractInput;", "", "read", "", "afterNioBufferUsed", "(Lio/ktor/utils/io/core/AbstractInput;I)V", "Lio/ktor/utils/io/core/BytePacketBuilder;", "written", "(Lio/ktor/utils/io/core/BytePacketBuilder;I)V", "Lio/ktor/utils/io/core/ByteReadPacket;", "(Lio/ktor/utils/io/core/ByteReadPacket;I)V", "Lio/ktor/utils/io/core/ByteReadPacketBase;", "(Lio/ktor/utils/io/core/ByteReadPacketBase;I)V", "Lio/ktor/utils/io/core/Buffer;", "", "hasArray", "(Lio/ktor/utils/io/core/Buffer;)Z", ContentDisposition.Parameters.Size, "Ljava/nio/ByteBuffer;", "nioBuffer", "(Lio/ktor/utils/io/core/AbstractInput;I)Ljava/nio/ByteBuffer;", "(Lio/ktor/utils/io/core/BytePacketBuilder;I)Ljava/nio/ByteBuffer;", "(Lio/ktor/utils/io/core/ByteReadPacket;I)Ljava/nio/ByteBuffer;", "(Lio/ktor/utils/io/core/ByteReadPacketBase;I)Ljava/nio/ByteBuffer;", "bb", "copied", "readAsMuchAsPossible", "(Lio/ktor/utils/io/core/ByteReadPacket;Ljava/nio/ByteBuffer;I)I", "dst", "readAvailable", "(Lio/ktor/utils/io/core/ByteReadPacket;Ljava/nio/ByteBuffer;)I", "Lkotlin/Function1;", "block", "readDirect", "(Lio/ktor/utils/io/core/AbstractInput;ILkotlin/jvm/functions/Function1;)V", "(Lio/ktor/utils/io/core/ByteReadPacket;ILkotlin/jvm/functions/Function1;)V", "(Lio/ktor/utils/io/core/ByteReadPacketBase;ILkotlin/jvm/functions/Function1;)V", "readFully", "writeBuffer", "(Lio/ktor/utils/io/core/Buffer;)Ljava/nio/ByteBuffer;", "writeByteBufferDirect", "(Lio/ktor/utils/io/core/BytePacketBuilder;ILkotlin/jvm/functions/Function1;)I", "writeDirect", "(Lio/ktor/utils/io/core/BytePacketBuilder;ILkotlin/jvm/functions/Function1;)V", "src", "writeFully", "(Lio/ktor/utils/io/core/BytePacketBuilder;Ljava/nio/ByteBuffer;)V"}, k = 2, mv = {1, 4, 1})
public final class ByteBuffersKt {
    public static final int readAvailable(ByteReadPacket byteReadPacket, ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        return readAsMuchAsPossible(byteReadPacket, byteBuffer, 0);
    }

    public static final int readFully(ByteReadPacket byteReadPacket, ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        int asMuchAsPossible = readAsMuchAsPossible(byteReadPacket, byteBuffer, 0);
        if (!byteBuffer.hasRemaining()) {
            return asMuchAsPossible;
        }
        StringBuilder sb = new StringBuilder("Not enough data in packet to fill buffer: ");
        sb.append(byteBuffer.remaining());
        sb.append(" more bytes required");
        throw new EOFException(sb.toString());
    }

    private static final int readAsMuchAsPossible(ByteReadPacket byteReadPacket, ByteBuffer byteBuffer, int i) {
        ChunkBuffer chunkBufferPrepareRead;
        while (byteBuffer.hasRemaining() && (chunkBufferPrepareRead = byteReadPacket.prepareRead(1)) != null) {
            int iRemaining = byteBuffer.remaining();
            ChunkBuffer chunkBuffer = chunkBufferPrepareRead;
            int writePosition = chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition();
            if (iRemaining >= writePosition) {
                IoBufferJVMKt.readFully(chunkBuffer, byteBuffer, writePosition);
                byteReadPacket.releaseHead$ktor_io(chunkBufferPrepareRead);
                i += writePosition;
            } else {
                IoBufferJVMKt.readFully(chunkBuffer, byteBuffer, iRemaining);
                byteReadPacket.setHeadPosition(chunkBufferPrepareRead.getReadPosition());
                return i + iRemaining;
            }
        }
        return i;
    }

    public static final int writeByteBufferDirect(BytePacketBuilder bytePacketBuilder, int i, Function1<? super ByteBuffer, Unit> function1) {
        Intrinsics.checkNotNullParameter(bytePacketBuilder, "");
        Intrinsics.checkNotNullParameter(function1, "");
        BytePacketBuilder bytePacketBuilder2 = bytePacketBuilder;
        try {
            ChunkBuffer chunkBufferPrepareWriteHead = bytePacketBuilder2.prepareWriteHead(i);
            ByteBuffer memory = chunkBufferPrepareWriteHead.getMemory();
            int writePosition = chunkBufferPrepareWriteHead.getWritePosition();
            int limit = chunkBufferPrepareWriteHead.getLimit() - writePosition;
            ByteBuffer byteBufferM1603sliceSK3TCg8 = Memory.m1603sliceSK3TCg8(memory, writePosition, limit);
            function1.invoke(byteBufferM1603sliceSK3TCg8);
            if (byteBufferM1603sliceSK3TCg8.limit() != limit) {
                throw new IllegalStateException("Buffer's limit change is not allowed".toString());
            }
            int iPosition = byteBufferM1603sliceSK3TCg8.position();
            chunkBufferPrepareWriteHead.commitWritten(iPosition);
            if (iPosition >= 0) {
                return iPosition;
            }
            throw new IllegalStateException("The returned value shouldn't be negative".toString());
        } finally {
            InlineMarker.finallyStart(1);
            bytePacketBuilder2.afterHeadWrite();
            InlineMarker.finallyEnd(1);
        }
    }

    public static final void readDirect(ByteReadPacket byteReadPacket, int i, Function1<? super ByteBuffer, Unit> function1) throws EOFException {
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ByteReadPacket byteReadPacket2 = byteReadPacket;
        ChunkBuffer chunkBufferPrepareRead = byteReadPacket2.prepareRead(i);
        if (chunkBufferPrepareRead == null) {
            StringsKt.prematureEndOfStream(i);
            throw new KotlinNothingValueException();
        }
        int readPosition = chunkBufferPrepareRead.getReadPosition();
        try {
            ChunkBuffer chunkBuffer = chunkBufferPrepareRead;
            ByteBuffer memory = chunkBuffer.getMemory();
            int readPosition2 = chunkBuffer.getReadPosition();
            int writePosition = chunkBuffer.getWritePosition() - readPosition2;
            ByteBuffer byteBufferM1603sliceSK3TCg8 = Memory.m1603sliceSK3TCg8(memory, readPosition2, writePosition);
            function1.invoke(byteBufferM1603sliceSK3TCg8);
            if (byteBufferM1603sliceSK3TCg8.limit() != writePosition) {
                throw new IllegalStateException("Buffer's limit change is not allowed".toString());
            }
            chunkBuffer.discardExact(byteBufferM1603sliceSK3TCg8.position());
            InlineMarker.finallyStart(1);
            int readPosition3 = chunkBufferPrepareRead.getReadPosition();
            if (readPosition3 < readPosition) {
                throw new IllegalStateException("Buffer's position shouldn't be rewinded");
            }
            if (readPosition3 == chunkBufferPrepareRead.getWritePosition()) {
                byteReadPacket2.ensureNext(chunkBufferPrepareRead);
            } else {
                byteReadPacket2.setHeadPosition(readPosition3);
            }
            InlineMarker.finallyEnd(1);
        } catch (Throwable th) {
            InlineMarker.finallyStart(1);
            int readPosition4 = chunkBufferPrepareRead.getReadPosition();
            if (readPosition4 < readPosition) {
                throw new IllegalStateException("Buffer's position shouldn't be rewinded");
            }
            if (readPosition4 == chunkBufferPrepareRead.getWritePosition()) {
                byteReadPacket2.ensureNext(chunkBufferPrepareRead);
            } else {
                byteReadPacket2.setHeadPosition(readPosition4);
            }
            InlineMarker.finallyEnd(1);
            throw th;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Removed")
    public static final /* synthetic */ void readDirect(ByteReadPacketBase byteReadPacketBase, int i, Function1<? super ByteBuffer, Unit> function1) throws EOFException {
        Intrinsics.checkNotNullParameter(byteReadPacketBase, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ByteReadPacketBase byteReadPacketBase2 = byteReadPacketBase;
        ChunkBuffer chunkBufferPrepareRead = byteReadPacketBase2.prepareRead(i);
        if (chunkBufferPrepareRead == null) {
            StringsKt.prematureEndOfStream(i);
            throw new KotlinNothingValueException();
        }
        int readPosition = chunkBufferPrepareRead.getReadPosition();
        try {
            ChunkBuffer chunkBuffer = chunkBufferPrepareRead;
            ByteBuffer memory = chunkBuffer.getMemory();
            int readPosition2 = chunkBuffer.getReadPosition();
            int writePosition = chunkBuffer.getWritePosition() - readPosition2;
            ByteBuffer byteBufferM1603sliceSK3TCg8 = Memory.m1603sliceSK3TCg8(memory, readPosition2, writePosition);
            function1.invoke(byteBufferM1603sliceSK3TCg8);
            if (byteBufferM1603sliceSK3TCg8.limit() != writePosition) {
                throw new IllegalStateException("Buffer's limit change is not allowed".toString());
            }
            chunkBuffer.discardExact(byteBufferM1603sliceSK3TCg8.position());
            InlineMarker.finallyStart(1);
            int readPosition3 = chunkBufferPrepareRead.getReadPosition();
            if (readPosition3 < readPosition) {
                throw new IllegalStateException("Buffer's position shouldn't be rewinded");
            }
            if (readPosition3 == chunkBufferPrepareRead.getWritePosition()) {
                byteReadPacketBase2.ensureNext(chunkBufferPrepareRead);
            } else {
                byteReadPacketBase2.setHeadPosition(readPosition3);
            }
            InlineMarker.finallyEnd(1);
        } catch (Throwable th) {
            InlineMarker.finallyStart(1);
            int readPosition4 = chunkBufferPrepareRead.getReadPosition();
            if (readPosition4 < readPosition) {
                throw new IllegalStateException("Buffer's position shouldn't be rewinded");
            }
            if (readPosition4 == chunkBufferPrepareRead.getWritePosition()) {
                byteReadPacketBase2.ensureNext(chunkBufferPrepareRead);
            } else {
                byteReadPacketBase2.setHeadPosition(readPosition4);
            }
            InlineMarker.finallyEnd(1);
            throw th;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Should be resolved to member function instead")
    public static final /* synthetic */ void writeFully(BytePacketBuilder bytePacketBuilder, ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(bytePacketBuilder, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        OutputArraysJVMKt.writeFully(bytePacketBuilder, byteBuffer);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ ByteBuffer nioBuffer(BytePacketBuilder bytePacketBuilder, int i) {
        Intrinsics.checkNotNullParameter(bytePacketBuilder, "");
        return writeBuffer(bytePacketBuilder.prepareWriteHead(i));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ void afterNioBufferUsed(BytePacketBuilder bytePacketBuilder, int i) {
        Intrinsics.checkNotNullParameter(bytePacketBuilder, "");
        bytePacketBuilder.getHead$ktor_io().commitWritten(i);
        bytePacketBuilder.afterHeadWrite();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ ByteBuffer nioBuffer(ByteReadPacket byteReadPacket, int i) {
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        ChunkBuffer chunkBufferPrepareRead = byteReadPacket.prepareRead(i);
        if (chunkBufferPrepareRead != null) {
            return writeBuffer(chunkBufferPrepareRead);
        }
        return null;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ ByteBuffer nioBuffer(AbstractInput abstractInput, int i) {
        Intrinsics.checkNotNullParameter(abstractInput, "");
        ChunkBuffer chunkBufferPrepareRead = abstractInput.prepareRead(i);
        if (chunkBufferPrepareRead != null) {
            return writeBuffer(chunkBufferPrepareRead);
        }
        return null;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ ByteBuffer nioBuffer(ByteReadPacketBase byteReadPacketBase, int i) {
        Intrinsics.checkNotNullParameter(byteReadPacketBase, "");
        ChunkBuffer chunkBufferPrepareRead = byteReadPacketBase.prepareRead(i);
        if (chunkBufferPrepareRead != null) {
            return writeBuffer(chunkBufferPrepareRead);
        }
        return null;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ void afterNioBufferUsed(ByteReadPacket byteReadPacket, int i) {
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        afterNioBufferUsed((ByteReadPacketBase) byteReadPacket, i);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ void afterNioBufferUsed(AbstractInput abstractInput, int i) {
        Intrinsics.checkNotNullParameter(abstractInput, "");
        afterNioBufferUsed((ByteReadPacketBase) abstractInput, i);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Binary compatibility.")
    public static final void afterNioBufferUsed(ByteReadPacketBase byteReadPacketBase, int i) {
        Intrinsics.checkNotNullParameter(byteReadPacketBase, "");
        ByteReadPacketBase byteReadPacketBase2 = byteReadPacketBase;
        byteReadPacketBase.setHeadRemaining((byteReadPacketBase2.getHeadEndExclusive() - byteReadPacketBase2.getHeadPosition()) - i);
    }

    public static final ByteBuffer writeBuffer(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        return Memory.m1603sliceSK3TCg8(buffer.getMemory(), buffer.getWritePosition(), buffer.getLimit() - buffer.getWritePosition());
    }

    public static final boolean hasArray(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        ByteBuffer memory = buffer.getMemory();
        return memory.hasArray() && !memory.isReadOnly();
    }

    public static final void writeDirect(BytePacketBuilder bytePacketBuilder, int i, Function1<? super ByteBuffer, Unit> function1) {
        Intrinsics.checkNotNullParameter(bytePacketBuilder, "");
        Intrinsics.checkNotNullParameter(function1, "");
        BytePacketBuilder bytePacketBuilder2 = bytePacketBuilder;
        try {
            ChunkBuffer chunkBufferPrepareWriteHead = bytePacketBuilder2.prepareWriteHead(i);
            ByteBuffer memory = chunkBufferPrepareWriteHead.getMemory();
            int writePosition = chunkBufferPrepareWriteHead.getWritePosition();
            int limit = chunkBufferPrepareWriteHead.getLimit() - writePosition;
            ByteBuffer byteBufferM1603sliceSK3TCg8 = Memory.m1603sliceSK3TCg8(memory, writePosition, limit);
            function1.invoke(byteBufferM1603sliceSK3TCg8);
            if (byteBufferM1603sliceSK3TCg8.limit() != limit) {
                throw new IllegalStateException("Buffer's limit change is not allowed".toString());
            }
            int iPosition = byteBufferM1603sliceSK3TCg8.position();
            chunkBufferPrepareWriteHead.commitWritten(iPosition);
            if (iPosition < 0) {
                throw new IllegalStateException("The returned value shouldn't be negative".toString());
            }
        } finally {
            InlineMarker.finallyStart(1);
            bytePacketBuilder2.afterHeadWrite();
            InlineMarker.finallyEnd(1);
        }
    }

    @Deprecated(message = "Use read {} instead.")
    public static final void readDirect(AbstractInput abstractInput, int i, Function1<? super ByteBuffer, Unit> function1) throws EOFException {
        Intrinsics.checkNotNullParameter(abstractInput, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ChunkBuffer chunkBufferPrepareRead = abstractInput.prepareRead(i);
        if (chunkBufferPrepareRead == null) {
            StringsKt.prematureEndOfStream(i);
            throw new KotlinNothingValueException();
        }
        int readPosition = chunkBufferPrepareRead.getReadPosition();
        try {
            ChunkBuffer chunkBuffer = chunkBufferPrepareRead;
            ByteBuffer memory = chunkBuffer.getMemory();
            int readPosition2 = chunkBuffer.getReadPosition();
            int writePosition = chunkBuffer.getWritePosition() - readPosition2;
            ByteBuffer byteBufferM1603sliceSK3TCg8 = Memory.m1603sliceSK3TCg8(memory, readPosition2, writePosition);
            function1.invoke(byteBufferM1603sliceSK3TCg8);
            if (byteBufferM1603sliceSK3TCg8.limit() != writePosition) {
                throw new IllegalStateException("Buffer's limit change is not allowed".toString());
            }
            chunkBuffer.discardExact(byteBufferM1603sliceSK3TCg8.position());
            InlineMarker.finallyStart(1);
            int readPosition3 = chunkBufferPrepareRead.getReadPosition();
            if (readPosition3 < readPosition) {
                throw new IllegalStateException("Buffer's position shouldn't be rewinded");
            }
            if (readPosition3 == chunkBufferPrepareRead.getWritePosition()) {
                abstractInput.ensureNext(chunkBufferPrepareRead);
            } else {
                abstractInput.setHeadPosition(readPosition3);
            }
            InlineMarker.finallyEnd(1);
        } catch (Throwable th) {
            InlineMarker.finallyStart(1);
            int readPosition4 = chunkBufferPrepareRead.getReadPosition();
            if (readPosition4 < readPosition) {
                throw new IllegalStateException("Buffer's position shouldn't be rewinded");
            }
            if (readPosition4 == chunkBufferPrepareRead.getWritePosition()) {
                abstractInput.ensureNext(chunkBufferPrepareRead);
            } else {
                abstractInput.setHeadPosition(readPosition4);
            }
            InlineMarker.finallyEnd(1);
            throw th;
        }
    }
}
