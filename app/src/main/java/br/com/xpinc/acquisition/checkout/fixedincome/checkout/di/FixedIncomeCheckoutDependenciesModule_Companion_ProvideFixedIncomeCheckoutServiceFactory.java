package br.com.xpinc.acquisition.checkout.fixedincome.checkout.di;

import br.com.xpinc.acquisition.checkout.fixedincome.checkout.data.FixedIncomeCheckoutService;
import br.com.xpinc.acquisition.checkout.fixedincome.checkout.di.FixedIncomeCheckoutDependenciesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeCheckoutDependenciesModule_Companion_ProvideFixedIncomeCheckoutServiceFactory implements Factory<FixedIncomeCheckoutService> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> ColorUtils;
    private final FixedIncomeCheckoutDependenciesModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeCheckoutService fixedIncomeCheckoutServiceFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 111;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
        return fixedIncomeCheckoutServiceFlutterError;
    }

    private FixedIncomeCheckoutService FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(this.FlutterError, this.ColorUtils.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FixedIncomeCheckoutService fixedIncomeCheckoutServiceFlutterError = FlutterError(this.FlutterError, this.ColorUtils.get());
        int i3 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 1 / 0;
        }
        return fixedIncomeCheckoutServiceFlutterError;
    }

    private static FixedIncomeCheckoutService FlutterError(FixedIncomeCheckoutDependenciesModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeCheckoutService fixedIncomeCheckoutService = (FixedIncomeCheckoutService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return fixedIncomeCheckoutService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
