package br.com.xpinc.finance.financecomponents.analytics;

import br.com.xpinc.finance.financecomponents.analytics.BaseAnalytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ErrorAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class BaseAnalytics$DefaultImpls$$ExternalSyntheticLambda1 implements Function1 {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ BaseAnalytics ColorUtils;
    public final /* synthetic */ String ColorUtilsCompanion;
    public final /* synthetic */ String IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            analyticsEventBuilderColorUtilsCompanion = BaseAnalytics.DefaultImpls.ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage, this.ColorUtilsCompanion, (ErrorAnalyticsEventBuilder) obj);
            int i3 = 88 / 0;
        } else {
            analyticsEventBuilderColorUtilsCompanion = BaseAnalytics.DefaultImpls.ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage, this.ColorUtilsCompanion, (ErrorAnalyticsEventBuilder) obj);
        }
        int i4 = FlutterError + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderColorUtilsCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
