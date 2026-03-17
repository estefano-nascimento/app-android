package br.com.xpinc.acquisition.checkout.fixedincome.summary.di;

import br.com.xpinc.acquisition.checkout.fixedincome.summary.data.FixedIncomeSummaryService;
import br.com.xpinc.acquisition.checkout.fixedincome.summary.di.WLFixedIncomeSummaryDependenciesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class WLFixedIncomeSummaryDependenciesModule_Companion_ProvideServiceFactory implements Factory<FixedIncomeSummaryService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final WLFixedIncomeSummaryDependenciesModule.Companion FlutterError;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeSummaryService fixedIncomeSummaryServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 61;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return fixedIncomeSummaryServiceColorUtilsCompanion;
        }
        throw null;
    }

    private FixedIncomeSummaryService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeSummaryService fixedIncomeSummaryServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtilsCompanion + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
        return fixedIncomeSummaryServiceIsEnabledMessageCompanion;
    }

    private static FixedIncomeSummaryService IsEnabledMessageCompanion(WLFixedIncomeSummaryDependenciesModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeSummaryService fixedIncomeSummaryService = (FixedIncomeSummaryService) Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 86 / 0;
        }
        int i5 = ColorUtils + 63;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 55 / 0;
        }
        return fixedIncomeSummaryService;
    }
}
