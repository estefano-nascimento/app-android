package br.com.xpinc.riskgenius.geniusenable;

import android.os.Process;

/* JADX INFO: loaded from: classes3.dex */
public final class BuildConfig {
    public static int ColorUtils;
    public static int FlutterError;

    public static int IsEnabledMessage() {
        int i = FlutterError;
        int i2 = i % 5938250;
        FlutterError = i + 1;
        if (i2 != 0) {
            return ColorUtils;
        }
        int iMyTid = Process.myTid();
        ColorUtils = iMyTid;
        return iMyTid;
    }
}
