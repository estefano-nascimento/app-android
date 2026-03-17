package br.com.xpinc.mobile.commons.analytics.v4.constants;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/constants/AnalyticsConstants;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AnalyticsConstants {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public static final AnalyticsConstants INSTANCE = new AnalyticsConstants();

    private AnalyticsConstants() {
    }

    static {
        int i = ColorUtilsCompanion + 113;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 71 / 0;
        }
    }
}
