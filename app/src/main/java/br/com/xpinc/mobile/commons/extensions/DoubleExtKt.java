package br.com.xpinc.mobile.commons.extensions;

import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "", "p0", "IsEnabledMessage", "(D)D"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DoubleExtKt {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public static final double IsEnabledMessage(double d) {
        int i = 2 % 2;
        double dDoubleValue = new BigDecimal(d).setScale(2, RoundingMode.FLOOR).doubleValue();
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return dDoubleValue;
        }
        throw null;
    }
}
