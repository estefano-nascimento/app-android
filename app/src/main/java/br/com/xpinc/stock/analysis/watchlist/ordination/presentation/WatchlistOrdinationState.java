package br.com.xpinc.stock.analysis.watchlist.ordination.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/WatchlistOrdinationState;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtilsCompanion", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistOrdinationState {
    private static final /* synthetic */ EnumEntries FlutterError;
    private static final /* synthetic */ WatchlistOrdinationState[] Messages_gKt;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    public static final WatchlistOrdinationState ColorUtilsCompanion = new WatchlistOrdinationState("SUCCESS", 0);
    public static final WatchlistOrdinationState IsEnabledMessage = new WatchlistOrdinationState("ERROR", 1);
    public static final WatchlistOrdinationState IsEnabledMessageCompanion = new WatchlistOrdinationState("SHOW_DIALOG", 2);
    public static final WatchlistOrdinationState ColorUtils = new WatchlistOrdinationState("FINISH", 3);

    private WatchlistOrdinationState(String str, int i) {
    }

    static {
        WatchlistOrdinationState[] watchlistOrdinationStateArrColorUtils = ColorUtils();
        Messages_gKt = watchlistOrdinationStateArrColorUtils;
        FlutterError = EnumEntriesKt.enumEntries(watchlistOrdinationStateArrColorUtils);
        int i = WakelockPlusApi + 39;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static WatchlistOrdinationState valueOf(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        WatchlistOrdinationState watchlistOrdinationState = (WatchlistOrdinationState) Enum.valueOf(WatchlistOrdinationState.class, str);
        int i3 = ToggleMessage + 59;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return watchlistOrdinationState;
    }

    public static WatchlistOrdinationState[] values() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        WatchlistOrdinationState[] watchlistOrdinationStateArr = (WatchlistOrdinationState[]) Messages_gKt.clone();
        int i4 = ToggleMessageCompanion + 63;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return watchlistOrdinationStateArr;
    }

    private static final /* synthetic */ WatchlistOrdinationState[] ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        WatchlistOrdinationState[] watchlistOrdinationStateArr = {ColorUtilsCompanion, IsEnabledMessage, IsEnabledMessageCompanion, ColorUtils};
        int i5 = i3 + 59;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return watchlistOrdinationStateArr;
        }
        throw null;
    }
}
