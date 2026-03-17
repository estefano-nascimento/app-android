package br.com.xpinc.acquisition.checkout.fixedincome.confirmation.di;

import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.data.FixedIncomeConfirmationService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class WLFixedIncomeBuyConfirmationDependencies_ProvideServiceFactory implements Factory<FixedIncomeConfirmationService> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeConfirmationService fixedIncomeConfirmationServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return fixedIncomeConfirmationServiceColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FixedIncomeConfirmationService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(this.ColorUtilsCompanion.get());
            throw null;
        }
        FixedIncomeConfirmationService fixedIncomeConfirmationServiceColorUtils = ColorUtils(this.ColorUtilsCompanion.get());
        int i3 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return fixedIncomeConfirmationServiceColorUtils;
    }

    private static FixedIncomeConfirmationService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeConfirmationService fixedIncomeConfirmationService = (FixedIncomeConfirmationService) Preconditions.IsEnabledMessage(WLFixedIncomeBuyConfirmationDependencies.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
        return fixedIncomeConfirmationService;
    }
}
