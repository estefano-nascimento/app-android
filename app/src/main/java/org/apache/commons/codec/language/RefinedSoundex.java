package org.apache.commons.codec.language;

import io.ktor.util.date.GMTDateParser;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes11.dex */
public class RefinedSoundex implements StringEncoder {
    private final char[] ColorUtils = IsEnabledMessageCompanion;
    private static final char[] IsEnabledMessageCompanion = "01360240043788015936020505".toCharArray();
    public static final RefinedSoundex ColorUtilsCompanion = new RefinedSoundex();

    @Override // org.apache.commons.codec.Encoder
    public final Object IsEnabledMessageCompanion(Object obj) throws EncoderException {
        if (!(obj instanceof String)) {
            throw new EncoderException("Parameter supplied to RefinedSoundex encode is not of type java.lang.String");
        }
        return FlutterError((String) obj);
    }

    @Override // org.apache.commons.codec.StringEncoder
    public final String IsEnabledMessage(String str) {
        return FlutterError(str);
    }

    private String FlutterError(String str) {
        if (str == null) {
            return null;
        }
        String strColorUtilsCompanion = SoundexUtils.ColorUtilsCompanion(str);
        if (strColorUtilsCompanion.length() == 0) {
            return strColorUtilsCompanion;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtilsCompanion.charAt(0));
        char c = GMTDateParser.ANY;
        for (int i = 0; i < strColorUtilsCompanion.length(); i++) {
            char c2 = !Character.isLetter(strColorUtilsCompanion.charAt(i)) ? (char) 0 : this.ColorUtils[Character.toUpperCase(r4) - 'A'];
            if (c2 != c) {
                if (c2 != 0) {
                    sb.append(c2);
                }
                c = c2;
            }
        }
        return sb.toString();
    }
}
