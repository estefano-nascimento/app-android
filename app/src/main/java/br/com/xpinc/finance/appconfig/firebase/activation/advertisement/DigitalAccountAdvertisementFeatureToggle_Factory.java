package br.com.xpinc.finance.appconfig.firebase.activation.advertisement;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountAdvertisementFeatureToggle_Factory implements Factory<DigitalAccountAdvertisementFeatureToggle> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<RemoteConfig> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountAdvertisementFeatureToggle digitalAccountAdvertisementFeatureToggleColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountAdvertisementFeatureToggleColorUtilsCompanion;
    }

    private DigitalAccountAdvertisementFeatureToggle_Factory(Provider<RemoteConfig> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private DigitalAccountAdvertisementFeatureToggle ColorUtilsCompanion() {
        int i = 2 % 2;
        DigitalAccountAdvertisementFeatureToggle digitalAccountAdvertisementFeatureToggle = new DigitalAccountAdvertisementFeatureToggle(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountAdvertisementFeatureToggle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DigitalAccountAdvertisementFeatureToggle_Factory FlutterError(Provider<RemoteConfig> provider) {
        int i = 2 % 2;
        DigitalAccountAdvertisementFeatureToggle_Factory digitalAccountAdvertisementFeatureToggle_Factory = new DigitalAccountAdvertisementFeatureToggle_Factory(provider);
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountAdvertisementFeatureToggle_Factory;
    }
}
