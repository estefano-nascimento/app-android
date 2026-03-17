package br.com.xpinc.financecomponenents.otp.analytics;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002"}, d2 = {"Lbr/com/xpinc/financecomponenents/otp/analytics/OtpAnalytics;", "", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class OtpAnalytics {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/otp/analytics/OtpAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final AnalyticsImpl.AnalyticsParams IsEnabledMessage(String str, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParams.ColorUtils(str);
            analyticsParams.FlutterError("erro");
            analyticsParams.IsEnabledMessage("erro_otp");
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(str);
        analyticsParams.FlutterError("erro");
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage("erro_otp");
        int i3 = FlutterError + 117;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return analyticsParamsIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessageCompanion + 37;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams IsEnabledMessageCompanion(String str, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = IsEnabledMessage(str, analyticsParams);
        if (i3 == 0) {
            int i4 = 8 / 0;
        }
        return analyticsParamsIsEnabledMessage;
    }
}
