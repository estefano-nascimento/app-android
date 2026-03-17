package br.com.xpinc.acquisition.analytics;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEcommerceEventVO;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.OperationPerformedAnalyticsEventBuilder;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class AcquisitionAnalytics$$ExternalSyntheticLambda4 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ AcquisitionAnalyticsEcommerceEventVO ColorUtils;
    public final /* synthetic */ AcquisitionAnalytics IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionAnalyticsEcommerceEventVO acquisitionAnalyticsEcommerceEventVO = this.ColorUtils;
        if (i3 == 0) {
            return AcquisitionAnalytics.ColorUtils(acquisitionAnalyticsEcommerceEventVO, this.IsEnabledMessage, (OperationPerformedAnalyticsEventBuilder) obj);
        }
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = AcquisitionAnalytics.ColorUtils(acquisitionAnalyticsEcommerceEventVO, this.IsEnabledMessage, (OperationPerformedAnalyticsEventBuilder) obj);
        int i4 = 6 / 0;
        return analyticsEventBuilderColorUtils;
    }
}
