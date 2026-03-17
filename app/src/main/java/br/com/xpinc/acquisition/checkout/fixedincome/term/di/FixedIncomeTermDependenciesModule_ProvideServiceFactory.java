package br.com.xpinc.acquisition.checkout.fixedincome.term.di;

import br.com.xpinc.acquisition.checkout.fixedincome.term.data.FixedIncomeTermService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeTermDependenciesModule_ProvideServiceFactory implements Factory<FixedIncomeTermService> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        FixedIncomeTermService fixedIncomeTermServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return fixedIncomeTermServiceIsEnabledMessageCompanion;
    }

    private FixedIncomeTermService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(this.ColorUtils.get());
            throw null;
        }
        FixedIncomeTermService fixedIncomeTermServiceIsEnabledMessage = IsEnabledMessage(this.ColorUtils.get());
        int i3 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return fixedIncomeTermServiceIsEnabledMessage;
    }

    private static FixedIncomeTermService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(FixedIncomeTermDependenciesModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (FixedIncomeTermService) objIsEnabledMessage;
        }
        throw null;
    }
}
