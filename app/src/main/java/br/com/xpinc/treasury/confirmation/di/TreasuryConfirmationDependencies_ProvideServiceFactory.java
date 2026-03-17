package br.com.xpinc.treasury.confirmation.di;

import br.com.xpinc.treasury.confirmation.data.ITreasuryConfirmationService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryConfirmationDependencies_ProvideServiceFactory implements Factory<ITreasuryConfirmationService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ITreasuryConfirmationService iTreasuryConfirmationServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 117;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iTreasuryConfirmationServiceIsEnabledMessageCompanion;
    }

    private ITreasuryConfirmationService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(this.ColorUtilsCompanion.get());
        }
        int i3 = 30 / 0;
        return ColorUtils(this.ColorUtilsCompanion.get());
    }

    private static ITreasuryConfirmationService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ITreasuryConfirmationService iTreasuryConfirmationService = (ITreasuryConfirmationService) Preconditions.IsEnabledMessage(TreasuryConfirmationDependencies.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return iTreasuryConfirmationService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
