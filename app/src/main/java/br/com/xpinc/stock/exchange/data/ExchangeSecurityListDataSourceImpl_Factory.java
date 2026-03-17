package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.data.service.ExchangeSecurityListService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class ExchangeSecurityListDataSourceImpl_Factory implements Factory<ExchangeSecurityListDataSourceImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<ExchangeSecurityListService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ExchangeSecurityListDataSourceImpl exchangeSecurityListDataSourceImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return exchangeSecurityListDataSourceImplIsEnabledMessageCompanion;
    }

    private ExchangeSecurityListDataSourceImpl_Factory(Provider<ExchangeSecurityListService> provider) {
        this.IsEnabledMessage = provider;
    }

    private ExchangeSecurityListDataSourceImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ExchangeSecurityListDataSourceImpl exchangeSecurityListDataSourceImpl = new ExchangeSecurityListDataSourceImpl(this.IsEnabledMessage.get());
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return exchangeSecurityListDataSourceImpl;
        }
        throw null;
    }

    public static ExchangeSecurityListDataSourceImpl_Factory FlutterError(Provider<ExchangeSecurityListService> provider) {
        int i = 2 % 2;
        ExchangeSecurityListDataSourceImpl_Factory exchangeSecurityListDataSourceImpl_Factory = new ExchangeSecurityListDataSourceImpl_Factory(provider);
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return exchangeSecurityListDataSourceImpl_Factory;
    }
}
