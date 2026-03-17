package br.com.xp.productoperations.success.data;

import br.com.xpinc.mobile.commons.analytics.IAnalyticsCache;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SuccessOrderAnalytics_Factory implements Factory<SuccessOrderAnalytics> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IAnalyticsCache> FlutterError;
    private final Provider<Analytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private SuccessOrderAnalytics IsEnabledMessageCompanion() {
        int i = 2 % 2;
        SuccessOrderAnalytics successOrderAnalytics = new SuccessOrderAnalytics(this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return successOrderAnalytics;
    }
}
