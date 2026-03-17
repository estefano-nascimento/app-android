package br.com.xpinc.treasury.checkout.di;

import br.com.xpinc.treasury.checkout.data.TreasuryCheckoutService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class WLTreasuryDependenciesModule_ProvideTreasuryCheckoutServiceFactory implements Factory<TreasuryCheckoutService> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TreasuryCheckoutService treasuryCheckoutServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 34 / 0;
        }
        return treasuryCheckoutServiceIsEnabledMessageCompanion;
    }

    private TreasuryCheckoutService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasuryCheckoutService treasuryCheckoutServiceColorUtilsCompanion = ColorUtilsCompanion(this.FlutterError.get());
        int i4 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return treasuryCheckoutServiceColorUtilsCompanion;
    }

    private static TreasuryCheckoutService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TreasuryCheckoutService treasuryCheckoutService = (TreasuryCheckoutService) Preconditions.IsEnabledMessage(WLTreasuryDependenciesModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 1 / 0;
        }
        return treasuryCheckoutService;
    }
}
