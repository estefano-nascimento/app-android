package br.com.xpinc.finance.activation.service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/finance/activation/service/model/DigitalAccountWaitListResponse;", "", "<init>", "(Ljava/lang/String;I)V", "ALREADY_IN_WAIT_LIST", "INSERTED_IN_WAIT_LIST", "NOT_IN_WAIT_LIST"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountWaitListResponse {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DigitalAccountWaitListResponse[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public static final DigitalAccountWaitListResponse ALREADY_IN_WAIT_LIST = new DigitalAccountWaitListResponse("ALREADY_IN_WAIT_LIST", 0);
    public static final DigitalAccountWaitListResponse INSERTED_IN_WAIT_LIST = new DigitalAccountWaitListResponse("INSERTED_IN_WAIT_LIST", 1);
    public static final DigitalAccountWaitListResponse NOT_IN_WAIT_LIST = new DigitalAccountWaitListResponse("NOT_IN_WAIT_LIST", 2);

    private DigitalAccountWaitListResponse(String str, int i) {
    }

    static {
        DigitalAccountWaitListResponse[] digitalAccountWaitListResponseArr$values = $values();
        $VALUES = digitalAccountWaitListResponseArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(digitalAccountWaitListResponseArr$values);
        int i = ColorUtils + 31;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static DigitalAccountWaitListResponse valueOf(String str) {
        DigitalAccountWaitListResponse digitalAccountWaitListResponse;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            digitalAccountWaitListResponse = (DigitalAccountWaitListResponse) Enum.valueOf(DigitalAccountWaitListResponse.class, str);
            int i3 = 71 / 0;
        } else {
            digitalAccountWaitListResponse = (DigitalAccountWaitListResponse) Enum.valueOf(DigitalAccountWaitListResponse.class, str);
        }
        int i4 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return digitalAccountWaitListResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DigitalAccountWaitListResponse[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountWaitListResponse[] digitalAccountWaitListResponseArr = (DigitalAccountWaitListResponse[]) $VALUES.clone();
        int i4 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 15 / 0;
        }
        return digitalAccountWaitListResponseArr;
    }

    public static EnumEntries<DigitalAccountWaitListResponse> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        EnumEntries<DigitalAccountWaitListResponse> enumEntries = $ENTRIES;
        int i5 = i3 + 29;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ DigitalAccountWaitListResponse[] $values() {
        DigitalAccountWaitListResponse[] digitalAccountWaitListResponseArr;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            digitalAccountWaitListResponseArr = new DigitalAccountWaitListResponse[3];
            digitalAccountWaitListResponseArr[1] = ALREADY_IN_WAIT_LIST;
            digitalAccountWaitListResponseArr[1] = INSERTED_IN_WAIT_LIST;
            digitalAccountWaitListResponseArr[4] = NOT_IN_WAIT_LIST;
        } else {
            digitalAccountWaitListResponseArr = new DigitalAccountWaitListResponse[]{ALREADY_IN_WAIT_LIST, INSERTED_IN_WAIT_LIST, NOT_IN_WAIT_LIST};
        }
        int i4 = i3 + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return digitalAccountWaitListResponseArr;
        }
        throw null;
    }
}
