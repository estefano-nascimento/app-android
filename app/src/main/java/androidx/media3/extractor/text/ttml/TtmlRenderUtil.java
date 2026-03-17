package androidx.media3.extractor.text.ttml;

import android.text.SpannableStringBuilder;
import com.dynatrace.android.agent.Global;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class TtmlRenderUtil {
    public static TtmlStyle FlutterError(TtmlStyle ttmlStyle, String[] strArr, Map<String, TtmlStyle> map) {
        int i = 0;
        if (ttmlStyle == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                TtmlStyle ttmlStyle2 = new TtmlStyle();
                int length = strArr.length;
                while (i < length) {
                    ttmlStyle2.ColorUtilsCompanion(map.get(strArr[i]));
                    i++;
                }
                return ttmlStyle2;
            }
        } else if (strArr == null || strArr.length != 1) {
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    ttmlStyle.ColorUtilsCompanion(map.get(strArr[i]));
                    i++;
                }
            }
        } else {
            return ttmlStyle.ColorUtilsCompanion(map.get(strArr[0]));
        }
        return ttmlStyle;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void ColorUtils(android.text.Spannable r16, int r17, int r18, androidx.media3.extractor.text.ttml.TtmlStyle r19, androidx.media3.extractor.text.ttml.TtmlNode r20, java.util.Map<java.lang.String, androidx.media3.extractor.text.ttml.TtmlStyle> r21, int r22) {
        /*
            Method dump skipped, instruction units count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.ttml.TtmlRenderUtil.ColorUtils(android.text.Spannable, int, int, androidx.media3.extractor.text.ttml.TtmlStyle, androidx.media3.extractor.text.ttml.TtmlNode, java.util.Map, int):void");
    }

    static void ColorUtilsCompanion(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || spannableStringBuilder.charAt(length) == '\n') {
            return;
        }
        spannableStringBuilder.append('\n');
    }

    static String IsEnabledMessage(String str) {
        return str.replaceAll("\r\n", Global.NEWLINE).replaceAll(" *\n *", Global.NEWLINE).replaceAll(Global.NEWLINE, " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    private TtmlRenderUtil() {
    }
}
