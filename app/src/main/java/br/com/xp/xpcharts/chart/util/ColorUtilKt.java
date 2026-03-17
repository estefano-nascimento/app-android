package br.com.xp.xpcharts.chart.util;

import android.graphics.Color;
import kotlin.Metadata;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "p0", "", "p1", "ColorUtilsCompanion", "(I)I"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ColorUtilKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final int ColorUtilsCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int iArgb = Color.argb(MathKt.roundToInt(Color.alpha(i) * 0.4f), Color.red(i), Color.green(i), Color.blue(i));
        int i5 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return iArgb;
        }
        throw null;
    }
}
