package org.apache.commons.codec.language;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.samsung.android.sdk.samsungpay.v2.card.AddCardInfo;
import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes11.dex */
public class MatchRatingApproachEncoder implements StringEncoder {
    private static final String[] IsEnabledMessage = {"BB", "CC", "DD", "FF", "GG", "HH", "JJ", "KK", "LL", "MM", "NN", AddCardInfo.PROVIDER_PAYPAL, "QQ", "RR", "SS", "TT", "VV", "WW", "XX", "YY", "ZZ"};

    @Override // org.apache.commons.codec.Encoder
    public final Object IsEnabledMessageCompanion(Object obj) throws EncoderException {
        if (!(obj instanceof String)) {
            throw new EncoderException("Parameter supplied to Match Rating Approach encoder is not of type java.lang.String");
        }
        return IsEnabledMessage((String) obj);
    }

    @Override // org.apache.commons.codec.StringEncoder
    public final String IsEnabledMessage(String str) {
        String string;
        if (str == null || "".equalsIgnoreCase(str) || " ".equalsIgnoreCase(str) || str.length() == 1) {
            return "";
        }
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        String[] strArr = {"\\-", "[&]", "\\'", "\\.", "[\\,]"};
        for (int i = 0; i < 5; i++) {
            upperCase = upperCase.replaceAll(strArr[i], "");
        }
        if (upperCase == null) {
            string = null;
        } else {
            StringBuilder sb = new StringBuilder();
            int length = upperCase.length();
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = upperCase.charAt(i2);
                int iIndexOf = "ÀàÈèÌìÒòÙùÁáÉéÍíÓóÚúÝýÂâÊêÎîÔôÛûŶŷÃãÕõÑñÄäËëÏïÖöÜüŸÿÅåÇçŐőŰű".indexOf(cCharAt);
                if (iIndexOf >= 0) {
                    sb.append("AaEeIiOoUuAaEeIiOoUuYyAaEeIiOoUuYyAaOoNnAaEeIiOoUuYyAaCcOoUu".charAt(iIndexOf));
                } else {
                    sb.append(cCharAt);
                }
            }
            string = sb.toString();
        }
        String strReplaceAll = string.replaceAll("\\s+", "");
        String strSubstring = strReplaceAll.substring(0, 1);
        String strReplaceAll2 = strReplaceAll.replaceAll("A", "").replaceAll("E", "").replaceAll("I", "").replaceAll("O", "").replaceAll(CoreConstants.Wrapper.Type.UNITY, "").replaceAll("\\s{2,}\\b", " ");
        if (strSubstring.equalsIgnoreCase("E") || strSubstring.equalsIgnoreCase("A") || strSubstring.equalsIgnoreCase("O") || strSubstring.equalsIgnoreCase("I") || strSubstring.equalsIgnoreCase(CoreConstants.Wrapper.Type.UNITY)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strSubstring);
            sb2.append(strReplaceAll2);
            strReplaceAll2 = sb2.toString();
        }
        String upperCase2 = strReplaceAll2.toUpperCase();
        for (String str2 : IsEnabledMessage) {
            if (upperCase2.contains(str2)) {
                upperCase2 = upperCase2.replace(str2, str2.substring(0, 1));
            }
        }
        int length2 = upperCase2.length();
        if (length2 <= 6) {
            return upperCase2;
        }
        String strSubstring2 = upperCase2.substring(0, 3);
        String strSubstring3 = upperCase2.substring(length2 - 3, length2);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(strSubstring2);
        sb3.append(strSubstring3);
        return sb3.toString();
    }
}
