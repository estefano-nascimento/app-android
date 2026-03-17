package br.com.xp.repository;

import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public final class BuildConfig {
    public static int ColorUtils;
    public static int IsEnabledMessageCompanion;

    public static int ColorUtilsCompanion() {
        int i = IsEnabledMessageCompanion;
        int i2 = i % 8562223;
        IsEnabledMessageCompanion = i + 1;
        if (i2 != 0) {
            return ColorUtils;
        }
        int iNextInt = new Random().nextInt(2085401958);
        ColorUtils = iNextInt;
        return iNextInt;
    }
}
