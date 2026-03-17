package br.com.xpinc.finance.transfer.service.commons.strategy;

import br.com.xpinc.mobile.commons.session.balanceprovider.IBalanceProvider;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AvailableBalanceToTransferRequestStrategy_Factory implements Factory<AvailableBalanceToTransferRequestStrategy> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<IBalanceProvider> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AvailableBalanceToTransferRequestStrategy availableBalanceToTransferRequestStrategyColorUtils = ColorUtils();
        int i4 = ColorUtils + 53;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return availableBalanceToTransferRequestStrategyColorUtils;
        }
        throw null;
    }

    private AvailableBalanceToTransferRequestStrategy_Factory(Provider<IBalanceProvider> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private AvailableBalanceToTransferRequestStrategy ColorUtils() {
        int i = 2 % 2;
        AvailableBalanceToTransferRequestStrategy availableBalanceToTransferRequestStrategy = new AvailableBalanceToTransferRequestStrategy(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return availableBalanceToTransferRequestStrategy;
    }

    public static AvailableBalanceToTransferRequestStrategy_Factory FlutterError(Provider<IBalanceProvider> provider) {
        int i = 2 % 2;
        AvailableBalanceToTransferRequestStrategy_Factory availableBalanceToTransferRequestStrategy_Factory = new AvailableBalanceToTransferRequestStrategy_Factory(provider);
        int i2 = FlutterError + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return availableBalanceToTransferRequestStrategy_Factory;
        }
        throw null;
    }
}
