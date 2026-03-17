package br.com.xpinc.finance.activation.advertisement.presentation.modal;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountAdvertisementBottomSheetAnalytics_Factory implements Factory<DigitalAccountAdvertisementBottomSheetAnalytics> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<IAnalytics> ColorUtilsCompanion;
    private final Provider<AppCompatActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountAdvertisementBottomSheetAnalytics digitalAccountAdvertisementBottomSheetAnalyticsFlutterError = FlutterError();
        int i4 = FlutterError + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return digitalAccountAdvertisementBottomSheetAnalyticsFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private DigitalAccountAdvertisementBottomSheetAnalytics_Factory(Provider<IAnalytics> provider, Provider<AppCompatActivity> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private DigitalAccountAdvertisementBottomSheetAnalytics FlutterError() {
        int i = 2 % 2;
        DigitalAccountAdvertisementBottomSheetAnalytics digitalAccountAdvertisementBottomSheetAnalytics = new DigitalAccountAdvertisementBottomSheetAnalytics(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountAdvertisementBottomSheetAnalytics;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DigitalAccountAdvertisementBottomSheetAnalytics_Factory IsEnabledMessage(Provider<IAnalytics> provider, Provider<AppCompatActivity> provider2) {
        int i = 2 % 2;
        DigitalAccountAdvertisementBottomSheetAnalytics_Factory digitalAccountAdvertisementBottomSheetAnalytics_Factory = new DigitalAccountAdvertisementBottomSheetAnalytics_Factory(provider, provider2);
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountAdvertisementBottomSheetAnalytics_Factory;
    }
}
