package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistFilterLoadingState;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistFilterLoadingState {
    private static final /* synthetic */ EnumEntries ColorUtils;
    private static final /* synthetic */ WatchlistFilterLoadingState[] ColorUtilsCompanion;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    public static final WatchlistFilterLoadingState IsEnabledMessage = new WatchlistFilterLoadingState("Show", 0);
    public static final WatchlistFilterLoadingState FlutterError = new WatchlistFilterLoadingState("Remove", 1);

    private WatchlistFilterLoadingState(String str, int i) {
    }

    static {
        WatchlistFilterLoadingState[] watchlistFilterLoadingStateArrFlutterError = FlutterError();
        ColorUtilsCompanion = watchlistFilterLoadingStateArrFlutterError;
        ColorUtils = EnumEntriesKt.enumEntries(watchlistFilterLoadingStateArrFlutterError);
        int i = WakelockPlusApi + 45;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            int i2 = 34 / 0;
        }
    }

    public static WatchlistFilterLoadingState valueOf(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (WatchlistFilterLoadingState) Enum.valueOf(WatchlistFilterLoadingState.class, str);
        }
        throw null;
    }

    public static WatchlistFilterLoadingState[] values() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WatchlistFilterLoadingState[] watchlistFilterLoadingStateArr = (WatchlistFilterLoadingState[]) ColorUtilsCompanion.clone();
        int i4 = ToggleMessage + 33;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return watchlistFilterLoadingStateArr;
    }

    private static final /* synthetic */ WatchlistFilterLoadingState[] FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        WatchlistFilterLoadingState[] watchlistFilterLoadingStateArr = {IsEnabledMessage, FlutterError};
        int i5 = i3 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 14 / 0;
        }
        return watchlistFilterLoadingStateArr;
    }
}
