package br.com.xpinc.acquisition.checkout.fixedincome.summary.di;

import br.com.xpinc.acquisition.checkout.fixedincome.summary.data.FixedIncomeSummaryService;
import br.com.xpinc.acquisition.checkout.fixedincome.summary.di.FixedIncomeSummaryDependenciesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeSummaryDependenciesModule_Companion_ProvideServiceFactory implements Factory<FixedIncomeSummaryService> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final FixedIncomeSummaryDependenciesModule.Companion ColorUtils;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        FixedIncomeSummaryService fixedIncomeSummaryServiceColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            fixedIncomeSummaryServiceColorUtils = ColorUtils();
            int i3 = 8 / 0;
        } else {
            fixedIncomeSummaryServiceColorUtils = ColorUtils();
        }
        int i4 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeSummaryServiceColorUtils;
    }

    private FixedIncomeSummaryService ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeSummaryService fixedIncomeSummaryServiceColorUtils = ColorUtils(this.ColorUtils, this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 77 / 0;
        }
        return fixedIncomeSummaryServiceColorUtils;
    }

    private static FixedIncomeSummaryService ColorUtils(FixedIncomeSummaryDependenciesModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (FixedIncomeSummaryService) objIsEnabledMessage;
        }
        throw null;
    }
}
