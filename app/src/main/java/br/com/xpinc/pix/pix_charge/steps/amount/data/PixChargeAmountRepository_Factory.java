package br.com.xpinc.pix.pix_charge.steps.amount.data;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixChargeAmountRepository_Factory implements Factory<PixChargeAmountRepository> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IPixRequestHandler> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixChargeAmountRepository pixChargeAmountRepositoryColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 49;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixChargeAmountRepositoryColorUtilsCompanion;
    }

    private PixChargeAmountRepository_Factory(Provider<IPixRequestHandler> provider) {
        this.FlutterError = provider;
    }

    private PixChargeAmountRepository ColorUtilsCompanion() {
        int i = 2 % 2;
        PixChargeAmountRepository pixChargeAmountRepository = new PixChargeAmountRepository(this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pixChargeAmountRepository;
        }
        throw null;
    }

    public static PixChargeAmountRepository_Factory ColorUtils(Provider<IPixRequestHandler> provider) {
        int i = 2 % 2;
        PixChargeAmountRepository_Factory pixChargeAmountRepository_Factory = new PixChargeAmountRepository_Factory(provider);
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return pixChargeAmountRepository_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
