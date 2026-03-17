package br.com.xp.productoperations.redemption.domain;

import br.com.xp.productoperations.flow.bankSelector.data.IBankSelectorCache;
import br.com.xp.productoperations.redemption.domain.RedemptionFlowContract;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RedemptionFlowInteractor_Factory implements Factory<RedemptionFlowInteractor> {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<RedemptionFlowContract.IRepository> ColorUtils;
    private final Provider<RemoteConfig> ColorUtilsCompanion;
    private final Provider<IBankSelectorCache> FlutterError;
    private final Provider<Moshi> IsEnabledMessage;
    private final Provider<CustomerCache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 33;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RedemptionFlowInteractor_Factory(Provider<RedemptionFlowContract.IRepository> provider, Provider<IBankSelectorCache> provider2, Provider<RemoteConfig> provider3, Provider<Moshi> provider4, Provider<CustomerCache> provider5) {
        this.ColorUtils = provider;
        this.FlutterError = provider2;
        this.ColorUtilsCompanion = provider3;
        this.IsEnabledMessage = provider4;
        this.IsEnabledMessageCompanion = provider5;
    }

    private RedemptionFlowInteractor FlutterError() {
        int i = 2 % 2;
        RedemptionFlowInteractor redemptionFlowInteractor = new RedemptionFlowInteractor(this.ColorUtils.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ToggleMessageCompanion + 75;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return redemptionFlowInteractor;
    }

    public static RedemptionFlowInteractor_Factory ColorUtils(Provider<RedemptionFlowContract.IRepository> provider, Provider<IBankSelectorCache> provider2, Provider<RemoteConfig> provider3, Provider<Moshi> provider4, Provider<CustomerCache> provider5) {
        int i = 2 % 2;
        RedemptionFlowInteractor_Factory redemptionFlowInteractor_Factory = new RedemptionFlowInteractor_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessageCompanion + 13;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return redemptionFlowInteractor_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
