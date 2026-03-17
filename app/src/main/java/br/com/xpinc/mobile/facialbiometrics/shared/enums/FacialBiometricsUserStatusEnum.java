package br.com.xpinc.mobile.facialbiometrics.shared.enums;

import com.samsung.android.sdk.samsungpay.v2.card.Card;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "", "", "status", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "PENDING", Card.ACTIVE, "DISAPPROVED", "INACTIVE", "NOT_ELIGIBLE", "ERROR"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometricsUserStatusEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FacialBiometricsUserStatusEnum[] $VALUES;
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String status;

    @Json(name = "PENDING")
    public static final FacialBiometricsUserStatusEnum PENDING = new FacialBiometricsUserStatusEnum("PENDING", 0, "PENDING");

    @Json(name = Card.ACTIVE)
    public static final FacialBiometricsUserStatusEnum ACTIVE = new FacialBiometricsUserStatusEnum(Card.ACTIVE, 1, Card.ACTIVE);

    @Json(name = "DISAPPROVED")
    public static final FacialBiometricsUserStatusEnum DISAPPROVED = new FacialBiometricsUserStatusEnum("DISAPPROVED", 2, "DISAPPROVED");

    @Json(name = "INACTIVE")
    public static final FacialBiometricsUserStatusEnum INACTIVE = new FacialBiometricsUserStatusEnum("INACTIVE", 3, "INACTIVE");

    @Json(name = "NOT_ELIGIBLE")
    public static final FacialBiometricsUserStatusEnum NOT_ELIGIBLE = new FacialBiometricsUserStatusEnum("NOT_ELIGIBLE", 4, "NOT_ELIGIBLE");

    @Json(name = "ERROR")
    public static final FacialBiometricsUserStatusEnum ERROR = new FacialBiometricsUserStatusEnum("ERROR", 5, "ERROR");

    private FacialBiometricsUserStatusEnum(String str, int i, String str2) {
        this.status = str2;
    }

    static {
        FacialBiometricsUserStatusEnum[] facialBiometricsUserStatusEnumArr$values = $values();
        $VALUES = facialBiometricsUserStatusEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(facialBiometricsUserStatusEnumArr$values);
        int i = IsEnabledMessageCompanion + 97;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 93 / 0;
        }
    }

    public static FacialBiometricsUserStatusEnum valueOf(String str) {
        FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            facialBiometricsUserStatusEnum = (FacialBiometricsUserStatusEnum) Enum.valueOf(FacialBiometricsUserStatusEnum.class, str);
            int i3 = 28 / 0;
        } else {
            facialBiometricsUserStatusEnum = (FacialBiometricsUserStatusEnum) Enum.valueOf(FacialBiometricsUserStatusEnum.class, str);
        }
        int i4 = IsEnabledMessage + 85;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsUserStatusEnum;
    }

    public static FacialBiometricsUserStatusEnum[] values() {
        FacialBiometricsUserStatusEnum[] facialBiometricsUserStatusEnumArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            facialBiometricsUserStatusEnumArr = (FacialBiometricsUserStatusEnum[]) $VALUES.clone();
            int i3 = 95 / 0;
        } else {
            facialBiometricsUserStatusEnumArr = (FacialBiometricsUserStatusEnum[]) $VALUES.clone();
        }
        int i4 = FlutterError + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
        return facialBiometricsUserStatusEnumArr;
    }

    public final String getStatus() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.status;
        int i5 = i3 + 39;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static EnumEntries<FacialBiometricsUserStatusEnum> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ FacialBiometricsUserStatusEnum[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        FacialBiometricsUserStatusEnum[] facialBiometricsUserStatusEnumArr = {PENDING, ACTIVE, DISAPPROVED, INACTIVE, NOT_ELIGIBLE, ERROR};
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return facialBiometricsUserStatusEnumArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
