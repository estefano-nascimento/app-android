package br.com.xpinc.pix.pix_service.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/ClaimStatusType;", "", "<init>", "(Ljava/lang/String;I)V", "Open", "WaitingResolution", "Confirmed"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ClaimStatusType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ClaimStatusType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Json(name = "OPEN")
    public static final ClaimStatusType Open = new ClaimStatusType("Open", 0);

    @Json(name = "WAITING_RESOLUTION")
    public static final ClaimStatusType WaitingResolution = new ClaimStatusType("WaitingResolution", 1);

    @Json(name = "CONFIRMED")
    public static final ClaimStatusType Confirmed = new ClaimStatusType("Confirmed", 2);

    private ClaimStatusType(String str, int i) {
    }

    static {
        ClaimStatusType[] claimStatusTypeArr$values = $values();
        $VALUES = claimStatusTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(claimStatusTypeArr$values);
        int i = ColorUtils + 93;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static ClaimStatusType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (ClaimStatusType) Enum.valueOf(ClaimStatusType.class, str);
        }
        throw null;
    }

    public static ClaimStatusType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ClaimStatusType[] claimStatusTypeArr = (ClaimStatusType[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return claimStatusTypeArr;
    }

    public static EnumEntries<ClaimStatusType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return $ENTRIES;
        }
        throw null;
    }

    private static final /* synthetic */ ClaimStatusType[] $values() {
        ClaimStatusType[] claimStatusTypeArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 29;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            claimStatusTypeArr = new ClaimStatusType[2];
            claimStatusTypeArr[0] = WaitingResolution;
            claimStatusTypeArr[1] = Open;
            claimStatusTypeArr[3] = Confirmed;
        } else {
            claimStatusTypeArr = new ClaimStatusType[]{Open, WaitingResolution, Confirmed};
        }
        int i4 = i2 + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return claimStatusTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
