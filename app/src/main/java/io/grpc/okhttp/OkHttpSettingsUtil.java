package io.grpc.okhttp;

import io.grpc.okhttp.internal.framed.Settings;

/* JADX INFO: loaded from: classes5.dex */
class OkHttpSettingsUtil {
    OkHttpSettingsUtil() {
    }

    public static int IsEnabledMessage(Settings settings, int i) {
        return settings.IsEnabledMessage[i];
    }

    public static void ColorUtilsCompanion(Settings settings, int i, int i2) {
        settings.IsEnabledMessageCompanion(i, i2);
    }

    public static boolean ColorUtils(Settings settings, int i) {
        return (settings.ColorUtils & (1 << i)) != 0;
    }
}
