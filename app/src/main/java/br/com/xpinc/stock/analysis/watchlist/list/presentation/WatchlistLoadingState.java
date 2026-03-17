package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistLoadingState;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistLoadingState {
    private static int ColorUtilsCompanion = 0;
    private static final /* synthetic */ WatchlistLoadingState[] FlutterError;
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    public static final WatchlistLoadingState IsEnabledMessageCompanion = new WatchlistLoadingState("Show", 0);
    public static final WatchlistLoadingState ColorUtils = new WatchlistLoadingState("Remove", 1);

    private WatchlistLoadingState(String str, int i) {
    }

    static {
        WatchlistLoadingState[] watchlistLoadingStateArrColorUtilsCompanion = ColorUtilsCompanion();
        FlutterError = watchlistLoadingStateArrColorUtilsCompanion;
        IsEnabledMessage = EnumEntriesKt.enumEntries(watchlistLoadingStateArrColorUtilsCompanion);
        int i = WakelockPlusApiCompanion + 1;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static WatchlistLoadingState valueOf(String str) {
        WatchlistLoadingState watchlistLoadingState;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            watchlistLoadingState = (WatchlistLoadingState) Enum.valueOf(WatchlistLoadingState.class, str);
            int i3 = 54 / 0;
        } else {
            watchlistLoadingState = (WatchlistLoadingState) Enum.valueOf(WatchlistLoadingState.class, str);
        }
        int i4 = WakelockPlusApi + 75;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return watchlistLoadingState;
    }

    public static WatchlistLoadingState[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WatchlistLoadingState[] watchlistLoadingStateArr = (WatchlistLoadingState[]) FlutterError.clone();
        int i4 = ColorUtilsCompanion + 57;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return watchlistLoadingStateArr;
    }

    private static final /* synthetic */ WatchlistLoadingState[] ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 73;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        WatchlistLoadingState[] watchlistLoadingStateArr = {IsEnabledMessageCompanion, ColorUtils};
        int i5 = i2 + 55;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return watchlistLoadingStateArr;
    }
}
