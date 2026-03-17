package androidx.media3.exoplayer.rtsp;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
final class RtspSessionTiming {
    public final long ColorUtilsCompanion;
    public final long IsEnabledMessage;
    public static final RtspSessionTiming IsEnabledMessageCompanion = new RtspSessionTiming(0, C.TIME_UNSET);
    private static final Pattern ColorUtils = Pattern.compile("npt[:=]([.\\d]+|now)\\s?-\\s?([.\\d]+)?");

    public static RtspSessionTiming ColorUtilsCompanion(String str) throws ParserException {
        long j;
        Matcher matcher = ColorUtils.matcher(str);
        RtspMessageUtil.ColorUtils(matcher.matches(), str);
        String strGroup = matcher.group(1);
        RtspMessageUtil.ColorUtils(strGroup != null, str);
        long j2 = ((String) Util.ColorUtilsCompanion(strGroup)).equals("now") ? 0L : (long) (Float.parseFloat(strGroup) * 1000.0f);
        String strGroup2 = matcher.group(2);
        if (strGroup2 != null) {
            try {
                j = (long) (Float.parseFloat(strGroup2) * 1000.0f);
                RtspMessageUtil.ColorUtils(j >= j2, str);
            } catch (NumberFormatException e) {
                throw ParserException.FlutterError(strGroup2, e);
            }
        } else {
            j = C.TIME_UNSET;
        }
        return new RtspSessionTiming(j2, j);
    }

    public static String IsEnabledMessageCompanion(long j) {
        return Util.IsEnabledMessage("npt=%.3f-", Double.valueOf(j / 1000.0d));
    }

    private RtspSessionTiming(long j, long j2) {
        this.ColorUtilsCompanion = j;
        this.IsEnabledMessage = j2;
    }
}
