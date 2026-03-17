package br.com.xpinc.acquisition.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AcquisitionAnalytics_Factory implements Factory<AcquisitionAnalytics> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IReporter> ColorUtilsCompanion;
    private final Provider<Analytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionAnalytics acquisitionAnalyticsIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 13;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionAnalyticsIsEnabledMessageCompanion;
    }

    private AcquisitionAnalytics IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AcquisitionAnalytics acquisitionAnalytics = new AcquisitionAnalytics(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 45 / 0;
        }
        return acquisitionAnalytics;
    }
}
