package br.com.xpinc.riskgenius.geniusenable.data;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.riskgenius.geniusenable.data.datasource.CustomerRiskGeniusDataSource;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class RiskGeniusEnabledRepositoryImpl_Factory implements Factory<RiskGeniusEnabledRepositoryImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<RemoteConfig> ColorUtils;
    private final Provider<CustomerRiskGeniusDataSource> ColorUtilsCompanion;
    private final Provider<CustomerRiskGeniusDataSource> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusEnabledRepositoryImpl riskGeniusEnabledRepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return riskGeniusEnabledRepositoryImplIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RiskGeniusEnabledRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RiskGeniusEnabledRepositoryImpl riskGeniusEnabledRepositoryImpl = new RiskGeniusEnabledRepositoryImpl(this.ColorUtils.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return riskGeniusEnabledRepositoryImpl;
        }
        throw null;
    }
}
