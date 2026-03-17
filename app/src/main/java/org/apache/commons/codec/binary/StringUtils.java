package org.apache.commons.codec.binary;

import java.nio.charset.Charset;
import org.apache.commons.codec.Charsets;

/* JADX INFO: loaded from: classes5.dex */
public class StringUtils {
    public static byte[] IsEnabledMessageCompanion(String str) {
        Charset charset = Charsets.Messages_gKt;
        if (str == null) {
            return null;
        }
        return str.getBytes(charset);
    }

    public static String ColorUtils(byte[] bArr) {
        return new String(bArr, Charsets.ColorUtilsCompanion);
    }

    public static String FlutterError(byte[] bArr) {
        Charset charset = Charsets.Messages_gKt;
        if (bArr == null) {
            return null;
        }
        return new String(bArr, charset);
    }
}
