package br.com.xpinc.pix.pix_charge.steps.amount.domain;

import br.com.xpinc.pix.pix_charge.steps.amount.data.IPixChargeAmountRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixChargeAmountInteractor_Factory implements Factory<PixChargeAmountInteractor> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IPixChargeAmountRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixChargeAmountInteractor pixChargeAmountInteractorColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 57;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixChargeAmountInteractorColorUtils;
    }

    private PixChargeAmountInteractor_Factory(Provider<IPixChargeAmountRepository> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private PixChargeAmountInteractor ColorUtils() {
        int i = 2 % 2;
        PixChargeAmountInteractor pixChargeAmountInteractor = new PixChargeAmountInteractor(this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pixChargeAmountInteractor;
        }
        throw null;
    }

    public static PixChargeAmountInteractor_Factory FlutterError(Provider<IPixChargeAmountRepository> provider) {
        int i = 2 % 2;
        PixChargeAmountInteractor_Factory pixChargeAmountInteractor_Factory = new PixChargeAmountInteractor_Factory(provider);
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return pixChargeAmountInteractor_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
