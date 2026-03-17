package io.ktor.utils.io.core;

import io.ktor.http.ContentDisposition;
import io.ktor.http.auth.HttpAuthHeader;
import io.ktor.utils.io.charsets.CharsetJVMKt;
import io.ktor.utils.io.charsets.EncodingKt;
import io.ktor.utils.io.core.internal.CharArraySequence;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.UTF8Kt;
import io.ktor.utils.io.core.internal.UnsafeKt;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0098\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0006\u0010\b\u001a\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u0004\u001a\u0014\u0010\r\u001a\u00020\f*\u00020\u000bH\u0082\b¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0012\u001a\u00020\u0011*\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0012\u001a\u00020\u0011*\u00020\u0014¢\u0006\u0004\b\u0012\u0010\u0015\u001a\u0019\u0010\u0012\u001a\u00020\u0011*\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0016\u001a%\u0010\u0019\u001a\u00020\u0011*\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a)\u0010 \u001a\u00020\u001f*\u00020\u001b2\f\b\u0002\u0010\u001e\u001a\u00060\u001cj\u0002`\u001d2\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b \u0010!\u001a)\u0010 \u001a\u00020\u001f*\u00020\u00142\f\b\u0002\u0010\u001e\u001a\u00060\u001cj\u0002`\u001d2\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b \u0010\"\u001a)\u0010 \u001a\u00020\u001f*\u00020\u00142\n\u0010%\u001a\u00060#j\u0002`$2\b\b\u0002\u0010\u0018\u001a\u00020\u0000H\u0007¢\u0006\u0004\b \u0010&\u001a5\u0010 \u001a\u00020\u0000*\u00020\u00142\n\u0010)\u001a\u00060'j\u0002`(2\f\b\u0002\u0010\u001e\u001a\u00060\u001cj\u0002`\u001d2\b\b\u0002\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b \u0010*\u001a5\u0010 \u001a\u00020\u0000*\u00020\u00142\n\u0010)\u001a\u00060'j\u0002`(2\n\u0010%\u001a\u00060#j\u0002`$2\b\b\u0002\u0010\u0018\u001a\u00020\u0000H\u0007¢\u0006\u0004\b \u0010+\u001a)\u0010,\u001a\u00020\u001f*\u00020\u00142\f\b\u0002\u0010\u001e\u001a\u00060\u001cj\u0002`\u001d2\u0006\u0010\u0010\u001a\u00020\u0000H\u0007¢\u0006\u0004\b,\u0010\"\u001a)\u0010.\u001a\u00020\u001f*\u00020\u00142\f\b\u0002\u0010\u001e\u001a\u00060\u001cj\u0002`\u001d2\u0006\u0010-\u001a\u00020\u0000H\u0007¢\u0006\u0004\b.\u0010\"\u001a'\u0010.\u001a\u00020\u001f*\u00020\u00142\u0006\u0010/\u001a\u00020\u00002\f\b\u0002\u0010\u001e\u001a\u00060\u001cj\u0002`\u001d¢\u0006\u0004\b.\u00100\u001a'\u00101\u001a\u00020\u001f*\u00020\u00142\u0006\u0010\t\u001a\u00020\u00002\f\b\u0002\u0010\u001e\u001a\u00060\u001cj\u0002`\u001d¢\u0006\u0004\b1\u00100\u001a'\u00103\u001a\u0004\u0018\u00010\u001f*\u00020\u000f2\b\b\u0002\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b3\u00104\u001a'\u00103\u001a\u0004\u0018\u00010\u001f*\u00020\u00142\b\b\u0002\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b3\u00105\u001a%\u00106\u001a\u00020\f*\u00020\u00142\n\u0010)\u001a\u00060'j\u0002`(2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b6\u00107\u001a#\u00109\u001a\u00020\u001f*\u00020\u00142\u0006\u00108\u001a\u00020\u001f2\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b9\u0010:\u001a-\u0010<\u001a\u00020\u0000*\u00020\u00142\u0006\u0010)\u001a\u00020;2\u0006\u00108\u001a\u00020\u001f2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b<\u0010=\u001a+\u0010<\u001a\u00020\u0000*\u00020\u00142\u0006\u0010)\u001a\u00020>2\u0006\u00108\u001a\u00020\u001f2\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b<\u0010?\u001a/\u0010<\u001a\u00020\u0000*\u00020\u00142\n\u0010)\u001a\u00060'j\u0002`(2\u0006\u00108\u001a\u00020\u001f2\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b<\u0010@\u001a3\u0010B\u001a\u00020\u0000*\u00020\u00142\u0006\u0010)\u001a\u00020>2\u0006\u00108\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\u0000H\u0002¢\u0006\u0004\bB\u0010C\u001a7\u0010B\u001a\u00020\u0000*\u00020\u00142\n\u0010)\u001a\u00060'j\u0002`(2\u0006\u00108\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\u0000H\u0002¢\u0006\u0004\bB\u0010D\u001a+\u0010E\u001a\u00020\u0000*\u00020\u00142\u0006\u00108\u001a\u00020\u001f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010)\u001a\u00020>H\u0002¢\u0006\u0004\bE\u0010F\u001a\"\u0010G\u001a\u00020\u0011*\u00020\u001f2\f\b\u0002\u0010\u001e\u001a\u00060\u001cj\u0002`\u001dH\u0086\b¢\u0006\u0004\bG\u0010H\u001a;\u0010N\u001a\u00020M*\u00020>2\u0006\u0010J\u001a\u00020I2\b\b\u0002\u0010K\u001a\u00020\u00002\b\b\u0002\u0010L\u001a\u00020\u00002\f\b\u0002\u0010\u001e\u001a\u00060\u001cj\u0002`\u001d¢\u0006\u0004\bN\u0010O\u001a;\u0010N\u001a\u00020M*\u00020>2\u0006\u0010J\u001a\u00020P2\b\b\u0002\u0010K\u001a\u00020\u00002\b\b\u0002\u0010L\u001a\u00020\u00002\f\b\u0002\u0010\u001e\u001a\u00060\u001cj\u0002`\u001d¢\u0006\u0004\bN\u0010Q\u001a;\u0010N\u001a\u00020M*\u00020>2\u0006\u0010J\u001a\u00020P2\b\b\u0002\u0010K\u001a\u00020\u00002\b\b\u0002\u0010L\u001a\u00020\u00002\n\u0010T\u001a\u00060Rj\u0002`SH\u0007¢\u0006\u0004\bN\u0010U\u001a+\u0010V\u001a\u00020M*\u00020>2\u0006\u0010J\u001a\u00020P2\u0006\u0010K\u001a\u00020\u00002\u0006\u0010L\u001a\u00020\u0000H\u0002¢\u0006\u0004\bV\u0010W"}, d2 = {"", "limit", "", "bufferLimitExceeded", "(I)Ljava/lang/Void;", ContentDisposition.Parameters.Size, "prematureEndOfStream", "", "(J)Ljava/lang/Void;", "charactersCount", "prematureEndOfStreamToReadChars", "", "", "isAsciiChar", "(C)Z", "Lio/ktor/utils/io/core/ByteReadPacket;", "n", "", "readBytes", "(Lio/ktor/utils/io/core/ByteReadPacket;I)[B", "Lio/ktor/utils/io/core/Input;", "(Lio/ktor/utils/io/core/Input;)[B", "(Lio/ktor/utils/io/core/Input;I)[B", "min", "max", "readBytesOf", "(Lio/ktor/utils/io/core/Input;II)[B", "Lio/ktor/utils/io/core/Buffer;", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/FlutterError;", HttpAuthHeader.Parameters.Charset, "", "readText", "(Lio/ktor/utils/io/core/Buffer;Ljava/nio/charset/Charset;I)Ljava/lang/String;", "(Lio/ktor/utils/io/core/Input;Ljava/nio/charset/Charset;I)Ljava/lang/String;", "Ljava/nio/charset/CharsetDecoder;", "Lio/ktor/utils/io/charsets/ColorUtilsCompanion;", "decoder", "(Lio/ktor/utils/io/core/Input;Ljava/nio/charset/CharsetDecoder;I)Ljava/lang/String;", "Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "out", "(Lio/ktor/utils/io/core/Input;Ljava/lang/Appendable;Ljava/nio/charset/Charset;I)I", "(Lio/ktor/utils/io/core/Input;Ljava/lang/Appendable;Ljava/nio/charset/CharsetDecoder;I)I", "readTextExact", "bytes", "readTextExactBytes", "bytesCount", "(Lio/ktor/utils/io/core/Input;ILjava/nio/charset/Charset;)Ljava/lang/String;", "readTextExactCharacters", "estimate", "readUTF8Line", "(Lio/ktor/utils/io/core/ByteReadPacket;II)Ljava/lang/String;", "(Lio/ktor/utils/io/core/Input;II)Ljava/lang/String;", "readUTF8LineTo", "(Lio/ktor/utils/io/core/Input;Ljava/lang/Appendable;I)Z", "delimiters", "readUTF8UntilDelimiter", "(Lio/ktor/utils/io/core/Input;Ljava/lang/String;I)Ljava/lang/String;", "Lio/ktor/utils/io/core/BytePacketBuilderBase;", "readUTF8UntilDelimiterTo", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/BytePacketBuilderBase;Ljava/lang/String;I)I", "Lio/ktor/utils/io/core/Output;", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/Output;Ljava/lang/String;I)I", "(Lio/ktor/utils/io/core/Input;Ljava/lang/Appendable;Ljava/lang/String;I)I", "decoded0", "readUTF8UntilDelimiterToSlowUtf8", "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/Output;Ljava/lang/String;II)I", "(Lio/ktor/utils/io/core/Input;Ljava/lang/Appendable;Ljava/lang/String;II)I", "readUTFUntilDelimiterToSlowAscii", "(Lio/ktor/utils/io/core/Input;Ljava/lang/String;ILio/ktor/utils/io/core/Output;)I", "toByteArray", "(Ljava/lang/String;Ljava/nio/charset/Charset;)[B", "", "text", "fromIndex", "toIndex", "", "writeText", "(Lio/ktor/utils/io/core/Output;[CIILjava/nio/charset/Charset;)V", "", "(Lio/ktor/utils/io/core/Output;Ljava/lang/CharSequence;IILjava/nio/charset/Charset;)V", "Ljava/nio/charset/CharsetEncoder;", "Lio/ktor/utils/io/charsets/ColorUtils;", "encoder", "(Lio/ktor/utils/io/core/Output;Ljava/lang/CharSequence;IILjava/nio/charset/CharsetEncoder;)V", "writeTextUtf8", "(Lio/ktor/utils/io/core/Output;Ljava/lang/CharSequence;II)V"}, k = 2, mv = {1, 4, 1})
public final class StringsKt {
    private static final boolean isAsciiChar(char c) {
        return c <= 127;
    }

    public static /* synthetic */ byte[] toByteArray$default(String str, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(charset, "");
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "");
        return CharsetJVMKt.encodeToByteArray(charsetEncoderNewEncoder, str, 0, str.length());
    }

    public static final byte[] toByteArray(String str, Charset charset) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(charset, "");
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "");
        return CharsetJVMKt.encodeToByteArray(charsetEncoderNewEncoder, str, 0, str.length());
    }

    public static /* synthetic */ String readUTF8Line$default(ByteReadPacket byteReadPacket, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 16;
        }
        if ((i3 & 2) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return readUTF8Line(byteReadPacket, i, i2);
    }

    public static /* synthetic */ String readUTF8Line$default(Input input, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 16;
        }
        if ((i3 & 2) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return readUTF8Line(input, i, i2);
    }

    public static final String readUTF8Line(Input input, int i, int i2) {
        Intrinsics.checkNotNullParameter(input, "");
        StringBuilder sb = new StringBuilder(i);
        if (readUTF8LineTo(input, sb, i2)) {
            return sb.toString();
        }
        return null;
    }

    public static /* synthetic */ String readUTF8UntilDelimiter$default(Input input, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readUTF8UntilDelimiter(input, str, i);
    }

    public static final String readUTF8UntilDelimiter(Input input, String str, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(str, "");
        StringBuilder sb = new StringBuilder();
        readUTF8UntilDelimiterTo(input, sb, str, i);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public static /* synthetic */ int readUTF8UntilDelimiterTo$default(Input input, Appendable appendable, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readUTF8UntilDelimiterTo(input, appendable, str, i);
    }

    public static /* synthetic */ int readUTF8UntilDelimiterTo$default(Input input, Output output, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readUTF8UntilDelimiterTo(input, output, str, i);
    }

    public static final int readUTF8UntilDelimiterTo(Input input, Output output, String str, int i) {
        long untilDelimiters;
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(str, "");
        int length = str.length();
        if (length == 1 && str.charAt(0) <= 127) {
            untilDelimiters = ScannerKt.readUntilDelimiter(input, (byte) str.charAt(0), output);
        } else if (length == 2 && str.charAt(0) <= 127 && str.charAt(1) <= 127) {
            untilDelimiters = ScannerKt.readUntilDelimiters(input, (byte) str.charAt(0), (byte) str.charAt(1), output);
        } else {
            return readUTFUntilDelimiterToSlowAscii(input, str, i, output);
        }
        return (int) untilDelimiters;
    }

    public static /* synthetic */ int readUTF8UntilDelimiterTo$default(Input input, BytePacketBuilderBase bytePacketBuilderBase, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readUTF8UntilDelimiterTo(input, bytePacketBuilderBase, str, i);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use Output version instead")
    public static final /* synthetic */ int readUTF8UntilDelimiterTo(Input input, BytePacketBuilderBase bytePacketBuilderBase, String str, int i) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(bytePacketBuilderBase, "");
        Intrinsics.checkNotNullParameter(str, "");
        return readUTF8UntilDelimiterTo(input, (Output) bytePacketBuilderBase, str, i);
    }

    public static /* synthetic */ byte[] readBytes$default(ByteReadPacket byteReadPacket, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            long remaining = byteReadPacket.getRemaining();
            if (remaining > 2147483647L) {
                throw new IllegalArgumentException("Unable to convert to a ByteArray: packet is too big");
            }
            i = (int) remaining;
        }
        return readBytes(byteReadPacket, i);
    }

    public static final byte[] readBytes(ByteReadPacket byteReadPacket, int i) {
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        if (i != 0) {
            byte[] bArr = new byte[i];
            InputArraysKt.readFully((Input) byteReadPacket, bArr, 0, i);
            return bArr;
        }
        return UnsafeKt.EmptyByteArray;
    }

    public static final byte[] readBytes(Input input, int i) {
        Intrinsics.checkNotNullParameter(input, "");
        return readBytesOf(input, i, i);
    }

    public static final byte[] readBytes(Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        return readBytesOf$default(input, 0, 0, 3, null);
    }

    public static /* synthetic */ byte[] readBytesOf$default(Input input, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return readBytesOf(input, i, i2);
    }

    public static final byte[] readBytesOf(Input input, int i, int i2) throws EOFException {
        Intrinsics.checkNotNullParameter(input, "");
        if (i == i2 && i == 0) {
            return UnsafeKt.EmptyByteArray;
        }
        int i3 = 0;
        if (i == i2) {
            byte[] bArr = new byte[i];
            InputArraysKt.readFully(input, bArr, 0, i);
            return bArr;
        }
        byte[] bArrCopyOf = new byte[(int) RangesKt.coerceAtLeast(RangesKt.coerceAtMost(i2, EncodingKt.sizeEstimate(input)), i)];
        while (i3 < i2) {
            int available = InputArraysKt.readAvailable(input, bArrCopyOf, i3, Math.min(i2, bArrCopyOf.length) - i3);
            if (available <= 0) {
                break;
            }
            i3 += available;
            if (bArrCopyOf.length == i3) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i3 * 2);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "");
            }
        }
        if (i3 < i) {
            StringBuilder sb = new StringBuilder("Not enough bytes available to read ");
            sb.append(i);
            sb.append(" bytes: ");
            sb.append(i - i3);
            sb.append(" more required");
            throw new EOFException(sb.toString());
        }
        if (i3 == bArrCopyOf.length) {
            return bArrCopyOf;
        }
        byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i3);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf2, "");
        return bArrCopyOf2;
    }

    public static /* synthetic */ int readText$default(Input input, Appendable appendable, CharsetDecoder charsetDecoder, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readText(input, appendable, charsetDecoder, i);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use CharsetDecoder.decode instead", replaceWith = @ReplaceWith(expression = "decoder.decode(this, out, max)", imports = {"io.ktor.utils.io.charsets.decode"}))
    public static final int readText(Input input, Appendable appendable, CharsetDecoder charsetDecoder, int i) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(appendable, "");
        Intrinsics.checkNotNullParameter(charsetDecoder, "");
        return CharsetJVMKt.decode(charsetDecoder, input, appendable, i);
    }

    public static /* synthetic */ int readText$default(Input input, Appendable appendable, Charset charset, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            charset = Charsets.UTF_8;
        }
        if ((i2 & 4) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readText(input, appendable, charset, i);
    }

    public static final int readText(Input input, Appendable appendable, Charset charset, int i) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(appendable, "");
        Intrinsics.checkNotNullParameter(charset, "");
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        Intrinsics.checkNotNullExpressionValue(charsetDecoderNewDecoder, "");
        return CharsetJVMKt.decode(charsetDecoderNewDecoder, input, appendable, i);
    }

    public static /* synthetic */ String readText$default(Input input, CharsetDecoder charsetDecoder, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readText(input, charsetDecoder, i);
    }

    @Deprecated(message = "Use CharsetDecoder.decode instead", replaceWith = @ReplaceWith(expression = "decoder.decode(this, max)", imports = {"io.ktor.utils.io.charsets.decode"}))
    public static final String readText(Input input, CharsetDecoder charsetDecoder, int i) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(charsetDecoder, "");
        return EncodingKt.decode(charsetDecoder, input, i);
    }

    public static /* synthetic */ String readText$default(Input input, Charset charset, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        if ((i2 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readText(input, charset, i);
    }

    public static final String readText(Input input, Charset charset, int i) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(charset, "");
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        Intrinsics.checkNotNullExpressionValue(charsetDecoderNewDecoder, "");
        return EncodingKt.decode(charsetDecoderNewDecoder, input, i);
    }

    public static final String readText(Buffer buffer, Charset charset, int i) {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(charset, "");
        StringBuilder sb = new StringBuilder();
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        Intrinsics.checkNotNullExpressionValue(charsetDecoderNewDecoder, "");
        CharsetJVMKt.decodeBuffer(charsetDecoderNewDecoder, buffer, sb, true, i);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public static /* synthetic */ String readText$default(Buffer buffer, Charset charset, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        if ((i2 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readText(buffer, charset, i);
    }

    public static /* synthetic */ String readTextExact$default(Input input, Charset charset, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return readTextExact(input, charset, i);
    }

    @Deprecated(message = "Use readTextExactCharacters instead.", replaceWith = @ReplaceWith(expression = "readTextExactCharacters(n, charset)", imports = {}))
    public static final String readTextExact(Input input, Charset charset, int i) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(charset, "");
        return readTextExactCharacters(input, i, charset);
    }

    public static /* synthetic */ String readTextExactCharacters$default(Input input, int i, Charset charset, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            charset = Charsets.UTF_8;
        }
        return readTextExactCharacters(input, i, charset);
    }

    public static final String readTextExactCharacters(Input input, int i, Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(charset, "");
        String text = readText(input, charset, i);
        if (text.length() >= i) {
            return text;
        }
        prematureEndOfStreamToReadChars(i);
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ String readTextExactBytes$default(Input input, Charset charset, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return readTextExactBytes(input, charset, i);
    }

    @Deprecated(message = "Parameters order is changed.", replaceWith = @ReplaceWith(expression = "readTextExactBytes(bytes, charset)", imports = {}))
    public static final String readTextExactBytes(Input input, Charset charset, int i) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(charset, "");
        return readTextExactBytes(input, i, charset);
    }

    public static /* synthetic */ String readTextExactBytes$default(Input input, int i, Charset charset, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            charset = Charsets.UTF_8;
        }
        return readTextExactBytes(input, i, charset);
    }

    public static final String readTextExactBytes(Input input, int i, Charset charset) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(charset, "");
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        Intrinsics.checkNotNullExpressionValue(charsetDecoderNewDecoder, "");
        return CharsetJVMKt.decodeExactBytes(charsetDecoderNewDecoder, input, i);
    }

    public static /* synthetic */ void writeText$default(Output output, CharSequence charSequence, int i, int i2, CharsetEncoder charsetEncoder, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = charSequence.length();
        }
        writeText(output, charSequence, i, i2, charsetEncoder);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use the implementation with Charset instead", replaceWith = @ReplaceWith(expression = "writeText(text, fromIndex, toIndex, encoder.charset)", imports = {"io.ktor.utils.io.charsets.charset"}))
    public static final void writeText(Output output, CharSequence charSequence, int i, int i2, CharsetEncoder charsetEncoder) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(charSequence, "");
        Intrinsics.checkNotNullParameter(charsetEncoder, "");
        EncodingKt.encodeToImpl(charsetEncoder, output, charSequence, i, i2);
    }

    public static /* synthetic */ void writeText$default(Output output, CharSequence charSequence, int i, int i2, Charset charset, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = charSequence.length();
        }
        if ((i3 & 8) != 0) {
            charset = Charsets.UTF_8;
        }
        writeText(output, charSequence, i, i2, charset);
    }

    public static final void writeText(Output output, CharSequence charSequence, int i, int i2, Charset charset) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(charSequence, "");
        Intrinsics.checkNotNullParameter(charset, "");
        if (charset == Charsets.UTF_8) {
            writeTextUtf8(output, charSequence, i, i2);
            return;
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "");
        EncodingKt.encodeToImpl(charsetEncoderNewEncoder, output, charSequence, i, i2);
    }

    public static /* synthetic */ void writeText$default(Output output, char[] cArr, int i, int i2, Charset charset, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = cArr.length;
        }
        if ((i3 & 8) != 0) {
            charset = Charsets.UTF_8;
        }
        writeText(output, cArr, i, i2, charset);
    }

    public static final void writeText(Output output, char[] cArr, int i, int i2, Charset charset) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(cArr, "");
        Intrinsics.checkNotNullParameter(charset, "");
        if (charset == Charsets.UTF_8) {
            writeTextUtf8(output, new CharArraySequence(cArr, 0, cArr.length), i, i2);
            return;
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "");
        EncodingKt.encode(charsetEncoderNewEncoder, cArr, i, i2, output);
    }

    private static final Void bufferLimitExceeded(int i) throws BufferLimitExceededException {
        StringBuilder sb = new StringBuilder("Too many characters before delimiter: limit ");
        sb.append(i);
        sb.append(" exceeded");
        throw new BufferLimitExceededException(sb.toString());
    }

    public static final Void prematureEndOfStream(int i) throws EOFException {
        StringBuilder sb = new StringBuilder("Premature end of stream: expected ");
        sb.append(i);
        sb.append(" bytes");
        throw new EOFException(sb.toString());
    }

    public static final Void prematureEndOfStream(long j) throws EOFException {
        StringBuilder sb = new StringBuilder("Premature end of stream: expected ");
        sb.append(j);
        sb.append(" bytes");
        throw new EOFException(sb.toString());
    }

    private static final Void prematureEndOfStreamToReadChars(int i) throws EOFException {
        StringBuilder sb = new StringBuilder("Not enough input bytes to read ");
        sb.append(i);
        sb.append(" characters.");
        throw new EOFException(sb.toString());
    }

    public static final String readUTF8Line(ByteReadPacket byteReadPacket, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        if (byteReadPacket.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder(i);
        if (readUTF8LineTo(byteReadPacket, sb, i2)) {
            return sb.toString();
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:301:0x01e3, code lost:
    
        if (r3 == false) goto L303;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x01e5, code lost:
    
        io.ktor.utils.io.core.internal.UnsafeKt.completeReadHead(r20, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x01e8, code lost:
    
        r3 = r9;
        r2 = 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0133 A[Catch: all -> 0x01ab, TryCatch #0 {all -> 0x01ab, blocks: (B:181:0x0028, B:183:0x0040, B:186:0x0052, B:201:0x007f, B:278:0x0190, B:281:0x0197, B:275:0x017e, B:193:0x005e, B:194:0x0067, B:195:0x006f, B:202:0x0085, B:203:0x008d, B:208:0x0098, B:210:0x009c, B:211:0x00a6, B:213:0x00aa, B:214:0x00b3, B:215:0x00bc, B:217:0x00c5, B:219:0x00cb, B:234:0x00f8, B:226:0x00d7, B:227:0x00e0, B:228:0x00e8, B:235:0x0102, B:237:0x0108, B:252:0x0133, B:259:0x0143, B:260:0x014a, B:261:0x0152, B:270:0x0164, B:244:0x0118, B:245:0x011f, B:246:0x0127, B:272:0x0171, B:273:0x0179, B:276:0x0185), top: B:320:0x0028, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x015e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0164 A[EDGE_INSN: B:338:0x0164->B:270:0x0164 BREAK  A[LOOP:1: B:182:0x003e->B:275:0x017e], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean readUTF8LineTo(io.ktor.utils.io.core.Input r20, java.lang.Appendable r21, int r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 527
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.core.StringsKt.readUTF8LineTo(io.ktor.utils.io.core.Input, java.lang.Appendable, int):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x005c, code lost:
    
        bufferLimitExceeded(r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0064, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int readUTF8UntilDelimiterTo(io.ktor.utils.io.core.Input r17, java.lang.Appendable r18, java.lang.String r19, int r20) throws java.lang.Throwable {
        /*
            r1 = r17
            r0 = r18
            r2 = r19
            r3 = r20
            java.lang.String r4 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r4)
            r4 = 1
            io.ktor.utils.io.core.internal.ChunkBuffer r5 = io.ktor.utils.io.core.internal.UnsafeKt.m1863prepareReadFirstHead(r1, r4)
            r6 = 0
            r7 = r6
            if (r5 == 0) goto L91
            r8 = r7
        L1d:
            r9 = r5
            io.ktor.utils.io.core.Buffer r9 = (io.ktor.utils.io.core.Buffer) r9     // Catch: java.lang.Throwable -> L89
            java.nio.ByteBuffer r10 = r9.getMemory()     // Catch: java.lang.Throwable -> L89
            int r11 = r9.getReadPosition()     // Catch: java.lang.Throwable -> L89
            int r12 = r9.getWritePosition()     // Catch: java.lang.Throwable -> L89
            r13 = r11
        L2d:
            if (r13 >= r12) goto L6d
            byte r14 = r10.get(r13)     // Catch: java.lang.Throwable -> L89
            r15 = r14 & 128(0x80, float:1.8E-43)
            r4 = 128(0x80, float:1.8E-43)
            if (r15 == r4) goto L65
            r4 = r14 & 255(0xff, float:3.57E-43)
            char r4 = (char) r4     // Catch: java.lang.Throwable -> L89
            r14 = r2
            java.lang.CharSequence r14 = (java.lang.CharSequence) r14     // Catch: java.lang.Throwable -> L89
            r15 = 2
            r16 = r7
            r7 = 0
            boolean r7 = kotlin.text.StringsKt.contains$default(r14, r4, r6, r15, r7)     // Catch: java.lang.Throwable -> L89
            if (r7 == 0) goto L4c
            r4 = r6
            r7 = 1
            goto L56
        L4c:
            if (r8 == r3) goto L5c
            int r8 = r8 + 1
            r0.append(r4)     // Catch: java.lang.Throwable -> L89
            r7 = r16
            r4 = 1
        L56:
            if (r4 == 0) goto L67
            int r13 = r13 + 1
            r4 = 1
            goto L2d
        L5c:
            bufferLimitExceeded(r20)     // Catch: java.lang.Throwable -> L89
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L89
            r0.<init>()     // Catch: java.lang.Throwable -> L89
            throw r0     // Catch: java.lang.Throwable -> L89
        L65:
            r16 = r7
        L67:
            int r13 = r13 - r11
            r9.discardExact(r13)     // Catch: java.lang.Throwable -> L89
            r4 = r6
            goto L76
        L6d:
            r16 = r7
            int r12 = r12 - r11
            r9.discardExact(r12)     // Catch: java.lang.Throwable -> L89
            r7 = r16
            r4 = 1
        L76:
            if (r4 != 0) goto L7c
            io.ktor.utils.io.core.internal.UnsafeKt.completeReadHead(r1, r5)
            goto L84
        L7c:
            io.ktor.utils.io.core.internal.ChunkBuffer r5 = io.ktor.utils.io.core.internal.UnsafeKt.prepareReadNextHead(r1, r5)     // Catch: java.lang.Throwable -> L86
            if (r5 == 0) goto L84
            r4 = 1
            goto L1d
        L84:
            r6 = r8
            goto L91
        L86:
            r0 = move-exception
            r4 = r6
            goto L8b
        L89:
            r0 = move-exception
            r4 = 1
        L8b:
            if (r4 == 0) goto L90
            io.ktor.utils.io.core.internal.UnsafeKt.completeReadHead(r1, r5)
        L90:
            throw r0
        L91:
            if (r7 != 0) goto L97
            int r6 = readUTF8UntilDelimiterToSlowUtf8(r1, r0, r2, r3, r6)
        L97:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.core.StringsKt.readUTF8UntilDelimiterTo(io.ktor.utils.io.core.Input, java.lang.Appendable, java.lang.String, int):int");
    }

    private static final void writeTextUtf8(Output output, CharSequence charSequence, int i, int i2) {
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, (ChunkBuffer) null);
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iM1859encodeUTF83CNuoPE = UTF8Kt.m1859encodeUTF83CNuoPE(chunkBuffer.getMemory(), charSequence, i, i2, chunkBuffer.getWritePosition(), chunkBuffer.getLimit());
                short sM2157constructorimpl = UShort.m2157constructorimpl((short) (iM1859encodeUTF83CNuoPE >>> 16));
                short sM2157constructorimpl2 = UShort.m2157constructorimpl((short) (iM1859encodeUTF83CNuoPE & 65535));
                int i3 = sM2157constructorimpl & UShort.MAX_VALUE;
                i += i3;
                chunkBuffer.commitWritten(sM2157constructorimpl2 & UShort.MAX_VALUE);
                int i4 = (i3 != 0 || i >= i2) ? i < i2 ? 1 : 0 : 8;
                if (i4 <= 0) {
                    return;
                } else {
                    chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i4, chunkBufferPrepareWriteHead);
                }
            } finally {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x005c, code lost:
    
        bufferLimitExceeded(r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0064, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final int readUTFUntilDelimiterToSlowAscii(io.ktor.utils.io.core.Input r18, java.lang.String r19, int r20, io.ktor.utils.io.core.Output r21) throws java.lang.Throwable {
        /*
            r1 = r18
            r0 = r19
            r2 = r20
            r3 = r21
            r4 = 1
            io.ktor.utils.io.core.internal.ChunkBuffer r5 = io.ktor.utils.io.core.internal.UnsafeKt.m1863prepareReadFirstHead(r1, r4)
            if (r5 == 0) goto Lb0
            r7 = 0
            r8 = 0
        L11:
            r9 = r5
            io.ktor.utils.io.core.Buffer r9 = (io.ktor.utils.io.core.Buffer) r9     // Catch: java.lang.Throwable -> La8
            int r10 = r9.getWritePosition()     // Catch: java.lang.Throwable -> La8
            int r11 = r9.getReadPosition()     // Catch: java.lang.Throwable -> La8
            java.nio.ByteBuffer r12 = r9.getMemory()     // Catch: java.lang.Throwable -> La8
            int r13 = r9.getReadPosition()     // Catch: java.lang.Throwable -> La8
            int r14 = r9.getWritePosition()     // Catch: java.lang.Throwable -> La8
            r15 = r13
        L29:
            if (r15 >= r14) goto L6e
            byte r4 = r12.get(r15)     // Catch: java.lang.Throwable -> La4
            r6 = r4 & 128(0x80, float:1.8E-43)
            r16 = r7
            r7 = 128(0x80, float:1.8E-43)
            if (r6 == r7) goto L65
            r4 = r4 & 255(0xff, float:3.57E-43)
            char r4 = (char) r4     // Catch: java.lang.Throwable -> La4
            r6 = r0
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch: java.lang.Throwable -> La4
            r7 = 2
            r17 = r12
            r12 = 0
            r1 = 0
            boolean r4 = kotlin.text.StringsKt.contains$default(r6, r4, r1, r7, r12)     // Catch: java.lang.Throwable -> La4
            if (r4 == 0) goto L4b
            r4 = r1
            r7 = 1
            goto L52
        L4b:
            if (r8 == r2) goto L5c
            int r8 = r8 + 1
            r7 = r16
            r4 = 1
        L52:
            if (r4 == 0) goto L68
            int r15 = r15 + 1
            r4 = 1
            r1 = r18
            r12 = r17
            goto L29
        L5c:
            bufferLimitExceeded(r20)     // Catch: java.lang.Throwable -> La4
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> La4
            r0.<init>()     // Catch: java.lang.Throwable -> La4
            throw r0     // Catch: java.lang.Throwable -> La4
        L65:
            r1 = 0
            r7 = r16
        L68:
            int r15 = r15 - r13
            r9.discardExact(r15)     // Catch: java.lang.Throwable -> La4
            r4 = r1
            goto L78
        L6e:
            r16 = r7
            r1 = 0
            int r14 = r14 - r13
            r9.discardExact(r14)     // Catch: java.lang.Throwable -> La4
            r7 = r16
            r4 = 1
        L78:
            int r10 = r10 - r11
            int r6 = r9.getWritePosition()     // Catch: java.lang.Throwable -> La4
            int r11 = r9.getReadPosition()     // Catch: java.lang.Throwable -> La4
            int r6 = r6 - r11
            int r10 = r10 - r6
            if (r10 <= 0) goto L8b
            r9.rewind(r10)     // Catch: java.lang.Throwable -> La4
            io.ktor.utils.io.core.OutputKt.writeFully(r3, r9, r10)     // Catch: java.lang.Throwable -> La4
        L8b:
            if (r4 != 0) goto L93
            r1 = r18
            io.ktor.utils.io.core.internal.UnsafeKt.completeReadHead(r1, r5)
            goto L9c
        L93:
            r4 = r1
            r1 = r18
            io.ktor.utils.io.core.internal.ChunkBuffer r5 = io.ktor.utils.io.core.internal.UnsafeKt.prepareReadNextHead(r1, r5)     // Catch: java.lang.Throwable -> La2
            if (r5 != 0) goto L9f
        L9c:
            r4 = r7
            r6 = r8
            goto Lb2
        L9f:
            r4 = 1
            goto L11
        La2:
            r0 = move-exception
            goto Laa
        La4:
            r0 = move-exception
            r1 = r18
            goto La9
        La8:
            r0 = move-exception
        La9:
            r4 = 1
        Laa:
            if (r4 == 0) goto Laf
            io.ktor.utils.io.core.internal.UnsafeKt.completeReadHead(r1, r5)
        Laf:
            throw r0
        Lb0:
            r4 = 0
            r6 = r4
        Lb2:
            if (r4 != 0) goto Lbe
            boolean r4 = r18.isEmpty()
            if (r4 != 0) goto Lbe
            int r6 = readUTF8UntilDelimiterToSlowUtf8(r1, r3, r0, r2, r6)
        Lbe:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.core.StringsKt.readUTFUntilDelimiterToSlowAscii(io.ktor.utils.io.core.Input, java.lang.String, int, io.ktor.utils.io.core.Output):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:274:0x01d9, code lost:
    
        if (r7 == 0) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x01db, code lost:
    
        io.ktor.utils.io.core.internal.UnsafeKt.completeReadHead(r2, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x01de, code lost:
    
        r1 = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:282:0x01ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final int readUTF8UntilDelimiterToSlowUtf8(io.ktor.utils.io.core.Input r19, io.ktor.utils.io.core.Output r20, java.lang.String r21, int r22, int r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.core.StringsKt.readUTF8UntilDelimiterToSlowUtf8(io.ktor.utils.io.core.Input, io.ktor.utils.io.core.Output, java.lang.String, int, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:259:0x01bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final int readUTF8UntilDelimiterToSlowUtf8(io.ktor.utils.io.core.Input r17, java.lang.Appendable r18, java.lang.String r19, int r20, int r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 467
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.core.StringsKt.readUTF8UntilDelimiterToSlowUtf8(io.ktor.utils.io.core.Input, java.lang.Appendable, java.lang.String, int, int):int");
    }
}
