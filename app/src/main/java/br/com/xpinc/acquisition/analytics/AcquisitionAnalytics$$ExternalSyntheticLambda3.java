package br.com.xpinc.acquisition.analytics;

import br.com.xpinc.acquisition.analytics.model.AcquisitionScreenAnalyticsVO;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class AcquisitionAnalytics$$ExternalSyntheticLambda3 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public final /* synthetic */ String IsEnabledMessage;
    public final /* synthetic */ AcquisitionScreenAnalyticsVO IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = AcquisitionAnalytics.ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.IsEnabledMessage, (ScreenViewAnalyticsEventBuilder) obj);
        int i4 = FlutterError + 47;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 71 / 0;
        }
        return analyticsEventBuilderColorUtilsCompanion;
    }
}
