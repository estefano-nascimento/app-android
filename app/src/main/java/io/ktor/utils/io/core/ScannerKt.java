package io.ktor.utils.io.core;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.ktor.utils.io.bits.MemoryJvmKt;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.UnsafeKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\n\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\u0010\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aC\u0010\u0010\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0015\u001a\u0019\u0010\u0018\u001a\u00020\u0017*\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a!\u0010\u001a\u001a\u00020\u0017*\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a!\u0010\u001c\u001a\u00020\u0017*\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001d\u001a5\u0010\u001c\u001a\u00020\u0004*\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001e\u001a)\u0010\u001f\u001a\u00020\u0017*\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010 \u001a=\u0010\u001f\u001a\u00020\u0004*\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010!\u0082\u0002\u0007\n\u0005\b\u009920\u0001"}, d2 = {"Lio/ktor/utils/io/core/Buffer;", "buffer", "", TtmlNode.RUBY_DELIMITER, "", "discardUntilDelimiterImplMemory", "(Lio/ktor/utils/io/core/Buffer;B)I", "delimiter1", "delimiter2", "discardUntilDelimitersImplMemory", "(Lio/ktor/utils/io/core/Buffer;BB)I", "Lkotlin/Function1;", "", "predicate", "Lio/ktor/utils/io/core/Output;", "dst", "copyUntil", "(Lio/ktor/utils/io/core/Buffer;Lkotlin/jvm/functions/Function1;Lio/ktor/utils/io/core/Output;)I", "", "offset", "length", "(Lio/ktor/utils/io/core/Buffer;Lkotlin/jvm/functions/Function1;[BII)I", "Lio/ktor/utils/io/core/Input;", "", "discardUntilDelimiter", "(Lio/ktor/utils/io/core/Input;B)J", "discardUntilDelimiters", "(Lio/ktor/utils/io/core/Input;BB)J", "readUntilDelimiter", "(Lio/ktor/utils/io/core/Input;BLio/ktor/utils/io/core/Output;)J", "(Lio/ktor/utils/io/core/Input;B[BII)I", "readUntilDelimiters", "(Lio/ktor/utils/io/core/Input;BBLio/ktor/utils/io/core/Output;)J", "(Lio/ktor/utils/io/core/Input;BB[BII)I"}, k = 2, mv = {1, 4, 1})
public final class ScannerKt {
    public static /* synthetic */ int readUntilDelimiter$default(Input input, byte b, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = bArr.length;
        }
        return readUntilDelimiter(input, b, bArr, i, i2);
    }

    public static /* synthetic */ int readUntilDelimiters$default(Input input, byte b, byte b2, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 16) != 0) {
            i2 = bArr.length;
        }
        return readUntilDelimiters(input, b, b2, bArr, i4, i2);
    }

    public static final int readUntilDelimiters(Input input, byte b, byte b2, byte[] bArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        if (b == b2) {
            return readUntilDelimiter(input, b, bArr, i, i2);
        }
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        int i3 = i;
        if (chunkBufferM1863prepareReadFirstHead != null) {
            do {
                try {
                    ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                    int untilDelimitersImpl = ScannerJVMKt.readUntilDelimitersImpl(chunkBuffer, b, b2, bArr, i3, i2);
                    i3 += untilDelimitersImpl;
                    i2 -= untilDelimitersImpl;
                    if (chunkBuffer.getWritePosition() <= chunkBuffer.getReadPosition() && i2 > 0) {
                        try {
                            chunkBufferM1863prepareReadFirstHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } while (chunkBufferM1863prepareReadFirstHead != null);
        }
        return i3 - i;
    }

    public static final int discardUntilDelimiterImplMemory(Buffer buffer, byte b) {
        Intrinsics.checkNotNullParameter(buffer, "");
        int readPosition = buffer.getReadPosition();
        int writePosition = buffer.getWritePosition();
        ByteBuffer memory = buffer.getMemory();
        int i = readPosition;
        while (i < writePosition && memory.get(i) != b) {
            i++;
        }
        buffer.discardUntilIndex$ktor_io(i);
        return i - readPosition;
    }

    public static final int discardUntilDelimitersImplMemory(Buffer buffer, byte b, byte b2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        int readPosition = buffer.getReadPosition();
        int writePosition = buffer.getWritePosition();
        ByteBuffer memory = buffer.getMemory();
        int i = readPosition;
        while (i < writePosition) {
            byte b3 = memory.get(i);
            if (b3 == b || b3 == b2) {
                break;
            }
            i++;
        }
        buffer.discardUntilIndex$ktor_io(i);
        return i - readPosition;
    }

    public static final int copyUntil(Buffer buffer, Function1<? super Byte, Boolean> function1, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        int readPosition = buffer.getReadPosition();
        int iMin = Math.min(buffer.getWritePosition(), i2 + readPosition);
        ByteBuffer memory = buffer.getMemory();
        int i3 = readPosition;
        while (true) {
            if (i3 >= iMin) {
                break;
            }
            if (function1.invoke(Byte.valueOf(memory.get(i3))).booleanValue()) {
                iMin = i3;
                break;
            }
            i3++;
        }
        int i4 = iMin - readPosition;
        MemoryJvmKt.m1610copyToFs5fovk(memory, bArr, readPosition, i4, i);
        return i4;
    }

    public static final int copyUntil(Buffer buffer, Function1<? super Byte, Boolean> function1, Output output) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(output, "");
        int readPosition = buffer.getReadPosition();
        int writePosition = buffer.getWritePosition();
        ByteBuffer memory = buffer.getMemory();
        while (readPosition != writePosition && !function1.invoke(Byte.valueOf(memory.get(readPosition))).booleanValue()) {
            readPosition++;
        }
        int readPosition2 = readPosition - buffer.getReadPosition();
        OutputKt.writeFully(output, buffer, readPosition2);
        return readPosition2;
    }

    public static final long discardUntilDelimiter(Input input, byte b) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        long j = 0;
        if (chunkBufferM1863prepareReadFirstHead != null) {
            do {
                try {
                    ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                    int iDiscardUntilDelimiterImpl = ScannerJVMKt.discardUntilDelimiterImpl(chunkBuffer, b);
                    j += (long) iDiscardUntilDelimiterImpl;
                    if (iDiscardUntilDelimiterImpl > 0 && chunkBuffer.getWritePosition() <= chunkBuffer.getReadPosition()) {
                        try {
                            chunkBufferM1863prepareReadFirstHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } while (chunkBufferM1863prepareReadFirstHead != null);
        }
        return j;
    }

    public static final long discardUntilDelimiters(Input input, byte b, byte b2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        long j = 0;
        if (chunkBufferM1863prepareReadFirstHead != null) {
            do {
                try {
                    ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                    int iDiscardUntilDelimitersImpl = ScannerJVMKt.discardUntilDelimitersImpl(chunkBuffer, b, b2);
                    j += (long) iDiscardUntilDelimitersImpl;
                    if (iDiscardUntilDelimitersImpl > 0 && chunkBuffer.getWritePosition() <= chunkBuffer.getReadPosition()) {
                        try {
                            chunkBufferM1863prepareReadFirstHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } while (chunkBufferM1863prepareReadFirstHead != null);
        }
        return j;
    }

    public static final int readUntilDelimiter(Input input, byte b, byte[] bArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        int i3 = i;
        if (chunkBufferM1863prepareReadFirstHead != null) {
            do {
                try {
                    ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                    int untilDelimiterImpl = ScannerJVMKt.readUntilDelimiterImpl(chunkBuffer, b, bArr, i3, i2);
                    i3 += untilDelimiterImpl;
                    i2 -= untilDelimiterImpl;
                    if (i2 > 0 && chunkBuffer.getWritePosition() <= chunkBuffer.getReadPosition()) {
                        try {
                            chunkBufferM1863prepareReadFirstHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } while (chunkBufferM1863prepareReadFirstHead != null);
        }
        return i3 - i;
    }

    public static final long readUntilDelimiter(Input input, byte b, Output output) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(output, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        long untilDelimiterImpl = 0;
        if (chunkBufferM1863prepareReadFirstHead != null) {
            while (true) {
                try {
                    ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                    untilDelimiterImpl += (long) ScannerJVMKt.readUntilDelimiterImpl(chunkBuffer, b, output);
                    if (!(chunkBuffer.getWritePosition() > chunkBuffer.getReadPosition())) {
                        try {
                            chunkBufferM1863prepareReadFirstHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                            if (chunkBufferM1863prepareReadFirstHead == null) {
                                break;
                            }
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        return untilDelimiterImpl;
    }

    public static final long readUntilDelimiters(Input input, byte b, byte b2, Output output) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(output, "");
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1);
        long untilDelimitersImpl = 0;
        if (chunkBufferM1863prepareReadFirstHead != null) {
            while (true) {
                try {
                    ChunkBuffer chunkBuffer = chunkBufferM1863prepareReadFirstHead;
                    untilDelimitersImpl += (long) ScannerJVMKt.readUntilDelimitersImpl(chunkBuffer, b, b2, output);
                    if (!(chunkBuffer.getWritePosition() > chunkBuffer.getReadPosition())) {
                        try {
                            chunkBufferM1863prepareReadFirstHead = UnsafeKt.prepareReadNextHead(input, chunkBufferM1863prepareReadFirstHead);
                            if (chunkBufferM1863prepareReadFirstHead == null) {
                                break;
                            }
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            if (z) {
                                UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                            }
                            throw th;
                        }
                    } else {
                        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        return untilDelimitersImpl;
    }
}
