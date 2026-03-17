package com.appsamurai.storyly.util;

import androidx.core.graphics.ColorUtils;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public static final int a(int i, float f) {
        return a(i, (int) (f * 255.0f));
    }

    public static final int a(int i, int i2) {
        return ColorUtils.IsEnabledMessageCompanion(i, RangesKt.coerceIn(i2, 0, 255));
    }
}
