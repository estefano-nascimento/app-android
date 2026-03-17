package br.com.xpinc.mobile.commons.session.balanceprovider;

import br.com.xpinc.mobile.commons.session.balanceprovider.data.repository.IBalanceRepository;
import br.com.xpinc.mobile.commons.session.balanceprovider.di.IScheduler;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.mapper.IAccountBalanceMapper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class BalanceProvider_Factory implements Factory<BalanceProvider> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<IAccountBalanceMapper> ColorUtils;
    private final Provider<IScheduler> FlutterError;
    private final Provider<IBalanceRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            obj.hashCode();
            throw null;
        }
        BalanceProvider balanceProviderIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return balanceProviderIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private BalanceProvider_Factory(Provider<IBalanceRepository> provider, Provider<IAccountBalanceMapper> provider2, Provider<IScheduler> provider3) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
        this.FlutterError = provider3;
    }

    private BalanceProvider IsEnabledMessageCompanion() {
        int i = 2 % 2;
        BalanceProvider balanceProvider = new BalanceProvider(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return balanceProvider;
        }
        throw null;
    }

    public static BalanceProvider_Factory IsEnabledMessage(Provider<IBalanceRepository> provider, Provider<IAccountBalanceMapper> provider2, Provider<IScheduler> provider3) {
        int i = 2 % 2;
        BalanceProvider_Factory balanceProvider_Factory = new BalanceProvider_Factory(provider, provider2, provider3);
        int i2 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return balanceProvider_Factory;
        }
        throw null;
    }
}
