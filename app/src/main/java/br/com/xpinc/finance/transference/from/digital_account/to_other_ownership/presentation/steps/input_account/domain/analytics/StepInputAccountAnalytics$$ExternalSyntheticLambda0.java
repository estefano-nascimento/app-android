package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.domain.analytics;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class StepInputAccountAnalytics$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        ColorUtils = i2 % 128;
        AnalyticsImpl.AnalyticsParams analyticsParams = (AnalyticsImpl.AnalyticsParams) obj;
        if (i2 % 2 != 0) {
            StepInputAccountAnalytics.ColorUtils(analyticsParams);
            throw null;
        }
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtils = StepInputAccountAnalytics.ColorUtils(analyticsParams);
        int i3 = ColorUtilsCompanion + 37;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return analyticsParamsColorUtils;
        }
        throw null;
    }
}
