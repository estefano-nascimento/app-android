package br.com.xpinc.acquisition.analytics;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEcommerceEventVO;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.BeginCheckoutAnalyticsEventBuilder;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class AcquisitionAnalytics$$ExternalSyntheticLambda2 implements Function1 {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public final /* synthetic */ AcquisitionAnalyticsEcommerceEventVO FlutterError;
    public final /* synthetic */ AcquisitionAnalytics IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = AcquisitionAnalytics.ColorUtilsCompanion(this.FlutterError, this.IsEnabledMessageCompanion, (BeginCheckoutAnalyticsEventBuilder) obj);
        int i4 = ColorUtilsCompanion + 121;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderColorUtilsCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
