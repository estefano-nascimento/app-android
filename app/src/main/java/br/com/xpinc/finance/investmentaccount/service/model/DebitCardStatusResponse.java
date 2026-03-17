package br.com.xpinc.finance.investmentaccount.service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/finance/investmentaccount/service/model/DebitCardStatusResponse;", "", "<init>", "(Ljava/lang/String;I)V", "Inactive", "Ineligible", "Active"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DebitCardStatusResponse {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DebitCardStatusResponse[] $VALUES;
    private static int ColorUtils = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    public static final DebitCardStatusResponse Inactive = new DebitCardStatusResponse("Inactive", 0);
    public static final DebitCardStatusResponse Ineligible = new DebitCardStatusResponse("Ineligible", 1);
    public static final DebitCardStatusResponse Active = new DebitCardStatusResponse("Active", 2);

    private DebitCardStatusResponse(String str, int i) {
    }

    static {
        DebitCardStatusResponse[] debitCardStatusResponseArr$values = $values();
        $VALUES = debitCardStatusResponseArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(debitCardStatusResponseArr$values);
        int i = IsEnabledMessage + 13;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static DebitCardStatusResponse valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (DebitCardStatusResponse) Enum.valueOf(DebitCardStatusResponse.class, str);
        }
        throw null;
    }

    public static DebitCardStatusResponse[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DebitCardStatusResponse[] debitCardStatusResponseArr = (DebitCardStatusResponse[]) $VALUES.clone();
        int i4 = FlutterError + 117;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
        return debitCardStatusResponseArr;
    }

    public static EnumEntries<DebitCardStatusResponse> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 79;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        EnumEntries<DebitCardStatusResponse> enumEntries = $ENTRIES;
        int i4 = i2 + 89;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ DebitCardStatusResponse[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return new DebitCardStatusResponse[]{Inactive, Ineligible, Active};
        }
        DebitCardStatusResponse[] debitCardStatusResponseArr = new DebitCardStatusResponse[3];
        debitCardStatusResponseArr[1] = Inactive;
        debitCardStatusResponseArr[1] = Ineligible;
        debitCardStatusResponseArr[2] = Active;
        return debitCardStatusResponseArr;
    }
}
