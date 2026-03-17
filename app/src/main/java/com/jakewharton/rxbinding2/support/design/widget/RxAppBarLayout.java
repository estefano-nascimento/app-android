package com.jakewharton.rxbinding2.support.design.widget;

/* JADX INFO: loaded from: classes2.dex */
public final class RxAppBarLayout {
    public static int ColorUtils;
    public static int IsEnabledMessageCompanion;

    private RxAppBarLayout() {
        throw new AssertionError("No instances.");
    }

    public static int ColorUtilsCompanion() {
        int i = ColorUtils;
        int i2 = i % 5118079;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return IsEnabledMessageCompanion;
        }
        int i3 = (int) Runtime.getRuntime().totalMemory();
        IsEnabledMessageCompanion = i3;
        return i3;
    }
}
