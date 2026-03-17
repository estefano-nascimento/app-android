package br.com.xpinc.acquisition.checkout.fixedincome.confirmation.di;

import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.data.FixedIncomeConfirmationService;
import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.di.WLFixedIncomeBuyConfirmationDependencies;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class WLFixedIncomeBuyConfirmationDependencies_Companion_ProvideServiceFactory implements Factory<FixedIncomeConfirmationService> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final WLFixedIncomeBuyConfirmationDependencies.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FixedIncomeConfirmationService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
        }
        int i3 = 63 / 0;
        return FlutterError(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
    }

    private static FixedIncomeConfirmationService FlutterError(WLFixedIncomeBuyConfirmationDependencies.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeConfirmationService fixedIncomeConfirmationService = (FixedIncomeConfirmationService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 19;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return fixedIncomeConfirmationService;
        }
        throw null;
    }
}
