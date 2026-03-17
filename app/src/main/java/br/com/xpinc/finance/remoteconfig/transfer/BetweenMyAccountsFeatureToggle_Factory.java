package br.com.xpinc.finance.remoteconfig.transfer;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BetweenMyAccountsFeatureToggle_Factory implements Factory<BetweenMyAccountsFeatureToggle> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<FirebaseRemoteConfig> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BetweenMyAccountsFeatureToggle betweenMyAccountsFeatureToggleFlutterError = FlutterError();
        int i4 = ColorUtils + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 81 / 0;
        }
        return betweenMyAccountsFeatureToggleFlutterError;
    }

    private BetweenMyAccountsFeatureToggle_Factory(Provider<FirebaseRemoteConfig> provider) {
        this.FlutterError = provider;
    }

    private BetweenMyAccountsFeatureToggle FlutterError() {
        int i = 2 % 2;
        BetweenMyAccountsFeatureToggle betweenMyAccountsFeatureToggle = new BetweenMyAccountsFeatureToggle(this.FlutterError.get());
        int i2 = IsEnabledMessage + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return betweenMyAccountsFeatureToggle;
    }

    public static BetweenMyAccountsFeatureToggle_Factory ColorUtilsCompanion(Provider<FirebaseRemoteConfig> provider) {
        int i = 2 % 2;
        BetweenMyAccountsFeatureToggle_Factory betweenMyAccountsFeatureToggle_Factory = new BetweenMyAccountsFeatureToggle_Factory(provider);
        int i2 = ColorUtils + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return betweenMyAccountsFeatureToggle_Factory;
    }
}
