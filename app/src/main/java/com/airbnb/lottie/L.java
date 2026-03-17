package com.airbnb.lottie;

import androidx.core.os.TraceCompat;

/* JADX INFO: loaded from: classes4.dex */
public class L {
    private static String[] ColorUtils = null;
    private static long[] ColorUtilsCompanion = null;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    public static boolean IsEnabledMessageCompanion = false;
    private static boolean WakelockPlusApi = false;

    public static void ColorUtilsCompanion(String str) {
        if (WakelockPlusApi) {
            int i = FlutterError;
            if (i == 20) {
                IsEnabledMessage++;
                return;
            }
            ColorUtils[i] = str;
            ColorUtilsCompanion[i] = System.nanoTime();
            TraceCompat.IsEnabledMessage(str);
            FlutterError++;
        }
    }

    public static float IsEnabledMessageCompanion(String str) {
        int i = IsEnabledMessage;
        if (i > 0) {
            IsEnabledMessage = i - 1;
            return 0.0f;
        }
        if (!WakelockPlusApi) {
            return 0.0f;
        }
        int i2 = FlutterError - 1;
        FlutterError = i2;
        if (i2 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (!str.equals(ColorUtils[i2])) {
            StringBuilder sb = new StringBuilder("Unbalanced trace call ");
            sb.append(str);
            sb.append(". Expected ");
            sb.append(ColorUtils[FlutterError]);
            sb.append(".");
            throw new IllegalStateException(sb.toString());
        }
        TraceCompat.FlutterError();
        return (System.nanoTime() - ColorUtilsCompanion[FlutterError]) / 1000000.0f;
    }
}
