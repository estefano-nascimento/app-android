package br.com.xp.productoperations.suitability.domain;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SuitabilityInfoAnalytics_Factory implements Factory<SuitabilityInfoAnalytics> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IReporter> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityInfoAnalytics suitabilityInfoAnalyticsFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 33;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return suitabilityInfoAnalyticsFlutterError;
    }

    private SuitabilityInfoAnalytics FlutterError() {
        int i = 2 % 2;
        SuitabilityInfoAnalytics suitabilityInfoAnalytics = new SuitabilityInfoAnalytics(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return suitabilityInfoAnalytics;
    }
}
