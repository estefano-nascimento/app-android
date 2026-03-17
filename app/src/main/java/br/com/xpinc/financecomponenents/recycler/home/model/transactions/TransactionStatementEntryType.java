package br.com.xpinc.financecomponenents.recycler.home.model.transactions;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionStatementEntryType;", "", "<init>", "(Ljava/lang/String;I)V", "Credit", "Debit"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransactionStatementEntryType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransactionStatementEntryType[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    public static final TransactionStatementEntryType Credit = new TransactionStatementEntryType("Credit", 0);
    public static final TransactionStatementEntryType Debit = new TransactionStatementEntryType("Debit", 1);
    private static int FlutterError;
    private static int IsEnabledMessage;

    private TransactionStatementEntryType(String str, int i) {
    }

    static {
        TransactionStatementEntryType[] transactionStatementEntryTypeArr$values = $values();
        $VALUES = transactionStatementEntryTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(transactionStatementEntryTypeArr$values);
        int i = FlutterError + 103;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static TransactionStatementEntryType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TransactionStatementEntryType transactionStatementEntryType = (TransactionStatementEntryType) Enum.valueOf(TransactionStatementEntryType.class, str);
        int i4 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return transactionStatementEntryType;
    }

    public static TransactionStatementEntryType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TransactionStatementEntryType[] transactionStatementEntryTypeArr = (TransactionStatementEntryType[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return transactionStatementEntryTypeArr;
    }

    public static EnumEntries<TransactionStatementEntryType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 83;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<TransactionStatementEntryType> enumEntries = $ENTRIES;
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        throw null;
    }

    private static final /* synthetic */ TransactionStatementEntryType[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return new TransactionStatementEntryType[]{Credit, Debit};
        }
        TransactionStatementEntryType[] transactionStatementEntryTypeArr = new TransactionStatementEntryType[4];
        transactionStatementEntryTypeArr[1] = Credit;
        transactionStatementEntryTypeArr[0] = Debit;
        return transactionStatementEntryTypeArr;
    }
}
