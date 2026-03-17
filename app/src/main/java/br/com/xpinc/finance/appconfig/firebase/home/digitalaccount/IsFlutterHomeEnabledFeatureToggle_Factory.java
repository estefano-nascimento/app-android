package br.com.xpinc.finance.appconfig.firebase.home.digitalaccount;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class IsFlutterHomeEnabledFeatureToggle_Factory implements Factory<IsFlutterHomeEnabledFeatureToggle> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<RemoteConfig> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        IsFlutterHomeEnabledFeatureToggle isFlutterHomeEnabledFeatureToggleColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            isFlutterHomeEnabledFeatureToggleColorUtils = ColorUtils();
            int i3 = 79 / 0;
        } else {
            isFlutterHomeEnabledFeatureToggleColorUtils = ColorUtils();
        }
        int i4 = IsEnabledMessage + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return isFlutterHomeEnabledFeatureToggleColorUtils;
        }
        throw null;
    }

    private IsFlutterHomeEnabledFeatureToggle_Factory(Provider<RemoteConfig> provider) {
        this.FlutterError = provider;
    }

    private IsFlutterHomeEnabledFeatureToggle ColorUtils() {
        int i = 2 % 2;
        IsFlutterHomeEnabledFeatureToggle isFlutterHomeEnabledFeatureToggle = new IsFlutterHomeEnabledFeatureToggle(this.FlutterError.get());
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return isFlutterHomeEnabledFeatureToggle;
    }

    public static IsFlutterHomeEnabledFeatureToggle_Factory IsEnabledMessage(Provider<RemoteConfig> provider) {
        int i = 2 % 2;
        IsFlutterHomeEnabledFeatureToggle_Factory isFlutterHomeEnabledFeatureToggle_Factory = new IsFlutterHomeEnabledFeatureToggle_Factory(provider);
        int i2 = IsEnabledMessage + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 36 / 0;
        }
        return isFlutterHomeEnabledFeatureToggle_Factory;
    }
}
