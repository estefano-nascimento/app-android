package br.com.xp.productoperations.redemption.presentation;

import br.com.xpinc.mobile.commons.analytics.IAnalyticsCache;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RedemptionFlowAnalytics_Factory implements Factory<RedemptionFlowAnalytics> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Analytics> FlutterError;
    private final Provider<IAnalyticsCache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RedemptionFlowAnalytics redemptionFlowAnalyticsIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 63 / 0;
        }
        return redemptionFlowAnalyticsIsEnabledMessageCompanion;
    }

    private RedemptionFlowAnalytics IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RedemptionFlowAnalytics redemptionFlowAnalytics = new RedemptionFlowAnalytics(this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 89 / 0;
        }
        return redemptionFlowAnalytics;
    }
}
