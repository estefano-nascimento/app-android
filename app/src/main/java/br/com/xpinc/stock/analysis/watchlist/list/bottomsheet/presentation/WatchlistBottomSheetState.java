package br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetState;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtilsCompanion", "IsEnabledMessage", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistBottomSheetState {
    private static final /* synthetic */ WatchlistBottomSheetState[] FlutterError;
    private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    public static final WatchlistBottomSheetState ColorUtilsCompanion = new WatchlistBottomSheetState("Success", 0);
    public static final WatchlistBottomSheetState IsEnabledMessage = new WatchlistBottomSheetState("Error", 1);
    public static final WatchlistBottomSheetState ColorUtils = new WatchlistBottomSheetState("Loading", 2);

    private WatchlistBottomSheetState(String str, int i) {
    }

    static {
        WatchlistBottomSheetState[] watchlistBottomSheetStateArrFlutterError = FlutterError();
        FlutterError = watchlistBottomSheetStateArrFlutterError;
        IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(watchlistBottomSheetStateArrFlutterError);
        int i = ToggleMessageCompanion + 51;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static WatchlistBottomSheetState valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 9;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        WatchlistBottomSheetState watchlistBottomSheetState = (WatchlistBottomSheetState) Enum.valueOf(WatchlistBottomSheetState.class, str);
        int i3 = Messages_gKt + 51;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return watchlistBottomSheetState;
    }

    public static WatchlistBottomSheetState[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return (WatchlistBottomSheetState[]) FlutterError.clone();
        }
        throw null;
    }

    private static final /* synthetic */ WatchlistBottomSheetState[] FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 29;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        WatchlistBottomSheetState[] watchlistBottomSheetStateArr = {ColorUtilsCompanion, IsEnabledMessage, ColorUtils};
        int i5 = i2 + 59;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return watchlistBottomSheetStateArr;
        }
        throw null;
    }
}
