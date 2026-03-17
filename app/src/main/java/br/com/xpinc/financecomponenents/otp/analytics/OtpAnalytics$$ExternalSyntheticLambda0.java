package br.com.xpinc.financecomponenents.otp.analytics;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class OtpAnalytics$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ String FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessageCompanion = OtpAnalytics.IsEnabledMessageCompanion(this.FlutterError, (AnalyticsImpl.AnalyticsParams) obj);
        int i4 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsParamsIsEnabledMessageCompanion;
        }
        throw null;
    }
}
