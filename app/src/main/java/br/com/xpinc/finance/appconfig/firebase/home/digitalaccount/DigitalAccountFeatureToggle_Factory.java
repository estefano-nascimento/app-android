package br.com.xpinc.finance.appconfig.firebase.home.digitalaccount;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountFeatureToggle_Factory implements Factory<DigitalAccountFeatureToggle> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<RemoteConfig> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private DigitalAccountFeatureToggle_Factory(Provider<RemoteConfig> provider) {
        this.FlutterError = provider;
    }

    private DigitalAccountFeatureToggle IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DigitalAccountFeatureToggle digitalAccountFeatureToggle = new DigitalAccountFeatureToggle(this.FlutterError.get());
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 55 / 0;
        }
        return digitalAccountFeatureToggle;
    }

    public static DigitalAccountFeatureToggle_Factory IsEnabledMessage(Provider<RemoteConfig> provider) {
        int i = 2 % 2;
        DigitalAccountFeatureToggle_Factory digitalAccountFeatureToggle_Factory = new DigitalAccountFeatureToggle_Factory(provider);
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 23 / 0;
        }
        return digitalAccountFeatureToggle_Factory;
    }
}
