package br.com.xpinc.finance.loading.data.datasource;

import br.com.xpinc.finance.financecomponents.allowlist.transference.ITEDFeatureFlag;
import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class TransferenceFeatureFlagDataSource_Factory implements Factory<TransferenceFeatureFlagDataSource> {
    private static int FlutterError = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<ITEDFeatureFlag> ColorUtils;
    private final Provider<SchedulerFacade> ColorUtilsCompanion;
    private final Provider<ITEDFeatureFlag> IsEnabledMessage;
    private final Provider<ITransferenceRequestHandler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        TransferenceFeatureFlagDataSource transferenceFeatureFlagDataSourceColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = WakelockPlusApi + 67;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 33 / 0;
        }
        return transferenceFeatureFlagDataSourceColorUtilsCompanion;
    }

    private TransferenceFeatureFlagDataSource ColorUtilsCompanion() {
        int i = 2 % 2;
        TransferenceFeatureFlagDataSource transferenceFeatureFlagDataSource = new TransferenceFeatureFlagDataSource(this.ColorUtils.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 37;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return transferenceFeatureFlagDataSource;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
