package org.apache.commons.codec.net;

import java.nio.charset.Charset;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.binary.StringUtils;

/* JADX INFO: loaded from: classes11.dex */
abstract class RFC1522Codec {
    protected abstract String ColorUtils();

    protected abstract byte[] FlutterError(byte[] bArr) throws EncoderException;

    RFC1522Codec() {
    }

    protected final String ColorUtilsCompanion(String str, Charset charset) throws EncoderException {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder("=?");
        sb.append(charset);
        sb.append('?');
        sb.append(ColorUtils());
        sb.append('?');
        sb.append(StringUtils.ColorUtils(FlutterError(str.getBytes(charset))));
        sb.append("?=");
        return sb.toString();
    }
}
