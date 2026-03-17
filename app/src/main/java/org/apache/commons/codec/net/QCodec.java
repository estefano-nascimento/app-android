package org.apache.commons.codec.net;

import java.nio.charset.Charset;
import java.util.BitSet;
import org.apache.commons.codec.Charsets;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringDecoder;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes11.dex */
public class QCodec extends RFC1522Codec implements StringEncoder, StringDecoder {
    private static final BitSet FlutterError;
    private boolean ColorUtils;
    private final Charset ColorUtilsCompanion;

    static {
        BitSet bitSet = new BitSet(256);
        FlutterError = bitSet;
        bitSet.set(32);
        bitSet.set(33);
        bitSet.set(34);
        bitSet.set(35);
        bitSet.set(36);
        bitSet.set(37);
        bitSet.set(38);
        bitSet.set(39);
        bitSet.set(40);
        bitSet.set(41);
        bitSet.set(42);
        bitSet.set(43);
        bitSet.set(44);
        bitSet.set(45);
        bitSet.set(46);
        bitSet.set(47);
        for (int i = 48; i <= 57; i++) {
            FlutterError.set(i);
        }
        BitSet bitSet2 = FlutterError;
        bitSet2.set(58);
        bitSet2.set(59);
        bitSet2.set(60);
        bitSet2.set(62);
        bitSet2.set(64);
        for (int i2 = 65; i2 <= 90; i2++) {
            FlutterError.set(i2);
        }
        BitSet bitSet3 = FlutterError;
        bitSet3.set(91);
        bitSet3.set(92);
        bitSet3.set(93);
        bitSet3.set(94);
        bitSet3.set(96);
        for (int i3 = 97; i3 <= 122; i3++) {
            FlutterError.set(i3);
        }
        BitSet bitSet4 = FlutterError;
        bitSet4.set(123);
        bitSet4.set(124);
        bitSet4.set(125);
        bitSet4.set(126);
    }

    public QCodec() {
        this(Charsets.Messages_gKt);
    }

    private QCodec(Charset charset) {
        this.ColorUtils = false;
        this.ColorUtilsCompanion = charset;
    }

    @Override // org.apache.commons.codec.net.RFC1522Codec
    protected final byte[] FlutterError(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArrColorUtilsCompanion = QuotedPrintableCodec.ColorUtilsCompanion(FlutterError, bArr);
        if (this.ColorUtils) {
            for (int i = 0; i < bArrColorUtilsCompanion.length; i++) {
                if (bArrColorUtilsCompanion[i] == 32) {
                    bArrColorUtilsCompanion[i] = 95;
                }
            }
        }
        return bArrColorUtilsCompanion;
    }

    @Override // org.apache.commons.codec.Encoder
    public final Object IsEnabledMessageCompanion(Object obj) throws EncoderException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return IsEnabledMessage((String) obj);
        }
        StringBuilder sb = new StringBuilder("Objects of type ");
        sb.append(obj.getClass().getName());
        sb.append(" cannot be encoded using Q codec");
        throw new EncoderException(sb.toString());
    }

    @Override // org.apache.commons.codec.StringEncoder
    public final String IsEnabledMessage(String str) throws EncoderException {
        if (str == null) {
            return null;
        }
        Charset charset = this.ColorUtilsCompanion;
        if (str == null) {
            return null;
        }
        return ColorUtilsCompanion(str, charset);
    }

    @Override // org.apache.commons.codec.net.RFC1522Codec
    protected final String ColorUtils() {
        return "Q";
    }
}
