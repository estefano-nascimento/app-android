package br.com.xpinc.finance.digitalaccount.service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsEntryType;", "", "<init>", "(Ljava/lang/String;I)V", "Credit", "Debit"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LastTransactionsEntryType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LastTransactionsEntryType[] $VALUES;
    private static int ColorUtilsCompanion = 0;
    public static final LastTransactionsEntryType Credit = new LastTransactionsEntryType("Credit", 0);
    public static final LastTransactionsEntryType Debit = new LastTransactionsEntryType("Debit", 1);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    private LastTransactionsEntryType(String str, int i) {
    }

    static {
        LastTransactionsEntryType[] lastTransactionsEntryTypeArr$values = $values();
        $VALUES = lastTransactionsEntryTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(lastTransactionsEntryTypeArr$values);
        int i = ColorUtilsCompanion + 111;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static LastTransactionsEntryType valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LastTransactionsEntryType lastTransactionsEntryType = (LastTransactionsEntryType) Enum.valueOf(LastTransactionsEntryType.class, str);
        int i4 = IsEnabledMessageCompanion + 35;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
        return lastTransactionsEntryType;
    }

    public static LastTransactionsEntryType[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LastTransactionsEntryType[] lastTransactionsEntryTypeArr = (LastTransactionsEntryType[]) $VALUES.clone();
        int i3 = IsEnabledMessageCompanion + 69;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return lastTransactionsEntryTypeArr;
    }

    public static EnumEntries<LastTransactionsEntryType> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<LastTransactionsEntryType> enumEntries = $ENTRIES;
        int i5 = i2 + 27;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ LastTransactionsEntryType[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return new LastTransactionsEntryType[]{Credit, Debit};
        }
        LastTransactionsEntryType[] lastTransactionsEntryTypeArr = new LastTransactionsEntryType[3];
        lastTransactionsEntryTypeArr[1] = Credit;
        lastTransactionsEntryTypeArr[0] = Debit;
        return lastTransactionsEntryTypeArr;
    }
}
