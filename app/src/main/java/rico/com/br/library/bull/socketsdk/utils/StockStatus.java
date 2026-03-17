package rico.com.br.library.bull.socketsdk.utils;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\bj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018"}, d2 = {"Lrico/com/br/library/bull/socketsdk/utils/StockStatus;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "ICustomTabsCallback", "Ljava/lang/String;", "ColorUtils", "FlutterError", "ArtificialStackFrames", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ToggleMessageCompanion", "ColorUtilsCompanion", "IsEnabledMessage", "IsEnabledMessageCompanion", "CoroutineDebuggingKt", "Messages_gKt", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApi", "ToggleMessage", "WakelockPlusApiCompanion", "WakelockPlusApiCompanioncodec2", "_BOUNDARY"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockStatus {
    public static final StockStatus ArtificialStackFrames;
    public static final StockStatus ColorUtils;
    public static final StockStatus ColorUtilsCompanion;
    public static final StockStatus CoroutineDebuggingKt;
    public static final StockStatus FlutterError;
    private static final /* synthetic */ EnumEntries ICustomTabsCallbackDefault;
    public static final StockStatus IsEnabledMessage;
    public static final StockStatus IsEnabledMessageCompanion;
    public static final StockStatus Messages_gKt;
    public static final StockStatus ToggleMessage;
    public static final StockStatus ToggleMessageCompanion;
    public static final StockStatus WakelockPlusApi;
    public static final StockStatus WakelockPlusApiCodec;
    public static final StockStatus WakelockPlusApiCompanion;
    public static final StockStatus WakelockPlusApiCompanionExternalSyntheticLambda0;
    public static final StockStatus WakelockPlusApiCompanionExternalSyntheticLambda1;
    public static final StockStatus WakelockPlusApiCompanioncodec2;
    public static final StockStatus _BOUNDARY;
    private static final /* synthetic */ StockStatus[] _CREATION;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    public final String ColorUtils;

    private StockStatus(String str, int i, String str2) {
        this.ColorUtils = str2;
    }

    static {
        StockStatus stockStatus = new StockStatus(CoreConstants.Wrapper.Type.CORDOVA, 0, "Preparação");
        FlutterError = stockStatus;
        StockStatus stockStatus2 = new StockStatus("P", 1, "Pré Abertura");
        ArtificialStackFrames = stockStatus2;
        StockStatus stockStatus3 = new StockStatus("O", 2, "Abertura");
        WakelockPlusApiCodec = stockStatus3;
        StockStatus stockStatus4 = new StockStatus("S", 3, "Negociação");
        WakelockPlusApiCompanionExternalSyntheticLambda0 = stockStatus4;
        StockStatus stockStatus5 = new StockStatus(CoreConstants.Wrapper.Type.NONE, 4, "Intervenção Mercado");
        ToggleMessageCompanion = stockStatus5;
        StockStatus stockStatus6 = new StockStatus(CoreConstants.Wrapper.Type.FLUTTER, 5, "Fim do dia");
        ColorUtilsCompanion = stockStatus6;
        StockStatus stockStatus7 = new StockStatus("E", 6, "Intervenção Promotor");
        ColorUtils = stockStatus7;
        StockStatus stockStatus8 = new StockStatus("D", 7, "Pré Fechamento");
        IsEnabledMessage = stockStatus8;
        StockStatus stockStatus9 = new StockStatus("B", 8, "Processamento Noturno");
        IsEnabledMessageCompanion = stockStatus9;
        StockStatus stockStatus10 = new StockStatus("Z", 9, "Interrompido");
        CoroutineDebuggingKt = stockStatus10;
        StockStatus stockStatus11 = new StockStatus("I", 10, "Impedido");
        Messages_gKt = stockStatus11;
        StockStatus stockStatus12 = new StockStatus(CoreConstants.Wrapper.Type.REACT_NATIVE, 11, "After Market");
        WakelockPlusApiCompanionExternalSyntheticLambda1 = stockStatus12;
        StockStatus stockStatus13 = new StockStatus("G", 12, "Congelado");
        WakelockPlusApi = stockStatus13;
        StockStatus stockStatus14 = new StockStatus("H", 13, "Inibído");
        ToggleMessage = stockStatus14;
        StockStatus stockStatus15 = new StockStatus("K", 14, "Leilão");
        WakelockPlusApiCompanion = stockStatus15;
        StockStatus stockStatus16 = new StockStatus(CoreConstants.Wrapper.Type.UNITY, 15, "Suspenso");
        WakelockPlusApiCompanioncodec2 = stockStatus16;
        StockStatus stockStatus17 = new StockStatus("UNKNOWN", 16, "");
        _BOUNDARY = stockStatus17;
        StockStatus[] stockStatusArr = {stockStatus, stockStatus2, stockStatus3, stockStatus4, stockStatus5, stockStatus6, stockStatus7, stockStatus8, stockStatus9, stockStatus10, stockStatus11, stockStatus12, stockStatus13, stockStatus14, stockStatus15, stockStatus16, stockStatus17};
        _CREATION = stockStatusArr;
        ICustomTabsCallbackDefault = EnumEntriesKt.enumEntries(stockStatusArr);
    }

    public static StockStatus valueOf(String str) {
        return (StockStatus) Enum.valueOf(StockStatus.class, str);
    }

    public static StockStatus[] values() {
        return (StockStatus[]) _CREATION.clone();
    }
}
