package br.com.xpinc.finance.digitalaccount.home.domain.mapper;

import br.com.xpinc.finance.digitalaccount.service.model.LastTransactionsEntryType;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionStatementEntryType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/LastTransactionEntryTypeMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsEntryType;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionStatementEntryType;", "<init>", "()V", "p0", "FlutterError", "(Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsEntryType;)Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionStatementEntryType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LastTransactionEntryTypeMapper implements IMapper<LastTransactionsEntryType, TransactionStatementEntryType> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    @Inject
    public LastTransactionEntryTypeMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ TransactionStatementEntryType IsEnabledMessageCompanion(LastTransactionsEntryType lastTransactionsEntryType) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TransactionStatementEntryType transactionStatementEntryTypeFlutterError = FlutterError(lastTransactionsEntryType);
        int i4 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 7 / 0;
        }
        return transactionStatementEntryTypeFlutterError;
    }

    private static TransactionStatementEntryType FlutterError(LastTransactionsEntryType p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        if (i4 == 1) {
            return TransactionStatementEntryType.Credit;
        }
        if (i4 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i5 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return TransactionStatementEntryType.Debit;
        }
        TransactionStatementEntryType transactionStatementEntryType = TransactionStatementEntryType.Debit;
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[LastTransactionsEntryType.values().length];
            try {
                iArr[LastTransactionsEntryType.Credit.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LastTransactionsEntryType.Debit.ordinal()] = 2;
                int i = IsEnabledMessageCompanion + 69;
                ColorUtilsCompanion = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = IsEnabledMessageCompanion + 3;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
    }
}
