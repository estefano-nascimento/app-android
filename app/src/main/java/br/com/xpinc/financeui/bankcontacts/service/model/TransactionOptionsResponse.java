package br.com.xpinc.financeui.bankcontacts.service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/service/model/TransactionOptionsResponse;", "", "<init>", "(Ljava/lang/String;I)V", "XP", "PIX", "TED"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransactionOptionsResponse {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransactionOptionsResponse[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public static final TransactionOptionsResponse XP = new TransactionOptionsResponse("XP", 0);
    public static final TransactionOptionsResponse PIX = new TransactionOptionsResponse("PIX", 1);
    public static final TransactionOptionsResponse TED = new TransactionOptionsResponse("TED", 2);

    private TransactionOptionsResponse(String str, int i) {
    }

    static {
        TransactionOptionsResponse[] transactionOptionsResponseArr$values = $values();
        $VALUES = transactionOptionsResponseArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(transactionOptionsResponseArr$values);
        int i = ColorUtilsCompanion + 53;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static TransactionOptionsResponse valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TransactionOptionsResponse transactionOptionsResponse = (TransactionOptionsResponse) Enum.valueOf(TransactionOptionsResponse.class, str);
        int i4 = FlutterError + 43;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return transactionOptionsResponse;
    }

    public static TransactionOptionsResponse[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TransactionOptionsResponse[] transactionOptionsResponseArr = (TransactionOptionsResponse[]) $VALUES.clone();
        int i4 = FlutterError + 93;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return transactionOptionsResponseArr;
        }
        throw null;
    }

    public static EnumEntries<TransactionOptionsResponse> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        EnumEntries<TransactionOptionsResponse> enumEntries = $ENTRIES;
        int i5 = i3 + 49;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ TransactionOptionsResponse[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        TransactionOptionsResponse[] transactionOptionsResponseArr = {XP, PIX, TED};
        int i5 = i3 + 53;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return transactionOptionsResponseArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
