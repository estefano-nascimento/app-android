package org.apache.commons.codec.binary;

import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;
import org.apache.commons.codec.EncoderException;

/* JADX INFO: loaded from: classes11.dex */
public class BinaryCodec implements BinaryDecoder, BinaryEncoder {
    private static final char[] IsEnabledMessage = new char[0];
    private static final byte[] ColorUtils = new byte[0];
    private static final int[] FlutterError = {1, 2, 4, 8, 16, 32, 64, 128};

    @Override // org.apache.commons.codec.Encoder
    public final Object IsEnabledMessageCompanion(Object obj) throws EncoderException {
        if (!(obj instanceof byte[])) {
            throw new EncoderException("argument not a byte array");
        }
        byte[] bArr = (byte[]) obj;
        if (bArr == null || bArr.length == 0) {
            return IsEnabledMessage;
        }
        int length = bArr.length << 3;
        char[] cArr = new char[length];
        int i = length - 1;
        int i2 = 0;
        while (i2 < bArr.length) {
            int i3 = 0;
            while (true) {
                int[] iArr = FlutterError;
                if (i3 < iArr.length) {
                    if ((iArr[i3] & bArr[i2]) == 0) {
                        cArr[i - i3] = '0';
                    } else {
                        cArr[i - i3] = '1';
                    }
                    i3++;
                }
            }
            i2++;
            i -= 8;
        }
        return cArr;
    }
}
