package br.com.xpinc.pix.withdraw.places.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/domain/model/PixPlaceType;", "", "<init>", "(Ljava/lang/String;I)V", "Withdraw", "Change"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixPlaceType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PixPlaceType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    public static final PixPlaceType Withdraw = new PixPlaceType("Withdraw", 0);
    public static final PixPlaceType Change = new PixPlaceType("Change", 1);

    private PixPlaceType(String str, int i) {
    }

    static {
        PixPlaceType[] pixPlaceTypeArr$values = $values();
        $VALUES = pixPlaceTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pixPlaceTypeArr$values);
        int i = FlutterError + 103;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            int i2 = 98 / 0;
        }
    }

    public static PixPlaceType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PixPlaceType pixPlaceType = (PixPlaceType) Enum.valueOf(PixPlaceType.class, str);
        int i4 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return pixPlaceType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PixPlaceType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        PixPlaceType[] pixPlaceTypeArr = (PixPlaceType[]) $VALUES.clone();
        int i3 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 8 / 0;
        }
        return pixPlaceTypeArr;
    }

    public static EnumEntries<PixPlaceType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        EnumEntries<PixPlaceType> enumEntries = $ENTRIES;
        int i5 = i3 + 117;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ PixPlaceType[] $values() {
        PixPlaceType[] pixPlaceTypeArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            pixPlaceTypeArr = new PixPlaceType[2];
            pixPlaceTypeArr[1] = Withdraw;
            pixPlaceTypeArr[1] = Change;
        } else {
            pixPlaceTypeArr = new PixPlaceType[]{Withdraw, Change};
        }
        int i4 = i3 + 91;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 98 / 0;
        }
        return pixPlaceTypeArr;
    }
}
