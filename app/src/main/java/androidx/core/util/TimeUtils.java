package androidx.core.util;

import io.ktor.util.date.GMTDateParser;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes6.dex */
public final class TimeUtils {
    private static final Object ColorUtils = new Object();
    private static char[] IsEnabledMessage = new char[24];

    private static int ColorUtilsCompanion(char[] cArr, int i, char c, int i2, boolean z, int i3) {
        int i4;
        if (!z && i <= 0) {
            return i2;
        }
        if ((!z || i3 < 3) && i <= 99) {
            i4 = i2;
        } else {
            int i5 = i / 100;
            cArr[i2] = (char) (i5 + 48);
            i4 = i2 + 1;
            i -= i5 * 100;
        }
        if ((z && i3 >= 2) || i > 9 || i2 != i4) {
            int i6 = i / 10;
            cArr[i4] = (char) (i6 + 48);
            i4++;
            i -= i6 * 10;
        }
        cArr[i4] = (char) (i + 48);
        cArr[i4 + 1] = c;
        return i4 + 2;
    }

    private static int ColorUtilsCompanion(long j, int i) {
        char c;
        int i2;
        int i3;
        int i4;
        int i5;
        if (IsEnabledMessage.length < 0) {
            IsEnabledMessage = new char[0];
        }
        char[] cArr = IsEnabledMessage;
        if (j == 0) {
            cArr[0] = '0';
            return 1;
        }
        if (j > 0) {
            c = '+';
        } else {
            j = -j;
            c = '-';
        }
        int i6 = (int) (j % 1000);
        int iFloor = (int) Math.floor(j / 1000);
        if (iFloor > 86400) {
            i2 = iFloor / 86400;
            iFloor -= 86400 * i2;
        } else {
            i2 = 0;
        }
        if (iFloor > 3600) {
            i3 = iFloor / 3600;
            iFloor -= i3 * 3600;
        } else {
            i3 = 0;
        }
        if (iFloor > 60) {
            int i7 = iFloor / 60;
            i4 = iFloor - (i7 * 60);
            i5 = i7;
        } else {
            i4 = iFloor;
            i5 = 0;
        }
        cArr[0] = c;
        int iColorUtilsCompanion = ColorUtilsCompanion(cArr, i2, GMTDateParser.DAY_OF_MONTH, 1, false, 0);
        int iColorUtilsCompanion2 = ColorUtilsCompanion(cArr, i3, GMTDateParser.HOURS, iColorUtilsCompanion, iColorUtilsCompanion != 1, 0);
        int iColorUtilsCompanion3 = ColorUtilsCompanion(cArr, i5, GMTDateParser.MINUTES, iColorUtilsCompanion2, iColorUtilsCompanion2 != 1, 0);
        int iColorUtilsCompanion4 = ColorUtilsCompanion(cArr, i6, GMTDateParser.MINUTES, ColorUtilsCompanion(cArr, i4, GMTDateParser.SECONDS, iColorUtilsCompanion3, iColorUtilsCompanion3 != 1, 0), true, 0);
        cArr[iColorUtilsCompanion4] = GMTDateParser.SECONDS;
        return iColorUtilsCompanion4 + 1;
    }

    public static void FlutterError(long j, StringBuilder sb) {
        synchronized (ColorUtils) {
            sb.append(IsEnabledMessage, 0, ColorUtilsCompanion(j, 0));
        }
    }

    private static void ColorUtilsCompanion(long j, PrintWriter printWriter) {
        synchronized (ColorUtils) {
            printWriter.print(new String(IsEnabledMessage, 0, ColorUtilsCompanion(j, 0)));
        }
    }

    public static void FlutterError(long j, PrintWriter printWriter) {
        ColorUtilsCompanion(j, printWriter);
    }

    public static void ColorUtils(long j, long j2, PrintWriter printWriter) {
        if (j == 0) {
            printWriter.print("--");
        } else {
            ColorUtilsCompanion(j - j2, printWriter);
        }
    }

    private TimeUtils() {
    }
}
