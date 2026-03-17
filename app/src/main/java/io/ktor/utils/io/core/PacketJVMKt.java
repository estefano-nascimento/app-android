package io.ktor.utils.io.core;

import io.ktor.utils.io.charsets.CharsetJVMKt;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.utils.AtomicKt;
import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\n\u001a\u00020\t*\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a1\u0010\u0012\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\"\u0017\u0010\u0014\u001a\u00020\u00008\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017*\n\u0010\u0019\"\u00020\u00182\u00020\u0018"}, d2 = {"", "headerSizeHint", "Lio/ktor/utils/io/core/BytePacketBuilder;", "BytePacketBuilder", "(I)Lio/ktor/utils/io/core/BytePacketBuilder;", "Lio/ktor/utils/io/core/ByteReadPacket;", "n", "", "direct", "Ljava/nio/ByteBuffer;", "readByteBuffer", "(Lio/ktor/utils/io/core/ByteReadPacket;IZ)Ljava/nio/ByteBuffer;", "Ljava/nio/charset/CharsetDecoder;", "decoder", "Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "out", "max", "readText", "(Lio/ktor/utils/io/core/ByteReadPacket;Ljava/nio/charset/CharsetDecoder;Ljava/lang/Appendable;I)I", "PACKET_MAX_COPY_SIZE", "I", "getPACKET_MAX_COPY_SIZE", "()I", "Ljava/io/EOFException;", "ColorUtils"}, k = 2, mv = {1, 4, 1})
public final class PacketJVMKt {
    private static final int PACKET_MAX_COPY_SIZE = AtomicKt.getIOIntProperty("max.copy.size", 500);

    public static final BytePacketBuilder BytePacketBuilder(int i) {
        return new BytePacketBuilder(i, ChunkBuffer.INSTANCE.getPool());
    }

    public static /* synthetic */ ByteBuffer readByteBuffer$default(ByteReadPacket byteReadPacket, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            long remaining = byteReadPacket.getRemaining();
            if (remaining > 2147483647L) {
                throw new IllegalArgumentException("Unable to make a ByteBuffer: packet is too big");
            }
            i = (int) remaining;
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        return readByteBuffer(byteReadPacket, i, z);
    }

    public static final ByteBuffer readByteBuffer(ByteReadPacket byteReadPacket, int i, boolean z) {
        ByteBuffer byteBufferAllocate;
        String str;
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        if (z) {
            byteBufferAllocate = ByteBuffer.allocateDirect(i);
            str = "ByteBuffer.allocateDirect(n)";
        } else {
            byteBufferAllocate = ByteBuffer.allocate(i);
            str = "ByteBuffer.allocate(n)";
        }
        Intrinsics.checkNotNullExpressionValue(byteBufferAllocate, str);
        ByteBuffersKt.readFully(byteReadPacket, byteBufferAllocate);
        byteBufferAllocate.clear();
        return byteBufferAllocate;
    }

    public static /* synthetic */ int readText$default(ByteReadPacket byteReadPacket, CharsetDecoder charsetDecoder, Appendable appendable, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readText(byteReadPacket, charsetDecoder, appendable, i);
    }

    @Deprecated(message = "Migrate parameters order", replaceWith = @ReplaceWith(expression = "readText(out, decoder, max)", imports = {}))
    public static final int readText(ByteReadPacket byteReadPacket, CharsetDecoder charsetDecoder, Appendable appendable, int i) {
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        Intrinsics.checkNotNullParameter(charsetDecoder, "");
        Intrinsics.checkNotNullParameter(appendable, "");
        return CharsetJVMKt.decode(charsetDecoder, byteReadPacket, appendable, i);
    }

    public static final int getPACKET_MAX_COPY_SIZE() {
        return PACKET_MAX_COPY_SIZE;
    }

    public static /* synthetic */ BytePacketBuilder BytePacketBuilder$default(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return BytePacketBuilder(i);
    }
}
