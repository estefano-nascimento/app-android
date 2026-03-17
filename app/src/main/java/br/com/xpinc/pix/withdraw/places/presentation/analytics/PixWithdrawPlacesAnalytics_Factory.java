package br.com.xpinc.pix.withdraw.places.presentation.analytics;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixWithdrawPlacesAnalytics_Factory implements Factory<PixWithdrawPlacesAnalytics> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<PixWithdrawPlacesActivity> ColorUtilsCompanion;
    private final Provider<IAnalytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixWithdrawPlacesAnalytics pixWithdrawPlacesAnalyticsIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 103;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixWithdrawPlacesAnalyticsIsEnabledMessageCompanion;
    }

    private PixWithdrawPlacesAnalytics_Factory(Provider<PixWithdrawPlacesActivity> provider, Provider<IAnalytics> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private PixWithdrawPlacesAnalytics IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PixWithdrawPlacesAnalytics pixWithdrawPlacesAnalytics = new PixWithdrawPlacesAnalytics(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawPlacesAnalytics;
    }

    public static PixWithdrawPlacesAnalytics_Factory IsEnabledMessageCompanion(Provider<PixWithdrawPlacesActivity> provider, Provider<IAnalytics> provider2) {
        int i = 2 % 2;
        PixWithdrawPlacesAnalytics_Factory pixWithdrawPlacesAnalytics_Factory = new PixWithdrawPlacesAnalytics_Factory(provider, provider2);
        int i2 = ColorUtils + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawPlacesAnalytics_Factory;
    }
}
