package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/OperationStatusResponse;", "", "<init>", "(Ljava/lang/String;I)V", "Created", "NeedClaimOwnership", "NeedClaimPortability", "NeedChangeKey"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OperationStatusResponse {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OperationStatusResponse[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public static final OperationStatusResponse Created = new OperationStatusResponse("Created", 0);
    public static final OperationStatusResponse NeedClaimOwnership = new OperationStatusResponse("NeedClaimOwnership", 1);
    public static final OperationStatusResponse NeedClaimPortability = new OperationStatusResponse("NeedClaimPortability", 2);
    public static final OperationStatusResponse NeedChangeKey = new OperationStatusResponse("NeedChangeKey", 3);

    private OperationStatusResponse(String str, int i) {
    }

    static {
        OperationStatusResponse[] operationStatusResponseArr$values = $values();
        $VALUES = operationStatusResponseArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(operationStatusResponseArr$values);
        int i = IsEnabledMessage + 101;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static OperationStatusResponse valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OperationStatusResponse operationStatusResponse = (OperationStatusResponse) Enum.valueOf(OperationStatusResponse.class, str);
        int i4 = ColorUtilsCompanion + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return operationStatusResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static OperationStatusResponse[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (OperationStatusResponse[]) $VALUES.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<OperationStatusResponse> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        EnumEntries<OperationStatusResponse> enumEntries = $ENTRIES;
        int i5 = i3 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ OperationStatusResponse[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        OperationStatusResponse[] operationStatusResponseArr = {Created, NeedClaimOwnership, NeedClaimPortability, NeedChangeKey};
        int i5 = i3 + 71;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 77 / 0;
        }
        return operationStatusResponseArr;
    }
}
