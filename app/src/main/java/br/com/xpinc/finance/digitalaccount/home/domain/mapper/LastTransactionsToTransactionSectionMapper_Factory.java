package br.com.xpinc.finance.digitalaccount.home.domain.mapper;

import br.com.xpinc.finance.digitalaccount.service.model.LastTransactionsEntryType;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionStatementEntryType;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class LastTransactionsToTransactionSectionMapper_Factory implements Factory<LastTransactionsToTransactionSectionMapper> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<IMapper<LastTransactionsEntryType, TransactionStatementEntryType>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private LastTransactionsToTransactionSectionMapper FlutterError() {
        int i = 2 % 2;
        LastTransactionsToTransactionSectionMapper lastTransactionsToTransactionSectionMapper = new LastTransactionsToTransactionSectionMapper(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return lastTransactionsToTransactionSectionMapper;
    }
}
