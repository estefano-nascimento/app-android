package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/ReasonsCancelResponse;", "", "<init>", "(Ljava/lang/String;I)V", "UserRequested", "MayBeDuplicated"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ReasonsCancelResponse {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ReasonsCancelResponse[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;
    public static final ReasonsCancelResponse UserRequested = new ReasonsCancelResponse("UserRequested", 0);
    public static final ReasonsCancelResponse MayBeDuplicated = new ReasonsCancelResponse("MayBeDuplicated", 1);

    private ReasonsCancelResponse(String str, int i) {
    }

    static {
        ReasonsCancelResponse[] reasonsCancelResponseArr$values = $values();
        $VALUES = reasonsCancelResponseArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(reasonsCancelResponseArr$values);
        int i = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 19 / 0;
        }
    }

    public static ReasonsCancelResponse valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ReasonsCancelResponse reasonsCancelResponse = (ReasonsCancelResponse) Enum.valueOf(ReasonsCancelResponse.class, str);
        int i4 = ColorUtils + 117;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return reasonsCancelResponse;
    }

    public static ReasonsCancelResponse[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (ReasonsCancelResponse[]) $VALUES.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<ReasonsCancelResponse> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 3;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<ReasonsCancelResponse> enumEntries = $ENTRIES;
        int i5 = i2 + 11;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 72 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ ReasonsCancelResponse[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        ReasonsCancelResponse[] reasonsCancelResponseArr = new ReasonsCancelResponse[2];
        if (i2 % 2 == 0) {
            reasonsCancelResponseArr[0] = UserRequested;
            reasonsCancelResponseArr[0] = MayBeDuplicated;
        } else {
            reasonsCancelResponseArr[0] = UserRequested;
            reasonsCancelResponseArr[1] = MayBeDuplicated;
        }
        return reasonsCancelResponseArr;
    }
}
