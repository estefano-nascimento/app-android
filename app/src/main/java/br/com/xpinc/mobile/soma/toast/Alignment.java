package br.com.xpinc.mobile.soma.toast;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/mobile/soma/toast/Alignment;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Alignment {
    private static final /* synthetic */ EnumEntries ColorUtils;
    private static final /* synthetic */ Alignment[] ColorUtilsCompanion;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    public static final Alignment IsEnabledMessageCompanion = new Alignment("TOP", 0);
    public static final Alignment IsEnabledMessage = new Alignment("CENTER", 1);
    public static final Alignment FlutterError = new Alignment("BOTTOM", 2);

    private Alignment(String str, int i) {
    }

    static {
        Alignment[] alignmentArrColorUtils = ColorUtils();
        ColorUtilsCompanion = alignmentArrColorUtils;
        ColorUtils = EnumEntriesKt.enumEntries(alignmentArrColorUtils);
        int i = ToggleMessage + 121;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static Alignment valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Alignment alignment = (Alignment) Enum.valueOf(Alignment.class, str);
        int i4 = WakelockPlusApiCompanion + 3;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return alignment;
    }

    public static Alignment[] values() {
        Alignment[] alignmentArr;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            alignmentArr = (Alignment[]) ColorUtilsCompanion.clone();
            int i3 = 11 / 0;
        } else {
            alignmentArr = (Alignment[]) ColorUtilsCompanion.clone();
        }
        int i4 = ToggleMessageCompanion + 99;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 61 / 0;
        }
        return alignmentArr;
    }

    private static final /* synthetic */ Alignment[] ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 109;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        Alignment[] alignmentArr = {IsEnabledMessageCompanion, IsEnabledMessage, FlutterError};
        int i5 = i2 + 31;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return alignmentArr;
    }
}
