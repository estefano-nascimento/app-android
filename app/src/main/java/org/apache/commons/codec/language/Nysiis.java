package org.apache.commons.codec.language;

import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.regex.Pattern;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes11.dex */
public class Nysiis implements StringEncoder {
    private final boolean ICustomTabsCallbackDefault;
    private static final char[] ColorUtilsCompanion = {'A'};
    private static final char[] FlutterError = {'A', 'F'};
    private static final char[] ColorUtils = {'C'};
    private static final char[] IsEnabledMessage = {'F', 'F'};
    private static final char[] IsEnabledMessageCompanion = {'G'};
    private static final char[] WakelockPlusApi = {'N'};
    private static final char[] WakelockPlusApiCompanion = {'N', 'N'};
    private static final char[] ToggleMessageCompanion = {'S'};
    private static final char[] Messages_gKt = {'S', 'S', 'S'};
    private static final Pattern ArtificialStackFrames = Pattern.compile("^MAC");
    private static final Pattern WakelockPlusApiCompanionExternalSyntheticLambda0 = Pattern.compile("^KN");
    private static final Pattern WakelockPlusApiCodec = Pattern.compile("^K");
    private static final Pattern WakelockPlusApiCompanionExternalSyntheticLambda1 = Pattern.compile("^(PH|PF)");
    private static final Pattern ICustomTabsCallback = Pattern.compile("^SCH");
    private static final Pattern WakelockPlusApiCompanioncodec2 = Pattern.compile("(EE|IE)$");
    private static final Pattern ToggleMessage = Pattern.compile("(DT|RT|RD|NT|ND)$");

    private static boolean IsEnabledMessage(char c) {
        return c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U';
    }

    private static char[] ColorUtils(char c, char c2, char c3, char c4) {
        return (c2 == 'E' && c3 == 'V') ? FlutterError : IsEnabledMessage(c2) ? ColorUtilsCompanion : c2 == 'Q' ? IsEnabledMessageCompanion : c2 == 'Z' ? ToggleMessageCompanion : c2 == 'M' ? WakelockPlusApi : c2 == 'K' ? c3 == 'N' ? WakelockPlusApiCompanion : ColorUtils : (c2 == 'S' && c3 == 'C' && c4 == 'H') ? Messages_gKt : (c2 == 'P' && c3 == 'H') ? IsEnabledMessage : (c2 != 'H' || (IsEnabledMessage(c) && IsEnabledMessage(c3))) ? (c2 == 'W' && IsEnabledMessage(c)) ? new char[]{c} : new char[]{c2} : new char[]{c};
    }

    public Nysiis() {
        this((byte) 0);
    }

    private Nysiis(byte b) {
        this.ICustomTabsCallbackDefault = true;
    }

    @Override // org.apache.commons.codec.Encoder
    public final Object IsEnabledMessageCompanion(Object obj) throws EncoderException {
        if (!(obj instanceof String)) {
            throw new EncoderException("Parameter supplied to Nysiis encode is not of type java.lang.String");
        }
        return ColorUtilsCompanion((String) obj);
    }

    @Override // org.apache.commons.codec.StringEncoder
    public final String IsEnabledMessage(String str) {
        return ColorUtilsCompanion(str);
    }

    private String ColorUtilsCompanion(String str) {
        if (str == null) {
            return null;
        }
        String strColorUtilsCompanion = SoundexUtils.ColorUtilsCompanion(str);
        if (strColorUtilsCompanion.length() == 0) {
            return strColorUtilsCompanion;
        }
        String strReplaceFirst = ToggleMessage.matcher(WakelockPlusApiCompanioncodec2.matcher(ICustomTabsCallback.matcher(WakelockPlusApiCompanionExternalSyntheticLambda1.matcher(WakelockPlusApiCodec.matcher(WakelockPlusApiCompanionExternalSyntheticLambda0.matcher(ArtificialStackFrames.matcher(strColorUtilsCompanion).replaceFirst("MCC")).replaceFirst("NN")).replaceFirst(CoreConstants.Wrapper.Type.CORDOVA)).replaceFirst("FF")).replaceFirst("SSS")).replaceFirst("Y")).replaceFirst("D");
        StringBuilder sb = new StringBuilder(strReplaceFirst.length());
        sb.append(strReplaceFirst.charAt(0));
        char[] charArray = strReplaceFirst.toCharArray();
        int length = charArray.length;
        int i = 1;
        while (i < length) {
            int i2 = i - 1;
            char[] cArrColorUtils = ColorUtils(charArray[i2], charArray[i], i < length + (-1) ? charArray[i + 1] : ' ', i < length + (-2) ? charArray[i + 2] : ' ');
            System.arraycopy(cArrColorUtils, 0, charArray, i, cArrColorUtils.length);
            char c = charArray[i];
            if (c != charArray[i2]) {
                sb.append(c);
            }
            i++;
        }
        if (sb.length() > 1) {
            char cCharAt = sb.charAt(sb.length() - 1);
            if (cCharAt == 'S') {
                sb.deleteCharAt(sb.length() - 1);
                cCharAt = sb.charAt(sb.length() - 1);
            }
            if (sb.length() > 2 && sb.charAt(sb.length() - 2) == 'A' && cCharAt == 'Y') {
                sb.deleteCharAt(sb.length() - 2);
            }
            if (cCharAt == 'A') {
                sb.deleteCharAt(sb.length() - 1);
            }
        }
        String string = sb.toString();
        return this.ICustomTabsCallbackDefault ? string.substring(0, Math.min(6, string.length())) : string;
    }
}
