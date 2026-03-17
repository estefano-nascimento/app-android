package br.com.xpinc.stock.home.investment.domain;

import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class InvestmentAnalyticsImpl$$ExternalSyntheticLambda1 implements Function1 {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    public final /* synthetic */ InvestmentAnalyticsImpl ColorUtils;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr = {this.ColorUtils, (ScreenViewAnalyticsEventBuilder) obj};
        AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) InvestmentAnalyticsImpl.IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1432773373, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), objArr, 1432773375, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
        int i4 = FlutterError + 13;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilder;
    }
}
