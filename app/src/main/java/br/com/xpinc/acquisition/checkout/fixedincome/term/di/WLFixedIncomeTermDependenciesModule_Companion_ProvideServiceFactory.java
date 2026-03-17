package br.com.xpinc.acquisition.checkout.fixedincome.term.di;

import br.com.xpinc.acquisition.checkout.fixedincome.term.data.FixedIncomeTermService;
import br.com.xpinc.acquisition.checkout.fixedincome.term.di.WLFixedIncomeTermDependenciesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class WLFixedIncomeTermDependenciesModule_Companion_ProvideServiceFactory implements Factory<FixedIncomeTermService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtils;
    private final WLFixedIncomeTermDependenciesModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private FixedIncomeTermService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(this.IsEnabledMessage, this.ColorUtils.get());
        }
        IsEnabledMessageCompanion(this.IsEnabledMessage, this.ColorUtils.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static FixedIncomeTermService IsEnabledMessageCompanion(WLFixedIncomeTermDependenciesModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeTermService fixedIncomeTermService = (FixedIncomeTermService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeTermService;
    }
}
