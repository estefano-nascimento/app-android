package br.com.xpinc.stock.analysis.watchlistdetail.domain;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/AnalyticsGraphType;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "ColorUtils", "Ljava/lang/String;", "FlutterError", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AnalyticsGraphType {
    private static final /* synthetic */ AnalyticsGraphType[] FlutterError;
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;
    public static final AnalyticsGraphType IsEnabledMessageCompanion = new AnalyticsGraphType("Line", 0, "Grafico linha");
    public static final AnalyticsGraphType ColorUtilsCompanion = new AnalyticsGraphType("Candle", 1, "Grafico Candle");

    private AnalyticsGraphType(String str, int i, String str2) {
        this.IsEnabledMessageCompanion = str2;
    }

    static {
        AnalyticsGraphType[] analyticsGraphTypeArrColorUtilsCompanion = ColorUtilsCompanion();
        FlutterError = analyticsGraphTypeArrColorUtilsCompanion;
        IsEnabledMessage = EnumEntriesKt.enumEntries(analyticsGraphTypeArrColorUtilsCompanion);
        int i = WakelockPlusApi + 21;
        ToggleMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AnalyticsGraphType valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 35;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (AnalyticsGraphType) Enum.valueOf(AnalyticsGraphType.class, str);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AnalyticsGraphType[] values() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsGraphType[] analyticsGraphTypeArr = (AnalyticsGraphType[]) FlutterError.clone();
        int i4 = ToggleMessage + 25;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsGraphTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion;
        }
        throw null;
    }

    private static final /* synthetic */ AnalyticsGraphType[] ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        AnalyticsGraphType[] analyticsGraphTypeArr = {IsEnabledMessageCompanion, ColorUtilsCompanion};
        int i5 = i3 + 51;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return analyticsGraphTypeArr;
    }
}
