package org.apache.commons.codec.language;

import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes11.dex */
public class Soundex implements StringEncoder {
    private static final char[] FlutterError = "01230120022455012623010202".toCharArray();
    public static final Soundex ColorUtils = new Soundex();

    @Deprecated
    private int IsEnabledMessageCompanion = 4;
    private final char[] IsEnabledMessage = FlutterError;

    @Override // org.apache.commons.codec.Encoder
    public final Object IsEnabledMessageCompanion(Object obj) throws EncoderException {
        if (!(obj instanceof String)) {
            throw new EncoderException("Parameter supplied to Soundex encode is not of type java.lang.String");
        }
        return ColorUtilsCompanion((String) obj);
    }

    @Override // org.apache.commons.codec.StringEncoder
    public final String IsEnabledMessage(String str) {
        return ColorUtilsCompanion(str);
    }

    private char ColorUtilsCompanion(String str, int i) {
        char cCharAt;
        char cIsEnabledMessage = IsEnabledMessage(str.charAt(i));
        if (i > 1 && cIsEnabledMessage != '0' && ('H' == (cCharAt = str.charAt(i - 1)) || 'W' == cCharAt)) {
            char cCharAt2 = str.charAt(i - 2);
            if (IsEnabledMessage(cCharAt2) == cIsEnabledMessage || 'H' == cCharAt2 || 'W' == cCharAt2) {
                return (char) 0;
            }
        }
        return cIsEnabledMessage;
    }

    private String ColorUtilsCompanion(String str) {
        if (str == null) {
            return null;
        }
        String strColorUtilsCompanion = SoundexUtils.ColorUtilsCompanion(str);
        if (strColorUtilsCompanion.length() == 0) {
            return strColorUtilsCompanion;
        }
        char[] cArr = {'0', '0', '0', '0'};
        cArr[0] = strColorUtilsCompanion.charAt(0);
        char cColorUtilsCompanion = ColorUtilsCompanion(strColorUtilsCompanion, 0);
        int i = 1;
        for (int i2 = 1; i2 < strColorUtilsCompanion.length() && i < 4; i2++) {
            char cColorUtilsCompanion2 = ColorUtilsCompanion(strColorUtilsCompanion, i2);
            if (cColorUtilsCompanion2 != 0) {
                if (cColorUtilsCompanion2 != '0' && cColorUtilsCompanion2 != cColorUtilsCompanion) {
                    cArr[i] = cColorUtilsCompanion2;
                    i++;
                }
                cColorUtilsCompanion = cColorUtilsCompanion2;
            }
        }
        return new String(cArr);
    }

    private char IsEnabledMessage(char c) {
        int i = c - 'A';
        if (i >= 0) {
            char[] cArr = this.IsEnabledMessage;
            if (i < cArr.length) {
                return cArr[i];
            }
        }
        StringBuilder sb = new StringBuilder("The character is not mapped: ");
        sb.append(c);
        throw new IllegalArgumentException(sb.toString());
    }
}
