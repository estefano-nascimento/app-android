package br.com.xpinc.pix.pix_charge.flow.data;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixChargeFlowRepository_Factory implements Factory<PixChargeFlowRepository> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IPixRequestHandler> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixChargeFlowRepository pixChargeFlowRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 75 / 0;
        }
        return pixChargeFlowRepositoryIsEnabledMessageCompanion;
    }

    private PixChargeFlowRepository_Factory(Provider<IPixRequestHandler> provider) {
        this.ColorUtils = provider;
    }

    private PixChargeFlowRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PixChargeFlowRepository pixChargeFlowRepository = new PixChargeFlowRepository(this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return pixChargeFlowRepository;
        }
        throw null;
    }

    public static PixChargeFlowRepository_Factory IsEnabledMessageCompanion(Provider<IPixRequestHandler> provider) {
        int i = 2 % 2;
        PixChargeFlowRepository_Factory pixChargeFlowRepository_Factory = new PixChargeFlowRepository_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pixChargeFlowRepository_Factory;
    }
}
