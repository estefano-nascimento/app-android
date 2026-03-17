package br.com.xpinc.treasury.checkout.di;

import br.com.xpinc.treasury.checkout.data.TreasuryCheckoutService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryDependenciesModule_ProvideTreasuryCheckoutServiceFactory implements Factory<TreasuryCheckoutService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasuryCheckoutService treasuryCheckoutServiceIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 19 / 0;
        }
        return treasuryCheckoutServiceIsEnabledMessage;
    }

    private TreasuryCheckoutService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TreasuryCheckoutService treasuryCheckoutServiceColorUtils = ColorUtils(this.ColorUtils.get());
        int i4 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 11 / 0;
        }
        return treasuryCheckoutServiceColorUtils;
    }

    private static TreasuryCheckoutService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TreasuryCheckoutService treasuryCheckoutService = (TreasuryCheckoutService) Preconditions.IsEnabledMessage(TreasuryDependenciesModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return treasuryCheckoutService;
        }
        throw null;
    }
}
