package br.com.xpinc.finance.digitalaccount.service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/model/DebitCardStatusResponse;", "", "<init>", "(Ljava/lang/String;I)V", "Inactive", "Ineligible", "Active"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DebitCardStatusResponse {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DebitCardStatusResponse[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public static final DebitCardStatusResponse Inactive = new DebitCardStatusResponse("Inactive", 0);
    public static final DebitCardStatusResponse Ineligible = new DebitCardStatusResponse("Ineligible", 1);
    public static final DebitCardStatusResponse Active = new DebitCardStatusResponse("Active", 2);

    private DebitCardStatusResponse(String str, int i) {
    }

    static {
        DebitCardStatusResponse[] debitCardStatusResponseArr$values = $values();
        $VALUES = debitCardStatusResponseArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(debitCardStatusResponseArr$values);
        int i = ColorUtilsCompanion + 7;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static DebitCardStatusResponse valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return (DebitCardStatusResponse) Enum.valueOf(DebitCardStatusResponse.class, str);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DebitCardStatusResponse[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DebitCardStatusResponse[] debitCardStatusResponseArr = (DebitCardStatusResponse[]) $VALUES.clone();
        int i4 = ColorUtils + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return debitCardStatusResponseArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<DebitCardStatusResponse> getEntries() {
        EnumEntries<DebitCardStatusResponse> enumEntries;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 33;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            enumEntries = $ENTRIES;
            int i4 = 95 / 0;
        } else {
            enumEntries = $ENTRIES;
        }
        int i5 = i2 + 73;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        throw null;
    }

    private static final /* synthetic */ DebitCardStatusResponse[] $values() {
        DebitCardStatusResponse[] debitCardStatusResponseArr;
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            debitCardStatusResponseArr = new DebitCardStatusResponse[3];
            debitCardStatusResponseArr[1] = Inactive;
            debitCardStatusResponseArr[1] = Ineligible;
            debitCardStatusResponseArr[3] = Active;
        } else {
            debitCardStatusResponseArr = new DebitCardStatusResponse[]{Inactive, Ineligible, Active};
        }
        int i4 = i3 + 19;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 55 / 0;
        }
        return debitCardStatusResponseArr;
    }
}
