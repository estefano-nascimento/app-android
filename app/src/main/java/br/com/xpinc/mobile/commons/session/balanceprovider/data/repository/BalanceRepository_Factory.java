package br.com.xpinc.mobile.commons.session.balanceprovider.data.repository;

import br.com.xpinc.mobile.commons.session.balanceprovider.data.service.BalanceProviderAPIService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class BalanceRepository_Factory implements Factory<BalanceRepository> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<BalanceProviderAPIService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BalanceRepository balanceRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 21 / 0;
        }
        return balanceRepositoryIsEnabledMessageCompanion;
    }

    private BalanceRepository_Factory(Provider<BalanceProviderAPIService> provider) {
        this.ColorUtils = provider;
    }

    private BalanceRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        BalanceRepository balanceRepository = new BalanceRepository(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return balanceRepository;
    }

    public static BalanceRepository_Factory IsEnabledMessageCompanion(Provider<BalanceProviderAPIService> provider) {
        int i = 2 % 2;
        BalanceRepository_Factory balanceRepository_Factory = new BalanceRepository_Factory(provider);
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return balanceRepository_Factory;
    }
}
