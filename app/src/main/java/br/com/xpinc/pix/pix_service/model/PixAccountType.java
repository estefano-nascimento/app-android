package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixAccountType;", "", "<init>", "(Ljava/lang/String;I)V", "CACC", "SLRY", "SVGS", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixAccountType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PixAccountType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final PixAccountType CACC = new PixAccountType("CACC", 0);
    public static final PixAccountType SLRY = new PixAccountType("SLRY", 1);
    public static final PixAccountType SVGS = new PixAccountType("SVGS", 2);
    public static final PixAccountType UNKNOWN = new PixAccountType("UNKNOWN", 3);

    private PixAccountType(String str, int i) {
    }

    static {
        PixAccountType[] pixAccountTypeArr$values = $values();
        $VALUES = pixAccountTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pixAccountTypeArr$values);
        int i = ColorUtilsCompanion + 13;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static PixAccountType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (PixAccountType) Enum.valueOf(PixAccountType.class, str);
        }
        throw null;
    }

    public static PixAccountType[] values() {
        PixAccountType[] pixAccountTypeArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            pixAccountTypeArr = (PixAccountType[]) $VALUES.clone();
            int i3 = 75 / 0;
        } else {
            pixAccountTypeArr = (PixAccountType[]) $VALUES.clone();
        }
        int i4 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return pixAccountTypeArr;
        }
        throw null;
    }

    public static EnumEntries<PixAccountType> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ PixAccountType[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return new PixAccountType[]{CACC, SLRY, SVGS, UNKNOWN};
        }
        PixAccountType[] pixAccountTypeArr = new PixAccountType[3];
        pixAccountTypeArr[0] = SLRY;
        pixAccountTypeArr[1] = CACC;
        pixAccountTypeArr[2] = SVGS;
        pixAccountTypeArr[3] = UNKNOWN;
        return pixAccountTypeArr;
    }
}
