package br.com.xpinc.mobile.soma.cells.somaXpValidationList;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/SomaXpValidationItemType;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpValidationItemType {
    private static final /* synthetic */ SomaXpValidationItemType[] ColorUtilsCompanion;
    private static final /* synthetic */ EnumEntries FlutterError;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private static int WakelockPlusApiCompanion;
    public static final SomaXpValidationItemType IsEnabledMessageCompanion = new SomaXpValidationItemType("ValidItem", 0);
    public static final SomaXpValidationItemType ColorUtils = new SomaXpValidationItemType("InvalidItem", 1);
    public static final SomaXpValidationItemType IsEnabledMessage = new SomaXpValidationItemType("AlertItem", 2);

    private SomaXpValidationItemType(String str, int i) {
    }

    static {
        SomaXpValidationItemType[] somaXpValidationItemTypeArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        ColorUtilsCompanion = somaXpValidationItemTypeArrIsEnabledMessageCompanion;
        FlutterError = EnumEntriesKt.enumEntries(somaXpValidationItemTypeArrIsEnabledMessageCompanion);
        int i = WakelockPlusApiCompanion + 91;
        Messages_gKt = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SomaXpValidationItemType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaXpValidationItemType somaXpValidationItemType = (SomaXpValidationItemType) Enum.valueOf(SomaXpValidationItemType.class, str);
        int i4 = ToggleMessage + 53;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return somaXpValidationItemType;
        }
        throw null;
    }

    public static SomaXpValidationItemType[] values() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaXpValidationItemType[] somaXpValidationItemTypeArr = (SomaXpValidationItemType[]) ColorUtilsCompanion.clone();
        int i4 = ToggleMessage + 87;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaXpValidationItemTypeArr;
    }

    private static final /* synthetic */ SomaXpValidationItemType[] IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 113;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        SomaXpValidationItemType[] somaXpValidationItemTypeArr = {IsEnabledMessageCompanion, ColorUtils, IsEnabledMessage};
        int i5 = i2 + 77;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 90 / 0;
        }
        return somaXpValidationItemTypeArr;
    }
}
