package br.com.xpinc.acquisition.checkout.fixedincome.term.di;

import br.com.xpinc.acquisition.checkout.fixedincome.term.data.FixedIncomeTermService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class WLFixedIncomeTermDependenciesModule_ProvideServiceFactory implements Factory<FixedIncomeTermService> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FixedIncomeTermService fixedIncomeTermServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return fixedIncomeTermServiceIsEnabledMessageCompanion;
    }

    private FixedIncomeTermService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(this.IsEnabledMessage.get());
        }
        IsEnabledMessage(this.IsEnabledMessage.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static FixedIncomeTermService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeTermService fixedIncomeTermService = (FixedIncomeTermService) Preconditions.IsEnabledMessage(WLFixedIncomeTermDependenciesModule.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return fixedIncomeTermService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
