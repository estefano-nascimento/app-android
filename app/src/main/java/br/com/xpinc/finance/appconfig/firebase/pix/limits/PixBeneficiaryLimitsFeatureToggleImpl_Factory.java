package br.com.xpinc.finance.appconfig.firebase.pix.limits;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixBeneficiaryLimitsFeatureToggleImpl_Factory implements Factory<PixBeneficiaryLimitsFeatureToggleImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<RemoteConfig> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        PixBeneficiaryLimitsFeatureToggleImpl pixBeneficiaryLimitsFeatureToggleImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 89;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return pixBeneficiaryLimitsFeatureToggleImplIsEnabledMessageCompanion;
        }
        throw null;
    }

    private PixBeneficiaryLimitsFeatureToggleImpl_Factory(Provider<RemoteConfig> provider) {
        this.FlutterError = provider;
    }

    private PixBeneficiaryLimitsFeatureToggleImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PixBeneficiaryLimitsFeatureToggleImpl pixBeneficiaryLimitsFeatureToggleImpl = new PixBeneficiaryLimitsFeatureToggleImpl(this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 90 / 0;
        }
        return pixBeneficiaryLimitsFeatureToggleImpl;
    }

    public static PixBeneficiaryLimitsFeatureToggleImpl_Factory IsEnabledMessageCompanion(Provider<RemoteConfig> provider) {
        int i = 2 % 2;
        PixBeneficiaryLimitsFeatureToggleImpl_Factory pixBeneficiaryLimitsFeatureToggleImpl_Factory = new PixBeneficiaryLimitsFeatureToggleImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pixBeneficiaryLimitsFeatureToggleImpl_Factory;
    }
}
