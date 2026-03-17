package br.com.xp.components;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n"}, d2 = {"Lbr/com/xp/components/FilterType;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtilsCompanion", "WakelockPlusApi", "ColorUtils", "WakelockPlusApiCompanion", "IsEnabledMessage", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FilterType {
    private static final /* synthetic */ FilterType[] Messages_gKt;
    private static final /* synthetic */ EnumEntries ToggleMessage;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    public static final FilterType ColorUtilsCompanion = new FilterType("SEPARADOR", 0);
    public static final FilterType WakelockPlusApi = new FilterType("TITLE", 1);
    public static final FilterType ColorUtils = new FilterType("SUB_TITLE", 2);
    public static final FilterType WakelockPlusApiCompanion = new FilterType("TEXT", 3);
    public static final FilterType IsEnabledMessage = new FilterType("MORNINGSTAR", 4);
    public static final FilterType FlutterError = new FilterType("ICON_AND_TEXT", 5);
    public static final FilterType IsEnabledMessageCompanion = new FilterType("RISK", 6);

    private FilterType(String str, int i) {
    }

    static {
        FilterType[] filterTypeArrColorUtilsCompanion = ColorUtilsCompanion();
        Messages_gKt = filterTypeArrColorUtilsCompanion;
        ToggleMessage = EnumEntriesKt.enumEntries(filterTypeArrColorUtilsCompanion);
        int i = WakelockPlusApiCodec + 3;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static FilterType valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FilterType filterType = (FilterType) Enum.valueOf(FilterType.class, str);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return filterType;
        }
        throw null;
    }

    public static FilterType[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FilterType[] filterTypeArr = (FilterType[]) Messages_gKt.clone();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return filterTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ FilterType[] ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        FilterType[] filterTypeArr = {ColorUtilsCompanion, WakelockPlusApi, ColorUtils, WakelockPlusApiCompanion, IsEnabledMessage, FlutterError, IsEnabledMessageCompanion};
        int i5 = i2 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 90 / 0;
        }
        return filterTypeArr;
    }
}
