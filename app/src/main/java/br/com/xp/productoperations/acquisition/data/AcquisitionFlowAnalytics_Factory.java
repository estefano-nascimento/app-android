package br.com.xp.productoperations.acquisition.data;

import br.com.xpinc.mobile.commons.analytics.IAnalyticsCache;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AcquisitionFlowAnalytics_Factory implements Factory<AcquisitionFlowAnalytics> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Analytics> FlutterError;
    private final Provider<IAnalyticsCache> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFlowAnalytics acquisitionFlowAnalyticsIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionFlowAnalyticsIsEnabledMessage;
    }

    private AcquisitionFlowAnalytics IsEnabledMessage() {
        int i = 2 % 2;
        AcquisitionFlowAnalytics acquisitionFlowAnalytics = new AcquisitionFlowAnalytics(this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionFlowAnalytics;
    }
}
