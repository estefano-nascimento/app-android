package br.com.xpinc.acquisition.checkout.fixedincome.checkout.di;

import br.com.xpinc.acquisition.checkout.fixedincome.checkout.data.FixedIncomeCheckoutService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class WLFixedIncomeCheckoutDependenciesModule_ProvideFixedIncomeCheckoutServiceFactory implements Factory<FixedIncomeCheckoutService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeCheckoutService fixedIncomeCheckoutServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 37;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 24 / 0;
        }
        return fixedIncomeCheckoutServiceColorUtilsCompanion;
    }

    private FixedIncomeCheckoutService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeCheckoutService fixedIncomeCheckoutServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError.get());
        int i4 = ColorUtils + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeCheckoutServiceIsEnabledMessageCompanion;
    }

    private static FixedIncomeCheckoutService IsEnabledMessageCompanion(Retrofit retrofit) {
        FixedIncomeCheckoutService fixedIncomeCheckoutService;
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(WLFixedIncomeCheckoutDependenciesModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            fixedIncomeCheckoutService = (FixedIncomeCheckoutService) objIsEnabledMessage;
            int i4 = 70 / 0;
        } else {
            fixedIncomeCheckoutService = (FixedIncomeCheckoutService) objIsEnabledMessage;
        }
        int i5 = IsEnabledMessageCompanion + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return fixedIncomeCheckoutService;
    }
}
