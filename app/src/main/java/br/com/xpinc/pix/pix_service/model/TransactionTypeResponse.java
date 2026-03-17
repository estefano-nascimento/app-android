package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/TransactionTypeResponse;", "", "<init>", "(Ljava/lang/String;I)V", "Key", "BankAccount", "StaticQRCode", "DynamicQRCode", "Devolution", "Undefined"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransactionTypeResponse {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransactionTypeResponse[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final TransactionTypeResponse Key = new TransactionTypeResponse("Key", 0);
    public static final TransactionTypeResponse BankAccount = new TransactionTypeResponse("BankAccount", 1);
    public static final TransactionTypeResponse StaticQRCode = new TransactionTypeResponse("StaticQRCode", 2);
    public static final TransactionTypeResponse DynamicQRCode = new TransactionTypeResponse("DynamicQRCode", 3);
    public static final TransactionTypeResponse Devolution = new TransactionTypeResponse("Devolution", 4);
    public static final TransactionTypeResponse Undefined = new TransactionTypeResponse("Undefined", 5);

    private TransactionTypeResponse(String str, int i) {
    }

    static {
        TransactionTypeResponse[] transactionTypeResponseArr$values = $values();
        $VALUES = transactionTypeResponseArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(transactionTypeResponseArr$values);
        int i = FlutterError + 29;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static TransactionTypeResponse valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TransactionTypeResponse transactionTypeResponse = (TransactionTypeResponse) Enum.valueOf(TransactionTypeResponse.class, str);
        int i4 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
        return transactionTypeResponse;
    }

    public static TransactionTypeResponse[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TransactionTypeResponse[] transactionTypeResponseArr = (TransactionTypeResponse[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return transactionTypeResponseArr;
        }
        throw null;
    }

    public static EnumEntries<TransactionTypeResponse> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<TransactionTypeResponse> enumEntries = $ENTRIES;
        int i5 = i2 + 29;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ TransactionTypeResponse[] $values() {
        TransactionTypeResponse[] transactionTypeResponseArr;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            transactionTypeResponseArr = new TransactionTypeResponse[64];
            transactionTypeResponseArr[0] = Key;
            transactionTypeResponseArr[1] = BankAccount;
            transactionTypeResponseArr[5] = StaticQRCode;
            transactionTypeResponseArr[4] = DynamicQRCode;
            transactionTypeResponseArr[3] = Devolution;
            transactionTypeResponseArr[2] = Undefined;
        } else {
            transactionTypeResponseArr = new TransactionTypeResponse[]{Key, BankAccount, StaticQRCode, DynamicQRCode, Devolution, Undefined};
        }
        int i4 = i3 + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 14 / 0;
        }
        return transactionTypeResponseArr;
    }
}
