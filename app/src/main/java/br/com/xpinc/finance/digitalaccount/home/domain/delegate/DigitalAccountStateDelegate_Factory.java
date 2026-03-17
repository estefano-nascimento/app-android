package br.com.xpinc.finance.digitalaccount.home.domain.delegate;

import br.com.xpinc.finance.digitalaccount.home.data.repository.IDigitalAccountHomeRepository;
import br.com.xpinc.finance.digitalaccount.service.model.LastTransactionsResponse;
import br.com.xpinc.financecomponenents.patterns.ResponseToStateMapper;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.LastTransactionsState;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountStateDelegate_Factory implements Factory<DigitalAccountStateDelegate> {
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private final Provider<SchedulerFacade> ColorUtils;
    private final Provider<IDigitalAccountHomeRepository> ColorUtilsCompanion;
    private final Provider<CustomerCache> FlutterError;
    private final Provider<ResponseToStateMapper<LastTransactionsResponse, LastTransactionsState>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountStateDelegate digitalAccountStateDelegateIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = Messages_gKt + 37;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 13 / 0;
        }
        return digitalAccountStateDelegateIsEnabledMessageCompanion;
    }

    private DigitalAccountStateDelegate_Factory(Provider<IDigitalAccountHomeRepository> provider, Provider<CustomerCache> provider2, Provider<SchedulerFacade> provider3, Provider<ResponseToStateMapper<LastTransactionsResponse, LastTransactionsState>> provider4) {
        this.ColorUtilsCompanion = provider;
        this.FlutterError = provider2;
        this.ColorUtils = provider3;
        this.IsEnabledMessageCompanion = provider4;
    }

    private DigitalAccountStateDelegate IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DigitalAccountStateDelegate digitalAccountStateDelegate = new DigitalAccountStateDelegate(this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountStateDelegate;
    }

    public static DigitalAccountStateDelegate_Factory FlutterError(Provider<IDigitalAccountHomeRepository> provider, Provider<CustomerCache> provider2, Provider<SchedulerFacade> provider3, Provider<ResponseToStateMapper<LastTransactionsResponse, LastTransactionsState>> provider4) {
        int i = 2 % 2;
        DigitalAccountStateDelegate_Factory digitalAccountStateDelegate_Factory = new DigitalAccountStateDelegate_Factory(provider, provider2, provider3, provider4);
        int i2 = IsEnabledMessage + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountStateDelegate_Factory;
    }
}
