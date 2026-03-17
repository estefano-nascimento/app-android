package androidx.media3.extractor.text.webvtt;

import androidx.media3.common.util.ParsableByteArray;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
final class WebvttCssParser {
    final ParsableByteArray ColorUtilsCompanion = new ParsableByteArray();
    final StringBuilder IsEnabledMessageCompanion = new StringBuilder();
    static final Pattern FlutterError = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    static final Pattern ColorUtils = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    static String ColorUtilsCompanion(ParsableByteArray parsableByteArray, StringBuilder sb) {
        ColorUtils(parsableByteArray);
        if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils == 0) {
            return null;
        }
        String strFlutterError = FlutterError(parsableByteArray, sb);
        if (!"".equals(strFlutterError)) {
            return strFlutterError;
        }
        StringBuilder sb2 = new StringBuilder("");
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i + 1;
        sb2.append((char) (bArr[i] & 255));
        return sb2.toString();
    }

    static String FlutterError(ParsableByteArray parsableByteArray, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int i = parsableByteArray.ColorUtils;
        int i2 = parsableByteArray.ColorUtilsCompanion;
        while (i < i2 && !z) {
            char c = (char) parsableByteArray.IsEnabledMessage[i];
            if ((c < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                z = true;
            } else {
                i++;
                sb.append(c);
            }
        }
        parsableByteArray.IsEnabledMessageCompanion(i - parsableByteArray.ColorUtils);
        return sb.toString();
    }

    private static boolean ColorUtilsCompanion(ParsableByteArray parsableByteArray) {
        int i = parsableByteArray.ColorUtils;
        int i2 = parsableByteArray.ColorUtilsCompanion;
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i3 = i + 2;
        if (i3 > i2 || bArr[i] != 47 || bArr[i + 1] != 42) {
            return false;
        }
        while (true) {
            int i4 = i3 + 1;
            if (i4 < i2) {
                if (((char) bArr[i3]) == '*' && ((char) bArr[i4]) == '/') {
                    i3 += 2;
                    i2 = i3;
                } else {
                    i3 = i4;
                }
            } else {
                parsableByteArray.IsEnabledMessageCompanion(i2 - parsableByteArray.ColorUtils);
                return true;
            }
        }
    }

    private static boolean IsEnabledMessage(ParsableByteArray parsableByteArray) {
        char c = (char) parsableByteArray.IsEnabledMessage[parsableByteArray.ColorUtils];
        if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
            return false;
        }
        parsableByteArray.IsEnabledMessageCompanion(1);
        return true;
    }

    static void ColorUtils(ParsableByteArray parsableByteArray) {
        while (true) {
            for (boolean z = true; parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 0 && z; z = false) {
                if (IsEnabledMessage(parsableByteArray) || ColorUtilsCompanion(parsableByteArray)) {
                    break;
                }
            }
            return;
        }
    }
}
