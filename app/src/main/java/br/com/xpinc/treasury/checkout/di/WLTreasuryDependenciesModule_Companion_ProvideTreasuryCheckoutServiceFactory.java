package br.com.xpinc.treasury.checkout.di;

import br.com.xpinc.treasury.checkout.data.TreasuryCheckoutService;
import br.com.xpinc.treasury.checkout.di.WLTreasuryDependenciesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class WLTreasuryDependenciesModule_Companion_ProvideTreasuryCheckoutServiceFactory implements Factory<TreasuryCheckoutService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final WLTreasuryDependenciesModule.Companion FlutterError;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TreasuryCheckoutService treasuryCheckoutServiceFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return treasuryCheckoutServiceFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private TreasuryCheckoutService FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TreasuryCheckoutService treasuryCheckoutServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return treasuryCheckoutServiceIsEnabledMessageCompanion;
    }

    private static TreasuryCheckoutService IsEnabledMessageCompanion(WLTreasuryDependenciesModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasuryCheckoutService treasuryCheckoutService = (TreasuryCheckoutService) Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return treasuryCheckoutService;
    }
}
