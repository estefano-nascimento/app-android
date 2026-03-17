package br.com.xp.dynamic.component;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "", "containsNegativeValue", "([F)Z"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicLineChartViewKt {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public static final /* synthetic */ boolean access$containsNegativeValue(float[] fArr) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            containsNegativeValue(fArr);
            throw null;
        }
        boolean zContainsNegativeValue = containsNegativeValue(fArr);
        int i3 = ColorUtils + 81;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return zContainsNegativeValue;
        }
        throw null;
    }

    private static final boolean containsNegativeValue(float[] fArr) {
        int i = 2 % 2;
        for (float f : fArr) {
            int i2 = FlutterError + 47;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            if (f < 0.0f) {
                return true;
            }
        }
        int i4 = ColorUtils + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return false;
        }
        throw null;
    }
}
