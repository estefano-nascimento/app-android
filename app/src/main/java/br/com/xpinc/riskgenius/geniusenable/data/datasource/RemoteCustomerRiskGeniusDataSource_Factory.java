package br.com.xpinc.riskgenius.geniusenable.data.datasource;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.riskgenius.geniusenable.data.service.GeniusValidationService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class RemoteCustomerRiskGeniusDataSource_Factory implements Factory<RemoteCustomerRiskGeniusDataSource> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<RemoteConfig> ColorUtils;
    private final Provider<GeniusValidationService> FlutterError;
    private final Provider<String> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private RemoteCustomerRiskGeniusDataSource ColorUtilsCompanion() {
        int i = 2 % 2;
        RemoteCustomerRiskGeniusDataSource remoteCustomerRiskGeniusDataSource = new RemoteCustomerRiskGeniusDataSource(this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return remoteCustomerRiskGeniusDataSource;
    }
}
