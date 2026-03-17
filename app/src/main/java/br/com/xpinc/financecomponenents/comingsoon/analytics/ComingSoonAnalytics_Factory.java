package br.com.xpinc.financecomponenents.comingsoon.analytics;

import android.content.res.Resources;
import br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity;
import br.com.xpinc.financecomponenents.comingsoon.model.ComingSoon;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ComingSoonAnalytics_Factory implements Factory<ComingSoonAnalytics> {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessage = 1;
    private final Provider<Resources> ColorUtils;
    private final Provider<IAnalytics> FlutterError;
    private final Provider<ComingSoon> IsEnabledMessage;
    private final Provider<ComingSoonActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ComingSoonAnalytics comingSoonAnalyticsColorUtils = ColorUtils();
        int i4 = ToggleMessage + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return comingSoonAnalyticsColorUtils;
    }

    private ComingSoonAnalytics_Factory(Provider<ComingSoonActivity> provider, Provider<IAnalytics> provider2, Provider<Resources> provider3, Provider<ComingSoon> provider4) {
        this.IsEnabledMessageCompanion = provider;
        this.FlutterError = provider2;
        this.ColorUtils = provider3;
        this.IsEnabledMessage = provider4;
    }

    private ComingSoonAnalytics ColorUtils() {
        int i = 2 % 2;
        ComingSoonAnalytics comingSoonAnalytics = new ComingSoonAnalytics(this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = ToggleMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 69 / 0;
        }
        return comingSoonAnalytics;
    }

    public static ComingSoonAnalytics_Factory ColorUtilsCompanion(Provider<ComingSoonActivity> provider, Provider<IAnalytics> provider2, Provider<Resources> provider3, Provider<ComingSoon> provider4) {
        int i = 2 % 2;
        ComingSoonAnalytics_Factory comingSoonAnalytics_Factory = new ComingSoonAnalytics_Factory(provider, provider2, provider3, provider4);
        int i2 = ColorUtilsCompanion + 65;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return comingSoonAnalytics_Factory;
        }
        throw null;
    }
}
