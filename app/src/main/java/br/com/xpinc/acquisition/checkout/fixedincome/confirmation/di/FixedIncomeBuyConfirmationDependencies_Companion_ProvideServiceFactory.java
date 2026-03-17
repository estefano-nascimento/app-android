package br.com.xpinc.acquisition.checkout.fixedincome.confirmation.di;

import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.data.FixedIncomeConfirmationService;
import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.di.FixedIncomeBuyConfirmationDependencies;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeBuyConfirmationDependencies_Companion_ProvideServiceFactory implements Factory<FixedIncomeConfirmationService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final FixedIncomeBuyConfirmationDependencies.Companion FlutterError;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        FixedIncomeConfirmationService fixedIncomeConfirmationServiceColorUtils = ColorUtils();
        int i3 = ColorUtils + 13;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return fixedIncomeConfirmationServiceColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private FixedIncomeConfirmationService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(this.FlutterError, this.IsEnabledMessage.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FixedIncomeConfirmationService fixedIncomeConfirmationServiceFlutterError = FlutterError(this.FlutterError, this.IsEnabledMessage.get());
        int i3 = ColorUtils + 119;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return fixedIncomeConfirmationServiceFlutterError;
    }

    private static FixedIncomeConfirmationService FlutterError(FixedIncomeBuyConfirmationDependencies.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeConfirmationService fixedIncomeConfirmationService = (FixedIncomeConfirmationService) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 21;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 29 / 0;
        }
        return fixedIncomeConfirmationService;
    }
}
