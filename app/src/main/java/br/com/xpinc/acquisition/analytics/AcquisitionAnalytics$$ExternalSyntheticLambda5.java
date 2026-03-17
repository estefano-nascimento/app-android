package br.com.xpinc.acquisition.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.builders.ErrorAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.koin.androidx.scope.R;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class AcquisitionAnalytics$$ExternalSyntheticLambda5 implements Function1 {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ Map ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) AcquisitionAnalytics.FlutterError(R.dimen.IsEnabledMessage(), new Object[]{this.ColorUtilsCompanion, (ErrorAnalyticsEventBuilder) obj}, -296541682, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), 296541684, R.dimen.IsEnabledMessage());
        int i4 = ColorUtils + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilder;
    }
}
