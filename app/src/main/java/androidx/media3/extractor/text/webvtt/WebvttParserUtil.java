package androidx.media3.extractor.text.webvtt;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.dynatrace.android.agent.Global;
import com.google.common.base.Charsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class WebvttParserUtil {
    private static final Pattern ColorUtilsCompanion = Pattern.compile("^NOTE([ \t].*)?$");

    private WebvttParserUtil() {
    }

    public static long ColorUtilsCompanion(String str) throws NumberFormatException {
        String[] strArrColorUtils = Util.ColorUtils(str, "\\.");
        long j = 0;
        for (String str2 : Util.ColorUtilsCompanion(strArrColorUtils[0], Global.COLON)) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (strArrColorUtils.length == 2) {
            j2 += Long.parseLong(strArrColorUtils[1]);
        }
        return j2 * 1000;
    }

    public static float ColorUtils(String str) throws NumberFormatException {
        if (!str.endsWith("%")) {
            throw new NumberFormatException("Percentages must end with %");
        }
        return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
    }

    public static Matcher ColorUtils(ParsableByteArray parsableByteArray) {
        String strIsEnabledMessageCompanion;
        while (true) {
            String strIsEnabledMessageCompanion2 = parsableByteArray.IsEnabledMessageCompanion(Charsets.UTF_8);
            if (strIsEnabledMessageCompanion2 == null) {
                return null;
            }
            if (ColorUtilsCompanion.matcher(strIsEnabledMessageCompanion2).matches()) {
                do {
                    strIsEnabledMessageCompanion = parsableByteArray.IsEnabledMessageCompanion(Charsets.UTF_8);
                    if (strIsEnabledMessageCompanion != null) {
                    }
                } while (!strIsEnabledMessageCompanion.isEmpty());
            } else {
                Matcher matcher = WebvttCueParser.ColorUtilsCompanion.matcher(strIsEnabledMessageCompanion2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    public static boolean IsEnabledMessage(ParsableByteArray parsableByteArray) {
        String strIsEnabledMessageCompanion = parsableByteArray.IsEnabledMessageCompanion(Charsets.UTF_8);
        return strIsEnabledMessageCompanion != null && strIsEnabledMessageCompanion.startsWith("WEBVTT");
    }

    public static void FlutterError(ParsableByteArray parsableByteArray) throws ParserException {
        int i = parsableByteArray.ColorUtils;
        String strIsEnabledMessageCompanion = parsableByteArray.IsEnabledMessageCompanion(Charsets.UTF_8);
        if (strIsEnabledMessageCompanion == null || !strIsEnabledMessageCompanion.startsWith("WEBVTT")) {
            Assertions.ColorUtilsCompanion(i >= 0 && i <= parsableByteArray.ColorUtilsCompanion);
            parsableByteArray.ColorUtils = i;
            StringBuilder sb = new StringBuilder("Expected WEBVTT. Got ");
            sb.append(parsableByteArray.IsEnabledMessageCompanion(Charsets.UTF_8));
            throw ParserException.ColorUtils(sb.toString(), null);
        }
    }
}
