package br.com.xpinc.treasury.checkout.di;

import br.com.xpinc.treasury.checkout.data.TreasuryCheckoutService;
import br.com.xpinc.treasury.checkout.di.TreasuryDependenciesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryDependenciesModule_Companion_ProvideTreasuryCheckoutServiceFactory implements Factory<TreasuryCheckoutService> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final TreasuryDependenciesModule.Companion ColorUtils;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TreasuryCheckoutService treasuryCheckoutServiceColorUtils = ColorUtils();
        if (i3 != 0) {
            int i4 = 73 / 0;
        }
        return treasuryCheckoutServiceColorUtils;
    }

    private TreasuryCheckoutService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessageCompanion.get());
            throw null;
        }
        TreasuryCheckoutService treasuryCheckoutServiceColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessageCompanion.get());
        int i3 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return treasuryCheckoutServiceColorUtilsCompanion;
    }

    private static TreasuryCheckoutService ColorUtilsCompanion(TreasuryDependenciesModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (TreasuryCheckoutService) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
