package br.com.xpinc.pix.pix_receipts.base.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/base/domain/model/TransactionType;", "", "<init>", "(Ljava/lang/String;I)V", "Key", "BankAccount", "StaticQRCode", "DynamicQRCode", "Devolution", "Undefined"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransactionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransactionType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    public static final TransactionType Key = new TransactionType("Key", 0);
    public static final TransactionType BankAccount = new TransactionType("BankAccount", 1);
    public static final TransactionType StaticQRCode = new TransactionType("StaticQRCode", 2);
    public static final TransactionType DynamicQRCode = new TransactionType("DynamicQRCode", 3);
    public static final TransactionType Devolution = new TransactionType("Devolution", 4);
    public static final TransactionType Undefined = new TransactionType("Undefined", 5);

    private TransactionType(String str, int i) {
    }

    static {
        TransactionType[] transactionTypeArr$values = $values();
        $VALUES = transactionTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(transactionTypeArr$values);
        int i = FlutterError + 115;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static TransactionType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (TransactionType) Enum.valueOf(TransactionType.class, str);
        }
        int i3 = 15 / 0;
        return (TransactionType) Enum.valueOf(TransactionType.class, str);
    }

    public static TransactionType[] values() {
        TransactionType[] transactionTypeArr;
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            transactionTypeArr = (TransactionType[]) $VALUES.clone();
            int i3 = 41 / 0;
        } else {
            transactionTypeArr = (TransactionType[]) $VALUES.clone();
        }
        int i4 = ColorUtils + 75;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return transactionTypeArr;
    }

    public static EnumEntries<TransactionType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ TransactionType[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        TransactionType[] transactionTypeArr = {Key, BankAccount, StaticQRCode, DynamicQRCode, Devolution, Undefined};
        int i5 = i3 + 13;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return transactionTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
