package io.ktor.utils.io.core;

import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.appsamurai.storyly.util.ui.blur.c;
import io.ktor.utils.io.bits.MemoryJvmKt;
import io.ktor.utils.io.charsets.CharsetJVMKt;
import io.ktor.utils.io.core.internal.CharArraySequence;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.NumbersKt;
import io.ktor.utils.io.core.internal.RequireFailureCapture;
import io.ktor.utils.io.core.internal.UTF8Kt;
import io.ktor.utils.io.pool.ObjectPool;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\u000e\u001a\u001d\u0010\b\u001a\u00020\u0005*\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\b\u0010\u0010\u001a-\u0010\b\u001a\u00020\u0005*\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\u0011\u001a+\u0010\u0012\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a+\u0010\u0012\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\u0014\u001a!\u0010\u0019\u001a\u00020\u0018*\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001a\u001a$\u0010\u0019\u001a\u00020\u0018*\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u001bø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001a\u001a#\u0010\u0019\u001a\u00020\u0018*\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010 \u001a\u0013\u0010!\u001a\u00020\u0018*\u00020\u0005H\u0007¢\u0006\u0004\b!\u0010\"\u001a\u0013\u0010#\u001a\u00020\u0005*\u00020\u0005H\u0007¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010#\u001a\u00020%*\u00020%H\u0007¢\u0006\u0004\b#\u0010&\u001a\u001b\u0010'\u001a\u00020\u0018*\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0000H\u0007¢\u0006\u0004\b'\u0010(\u001a3\u0010,\u001a\u00020\u0018*\u00020\u00052\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00160)2\b\b\u0002\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b,\u0010-\u001a=\u00107\u001a\u00020\u0000*\u00020\u00052\n\u00100\u001a\u00060.j\u0002`/2\n\u00103\u001a\u000601j\u0002`22\u0006\u00105\u001a\u0002042\b\b\u0002\u00106\u001a\u00020\u0000H\u0007¢\u0006\u0004\b7\u00108\u001a\u001f\u0010<\u001a\u00020\u0018*\u0002092\f\u0010;\u001a\b\u0012\u0004\u0012\u0002090:¢\u0006\u0004\b<\u0010=\u001a\u0013\u0010>\u001a\u00020\u0000*\u00020\u0005H\u0007¢\u0006\u0004\b>\u0010?\".\u0010G\u001a\u00020@*\u00020\u00052\u0006\u0010A\u001a\u00020@8G@GX\u0087\u000e¢\u0006\u0012\u0012\u0004\bF\u0010\"\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"", "length", "", "appendFailed", "(I)Ljava/lang/Void;", "Lio/ktor/utils/io/core/Buffer;", "", c.c, "append", "(Lio/ktor/utils/io/core/Buffer;C)Lio/ktor/utils/io/core/Buffer;", "", "csq", "start", TtmlNode.END, "(Lio/ktor/utils/io/core/Buffer;[CII)Lio/ktor/utils/io/core/Buffer;", "", "(Lio/ktor/utils/io/core/Buffer;Ljava/lang/CharSequence;)Lio/ktor/utils/io/core/Buffer;", "(Lio/ktor/utils/io/core/Buffer;Ljava/lang/CharSequence;II)Lio/ktor/utils/io/core/Buffer;", "appendChars", "(Lio/ktor/utils/io/core/Buffer;[CII)I", "(Lio/ktor/utils/io/core/Buffer;Ljava/lang/CharSequence;II)I", "times", "", "value", "", "fill", "(Lio/ktor/utils/io/core/Buffer;IB)V", "Lkotlin/UByte;", "fill-3Qyljrw", "", "n", "v", "(Lio/ktor/utils/io/core/Buffer;JB)V", "flush", "(Lio/ktor/utils/io/core/Buffer;)V", "makeView", "(Lio/ktor/utils/io/core/Buffer;)Lio/ktor/utils/io/core/Buffer;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "pushBack", "(Lio/ktor/utils/io/core/Buffer;I)V", "", "dst", "offset", "readFully", "(Lio/ktor/utils/io/core/Buffer;[Ljava/lang/Byte;II)V", "Ljava/nio/charset/CharsetDecoder;", "Lio/ktor/utils/io/charsets/ColorUtilsCompanion;", "decoder", "Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "out", "", "lastBuffer", "max", "readText", "(Lio/ktor/utils/io/core/Buffer;Ljava/nio/charset/CharsetDecoder;Ljava/lang/Appendable;ZI)I", "Lio/ktor/utils/io/core/IoBuffer;", "Lio/ktor/utils/io/pool/ObjectPool;", "pool", "release", "(Lio/ktor/utils/io/core/IoBuffer;Lio/ktor/utils/io/pool/ObjectPool;)V", "tryPeek", "(Lio/ktor/utils/io/core/Buffer;)I", "Lio/ktor/utils/io/core/ByteOrder;", "newOrder", "getByteOrder", "(Lio/ktor/utils/io/core/Buffer;)Lio/ktor/utils/io/core/ByteOrder;", "setByteOrder", "(Lio/ktor/utils/io/core/Buffer;Lio/ktor/utils/io/core/ByteOrder;)V", "getByteOrder$annotations", "byteOrder"}, k = 2, mv = {1, 4, 1})
public final class BufferCompatibilityKt {
    @Deprecated(level = DeprecationLevel.ERROR, message = "This is no longer supported. All operations are big endian by default. Use readXXXLittleEndian to read primitives in little endian")
    public static /* synthetic */ void getByteOrder$annotations(Buffer buffer) {
    }

    /* JADX INFO: renamed from: fill-3Qyljrw, reason: not valid java name */
    public static final void m1750fill3Qyljrw(Buffer buffer, int i, byte b) {
        Intrinsics.checkNotNullParameter(buffer, "");
        fill(buffer, i, b);
    }

    @Deprecated(message = "Use fill with n with type Int")
    public static final void fill(Buffer buffer, long j, byte b) {
        Intrinsics.checkNotNullParameter(buffer, "");
        if (j < 2147483647L) {
            fill(buffer, (int) j, b);
        } else {
            NumbersKt.failLongToIntConversion(j, "n");
            throw new KotlinNothingValueException();
        }
    }

    @Deprecated(message = "Use rewind instead", replaceWith = @ReplaceWith(expression = "rewind(n)", imports = {}))
    public static final void pushBack(Buffer buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "");
        buffer.rewind(i);
    }

    @Deprecated(message = "Use duplicate instead", replaceWith = @ReplaceWith(expression = "duplicate()", imports = {}))
    public static final Buffer makeView(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        return buffer.makeView();
    }

    @Deprecated(message = "Use duplicate instead", replaceWith = @ReplaceWith(expression = "duplicate()", imports = {}))
    public static final ChunkBuffer makeView(ChunkBuffer chunkBuffer) {
        Intrinsics.checkNotNullParameter(chunkBuffer, "");
        return chunkBuffer.makeView();
    }

    public static final int appendChars(Buffer buffer, char[] cArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(cArr, "");
        return appendChars(buffer, new CharArraySequence(cArr, 0, cArr.length), i, i2);
    }

    @Deprecated(message = "This is no longer supported. Use a packet builder to append characters instead.")
    public static final Buffer append(Buffer buffer, CharSequence charSequence) {
        while (true) {
            Intrinsics.checkNotNullParameter(buffer, "");
            if (charSequence != null) {
                return append(buffer, charSequence, 0, charSequence.length());
            }
        }
    }

    @Deprecated(message = "This is no longer supported. Use a packet builder to append characters instead.")
    public static final Buffer append(Buffer buffer, CharSequence charSequence, int i, int i2) {
        while (true) {
            Intrinsics.checkNotNullParameter(buffer, "");
            if (charSequence != null) {
                break;
            }
        }
        if (appendChars(buffer, charSequence, i, i2) == i2) {
            return buffer;
        }
        appendFailed(i2 - i);
        throw new KotlinNothingValueException();
    }

    private static final Void appendFailed(int i) throws BufferLimitExceededException {
        StringBuilder sb = new StringBuilder("Not enough free space available to write ");
        sb.append(i);
        sb.append(" character(s).");
        throw new BufferLimitExceededException(sb.toString());
    }

    @Deprecated(message = "This is no longer supported. Use a packet builder to append characters instead.")
    public static final Buffer append(Buffer buffer, char[] cArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(cArr, "");
        return append(buffer, new CharArraySequence(cArr, 0, cArr.length), i, i2);
    }

    public static /* synthetic */ int readText$default(Buffer buffer, CharsetDecoder charsetDecoder, Appendable appendable, boolean z, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readText(buffer, charsetDecoder, appendable, z, i);
    }

    @Deprecated(message = "This is no longer supported. Read from a packet instead.")
    public static final int readText(Buffer buffer, CharsetDecoder charsetDecoder, Appendable appendable, boolean z, int i) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(charsetDecoder, "");
        Intrinsics.checkNotNullParameter(appendable, "");
        return CharsetJVMKt.decodeBuffer(charsetDecoder, buffer, appendable, z, i);
    }

    public static final void release(IoBuffer ioBuffer, ObjectPool<IoBuffer> objectPool) {
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        Intrinsics.checkNotNullParameter(objectPool, "");
        ioBuffer.release(objectPool);
    }

    @Deprecated(message = "Use tryPeekByte instead", replaceWith = @ReplaceWith(expression = "tryPeekByte()", imports = {}))
    public static final int tryPeek(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        return buffer.tryPeekByte();
    }

    public static /* synthetic */ void readFully$default(Buffer buffer, Byte[] bArr, int i, int i2, int i3, Object obj) throws EOFException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        readFully(buffer, bArr, i, i2);
    }

    public static final ByteOrder getByteOrder(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
        return ByteOrder.BIG_ENDIAN;
    }

    public static final void setByteOrder(Buffer buffer, ByteOrder byteOrder) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(byteOrder, "");
        if (byteOrder != ByteOrder.BIG_ENDIAN) {
            throw new UnsupportedOperationException("Only BIG_ENDIAN is supported");
        }
    }

    public static final void fill(final Buffer buffer, final int i, byte b) {
        Intrinsics.checkNotNullParameter(buffer, "");
        if (i < 0) {
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferCompatibilityKt$fill$$inlined$require$1
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() {
                    StringBuilder sb = new StringBuilder("times shouldn't be negative: ");
                    sb.append(i);
                    throw new IllegalArgumentException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        if (i <= buffer.getLimit() - buffer.getWritePosition()) {
            MemoryJvmKt.m1615fillBd10AMI(buffer.getMemory(), buffer.getWritePosition(), i, b);
            buffer.commitWritten(i);
        } else {
            new RequireFailureCapture() { // from class: io.ktor.utils.io.core.BufferCompatibilityKt$fill$$inlined$require$2
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() {
                    StringBuilder sb = new StringBuilder("times shouldn't be greater than the write remaining space: ");
                    sb.append(i);
                    sb.append(" > ");
                    Buffer buffer2 = buffer;
                    sb.append(buffer2.getLimit() - buffer2.getWritePosition());
                    throw new IllegalArgumentException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
    }

    public static final int appendChars(Buffer buffer, CharSequence charSequence, int i, int i2) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(charSequence, "");
        int iM1859encodeUTF83CNuoPE = UTF8Kt.m1859encodeUTF83CNuoPE(buffer.getMemory(), charSequence, i, i2, buffer.getWritePosition(), buffer.getLimit());
        short sM2157constructorimpl = UShort.m2157constructorimpl((short) (iM1859encodeUTF83CNuoPE >>> 16));
        buffer.commitWritten(UShort.m2157constructorimpl((short) (iM1859encodeUTF83CNuoPE & 65535)) & UShort.MAX_VALUE);
        return i + (sM2157constructorimpl & UShort.MAX_VALUE);
    }

    @Deprecated(message = "This is no longer supported. Use a packet builder to append characters instead.")
    public static final Buffer append(Buffer buffer, char c) {
        int i;
        Intrinsics.checkNotNullParameter(buffer, "");
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit();
        if (c >= 0 && 127 >= c) {
            memory.put(writePosition, (byte) c);
            i = 1;
        } else if (128 <= c && 2047 >= c) {
            memory.put(writePosition, (byte) (((c >> 6) & 31) | 192));
            memory.put(writePosition + 1, (byte) ((c & '?') | 128));
            i = 2;
        } else if (2048 <= c && 65535 >= c) {
            memory.put(writePosition, (byte) (((c >> '\f') & 15) | 224));
            memory.put(writePosition + 1, (byte) (((c >> 6) & 63) | 128));
            memory.put(writePosition + 2, (byte) ((c & '?') | 128));
            i = 3;
        } else {
            if (0 > c || 65535 < c) {
                UTF8Kt.malformedCodePoint(c);
                throw new KotlinNothingValueException();
            }
            memory.put(writePosition, (byte) (((c >> 18) & 7) | PsExtractor.VIDEO_STREAM_MASK));
            memory.put(writePosition + 1, (byte) (((c >> '\f') & 63) | 128));
            memory.put(writePosition + 2, (byte) (((c >> 6) & 63) | 128));
            memory.put(writePosition + 3, (byte) ((c & '?') | 128));
            i = 4;
        }
        if (i > limit - writePosition) {
            appendFailed(1);
            throw new KotlinNothingValueException();
        }
        buffer.commitWritten(i);
        return buffer;
    }

    public static final void readFully(Buffer buffer, Byte[] bArr, int i, int i2) throws EOFException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition < i2) {
            StringBuilder sb = new StringBuilder("Not enough bytes available to read ");
            sb.append(i2);
            sb.append(" bytes");
            throw new EOFException(sb.toString());
        }
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3 + i] = Byte.valueOf(memory.get(i3 + readPosition));
        }
        buffer.discardExact(i2);
    }

    @Deprecated(message = "Does nothing.")
    public static final void flush(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "");
    }
}
