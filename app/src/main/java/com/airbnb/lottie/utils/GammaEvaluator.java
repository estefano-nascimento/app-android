package com.airbnb.lottie.utils;

/* JADX INFO: loaded from: classes4.dex */
public class GammaEvaluator {
    private static float IsEnabledMessageCompanion(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    private static float ColorUtils(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static int FlutterError(float f, int i, int i2) {
        float f2 = ((i >> 24) & 255) / 255.0f;
        float f3 = ((i2 >> 24) & 255) / 255.0f;
        float fColorUtils = ColorUtils(((i >> 16) & 255) / 255.0f);
        float fColorUtils2 = ColorUtils(((i >> 8) & 255) / 255.0f);
        float fColorUtils3 = ColorUtils((i & 255) / 255.0f);
        float fColorUtils4 = ColorUtils(((i2 >> 16) & 255) / 255.0f);
        float fColorUtils5 = ColorUtils(((i2 >> 8) & 255) / 255.0f);
        float fColorUtils6 = ColorUtils((i2 & 255) / 255.0f);
        return (Math.round((f2 + ((f3 - f2) * f)) * 255.0f) << 24) | (Math.round(IsEnabledMessageCompanion(fColorUtils + ((fColorUtils4 - fColorUtils) * f)) * 255.0f) << 16) | (Math.round(IsEnabledMessageCompanion(fColorUtils2 + ((fColorUtils5 - fColorUtils2) * f)) * 255.0f) << 8) | Math.round(IsEnabledMessageCompanion(fColorUtils3 + ((fColorUtils6 - fColorUtils3) * f)) * 255.0f);
    }
}
