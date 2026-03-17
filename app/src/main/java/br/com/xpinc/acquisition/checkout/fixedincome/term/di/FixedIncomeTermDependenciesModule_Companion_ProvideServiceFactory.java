package br.com.xpinc.acquisition.checkout.fixedincome.term.di;

import br.com.xpinc.acquisition.checkout.fixedincome.term.data.FixedIncomeTermService;
import br.com.xpinc.acquisition.checkout.fixedincome.term.di.FixedIncomeTermDependenciesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeTermDependenciesModule_Companion_ProvideServiceFactory implements Factory<FixedIncomeTermService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtils;
    private final FixedIncomeTermDependenciesModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeTermService fixedIncomeTermServiceFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
        return fixedIncomeTermServiceFlutterError;
    }

    private FixedIncomeTermService FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(this.FlutterError, this.ColorUtils.get());
        }
        int i3 = 33 / 0;
        return ColorUtils(this.FlutterError, this.ColorUtils.get());
    }

    private static FixedIncomeTermService ColorUtils(FixedIncomeTermDependenciesModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FixedIncomeTermService fixedIncomeTermService = (FixedIncomeTermService) objIsEnabledMessage;
        int i4 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 97 / 0;
        }
        return fixedIncomeTermService;
    }
}
