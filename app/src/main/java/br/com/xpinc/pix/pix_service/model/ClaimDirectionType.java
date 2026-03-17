package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/ClaimDirectionType;", "", "<init>", "(Ljava/lang/String;I)V", "Receiving", "Donating"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ClaimDirectionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ClaimDirectionType[] $VALUES;
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final ClaimDirectionType Receiving = new ClaimDirectionType("Receiving", 0);
    public static final ClaimDirectionType Donating = new ClaimDirectionType("Donating", 1);

    private ClaimDirectionType(String str, int i) {
    }

    static {
        ClaimDirectionType[] claimDirectionTypeArr$values = $values();
        $VALUES = claimDirectionTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(claimDirectionTypeArr$values);
        int i = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static ClaimDirectionType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ClaimDirectionType claimDirectionType = (ClaimDirectionType) Enum.valueOf(ClaimDirectionType.class, str);
        int i4 = ColorUtils + 13;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return claimDirectionType;
        }
        throw null;
    }

    public static ClaimDirectionType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        ClaimDirectionType[] claimDirectionTypeArr = (ClaimDirectionType[]) $VALUES.clone();
        int i3 = FlutterError + 15;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return claimDirectionTypeArr;
        }
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<ClaimDirectionType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return $ENTRIES;
        }
        throw null;
    }

    private static final /* synthetic */ ClaimDirectionType[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ClaimDirectionType[] claimDirectionTypeArr = {Receiving, Donating};
        int i5 = i2 + 99;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return claimDirectionTypeArr;
    }
}
