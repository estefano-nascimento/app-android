package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/search/presentation/SymbolSearchViewModelState;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtilsCompanion", "FlutterError", "ColorUtils", "IsEnabledMessage", "Messages_gKt", "WakelockPlusApiCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SymbolSearchViewModelState {
    private static int ArtificialStackFrames = 1;
    private static final /* synthetic */ SymbolSearchViewModelState[] ToggleMessage;
    private static int ToggleMessageCompanion = 0;
    private static final /* synthetic */ EnumEntries WakelockPlusApi;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    public static final SymbolSearchViewModelState ColorUtilsCompanion = new SymbolSearchViewModelState("CONNECTING", 0);
    public static final SymbolSearchViewModelState FlutterError = new SymbolSearchViewModelState("CONNECTED", 1);
    public static final SymbolSearchViewModelState ColorUtils = new SymbolSearchViewModelState("DISCONNECTED", 2);
    public static final SymbolSearchViewModelState IsEnabledMessage = new SymbolSearchViewModelState("FOUND_RESULTS", 3);
    public static final SymbolSearchViewModelState Messages_gKt = new SymbolSearchViewModelState("NO_RESULT", 4);
    public static final SymbolSearchViewModelState WakelockPlusApiCompanion = new SymbolSearchViewModelState("SHOW_SELECTED_ITEMS", 5);
    public static final SymbolSearchViewModelState IsEnabledMessageCompanion = new SymbolSearchViewModelState("HIDE_SELECTED_ITEMS", 6);

    private SymbolSearchViewModelState(String str, int i) {
    }

    static {
        SymbolSearchViewModelState[] symbolSearchViewModelStateArrColorUtils = ColorUtils();
        ToggleMessage = symbolSearchViewModelStateArrColorUtils;
        WakelockPlusApi = EnumEntriesKt.enumEntries(symbolSearchViewModelStateArrColorUtils);
        int i = WakelockPlusApiCodec + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    public static SymbolSearchViewModelState valueOf(String str) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SymbolSearchViewModelState symbolSearchViewModelState = (SymbolSearchViewModelState) Enum.valueOf(SymbolSearchViewModelState.class, str);
        int i4 = ArtificialStackFrames + 53;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return symbolSearchViewModelState;
    }

    public static SymbolSearchViewModelState[] values() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return (SymbolSearchViewModelState[]) ToggleMessage.clone();
        }
        int i3 = 93 / 0;
        return (SymbolSearchViewModelState[]) ToggleMessage.clone();
    }

    private static final /* synthetic */ SymbolSearchViewModelState[] ColorUtils() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 111;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        SymbolSearchViewModelState[] symbolSearchViewModelStateArr = {ColorUtilsCompanion, FlutterError, ColorUtils, IsEnabledMessage, Messages_gKt, WakelockPlusApiCompanion, IsEnabledMessageCompanion};
        int i5 = i2 + 103;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return symbolSearchViewModelStateArr;
        }
        throw null;
    }
}
