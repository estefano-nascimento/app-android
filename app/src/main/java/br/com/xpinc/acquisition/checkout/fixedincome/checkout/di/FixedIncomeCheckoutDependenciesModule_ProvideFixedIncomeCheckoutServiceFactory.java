package br.com.xpinc.acquisition.checkout.fixedincome.checkout.di;

import br.com.xpinc.acquisition.checkout.fixedincome.checkout.data.FixedIncomeCheckoutService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeCheckoutDependenciesModule_ProvideFixedIncomeCheckoutServiceFactory implements Factory<FixedIncomeCheckoutService> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeCheckoutService fixedIncomeCheckoutServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 71;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeCheckoutServiceColorUtilsCompanion;
    }

    private FixedIncomeCheckoutService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeCheckoutService fixedIncomeCheckoutServiceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessage.get());
        int i4 = FlutterError + 81;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return fixedIncomeCheckoutServiceColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static FixedIncomeCheckoutService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeCheckoutService fixedIncomeCheckoutService = (FixedIncomeCheckoutService) Preconditions.IsEnabledMessage(FixedIncomeCheckoutDependenciesModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 3;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 9 / 0;
        }
        return fixedIncomeCheckoutService;
    }
}
