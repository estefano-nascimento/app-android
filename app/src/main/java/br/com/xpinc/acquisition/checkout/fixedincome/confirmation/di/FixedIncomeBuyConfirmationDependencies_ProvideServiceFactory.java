package br.com.xpinc.acquisition.checkout.fixedincome.confirmation.di;

import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.data.FixedIncomeConfirmationService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeBuyConfirmationDependencies_ProvideServiceFactory implements Factory<FixedIncomeConfirmationService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeConfirmationService fixedIncomeConfirmationServiceColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return fixedIncomeConfirmationServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FixedIncomeConfirmationService ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(this.ColorUtilsCompanion.get());
        }
        int i3 = 2 / 0;
        return IsEnabledMessage(this.ColorUtilsCompanion.get());
    }

    private static FixedIncomeConfirmationService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeConfirmationService fixedIncomeConfirmationService = (FixedIncomeConfirmationService) Preconditions.IsEnabledMessage(FixedIncomeBuyConfirmationDependencies.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 48 / 0;
        }
        return fixedIncomeConfirmationService;
    }
}
