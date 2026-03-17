package org.apache.commons.codec.net;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.BitSet;
import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringDecoder;
import org.apache.commons.codec.StringEncoder;
import org.apache.commons.codec.binary.StringUtils;

/* JADX INFO: loaded from: classes11.dex */
public class URLCodec implements BinaryEncoder, BinaryDecoder, StringEncoder, StringDecoder {
    protected static final BitSet ColorUtils = new BitSet(256);

    @Deprecated
    protected String IsEnabledMessageCompanion;

    static {
        for (int i = 97; i <= 122; i++) {
            ColorUtils.set(i);
        }
        for (int i2 = 65; i2 <= 90; i2++) {
            ColorUtils.set(i2);
        }
        for (int i3 = 48; i3 <= 57; i3++) {
            ColorUtils.set(i3);
        }
        BitSet bitSet = ColorUtils;
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        bitSet.set(42);
        bitSet.set(32);
    }

    public URLCodec() {
        this("UTF-8");
    }

    private URLCodec(String str) {
        this.IsEnabledMessageCompanion = str;
    }

    private static byte[] IsEnabledMessageCompanion(BitSet bitSet, byte[] bArr) throws IOException {
        if (bArr == null) {
            return null;
        }
        if (bitSet == null) {
            bitSet = ColorUtils;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = bArr[i];
            if (i2 < 0) {
                i2 += 256;
            }
            if (bitSet.get(i2)) {
                if (i2 == 32) {
                    i2 = 43;
                }
                byteArrayOutputStream.write(i2);
            } else {
                byteArrayOutputStream.write(37);
                char upperCase = Character.toUpperCase(Character.forDigit((i2 >> 4) & 15, 16));
                char upperCase2 = Character.toUpperCase(Character.forDigit(i2 & 15, 16));
                byteArrayOutputStream.write(upperCase);
                byteArrayOutputStream.write(upperCase2);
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
            sb.append(" cannot be URL encoded");
            throw new EncoderException(sb.toString());
        }
        return IsEnabledMessageCompanion(ColorUtils, (byte[]) obj);
    }

    @Override // org.apache.commons.codec.StringEncoder
    public final String IsEnabledMessage(String str) throws EncoderException {
        if (str == null) {
            return null;
        }
        try {
            String str2 = this.IsEnabledMessageCompanion;
            if (str == null) {
                return null;
            }
            return StringUtils.ColorUtils(IsEnabledMessageCompanion(ColorUtils, str.getBytes(str2)));
        } catch (UnsupportedEncodingException e) {
            throw new EncoderException(e.getMessage(), e);
        }
    }
}
