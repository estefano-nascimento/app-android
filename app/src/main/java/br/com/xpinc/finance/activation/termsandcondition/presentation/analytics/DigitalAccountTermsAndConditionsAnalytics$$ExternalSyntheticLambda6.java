package br.com.xpinc.finance.activation.termsandcondition.presentation.analytics;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import com.appsamurai.storyly.storylypresenter.storylylayer.x;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class DigitalAccountTermsAndConditionsAnalytics$$ExternalSyntheticLambda6 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) DigitalAccountTermsAndConditionsAnalytics.ColorUtilsCompanion(new Object[]{(AnalyticsImpl.AnalyticsParams) obj}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -1923130246, x.b.ColorUtilsCompanion(), 1923130246);
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 53 / 0;
        }
        return analyticsParams;
    }
}
