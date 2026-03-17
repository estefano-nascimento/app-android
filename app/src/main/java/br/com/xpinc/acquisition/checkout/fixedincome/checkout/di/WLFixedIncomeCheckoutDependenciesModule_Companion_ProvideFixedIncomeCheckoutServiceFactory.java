package br.com.xpinc.acquisition.checkout.fixedincome.checkout.di;

import br.com.xpinc.acquisition.checkout.fixedincome.checkout.data.FixedIncomeCheckoutService;
import br.com.xpinc.acquisition.checkout.fixedincome.checkout.di.WLFixedIncomeCheckoutDependenciesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class WLFixedIncomeCheckoutDependenciesModule_Companion_ProvideFixedIncomeCheckoutServiceFactory implements Factory<FixedIncomeCheckoutService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> ColorUtils;
    private final WLFixedIncomeCheckoutDependenciesModule.Companion ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeCheckoutService fixedIncomeCheckoutServiceColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return fixedIncomeCheckoutServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FixedIncomeCheckoutService ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(this.ColorUtilsCompanion, this.ColorUtils.get());
            throw null;
        }
        FixedIncomeCheckoutService fixedIncomeCheckoutServiceFlutterError = FlutterError(this.ColorUtilsCompanion, this.ColorUtils.get());
        int i3 = FlutterError + 117;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 48 / 0;
        }
        return fixedIncomeCheckoutServiceFlutterError;
    }

    private static FixedIncomeCheckoutService FlutterError(WLFixedIncomeCheckoutDependenciesModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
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
