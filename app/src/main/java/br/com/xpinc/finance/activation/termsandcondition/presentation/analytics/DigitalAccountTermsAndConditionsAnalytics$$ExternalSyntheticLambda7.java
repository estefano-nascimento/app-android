package br.com.xpinc.finance.activation.termsandcondition.presentation.analytics;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class DigitalAccountTermsAndConditionsAnalytics$$ExternalSyntheticLambda7 implements Function1 {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i2 % 128;
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) obj;
        if (i2 % 2 == 0) {
            return DigitalAccountTermsAndConditionsAnalytics.FlutterError(analyticsParams);
        }
        DigitalAccountTermsAndConditionsAnalytics.FlutterError(analyticsParams);
        throw null;
    }
}
