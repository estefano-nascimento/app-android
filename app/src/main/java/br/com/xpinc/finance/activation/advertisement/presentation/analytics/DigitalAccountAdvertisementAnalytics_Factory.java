package br.com.xpinc.finance.activation.advertisement.presentation.analytics;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountAdvertisementAnalytics_Factory implements Factory<DigitalAccountAdvertisementAnalytics> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<AppCompatActivity> FlutterError;
    private final Provider<IAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private DigitalAccountAdvertisementAnalytics_Factory(Provider<IAnalytics> provider, Provider<AppCompatActivity> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.FlutterError = provider2;
    }

    private DigitalAccountAdvertisementAnalytics FlutterError() {
        int i = 2 % 2;
        DigitalAccountAdvertisementAnalytics digitalAccountAdvertisementAnalytics = new DigitalAccountAdvertisementAnalytics(this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountAdvertisementAnalytics;
    }

    public static DigitalAccountAdvertisementAnalytics_Factory IsEnabledMessageCompanion(Provider<IAnalytics> provider, Provider<AppCompatActivity> provider2) {
        int i = 2 % 2;
        DigitalAccountAdvertisementAnalytics_Factory digitalAccountAdvertisementAnalytics_Factory = new DigitalAccountAdvertisementAnalytics_Factory(provider, provider2);
        int i2 = ColorUtils + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountAdvertisementAnalytics_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
