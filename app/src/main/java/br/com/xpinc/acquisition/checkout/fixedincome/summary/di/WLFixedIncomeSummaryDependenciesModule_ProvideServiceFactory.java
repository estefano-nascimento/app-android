package br.com.xpinc.acquisition.checkout.fixedincome.summary.di;

import br.com.xpinc.acquisition.checkout.fixedincome.summary.data.FixedIncomeSummaryService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class WLFixedIncomeSummaryDependenciesModule_ProvideServiceFactory implements Factory<FixedIncomeSummaryService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeSummaryService fixedIncomeSummaryServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 99;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return fixedIncomeSummaryServiceIsEnabledMessageCompanion;
        }
        throw null;
    }

    private FixedIncomeSummaryService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.ColorUtilsCompanion.get());
        }
        int i3 = 34 / 0;
        return ColorUtilsCompanion(this.ColorUtilsCompanion.get());
    }

    private static FixedIncomeSummaryService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(WLFixedIncomeSummaryDependenciesModule.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FixedIncomeSummaryService fixedIncomeSummaryService = (FixedIncomeSummaryService) objIsEnabledMessage;
        int i4 = ColorUtils + 21;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeSummaryService;
    }
}
