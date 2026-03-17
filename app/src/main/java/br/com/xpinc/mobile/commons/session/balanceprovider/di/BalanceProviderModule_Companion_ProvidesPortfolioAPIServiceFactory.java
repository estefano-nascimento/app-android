package br.com.xpinc.mobile.commons.session.balanceprovider.di;

import br.com.xpinc.mobile.commons.session.balanceprovider.data.service.BalanceProviderAPIService;
import br.com.xpinc.mobile.commons.session.balanceprovider.di.BalanceProviderModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class BalanceProviderModule_Companion_ProvidesPortfolioAPIServiceFactory implements Factory<BalanceProviderAPIService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final BalanceProviderModule.Companion FlutterError;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BalanceProviderAPIService balanceProviderAPIServiceIsEnabledMessage = IsEnabledMessage();
        if (i3 != 0) {
            int i4 = 90 / 0;
        }
        return balanceProviderAPIServiceIsEnabledMessage;
    }

    private BalanceProviderAPIService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(this.FlutterError, this.IsEnabledMessage.get());
        }
        IsEnabledMessage(this.FlutterError, this.IsEnabledMessage.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static BalanceProviderAPIService IsEnabledMessage(BalanceProviderModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BalanceProviderAPIService balanceProviderAPIService = (BalanceProviderAPIService) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 83 / 0;
        }
        int i5 = ColorUtils + 23;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return balanceProviderAPIService;
    }
}
