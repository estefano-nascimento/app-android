package br.com.xpinc.finance.transfer.service.commons.strategy;

import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class InvestmentAccountWithdrawalContextRequestStrategy_Factory implements Factory<InvestmentAccountWithdrawalContextRequestStrategy> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<ITransferenceRequestHandler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        InvestmentAccountWithdrawalContextRequestStrategy investmentAccountWithdrawalContextRequestStrategyIsEnabledMessage = IsEnabledMessage();
        int i3 = FlutterError + 45;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return investmentAccountWithdrawalContextRequestStrategyIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private InvestmentAccountWithdrawalContextRequestStrategy IsEnabledMessage() {
        int i = 2 % 2;
        InvestmentAccountWithdrawalContextRequestStrategy investmentAccountWithdrawalContextRequestStrategy = new InvestmentAccountWithdrawalContextRequestStrategy(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountWithdrawalContextRequestStrategy;
    }
}
