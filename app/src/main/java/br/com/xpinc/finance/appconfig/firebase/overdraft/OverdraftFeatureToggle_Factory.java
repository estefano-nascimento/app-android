package br.com.xpinc.finance.appconfig.firebase.overdraft;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class OverdraftFeatureToggle_Factory implements Factory<OverdraftFeatureToggle> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<RemoteConfig> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        OverdraftFeatureToggle overdraftFeatureToggleIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return overdraftFeatureToggleIsEnabledMessageCompanion;
        }
        throw null;
    }

    private OverdraftFeatureToggle_Factory(Provider<RemoteConfig> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private OverdraftFeatureToggle IsEnabledMessageCompanion() {
        int i = 2 % 2;
        OverdraftFeatureToggle overdraftFeatureToggle = new OverdraftFeatureToggle(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 70 / 0;
        }
        return overdraftFeatureToggle;
    }

    public static OverdraftFeatureToggle_Factory IsEnabledMessageCompanion(Provider<RemoteConfig> provider) {
        int i = 2 % 2;
        OverdraftFeatureToggle_Factory overdraftFeatureToggle_Factory = new OverdraftFeatureToggle_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return overdraftFeatureToggle_Factory;
    }
}
