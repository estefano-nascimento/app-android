package br.com.xpinc.acquisition.checkout.fixedincome.summary.di;

import br.com.xpinc.acquisition.checkout.fixedincome.summary.data.FixedIncomeSummaryService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeSummaryDependenciesModule_ProvideServiceFactory implements Factory<FixedIncomeSummaryService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        FixedIncomeSummaryService fixedIncomeSummaryServiceFlutterError = FlutterError();
        int i3 = ColorUtils + 61;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return fixedIncomeSummaryServiceFlutterError;
    }

    private FixedIncomeSummaryService FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeSummaryService fixedIncomeSummaryServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
        int i4 = ColorUtils + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeSummaryServiceIsEnabledMessageCompanion;
    }

    private static FixedIncomeSummaryService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeSummaryService fixedIncomeSummaryService = (FixedIncomeSummaryService) Preconditions.IsEnabledMessage(FixedIncomeSummaryDependenciesModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 83;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return fixedIncomeSummaryService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
