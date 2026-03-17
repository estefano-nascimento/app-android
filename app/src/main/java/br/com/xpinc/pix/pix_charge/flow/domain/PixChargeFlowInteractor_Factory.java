package br.com.xpinc.pix.pix_charge.flow.domain;

import br.com.xpinc.pix.pix_charge.flow.data.IPixChargeFlowRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixChargeFlowInteractor_Factory implements Factory<PixChargeFlowInteractor> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IPixChargeFlowRepository> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            throw null;
        }
        PixChargeFlowInteractor pixChargeFlowInteractorIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return pixChargeFlowInteractorIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private PixChargeFlowInteractor_Factory(Provider<IPixChargeFlowRepository> provider) {
        this.FlutterError = provider;
    }

    private PixChargeFlowInteractor IsEnabledMessage() {
        int i = 2 % 2;
        PixChargeFlowInteractor pixChargeFlowInteractor = new PixChargeFlowInteractor(this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixChargeFlowInteractor;
    }

    public static PixChargeFlowInteractor_Factory IsEnabledMessageCompanion(Provider<IPixChargeFlowRepository> provider) {
        int i = 2 % 2;
        PixChargeFlowInteractor_Factory pixChargeFlowInteractor_Factory = new PixChargeFlowInteractor_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 93 / 0;
        }
        return pixChargeFlowInteractor_Factory;
    }
}
