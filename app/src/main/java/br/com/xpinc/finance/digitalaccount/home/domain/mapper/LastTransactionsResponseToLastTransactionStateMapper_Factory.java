package br.com.xpinc.finance.digitalaccount.home.domain.mapper;

import br.com.xpinc.finance.digitalaccount.service.model.LastTransactionsEntryType;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionStatementEntryType;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class LastTransactionsResponseToLastTransactionStateMapper_Factory implements Factory<LastTransactionsResponseToLastTransactionStateMapper> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IMapper<LastTransactionsEntryType, TransactionStatementEntryType>> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        LastTransactionsResponseToLastTransactionStateMapper lastTransactionsResponseToLastTransactionStateMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 18 / 0;
        }
        return lastTransactionsResponseToLastTransactionStateMapperIsEnabledMessageCompanion;
    }

    private LastTransactionsResponseToLastTransactionStateMapper_Factory(Provider<IMapper<LastTransactionsEntryType, TransactionStatementEntryType>> provider) {
        this.IsEnabledMessage = provider;
    }

    private LastTransactionsResponseToLastTransactionStateMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        LastTransactionsResponseToLastTransactionStateMapper lastTransactionsResponseToLastTransactionStateMapper = new LastTransactionsResponseToLastTransactionStateMapper(this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return lastTransactionsResponseToLastTransactionStateMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static LastTransactionsResponseToLastTransactionStateMapper_Factory ColorUtils(Provider<IMapper<LastTransactionsEntryType, TransactionStatementEntryType>> provider) {
        int i = 2 % 2;
        LastTransactionsResponseToLastTransactionStateMapper_Factory lastTransactionsResponseToLastTransactionStateMapper_Factory = new LastTransactionsResponseToLastTransactionStateMapper_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 52 / 0;
        }
        return lastTransactionsResponseToLastTransactionStateMapper_Factory;
    }
}
