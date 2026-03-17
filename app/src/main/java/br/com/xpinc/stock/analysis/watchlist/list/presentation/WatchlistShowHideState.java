package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistShowHideState;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtils", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistShowHideState {
    private static final /* synthetic */ EnumEntries ColorUtilsCompanion;
    private static int FlutterError = 0;
    private static final /* synthetic */ WatchlistShowHideState[] IsEnabledMessage;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    public static final WatchlistShowHideState ColorUtils = new WatchlistShowHideState("Show", 0);
    public static final WatchlistShowHideState IsEnabledMessageCompanion = new WatchlistShowHideState("Hide", 1);

    private WatchlistShowHideState(String str, int i) {
    }

    static {
        WatchlistShowHideState[] watchlistShowHideStateArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        IsEnabledMessage = watchlistShowHideStateArrIsEnabledMessageCompanion;
        ColorUtilsCompanion = EnumEntriesKt.enumEntries(watchlistShowHideStateArrIsEnabledMessageCompanion);
        int i = WakelockPlusApi + 43;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 55 / 0;
        }
    }

    public static WatchlistShowHideState valueOf(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return (WatchlistShowHideState) Enum.valueOf(WatchlistShowHideState.class, str);
        }
        int i3 = 16 / 0;
        return (WatchlistShowHideState) Enum.valueOf(WatchlistShowHideState.class, str);
    }

    public static WatchlistShowHideState[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WatchlistShowHideState[] watchlistShowHideStateArr = (WatchlistShowHideState[]) IsEnabledMessage.clone();
        int i4 = FlutterError + 113;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return watchlistShowHideStateArr;
    }

    private static final /* synthetic */ WatchlistShowHideState[] IsEnabledMessageCompanion() {
        WatchlistShowHideState[] watchlistShowHideStateArr;
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 == 0) {
            watchlistShowHideStateArr = new WatchlistShowHideState[3];
            watchlistShowHideStateArr[0] = ColorUtils;
            watchlistShowHideStateArr[0] = IsEnabledMessageCompanion;
        } else {
            watchlistShowHideStateArr = new WatchlistShowHideState[]{ColorUtils, IsEnabledMessageCompanion};
        }
        int i4 = i3 + 43;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return watchlistShowHideStateArr;
        }
        throw null;
    }
}
