package br.com.xp.productoperations.terms.data;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/productoperations/terms/data/TermsWebViewAnalytics;", "", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "IsEnabledMessage", "", "IsEnabledMessageCompanion", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsWebViewAnalytics {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IAnalytics IsEnabledMessage;
    private String IsEnabledMessageCompanion;

    @Inject
    public TermsWebViewAnalytics(IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.IsEnabledMessage = iAnalytics;
        this.IsEnabledMessageCompanion = "";
    }

    private static final AnalyticsImpl.AnalyticsParams ColorUtils(String str, String str2, String str3, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(str);
        analyticsParams.FlutterError(str2);
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(str3);
        int i4 = IsEnabledMessage + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    private static final AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(String str, String str2, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(str);
        AnalyticsImpl.AnalyticsParams analyticsParamsFlutterError = analyticsParams.FlutterError(str2);
        int i4 = IsEnabledMessage + 29;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
        return analyticsParamsFlutterError;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams $r8$lambda$rNSu8O3lOcIoIAnr5kaEx95tJjo(String str, String str2, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion = ColorUtilsCompanion(str, str2, analyticsParams);
        int i4 = IsEnabledMessage + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$9Yr-zx256oIROWCgAwMpa4lMdf4, reason: not valid java name */
    public static /* synthetic */ AnalyticsImpl.AnalyticsParams m342$r8$lambda$9Yrzx256oIROWCgAwMpa4lMdf4(String str, String str2, String str3, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtils = ColorUtils(str, str2, str3, analyticsParams);
        int i4 = ColorUtils + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsColorUtils;
    }
}
