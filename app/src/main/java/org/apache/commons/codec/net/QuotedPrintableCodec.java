package org.apache.commons.codec.net;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.BitSet;
import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;
import org.apache.commons.codec.Charsets;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringDecoder;
import org.apache.commons.codec.StringEncoder;
import org.apache.commons.codec.binary.StringUtils;

/* JADX INFO: loaded from: classes11.dex */
public class QuotedPrintableCodec implements BinaryEncoder, BinaryDecoder, StringEncoder, StringDecoder {
    private static final BitSet IsEnabledMessageCompanion = new BitSet(256);
    private final Charset ColorUtils;
    private final boolean IsEnabledMessage;

    static {
        for (int i = 33; i <= 60; i++) {
            IsEnabledMessageCompanion.set(i);
        }
        for (int i2 = 62; i2 <= 126; i2++) {
            IsEnabledMessageCompanion.set(i2);
        }
        BitSet bitSet = IsEnabledMessageCompanion;
        bitSet.set(9);
        bitSet.set(32);
    }

    public QuotedPrintableCodec() {
        this(Charsets.Messages_gKt);
    }

    private QuotedPrintableCodec(Charset charset) {
        this.ColorUtils = charset;
        this.IsEnabledMessage = false;
    }

    private static final int ColorUtils(int i, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        byteArrayOutputStream.write(61);
        char upperCase = Character.toUpperCase(Character.forDigit((i >> 4) & 15, 16));
        char upperCase2 = Character.toUpperCase(Character.forDigit(i & 15, 16));
        byteArrayOutputStream.write(upperCase);
        byteArrayOutputStream.write(upperCase2);
        return 3;
    }

    public static final byte[] ColorUtilsCompanion(BitSet bitSet, byte[] bArr) {
        return IsEnabledMessage(bitSet, bArr, false);
    }

    private static byte[] IsEnabledMessage(BitSet bitSet, byte[] bArr, boolean z) throws IOException {
        int iColorUtils;
        if (bArr == null) {
            return null;
        }
        if (bitSet == null) {
            bitSet = IsEnabledMessageCompanion;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        if (z) {
            int iColorUtils2 = 1;
            int i2 = 1;
            while (i < bArr.length - 3) {
                int i3 = bArr[i];
                if (i3 < 0) {
                    i3 += 256;
                }
                if (i2 < 73) {
                    if (!bitSet.get(i3)) {
                        iColorUtils = ColorUtils(i3, byteArrayOutputStream);
                    } else {
                        byteArrayOutputStream.write(i3);
                        iColorUtils = 1;
                    }
                    i2 += iColorUtils;
                } else {
                    if (!bitSet.get(i3) || i3 == 32 || i3 == 9) {
                        ColorUtils(i3, byteArrayOutputStream);
                    } else {
                        byteArrayOutputStream.write(i3);
                    }
                    byteArrayOutputStream.write(61);
                    byteArrayOutputStream.write(13);
                    byteArrayOutputStream.write(10);
                    i2 = 1;
                }
                i++;
            }
            int i4 = bArr[bArr.length - 3];
            if (i4 < 0) {
                i4 += 256;
            }
            if (!bitSet.get(i4) || ((i4 == 32 || i4 == 9) && i2 > 68)) {
                iColorUtils2 = ColorUtils(i4, byteArrayOutputStream);
            } else {
                byteArrayOutputStream.write(i4);
            }
            if (i2 + iColorUtils2 > 71) {
                byteArrayOutputStream.write(61);
                byteArrayOutputStream.write(13);
                byteArrayOutputStream.write(10);
            }
            for (int length = bArr.length - 2; length < bArr.length; length++) {
                int i5 = bArr[length];
                if (i5 < 0) {
                    i5 += 256;
                }
                if (!bitSet.get(i5) || (length > bArr.length - 2 && (i5 == 32 || i5 == 9))) {
                    ColorUtils(i5, byteArrayOutputStream);
                } else {
                    byteArrayOutputStream.write(i5);
                }
            }
        } else {
            int length2 = bArr.length;
            while (i < length2) {
                int i6 = bArr[i];
                if (i6 < 0) {
                    i6 += 256;
                }
                if (bitSet.get(i6)) {
                    byteArrayOutputStream.write(i6);
                } else {
                    ColorUtils(i6, byteArrayOutputStream);
                }
                i++;
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // org.apache.commons.codec.Encoder
    public final Object IsEnabledMessageCompanion(Object obj) throws EncoderException {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof String) {
                return IsEnabledMessage((String) obj);
            }
            StringBuilder sb = new StringBuilder("Objects of type ");
            sb.append(obj.getClass().getName());
            sb.append(" cannot be quoted-printable encoded");
            throw new EncoderException(sb.toString());
        }
        return IsEnabledMessage(IsEnabledMessageCompanion, (byte[]) obj, this.IsEnabledMessage);
    }

    @Override // org.apache.commons.codec.StringEncoder
    public final String IsEnabledMessage(String str) throws EncoderException {
        Charset charset = this.ColorUtils;
        if (str == null) {
            return null;
        }
        return StringUtils.ColorUtils(IsEnabledMessage(IsEnabledMessageCompanion, str.getBytes(charset), this.IsEnabledMessage));
    }
}
