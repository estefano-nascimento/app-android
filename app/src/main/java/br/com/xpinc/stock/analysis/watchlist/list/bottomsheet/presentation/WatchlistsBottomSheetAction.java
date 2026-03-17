package br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistsBottomSheetAction;", "", "<init>", "(Ljava/lang/String;)V", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistsBottomSheetAction {
    private static final /* synthetic */ WatchlistsBottomSheetAction[] ColorUtils;
    private static int ColorUtilsCompanion = 1;
    public static final WatchlistsBottomSheetAction FlutterError = new WatchlistsBottomSheetAction("CreateNew");
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    private WatchlistsBottomSheetAction(String str) {
    }

    static {
        WatchlistsBottomSheetAction[] watchlistsBottomSheetActionArrColorUtils = ColorUtils();
        ColorUtils = watchlistsBottomSheetActionArrColorUtils;
        IsEnabledMessage = EnumEntriesKt.enumEntries(watchlistsBottomSheetActionArrColorUtils);
        int i = WakelockPlusApi + 23;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public static WatchlistsBottomSheetAction valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        WatchlistsBottomSheetAction watchlistsBottomSheetAction = (WatchlistsBottomSheetAction) Enum.valueOf(WatchlistsBottomSheetAction.class, str);
        int i3 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return watchlistsBottomSheetAction;
        }
        throw null;
    }

    public static WatchlistsBottomSheetAction[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (WatchlistsBottomSheetAction[]) ColorUtils.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ WatchlistsBottomSheetAction[] ColorUtils() {
        WatchlistsBottomSheetAction[] watchlistsBottomSheetActionArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            watchlistsBottomSheetActionArr = new WatchlistsBottomSheetAction[1];
            watchlistsBottomSheetActionArr[1] = FlutterError;
        } else {
            watchlistsBottomSheetActionArr = new WatchlistsBottomSheetAction[]{FlutterError};
        }
        int i4 = i2 + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return watchlistsBottomSheetActionArr;
        }
        throw null;
    }
}
