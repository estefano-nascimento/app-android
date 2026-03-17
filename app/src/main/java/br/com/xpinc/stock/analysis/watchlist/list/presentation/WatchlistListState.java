package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistListState;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtils", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistListState {
    private static final /* synthetic */ EnumEntries ColorUtilsCompanion;
    private static int IsEnabledMessage = 0;
    private static final /* synthetic */ WatchlistListState[] IsEnabledMessageCompanion;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    public static final WatchlistListState ColorUtils = new WatchlistListState("Full", 0);
    public static final WatchlistListState FlutterError = new WatchlistListState("Empty", 1);

    private WatchlistListState(String str, int i) {
    }

    static {
        WatchlistListState[] watchlistListStateArrIsEnabledMessage = IsEnabledMessage();
        IsEnabledMessageCompanion = watchlistListStateArrIsEnabledMessage;
        ColorUtilsCompanion = EnumEntriesKt.enumEntries(watchlistListStateArrIsEnabledMessage);
        int i = ToggleMessage + 47;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public static WatchlistListState valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WatchlistListState watchlistListState = (WatchlistListState) Enum.valueOf(WatchlistListState.class, str);
        int i4 = IsEnabledMessage + 109;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return watchlistListState;
    }

    public static WatchlistListState[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        WatchlistListState[] watchlistListStateArr = (WatchlistListState[]) IsEnabledMessageCompanion.clone();
        int i3 = IsEnabledMessage + 9;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return watchlistListStateArr;
    }

    private static final /* synthetic */ WatchlistListState[] IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return new WatchlistListState[]{ColorUtils, FlutterError};
        }
        WatchlistListState[] watchlistListStateArr = new WatchlistListState[5];
        watchlistListStateArr[0] = ColorUtils;
        watchlistListStateArr[0] = FlutterError;
        return watchlistListStateArr;
    }
}
