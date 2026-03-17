package io.ktor.util;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.firebase.messaging.Constants;
import io.ktor.utils.io.core.BytePacketBuilder;
import io.ktor.utils.io.core.ByteReadPacket;
import io.ktor.utils.io.core.Input;
import io.ktor.utils.io.core.InputArraysKt;
import io.ktor.utils.io.core.Output;
import io.ktor.utils.io.core.OutputKt;
import io.ktor.utils.io.core.PacketJVMKt;
import java.nio.charset.Charset;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\b\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\f\u001a\u00020\u0000*\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u00020\u0007*\u00020\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\n\u001a\u0013\u0010\u0010\u001a\u00020\u0007*\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\t\u001a\u0013\u0010\u0010\u001a\u00020\u0007*\u00020\u0000H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0010\u001a\u00020\u0007*\u00020\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\n\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0001H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0018\u001a\u00020\u00078\u0002X\u0083T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\"\u001a\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001d\u0010\u001e\"\u0014\u0010\u001f\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 \"\u0014\u0010!\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\""}, d2 = {"", "", Constants.MessagePayloadKeys.FROM, "", "clearFrom", "([BI)V", "Lio/ktor/utils/io/core/ByteReadPacket;", "", "decodeBase64", "(Lio/ktor/utils/io/core/ByteReadPacket;)Ljava/lang/String;", "(Ljava/lang/String;)Ljava/lang/String;", "Lio/ktor/utils/io/core/Input;", "decodeBase64Bytes", "(Lio/ktor/utils/io/core/ByteReadPacket;)Lio/ktor/utils/io/core/Input;", "(Ljava/lang/String;)[B", "decodeBase64String", "encodeBase64", "([B)Ljava/lang/String;", "", "fromBase64", "(B)B", "", "toBase64", "(I)C", "BASE64_ALPHABET", "Ljava/lang/String;", "", "BASE64_INVERSE_ALPHABET", "[I", "getBASE64_INVERSE_ALPHABET$annotations", "()V", "BASE64_MASK", "B", "BASE64_PAD", CoreConstants.Wrapper.Type.CORDOVA}, k = 2, mv = {1, 4, 1})
public final class Base64Kt {
    private static final String BASE64_ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
    private static final int[] BASE64_INVERSE_ALPHABET;
    private static final byte BASE64_MASK = 63;
    private static final char BASE64_PAD = '=';

    private static /* synthetic */ void getBASE64_INVERSE_ALPHABET$annotations() {
    }

    static {
        int[] iArr = new int[256];
        for (int i = 0; i < 256; i++) {
            iArr[i] = StringsKt.indexOf$default((CharSequence) BASE64_ALPHABET, (char) i, 0, false, 6, (Object) null);
        }
        BASE64_INVERSE_ALPHABET = iArr;
    }

    @InternalAPI
    public static final String encodeBase64(ByteReadPacket byteReadPacket) {
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        StringBuilder sb = new StringBuilder();
        byte[] bArr = new byte[3];
        while (byteReadPacket.getRemaining() > 0) {
            int available$default = InputArraysKt.readAvailable$default((Input) byteReadPacket, bArr, 0, 0, 6, (Object) null);
            clearFrom(bArr, available$default);
            int i = ((3 - available$default) * 8) / 6;
            byte b = bArr[0];
            byte b2 = bArr[1];
            byte b3 = bArr[2];
            if (3 >= i) {
                int i2 = 3;
                while (true) {
                    sb.append(toBase64((((((b & 255) << 16) | ((b2 & 255) << 8)) | (b3 & 255)) >> (i2 * 6)) & 63));
                    if (i2 == i) {
                        break;
                    }
                    i2--;
                }
            }
            for (int i3 = 0; i3 < i; i3++) {
                sb.append(BASE64_PAD);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    @InternalAPI
    public static final String decodeBase64String(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        byte[] bArrDecodeBase64Bytes = decodeBase64Bytes(str);
        return new String(bArrDecodeBase64Bytes, 0, bArrDecodeBase64Bytes.length, Charsets.UTF_8);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ String decodeBase64(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return decodeBase64String(str);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ String decodeBase64(ByteReadPacket byteReadPacket) {
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        return io.ktor.utils.io.core.StringsKt.readText$default(decodeBase64Bytes(byteReadPacket), (Charset) null, 0, 3, (Object) null);
    }

    public static final void clearFrom(byte[] bArr, int i) {
        Intrinsics.checkNotNullParameter(bArr, "");
        Iterator<Integer> it = kotlin.ranges.RangesKt.until(i, bArr.length).iterator();
        while (it.hasNext()) {
            bArr[((IntIterator) it).nextInt()] = 0;
        }
    }

    public static final char toBase64(int i) {
        return BASE64_ALPHABET.charAt(i);
    }

    public static final byte fromBase64(byte b) {
        return (byte) (((byte) BASE64_INVERSE_ALPHABET[b & 255]) & BASE64_MASK);
    }

    @InternalAPI
    public static final String encodeBase64(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        BytePacketBuilder BytePacketBuilder = PacketJVMKt.BytePacketBuilder(0);
        try {
            io.ktor.utils.io.core.StringsKt.writeText$default(BytePacketBuilder, str, 0, 0, (Charset) null, 14, (Object) null);
            return encodeBase64(BytePacketBuilder.build());
        } catch (Throwable th) {
            BytePacketBuilder.release();
            throw th;
        }
    }

    @InternalAPI
    public static final String encodeBase64(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "");
        BytePacketBuilder BytePacketBuilder = PacketJVMKt.BytePacketBuilder(0);
        try {
            OutputKt.writeFully$default((Output) BytePacketBuilder, bArr, 0, 0, 6, (Object) null);
            return encodeBase64(BytePacketBuilder.build());
        } catch (Throwable th) {
            BytePacketBuilder.release();
            throw th;
        }
    }

    @InternalAPI
    public static final byte[] decodeBase64Bytes(String str) {
        String str2 = "";
        Intrinsics.checkNotNullParameter(str, "");
        BytePacketBuilder BytePacketBuilder = PacketJVMKt.BytePacketBuilder(0);
        try {
            BytePacketBuilder bytePacketBuilder = BytePacketBuilder;
            int lastIndex = StringsKt.getLastIndex(str);
            while (true) {
                if (lastIndex >= 0) {
                    if (str.charAt(lastIndex) != '=') {
                        String strSubstring = str.substring(0, lastIndex + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                        str2 = strSubstring;
                        break;
                    }
                    lastIndex--;
                } else {
                    break;
                }
            }
            io.ktor.utils.io.core.StringsKt.writeText$default(bytePacketBuilder, str2, 0, 0, (Charset) null, 14, (Object) null);
            return io.ktor.utils.io.core.StringsKt.readBytes(decodeBase64Bytes(BytePacketBuilder.build()));
        } catch (Throwable th) {
            BytePacketBuilder.release();
            throw th;
        }
    }

    @InternalAPI
    public static final Input decodeBase64Bytes(ByteReadPacket byteReadPacket) {
        int i;
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        BytePacketBuilder BytePacketBuilder = PacketJVMKt.BytePacketBuilder(0);
        try {
            byte[] bArr = new byte[4];
            while (byteReadPacket.getRemaining() > 0) {
                int available$default = InputArraysKt.readAvailable$default((Input) byteReadPacket, bArr, 0, 0, 6, (Object) null);
                int i2 = 0;
                int iFromBase64 = 0;
                int i3 = 0;
                while (i2 < 4) {
                    iFromBase64 |= fromBase64(bArr[i2]) << ((3 - i3) * 6);
                    i2++;
                    i3++;
                }
                int i4 = 4 - available$default;
                if (2 >= i4) {
                    while (true) {
                        BytePacketBuilder.writeByte((byte) ((iFromBase64 >> (i * 8)) & 255));
                        i = i != i4 ? i - 1 : 2;
                    }
                }
            }
            return BytePacketBuilder.build();
        } catch (Throwable th) {
            BytePacketBuilder.release();
            throw th;
        }
    }
}
