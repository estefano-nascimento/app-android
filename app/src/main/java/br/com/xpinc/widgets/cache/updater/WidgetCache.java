package br.com.xpinc.widgets.cache.updater;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/widgets/cache/updater/WidgetCache;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtils", "FlutterError", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WidgetCache {
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static final /* synthetic */ EnumEntries ToggleMessageCompanion;
    private static int WakelockPlusApi = 0;
    private static final /* synthetic */ WidgetCache[] WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    public static final WidgetCache ColorUtils = new WidgetCache("INVESTMENTS_WIDGET", 0);
    public static final WidgetCache FlutterError = new WidgetCache("CARD_WIDGET", 1);
    public static final WidgetCache IsEnabledMessage = new WidgetCache("ACCOUNT_WIDGET", 2);
    public static final WidgetCache IsEnabledMessageCompanion = new WidgetCache("CREDIT_WIDGET", 3);
    public static final WidgetCache ColorUtilsCompanion = new WidgetCache("DIGITALUSA_WIDGET", 4);

    private WidgetCache(String str, int i) {
    }

    static {
        WidgetCache[] widgetCacheArrColorUtils = ColorUtils();
        WakelockPlusApiCompanion = widgetCacheArrColorUtils;
        ToggleMessageCompanion = EnumEntriesKt.enumEntries(widgetCacheArrColorUtils);
        int i = WakelockPlusApiCompanioncodec2 + 15;
        ToggleMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static WidgetCache valueOf(String str) {
        WidgetCache widgetCache;
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            widgetCache = (WidgetCache) Enum.valueOf(WidgetCache.class, str);
            int i3 = 6 / 0;
        } else {
            widgetCache = (WidgetCache) Enum.valueOf(WidgetCache.class, str);
        }
        int i4 = WakelockPlusApi + 119;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 73 / 0;
        }
        return widgetCache;
    }

    public static WidgetCache[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        WidgetCache[] widgetCacheArr = (WidgetCache[]) WakelockPlusApiCompanion.clone();
        int i4 = Messages_gKt + 5;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return widgetCacheArr;
    }

    private static final /* synthetic */ WidgetCache[] ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        WidgetCache[] widgetCacheArr = {ColorUtils, FlutterError, IsEnabledMessage, IsEnabledMessageCompanion, ColorUtilsCompanion};
        int i5 = i3 + 57;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return widgetCacheArr;
        }
        throw null;
    }
}
