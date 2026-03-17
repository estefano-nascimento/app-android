package br.com.xpinc.treasury.confirmation.di;

import br.com.xpinc.treasury.confirmation.data.ITreasuryConfirmationService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class WLTreasuryConfirmationDependencies_ProvideServiceFactory implements Factory<ITreasuryConfirmationService> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ITreasuryConfirmationService iTreasuryConfirmationServiceFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
        return iTreasuryConfirmationServiceFlutterError;
    }

    private ITreasuryConfirmationService FlutterError() {
        ITreasuryConfirmationService iTreasuryConfirmationServiceColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            iTreasuryConfirmationServiceColorUtils = ColorUtils(this.ColorUtils.get());
            int i3 = 46 / 0;
        } else {
            iTreasuryConfirmationServiceColorUtils = ColorUtils(this.ColorUtils.get());
        }
        int i4 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iTreasuryConfirmationServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ITreasuryConfirmationService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(WLTreasuryConfirmationDependencies.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        ITreasuryConfirmationService iTreasuryConfirmationService = (ITreasuryConfirmationService) objIsEnabledMessage;
        int i4 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iTreasuryConfirmationService;
        }
        obj.hashCode();
        throw null;
    }
}
