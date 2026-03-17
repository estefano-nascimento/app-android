package br.com.xpinc.finance.transfer.service.commons.strategy;

import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class InvestmentAccountValidateDateRequestStrategy_Factory implements Factory<InvestmentAccountValidateDateRequestStrategy> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<ITransferenceRequestHandler> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountValidateDateRequestStrategy investmentAccountValidateDateRequestStrategyIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return investmentAccountValidateDateRequestStrategyIsEnabledMessage;
        }
        throw null;
    }

    private InvestmentAccountValidateDateRequestStrategy IsEnabledMessage() {
        int i = 2 % 2;
        InvestmentAccountValidateDateRequestStrategy investmentAccountValidateDateRequestStrategy = new InvestmentAccountValidateDateRequestStrategy(this.ColorUtils.get());
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountValidateDateRequestStrategy;
    }
}
