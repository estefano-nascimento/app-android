package org.apache.commons.codec.binary;

import com.google.common.base.Ascii;
import io.ktor.util.date.GMTDateParser;
import java.nio.charset.Charset;
import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;
import org.apache.commons.codec.Charsets;
import org.apache.commons.codec.EncoderException;

/* JADX INFO: loaded from: classes11.dex */
public class Hex implements BinaryEncoder, BinaryDecoder {
    private final Charset IsEnabledMessageCompanion = IsEnabledMessage;
    public static final Charset IsEnabledMessage = Charsets.Messages_gKt;
    private static final char[] FlutterError = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f'};
    private static final char[] ColorUtils = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    @Override // org.apache.commons.codec.Encoder
    public final Object IsEnabledMessageCompanion(Object obj) throws EncoderException {
        try {
            byte[] bytes = obj instanceof String ? ((String) obj).getBytes(this.IsEnabledMessageCompanion) : (byte[]) obj;
            char[] cArr = FlutterError;
            int length = bytes.length;
            char[] cArr2 = new char[length << 1];
            int i = 0;
            int i2 = 0;
            while (i2 < length) {
                byte b = bytes[i2];
                cArr2[i] = cArr[(b & 240) >>> 4];
                int i3 = i + 2;
                cArr2[i + 1] = cArr[b & Ascii.SI];
                i2++;
                i = i3;
            }
            return cArr2;
        } catch (ClassCastException e) {
            throw new EncoderException(e.getMessage(), e);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[charsetName=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append("]");
        return sb.toString();
    }
}
