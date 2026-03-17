package io.ktor.utils.io.charsets;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.utils.io.core.AbstractInput;
import io.ktor.utils.io.core.Buffer;
import io.ktor.utils.io.core.BufferPrimitivesKt;
import io.ktor.utils.io.core.BytePacketBuilder;
import io.ktor.utils.io.core.ByteReadPacket;
import io.ktor.utils.io.core.ExperimentalIoApi;
import io.ktor.utils.io.core.Input;
import io.ktor.utils.io.core.Output;
import io.ktor.utils.io.core.PacketJVMKt;
import io.ktor.utils.io.core.internal.CharArraySequence;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.UnsafeKt;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\u001a)\u0010\u0007\u001a\u00020\u0006*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\u0011\u001a\u00020\u0010*\u00060\tj\u0002`\n2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a3\u0010\u0011\u001a\u00020\u0014*\u00060\tj\u0002`\n2\u0006\u0010\u0003\u001a\u00020\u00132\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0015\u001a7\u0010\u0011\u001a\u00020\u0010*\u00060\tj\u0002`\n2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0016\u001a7\u0010\u0018\u001a\u00020\u0004*\u00060\tj\u0002`\n2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001a\u001a\u00020\u0004*\u00060\tj\u0002`\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010\u001d\u001a\u00020\u001c*\u00060\tj\u0002`\n2\u0006\u0010\u0003\u001a\u00020\u00132\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a3\u0010\u001f\u001a\u00020\u001c*\u00060\tj\u0002`\n2\u0006\u0010\u0003\u001a\u00020\u00132\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001f\u0010\u001e\u001a7\u0010!\u001a\u00020\u0004*\u00060\tj\u0002`\n2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0000¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010#\u001a\u00020\u0014*\u00060\tj\u0002`\n2\u0006\u0010\u0003\u001a\u00020\u0014H\u0007¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010&\u001a\u00020%*\u00020\u0002H\u0000¢\u0006\u0004\b&\u0010'"}, d2 = {"Ljava/nio/charset/CharsetDecoder;", "Lio/ktor/utils/io/charsets/ColorUtilsCompanion;", "Lio/ktor/utils/io/core/Input;", "input", "", "max", "", "decode", "(Ljava/nio/charset/CharsetDecoder;Lio/ktor/utils/io/core/Input;I)Ljava/lang/String;", "Ljava/nio/charset/CharsetEncoder;", "Lio/ktor/utils/io/charsets/ColorUtils;", "", "fromIndex", "toIndex", "Lio/ktor/utils/io/core/Output;", "dst", "", "encode", "(Ljava/nio/charset/CharsetEncoder;[CIILio/ktor/utils/io/core/Output;)V", "", "Lio/ktor/utils/io/core/ByteReadPacket;", "(Ljava/nio/charset/CharsetEncoder;Ljava/lang/CharSequence;II)Lio/ktor/utils/io/core/ByteReadPacket;", "(Ljava/nio/charset/CharsetEncoder;Ljava/lang/CharSequence;IILio/ktor/utils/io/core/Output;)V", "Lio/ktor/utils/io/core/Buffer;", "encodeArrayImpl", "(Ljava/nio/charset/CharsetEncoder;[CIILio/ktor/utils/io/core/Buffer;)I", "encodeCompleteImpl", "(Ljava/nio/charset/CharsetEncoder;Lio/ktor/utils/io/core/Output;)I", "", "encodeToByteArrayImpl", "(Ljava/nio/charset/CharsetEncoder;Ljava/lang/CharSequence;II)[B", "encodeToByteArrayImpl1", FirebaseAnalytics.Param.DESTINATION, "encodeToImpl", "(Ljava/nio/charset/CharsetEncoder;Lio/ktor/utils/io/core/Output;Ljava/lang/CharSequence;II)I", "encodeUTF8", "(Ljava/nio/charset/CharsetEncoder;Lio/ktor/utils/io/core/ByteReadPacket;)Lio/ktor/utils/io/core/ByteReadPacket;", "", "sizeEstimate", "(Lio/ktor/utils/io/core/Input;)J"}, k = 2, mv = {1, 4, 1})
public final class EncodingKt {
    @Deprecated(message = "Use writeText on Output instead.", replaceWith = @ReplaceWith(expression = "dst.writeText(input, fromIndex, toIndex, charset)", imports = {"io.ktor.utils.io.core.writeText"}))
    public static final void encode(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2, Output output) {
        Intrinsics.checkNotNullParameter(charsetEncoder, "");
        Intrinsics.checkNotNullParameter(charSequence, "");
        Intrinsics.checkNotNullParameter(output, "");
        encodeToImpl(charsetEncoder, output, charSequence, i, i2);
    }

    public static /* synthetic */ byte[] encodeToByteArrayImpl$default(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = charSequence.length();
        }
        return encodeToByteArrayImpl(charsetEncoder, charSequence, i, i2);
    }

    @Deprecated(message = "Internal API. Will be hidden in future releases. Use encodeToByteArray instead.", replaceWith = @ReplaceWith(expression = "encodeToByteArray(input, fromIndex, toIndex)", imports = {}))
    public static final byte[] encodeToByteArrayImpl(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2) {
        Intrinsics.checkNotNullParameter(charsetEncoder, "");
        Intrinsics.checkNotNullParameter(charSequence, "");
        return CharsetJVMKt.encodeToByteArray(charsetEncoder, charSequence, i, i2);
    }

    public static /* synthetic */ ByteReadPacket encode$default(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = charSequence.length();
        }
        return encode(charsetEncoder, charSequence, i, i2);
    }

    public static /* synthetic */ String decode$default(CharsetDecoder charsetDecoder, Input input, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        return decode(charsetDecoder, input, i);
    }

    @ExperimentalIoApi
    public static final String decode(CharsetDecoder charsetDecoder, Input input, int i) {
        Intrinsics.checkNotNullParameter(charsetDecoder, "");
        Intrinsics.checkNotNullParameter(input, "");
        StringBuilder sb = new StringBuilder((int) Math.min(i, sizeEstimate(input)));
        CharsetJVMKt.decode(charsetDecoder, input, sb, i);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public static final int encodeArrayImpl(CharsetEncoder charsetEncoder, char[] cArr, int i, int i2, Buffer buffer) {
        Intrinsics.checkNotNullParameter(charsetEncoder, "");
        Intrinsics.checkNotNullParameter(cArr, "");
        Intrinsics.checkNotNullParameter(buffer, "");
        int i3 = i2 - i;
        return CharsetJVMKt.encodeImpl(charsetEncoder, new CharArraySequence(cArr, i, i3), 0, i3, buffer);
    }

    public static /* synthetic */ byte[] encodeToByteArrayImpl1$default(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = charSequence.length();
        }
        return encodeToByteArrayImpl1(charsetEncoder, charSequence, i, i2);
    }

    public static final byte[] encodeToByteArrayImpl1(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2) {
        byte[] bytes$default;
        Intrinsics.checkNotNullParameter(charsetEncoder, "");
        Intrinsics.checkNotNullParameter(charSequence, "");
        if (i >= i2) {
            return UnsafeKt.EmptyByteArray;
        }
        ChunkBuffer chunkBufferBorrow = ChunkBuffer.INSTANCE.getPool().borrow();
        try {
            int iEncodeImpl = i + CharsetJVMKt.encodeImpl(charsetEncoder, charSequence, i, i2, chunkBufferBorrow);
            if (iEncodeImpl == i2) {
                ChunkBuffer chunkBuffer = chunkBufferBorrow;
                bytes$default = new byte[chunkBuffer.getWritePosition() - chunkBuffer.getReadPosition()];
                BufferPrimitivesKt.readFully$default((Buffer) chunkBufferBorrow, bytes$default, 0, 0, 6, (Object) null);
            } else {
                BytePacketBuilder BytePacketBuilder = PacketJVMKt.BytePacketBuilder(0);
                try {
                    BytePacketBuilder.appendSingleChunk$ktor_io(chunkBufferBorrow.makeView());
                    encodeToImpl(charsetEncoder, BytePacketBuilder, charSequence, iEncodeImpl, i2);
                    bytes$default = io.ktor.utils.io.core.StringsKt.readBytes$default(BytePacketBuilder.build(), 0, 1, null);
                } catch (Throwable th) {
                    BytePacketBuilder.release();
                    throw th;
                }
            }
            return bytes$default;
        } finally {
            chunkBufferBorrow.release(ChunkBuffer.INSTANCE.getPool());
        }
    }

    public static final long sizeEstimate(Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        if (input instanceof ByteReadPacket) {
            return ((ByteReadPacket) input).getRemaining();
        }
        if (input instanceof AbstractInput) {
            return Math.max(((AbstractInput) input).getRemaining(), 16L);
        }
        return 16L;
    }

    @ExperimentalIoApi
    public static final ByteReadPacket encode(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2) {
        Intrinsics.checkNotNullParameter(charsetEncoder, "");
        Intrinsics.checkNotNullParameter(charSequence, "");
        BytePacketBuilder BytePacketBuilder = PacketJVMKt.BytePacketBuilder(0);
        try {
            encodeToImpl(charsetEncoder, BytePacketBuilder, charSequence, i, i2);
            return BytePacketBuilder.build();
        } catch (Throwable th) {
            BytePacketBuilder.release();
            throw th;
        }
    }

    @ExperimentalIoApi
    public static final ByteReadPacket encodeUTF8(CharsetEncoder charsetEncoder, ByteReadPacket byteReadPacket) {
        Intrinsics.checkNotNullParameter(charsetEncoder, "");
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        BytePacketBuilder BytePacketBuilder = PacketJVMKt.BytePacketBuilder(0);
        try {
            CharsetJVMKt.encodeUTF8(charsetEncoder, byteReadPacket, BytePacketBuilder);
            return BytePacketBuilder.build();
        } catch (Throwable th) {
            BytePacketBuilder.release();
            throw th;
        }
    }

    @ExperimentalIoApi
    public static final void encode(CharsetEncoder charsetEncoder, char[] cArr, int i, int i2, Output output) {
        Intrinsics.checkNotNullParameter(charsetEncoder, "");
        Intrinsics.checkNotNullParameter(cArr, "");
        Intrinsics.checkNotNullParameter(output, "");
        if (i >= i2) {
            return;
        }
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, (ChunkBuffer) null);
        while (true) {
            try {
                int iEncodeArrayImpl = encodeArrayImpl(charsetEncoder, cArr, i, i2, chunkBufferPrepareWriteHead);
                if (iEncodeArrayImpl < 0) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                i += iEncodeArrayImpl;
                int i3 = i >= i2 ? 0 : iEncodeArrayImpl == 0 ? 8 : 1;
                if (i3 > 0) {
                    chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i3, chunkBufferPrepareWriteHead);
                } else {
                    UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
                    encodeCompleteImpl(charsetEncoder, output);
                    return;
                }
            } catch (Throwable th) {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
                throw th;
            }
        }
    }

    private static final int encodeCompleteImpl(CharsetEncoder charsetEncoder, Output output) {
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, (ChunkBuffer) null);
        int i = 1;
        int limit = 0;
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int limit2 = chunkBuffer.getLimit();
                int writePosition = chunkBuffer.getWritePosition();
                i = CharsetJVMKt.encodeComplete(charsetEncoder, chunkBuffer) ? 0 : i + 1;
                limit += (limit2 - writePosition) - (chunkBuffer.getLimit() - chunkBuffer.getWritePosition());
                if (i <= 0) {
                    return limit;
                }
                chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, chunkBufferPrepareWriteHead);
            } finally {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
            }
        }
    }

    public static final int encodeToImpl(CharsetEncoder charsetEncoder, Output output, CharSequence charSequence, int i, int i2) {
        Intrinsics.checkNotNullParameter(charsetEncoder, "");
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(charSequence, "");
        if (i >= i2) {
            return 0;
        }
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, (ChunkBuffer) null);
        int limit = 0;
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int limit2 = chunkBuffer.getLimit();
                int writePosition = chunkBuffer.getWritePosition();
                int iEncodeImpl = CharsetJVMKt.encodeImpl(charsetEncoder, charSequence, i, i2, chunkBuffer);
                if (iEncodeImpl < 0) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                i += iEncodeImpl;
                limit += (limit2 - writePosition) - (chunkBuffer.getLimit() - chunkBuffer.getWritePosition());
                int i3 = i >= i2 ? 0 : iEncodeImpl == 0 ? 8 : 1;
                if (i3 > 0) {
                    chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i3, chunkBufferPrepareWriteHead);
                } else {
                    UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
                    return limit + encodeCompleteImpl(charsetEncoder, output);
                }
            } catch (Throwable th) {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
                throw th;
            }
        }
    }
}
