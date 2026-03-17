package br.com.xpinc.finance.appconfig.firebase.pix.limits;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class PixLimitsFeatureFlagDataSourceImp_Factory implements Factory<PixLimitsFeatureFlagDataSourceImp> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<RemoteConfig> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixLimitsFeatureFlagDataSourceImp pixLimitsFeatureFlagDataSourceImpIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return pixLimitsFeatureFlagDataSourceImpIsEnabledMessage;
        }
        throw null;
    }

    private PixLimitsFeatureFlagDataSourceImp IsEnabledMessage() {
        int i = 2 % 2;
        PixLimitsFeatureFlagDataSourceImp pixLimitsFeatureFlagDataSourceImp = new PixLimitsFeatureFlagDataSourceImp(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixLimitsFeatureFlagDataSourceImp;
    }
}
