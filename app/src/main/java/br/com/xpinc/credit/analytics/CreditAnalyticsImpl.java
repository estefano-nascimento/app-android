package br.com.xpinc.credit.analytics;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/credit/analytics/CreditAnalyticsImpl;", "Lbr/com/xpinc/credit/analytics/CreditAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CreditAnalyticsImpl implements CreditAnalytics {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    private static final AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(String str, String str2, String str3, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils(str);
            analyticsParams.FlutterError(str2);
            return analyticsParams.IsEnabledMessage(str3);
        }
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(str);
        analyticsParams.FlutterError(str2);
        int i3 = 90 / 0;
        return analyticsParams.IsEnabledMessage(str3);
    }

    private static final AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(String str, String str2, String str3, Pair pair, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(str);
        analyticsParams.FlutterError(str2);
        analyticsParams.IsEnabledMessage(str3);
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtils = analyticsParams.ColorUtils((String) pair.getFirst(), (String) pair.getSecond());
        int i4 = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsColorUtils;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessage(String str, String str2, String str3, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, str2, str3, analyticsParams);
        int i4 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsParamsIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams FlutterError(String str, String str2, String str3, Pair pair, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(str, str2, str3, pair, analyticsParams);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, str2, str3, pair, analyticsParams);
        int i3 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return analyticsParamsIsEnabledMessageCompanion;
    }
}
