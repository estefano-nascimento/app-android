package br.com.xpinc.finance.digitalaccount.home.presentation.analytics;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountHomeAnalytics_Factory implements Factory<DigitalAccountHomeAnalytics> {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<AppCompatActivity> ColorUtils;
    private final Provider<PaymentActionsAnalyticsDelegate> FlutterError;
    private final Provider<Analytics> IsEnabledMessage;
    private final Provider<IAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountHomeAnalytics digitalAccountHomeAnalyticsIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return digitalAccountHomeAnalyticsIsEnabledMessage;
        }
        throw null;
    }

    private DigitalAccountHomeAnalytics_Factory(Provider<IAnalytics> provider, Provider<Analytics> provider2, Provider<AppCompatActivity> provider3, Provider<PaymentActionsAnalyticsDelegate> provider4) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtils = provider3;
        this.FlutterError = provider4;
    }

    private DigitalAccountHomeAnalytics IsEnabledMessage() {
        int i = 2 % 2;
        DigitalAccountHomeAnalytics digitalAccountHomeAnalytics = new DigitalAccountHomeAnalytics(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 77;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 43 / 0;
        }
        return digitalAccountHomeAnalytics;
    }

    public static DigitalAccountHomeAnalytics_Factory IsEnabledMessageCompanion(Provider<IAnalytics> provider, Provider<Analytics> provider2, Provider<AppCompatActivity> provider3, Provider<PaymentActionsAnalyticsDelegate> provider4) {
        int i = 2 % 2;
        DigitalAccountHomeAnalytics_Factory digitalAccountHomeAnalytics_Factory = new DigitalAccountHomeAnalytics_Factory(provider, provider2, provider3, provider4);
        int i2 = ColorUtilsCompanion + 45;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountHomeAnalytics_Factory;
        }
        throw null;
    }
}
