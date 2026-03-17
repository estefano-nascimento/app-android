package io.ktor.utils.io.core;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.ktor.utils.io.bits.MemoryJvmKt;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.UnsafeKt;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a0\u0010\u0015\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\f\u001a\u00020\u0014H\u0082\b¢\u0006\u0004\b\u0015\u0010\u0016\u001aH\u0010\u0015\u001a\u00020\u0004*\u00020\u00172\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b\u0015\u0010\u0019\u001a@\u0010\u001a\u001a\u00020\u0004*\u00020\u00172\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0083\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001c\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001c\u0010\u0006\u001a#\u0010\u001d\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001d\u0010\n\u001a#\u0010\u000f\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u000f\u0010\u001e\u001a#\u0010\u001f\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001f\u0010\u001e\u001a3\u0010\u001f\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u0010\u001a#\u0010 \u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0014H\u0000¢\u0006\u0004\b \u0010\u001e\u001a3\u0010 \u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0004\b \u0010\u0010\u001a+\u0010!\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0014H\u0000¢\u0006\u0004\b!\u0010\"\u001a;\u0010!\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010#\u001a+\u0010$\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0014H\u0000¢\u0006\u0004\b$\u0010\"\u001a;\u0010$\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010#\u001a+\u0010%\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0014H\u0000¢\u0006\u0004\b%\u0010\"\u001a;\u0010%\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0004\b%\u0010#"}, d2 = {"Lio/ktor/utils/io/core/Buffer;", "buffer", "", TtmlNode.RUBY_DELIMITER, "", "discardUntilDelimiterImplArrays", "(Lio/ktor/utils/io/core/Buffer;B)I", "delimiter1", "delimiter2", "discardUntilDelimitersImplArrays", "(Lio/ktor/utils/io/core/Buffer;BB)I", "", "dst", "offset", "length", "readUntilDelimiterArrays", "(Lio/ktor/utils/io/core/Buffer;B[BII)I", "Lkotlin/Function1;", "", "predicate", "Lio/ktor/utils/io/core/Output;", "copyUntilArrays", "(Lio/ktor/utils/io/core/Buffer;Lkotlin/jvm/functions/Function1;Lio/ktor/utils/io/core/Output;)I", "Ljava/nio/ByteBuffer;", "bufferOffset", "(Ljava/nio/ByteBuffer;Lkotlin/jvm/functions/Function1;I[BII)I", "copyUntilDirect", "(Ljava/nio/ByteBuffer;Lkotlin/jvm/functions/Function1;[BII)I", "discardUntilDelimiterImpl", "discardUntilDelimitersImpl", "(Lio/ktor/utils/io/core/Buffer;BLio/ktor/utils/io/core/Output;)I", "readUntilDelimiterDirect", "readUntilDelimiterImpl", "readUntilDelimitersArrays", "(Lio/ktor/utils/io/core/Buffer;BBLio/ktor/utils/io/core/Output;)I", "(Lio/ktor/utils/io/core/Buffer;BB[BII)I", "readUntilDelimitersDirect", "readUntilDelimitersImpl"}, k = 2, mv = {1, 4, 1})
public final class ScannerJVMKt {
    public static final int discardUntilDelimiterImpl(Buffer buffer, byte b) {
        Intrinsics.checkNotNullParameter(buffer, "");
        return ByteBuffersKt.hasArray(buffer) ? discardUntilDelimiterImplArrays(buffer, b) : ScannerKt.discardUntilDelimiterImplMemory(buffer, b);
    }

    private static final int discardUntilDelimiterImplArrays(Buffer buffer, byte b) {
        int i;
        ByteBuffer memory = buffer.getMemory();
        byte[] bArrArray = memory.array();
        Intrinsics.checkNotNull(bArrArray);
        int iArrayOffset = memory.arrayOffset() + memory.position() + buffer.getReadPosition();
        int writePosition = (buffer.getWritePosition() - buffer.getReadPosition()) + iArrayOffset;
        if (writePosition <= bArrArray.length) {
            i = iArrayOffset;
            while (i < writePosition && bArrArray[i] != b) {
                i++;
            }
        } else {
            i = iArrayOffset;
        }
        buffer.discardUntilIndex$ktor_io(i);
        return i - iArrayOffset;
    }

    public static final int discardUntilDelimitersImpl(Buffer buffer, byte b, byte b2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        return ByteBuffersKt.hasArray(buffer) ? discardUntilDelimitersImplArrays(buffer, b, b2) : ScannerKt.discardUntilDelimitersImplMemory(buffer, b, b2);
    }

    private static final int discardUntilDelimitersImplArrays(Buffer buffer, byte b, byte b2) {
        int i;
        ByteBuffer memory = buffer.getMemory();
        byte[] bArrArray = memory.array();
        Intrinsics.checkNotNull(bArrArray);
        int iArrayOffset = memory.arrayOffset() + memory.position() + buffer.getReadPosition();
        int writePosition = (buffer.getWritePosition() - buffer.getReadPosition()) + iArrayOffset;
        if (writePosition <= bArrArray.length) {
            i = iArrayOffset;
            while (i < writePosition) {
                byte b3 = bArrArray[i];
                if (b3 == b || b3 == b2) {
                    break;
                }
                i++;
            }
        } else {
            i = iArrayOffset;
        }
        buffer.discardUntilIndex$ktor_io(i);
        return i - iArrayOffset;
    }

    public static final int readUntilDelimiterImpl(Buffer buffer, byte b, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        int length = bArr.length;
        return ByteBuffersKt.hasArray(buffer) ? readUntilDelimiterArrays(buffer, b, bArr, i, i2) : readUntilDelimiterDirect(buffer, b, bArr, i, i2);
    }

    private static final int readUntilDelimiterArrays(Buffer buffer, byte b, byte[] bArr, int i, int i2) {
        int i3;
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        int iMin = Math.min(i2, buffer.getWritePosition() - buffer.getReadPosition());
        byte[] bArrArray = memory.array();
        Intrinsics.checkNotNull(bArrArray);
        int iPosition = readPosition + memory.position() + memory.arrayOffset();
        int iMin2 = Math.min(iMin, memory.remaining()) + iPosition;
        if (iMin2 <= bArrArray.length) {
            i3 = iPosition;
            while (i3 < iMin2 && bArrArray[i3] != b) {
                i3++;
            }
        } else {
            i3 = iPosition;
        }
        int i4 = i3 - iPosition;
        System.arraycopy(bArrArray, iPosition, bArr, i, i4);
        buffer.discardExact(i4);
        return i4;
    }

    public static final int readUntilDelimitersImpl(Buffer buffer, byte b, byte b2, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        int length = bArr.length;
        return ByteBuffersKt.hasArray(buffer) ? readUntilDelimitersArrays(buffer, b, b2, bArr, i, i2) : readUntilDelimitersDirect(buffer, b, b2, bArr, i, i2);
    }

    private static final int readUntilDelimitersArrays(Buffer buffer, byte b, byte b2, byte[] bArr, int i, int i2) {
        int i3;
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        int iMin = Math.min(i2, buffer.getWritePosition() - buffer.getReadPosition());
        byte[] bArrArray = memory.array();
        Intrinsics.checkNotNull(bArrArray);
        int iPosition = readPosition + memory.position() + memory.arrayOffset();
        int iMin2 = Math.min(iMin, memory.remaining()) + iPosition;
        if (iMin2 <= bArrArray.length) {
            i3 = iPosition;
            while (i3 < iMin2) {
                byte b3 = bArrArray[i3];
                if (b3 == b || b3 == b2) {
                    break;
                }
                i3++;
            }
        } else {
            i3 = iPosition;
        }
        int i4 = i3 - iPosition;
        System.arraycopy(bArrArray, iPosition, bArr, i, i4);
        buffer.discardExact(i4);
        return i4;
    }

    public static final int readUntilDelimiterImpl(Buffer buffer, byte b, Output output) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(output, "");
        return ByteBuffersKt.hasArray(buffer) ? readUntilDelimiterArrays(buffer, b, output) : readUntilDelimiterDirect(buffer, b, output);
    }

    public static final int readUntilDelimitersImpl(Buffer buffer, byte b, byte b2, Output output) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(output, "");
        return ByteBuffersKt.hasArray(buffer) ? readUntilDelimitersArrays(buffer, b, b2, output) : readUntilDelimitersDirect(buffer, b, b2, output);
    }

    @Deprecated(message = "Rewrite to Memory.copyTo")
    private static final int copyUntilDirect(ByteBuffer byteBuffer, Function1<? super Byte, Boolean> function1, byte[] bArr, int i, int i2) {
        int iPosition = byteBuffer.position();
        int i3 = iPosition;
        while (i3 < byteBuffer.limit() && i3 < i2 + iPosition && !function1.invoke(Byte.valueOf(byteBuffer.get(i3))).booleanValue()) {
            i3++;
        }
        int i4 = i3 - iPosition;
        byteBuffer.get(bArr, i, i4);
        return i4;
    }

    private static final int copyUntilArrays(ByteBuffer byteBuffer, Function1<? super Byte, Boolean> function1, int i, byte[] bArr, int i2, int i3) {
        int i4;
        byte[] bArrArray = byteBuffer.array();
        Intrinsics.checkNotNull(bArrArray);
        int iPosition = i + byteBuffer.position() + byteBuffer.arrayOffset();
        int iMin = Math.min(i3, byteBuffer.remaining()) + iPosition;
        if (iMin <= bArrArray.length) {
            i4 = iPosition;
            while (i4 < iMin && !function1.invoke(Byte.valueOf(bArrArray[i4])).booleanValue()) {
                i4++;
            }
        } else {
            i4 = iPosition;
        }
        int i5 = i4 - iPosition;
        System.arraycopy(bArrArray, iPosition, bArr, i2, i5);
        return i5;
    }

    private static final int copyUntilArrays(Buffer buffer, Function1<? super Byte, Boolean> function1, Output output) {
        int i;
        ByteBuffer memory = buffer.getMemory();
        byte[] bArrArray = memory.array();
        Intrinsics.checkNotNull(bArrArray);
        int iPosition = memory.position() + memory.arrayOffset() + buffer.getReadPosition();
        int iPosition2 = memory.position() + memory.arrayOffset() + buffer.getWritePosition();
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, (ChunkBuffer) null);
        int i2 = 0;
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iMin = Math.min((chunkBuffer.getLimit() - chunkBuffer.getWritePosition()) + iPosition, iPosition2);
                if (iMin <= bArrArray.length) {
                    i = iPosition;
                    while (i < iMin && !function1.invoke(Byte.valueOf(bArrArray[i])).booleanValue()) {
                        i++;
                    }
                } else {
                    i = iPosition;
                }
                int i3 = i - iPosition;
                BufferPrimitivesKt.writeFully((Buffer) chunkBuffer, bArrArray, iPosition, i3);
                i2 += i3;
                if (chunkBuffer.getLimit() > chunkBuffer.getWritePosition() || i >= iPosition2) {
                    break;
                }
                chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, chunkBufferPrepareWriteHead);
                iPosition = i;
            } catch (Throwable th) {
                InlineMarker.finallyStart(1);
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
                InlineMarker.finallyEnd(1);
                throw th;
            }
        }
        InlineMarker.finallyStart(1);
        UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
        InlineMarker.finallyEnd(1);
        buffer.discardUntilIndex$ktor_io(i);
        return i2;
    }

    private static final int readUntilDelimiterDirect(Buffer buffer, byte b, byte[] bArr, int i, int i2) {
        int readPosition = buffer.getReadPosition();
        int iMin = Math.min(buffer.getWritePosition(), i2 + readPosition);
        ByteBuffer memory = buffer.getMemory();
        int i3 = readPosition;
        while (true) {
            if (i3 >= iMin) {
                break;
            }
            if (memory.get(i3) == b) {
                iMin = i3;
                break;
            }
            i3++;
        }
        int i4 = iMin - readPosition;
        MemoryJvmKt.m1610copyToFs5fovk(memory, bArr, readPosition, i4, i);
        buffer.discardExact(i4);
        return i4;
    }

    private static final int readUntilDelimitersDirect(Buffer buffer, byte b, byte b2, byte[] bArr, int i, int i2) {
        int readPosition = buffer.getReadPosition();
        int iMin = Math.min(buffer.getWritePosition(), i2 + readPosition);
        ByteBuffer memory = buffer.getMemory();
        for (int i3 = readPosition; i3 < iMin; i3++) {
            byte b3 = memory.get(i3);
            if (b3 == b || b3 == b2) {
                iMin = i3;
                break;
            }
        }
        int i4 = iMin - readPosition;
        MemoryJvmKt.m1610copyToFs5fovk(memory, bArr, readPosition, i4, i);
        buffer.discardExact(i4);
        return i4;
    }

    public static final int readUntilDelimiterDirect(Buffer buffer, byte b, Output output) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(output, "");
        int readPosition = buffer.getReadPosition();
        int writePosition = buffer.getWritePosition();
        ByteBuffer memory = buffer.getMemory();
        while (readPosition != writePosition && memory.get(readPosition) != b) {
            readPosition++;
        }
        int readPosition2 = readPosition - buffer.getReadPosition();
        OutputKt.writeFully(output, buffer, readPosition2);
        return readPosition2;
    }

    public static final int readUntilDelimiterArrays(Buffer buffer, byte b, Output output) {
        int i;
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(output, "");
        ByteBuffer memory = buffer.getMemory();
        byte[] bArrArray = memory.array();
        Intrinsics.checkNotNull(bArrArray);
        int iPosition = memory.position() + memory.arrayOffset() + buffer.getReadPosition();
        int iPosition2 = memory.position() + memory.arrayOffset() + buffer.getWritePosition();
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, (ChunkBuffer) null);
        int i2 = 0;
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iMin = Math.min((chunkBuffer.getLimit() - chunkBuffer.getWritePosition()) + iPosition, iPosition2);
                if (iMin <= bArrArray.length) {
                    i = iPosition;
                    while (i < iMin && bArrArray[i] != b) {
                        i++;
                    }
                } else {
                    i = iPosition;
                }
                int i3 = i - iPosition;
                BufferPrimitivesKt.writeFully((Buffer) chunkBuffer, bArrArray, iPosition, i3);
                i2 += i3;
                if (chunkBuffer.getLimit() > chunkBuffer.getWritePosition() || i >= iPosition2) {
                    break;
                }
                chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, chunkBufferPrepareWriteHead);
                iPosition = i;
            } catch (Throwable th) {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
                throw th;
            }
        }
        UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
        buffer.discardUntilIndex$ktor_io(i);
        return i2;
    }

    public static final int readUntilDelimitersDirect(Buffer buffer, byte b, byte b2, Output output) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(output, "");
        int readPosition = buffer.getReadPosition();
        int writePosition = buffer.getWritePosition();
        ByteBuffer memory = buffer.getMemory();
        while (readPosition != writePosition) {
            byte b3 = memory.get(readPosition);
            if (b3 == b || b3 == b2) {
                break;
            }
            readPosition++;
        }
        int readPosition2 = readPosition - buffer.getReadPosition();
        OutputKt.writeFully(output, buffer, readPosition2);
        return readPosition2;
    }

    public static final int readUntilDelimitersArrays(Buffer buffer, byte b, byte b2, Output output) {
        int i;
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(output, "");
        ByteBuffer memory = buffer.getMemory();
        byte[] bArrArray = memory.array();
        Intrinsics.checkNotNull(bArrArray);
        int iPosition = memory.position() + memory.arrayOffset() + buffer.getReadPosition();
        int iPosition2 = memory.position() + memory.arrayOffset() + buffer.getWritePosition();
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, (ChunkBuffer) null);
        int i2 = 0;
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iMin = Math.min((chunkBuffer.getLimit() - chunkBuffer.getWritePosition()) + iPosition, iPosition2);
                if (iMin <= bArrArray.length) {
                    i = iPosition;
                    while (i < iMin) {
                        byte b3 = bArrArray[i];
                        if (b3 == b || b3 == b2) {
                            break;
                        }
                        i++;
                    }
                } else {
                    i = iPosition;
                }
                int i3 = i - iPosition;
                BufferPrimitivesKt.writeFully((Buffer) chunkBuffer, bArrArray, iPosition, i3);
                i2 += i3;
                if (chunkBuffer.getLimit() > chunkBuffer.getWritePosition() || i >= iPosition2) {
                    break;
                }
                chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, chunkBufferPrepareWriteHead);
                iPosition = i;
            } catch (Throwable th) {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
                throw th;
            }
        }
        UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
        buffer.discardUntilIndex$ktor_io(i);
        return i2;
    }
}
