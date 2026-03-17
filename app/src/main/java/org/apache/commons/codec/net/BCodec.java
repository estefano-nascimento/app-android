package org.apache.commons.codec.net;

import java.nio.charset.Charset;
import org.apache.commons.codec.Charsets;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringDecoder;
import org.apache.commons.codec.StringEncoder;
import org.apache.commons.codec.binary.Base64;

/* JADX INFO: loaded from: classes11.dex */
public class BCodec extends RFC1522Codec implements StringEncoder, StringDecoder {
    private final Charset FlutterError;

    public BCodec() {
        this(Charsets.Messages_gKt);
    }

    private BCodec(Charset charset) {
        this.FlutterError = charset;
    }

    @Override // org.apache.commons.codec.net.RFC1522Codec
    protected final byte[] FlutterError(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.IsEnabledMessageCompanion(bArr);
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
        sb.append(" cannot be encoded using BCodec");
        throw new EncoderException(sb.toString());
    }

    @Override // org.apache.commons.codec.StringEncoder
    public final String IsEnabledMessage(String str) throws EncoderException {
        if (str == null) {
            return null;
        }
        Charset charset = this.FlutterError;
        if (str == null) {
            return null;
        }
        return ColorUtilsCompanion(str, charset);
    }

    @Override // org.apache.commons.codec.net.RFC1522Codec
    protected final String ColorUtils() {
        return "B";
    }
}
