package br.com.xpinc.finance.remoteconfig.account.investment;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InvestmentAccountFeatureToggle_Factory implements Factory<InvestmentAccountFeatureToggle> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<FirebaseRemoteConfig> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountFeatureToggle investmentAccountFeatureToggleIsEnabledMessage = IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 27 / 0;
        }
        return investmentAccountFeatureToggleIsEnabledMessage;
    }

    private InvestmentAccountFeatureToggle_Factory(Provider<FirebaseRemoteConfig> provider) {
        this.ColorUtils = provider;
    }

    private InvestmentAccountFeatureToggle IsEnabledMessage() {
        int i = 2 % 2;
        InvestmentAccountFeatureToggle investmentAccountFeatureToggle = new InvestmentAccountFeatureToggle(this.ColorUtils.get());
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return investmentAccountFeatureToggle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static InvestmentAccountFeatureToggle_Factory IsEnabledMessage(Provider<FirebaseRemoteConfig> provider) {
        int i = 2 % 2;
        InvestmentAccountFeatureToggle_Factory investmentAccountFeatureToggle_Factory = new InvestmentAccountFeatureToggle_Factory(provider);
        int i2 = FlutterError + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountFeatureToggle_Factory;
    }
}
