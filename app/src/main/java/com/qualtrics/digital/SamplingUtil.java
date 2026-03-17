package com.qualtrics.digital;

import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public class SamplingUtil {
    public static int ColorUtils;
    public static int IsEnabledMessage;

    public static boolean checkSampling(Double d) {
        return d.doubleValue() == 100.0d || new Random().nextDouble() * 100.0d <= d.doubleValue();
    }

    public static int IsEnabledMessage() {
        int i = ColorUtils;
        int i2 = i % 6579143;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return IsEnabledMessage;
        }
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        IsEnabledMessage = iFreeMemory;
        return iFreeMemory;
    }
}
