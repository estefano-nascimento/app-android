package br.com.xpinc.treasury.confirmation.di;

import br.com.xpinc.treasury.confirmation.data.ITreasuryConfirmationService;
import br.com.xpinc.treasury.confirmation.di.WLTreasuryConfirmationDependencies;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class WLTreasuryConfirmationDependencies_Companion_ProvideServiceFactory implements Factory<ITreasuryConfirmationService> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final WLTreasuryConfirmationDependencies.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITreasuryConfirmationService iTreasuryConfirmationServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iTreasuryConfirmationServiceIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ITreasuryConfirmationService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(this.FlutterError, this.ColorUtilsCompanion.get());
        }
        FlutterError(this.FlutterError, this.ColorUtilsCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ITreasuryConfirmationService FlutterError(WLTreasuryConfirmationDependencies.Companion companion, Retrofit retrofit) {
        ITreasuryConfirmationService iTreasuryConfirmationService;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            iTreasuryConfirmationService = (ITreasuryConfirmationService) objIsEnabledMessage;
            int i4 = 21 / 0;
        } else {
            iTreasuryConfirmationService = (ITreasuryConfirmationService) objIsEnabledMessage;
        }
        int i5 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 95 / 0;
        }
        return iTreasuryConfirmationService;
    }
}
