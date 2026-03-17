package br.com.xpinc.treasury.confirmation.di;

import br.com.xpinc.treasury.confirmation.data.ITreasuryConfirmationService;
import br.com.xpinc.treasury.confirmation.di.TreasuryConfirmationDependencies;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryConfirmationDependencies_Companion_ProvideServiceFactory implements Factory<ITreasuryConfirmationService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> ColorUtils;
    private final TreasuryConfirmationDependencies.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private ITreasuryConfirmationService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITreasuryConfirmationService iTreasuryConfirmationServiceColorUtils = ColorUtils(this.IsEnabledMessageCompanion, this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iTreasuryConfirmationServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ITreasuryConfirmationService ColorUtils(TreasuryConfirmationDependencies.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITreasuryConfirmationService iTreasuryConfirmationService = (ITreasuryConfirmationService) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iTreasuryConfirmationService;
    }
}
