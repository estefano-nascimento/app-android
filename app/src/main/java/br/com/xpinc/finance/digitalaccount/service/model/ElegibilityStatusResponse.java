package br.com.xpinc.finance.digitalaccount.service.model;

import com.samsung.android.sdk.samsungpay.v2.card.Card;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/model/ElegibilityStatusResponse;", "", "<init>", "(Ljava/lang/String;I)V", "OFFER", "REQUESTED", Card.ACTIVE, "DENIED", "CANCELED", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ElegibilityStatusResponse {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ElegibilityStatusResponse[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public static final ElegibilityStatusResponse OFFER = new ElegibilityStatusResponse("OFFER", 0);
    public static final ElegibilityStatusResponse REQUESTED = new ElegibilityStatusResponse("REQUESTED", 1);
    public static final ElegibilityStatusResponse ACTIVE = new ElegibilityStatusResponse(Card.ACTIVE, 2);
    public static final ElegibilityStatusResponse DENIED = new ElegibilityStatusResponse("DENIED", 3);
    public static final ElegibilityStatusResponse CANCELED = new ElegibilityStatusResponse("CANCELED", 4);
    public static final ElegibilityStatusResponse UNKNOWN = new ElegibilityStatusResponse("UNKNOWN", 5);

    private ElegibilityStatusResponse(String str, int i) {
    }

    static {
        ElegibilityStatusResponse[] elegibilityStatusResponseArr$values = $values();
        $VALUES = elegibilityStatusResponseArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(elegibilityStatusResponseArr$values);
        int i = ColorUtilsCompanion + 101;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static ElegibilityStatusResponse valueOf(String str) {
        ElegibilityStatusResponse elegibilityStatusResponse;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            elegibilityStatusResponse = (ElegibilityStatusResponse) Enum.valueOf(ElegibilityStatusResponse.class, str);
            int i3 = 99 / 0;
        } else {
            elegibilityStatusResponse = (ElegibilityStatusResponse) Enum.valueOf(ElegibilityStatusResponse.class, str);
        }
        int i4 = IsEnabledMessage + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return elegibilityStatusResponse;
        }
        throw null;
    }

    public static ElegibilityStatusResponse[] values() {
        ElegibilityStatusResponse[] elegibilityStatusResponseArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            elegibilityStatusResponseArr = (ElegibilityStatusResponse[]) $VALUES.clone();
            int i3 = 61 / 0;
        } else {
            elegibilityStatusResponseArr = (ElegibilityStatusResponse[]) $VALUES.clone();
        }
        int i4 = IsEnabledMessage + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return elegibilityStatusResponseArr;
    }

    public static EnumEntries<ElegibilityStatusResponse> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        EnumEntries<ElegibilityStatusResponse> enumEntries = $ENTRIES;
        int i5 = i3 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ ElegibilityStatusResponse[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 81;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ElegibilityStatusResponse[] elegibilityStatusResponseArr = {OFFER, REQUESTED, ACTIVE, DENIED, CANCELED, UNKNOWN};
        int i5 = i2 + 109;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return elegibilityStatusResponseArr;
        }
        throw null;
    }
}
