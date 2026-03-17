package br.com.xpinc.stock.exchange.domain.model;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/StockStatus;", "", "", "status", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", CoreConstants.Wrapper.Type.CORDOVA, "P", "O", "S", CoreConstants.Wrapper.Type.NONE, CoreConstants.Wrapper.Type.FLUTTER, "E", "D", "B", "Z", "I", CoreConstants.Wrapper.Type.REACT_NATIVE, "G", "H", "K", CoreConstants.Wrapper.Type.UNITY, "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StockStatus[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private final String status;
    public static final StockStatus C = new StockStatus(CoreConstants.Wrapper.Type.CORDOVA, 0, "Preparação");
    public static final StockStatus P = new StockStatus("P", 1, "Pré Abertura");
    public static final StockStatus O = new StockStatus("O", 2, "Abertura");
    public static final StockStatus S = new StockStatus("S", 3, "Negociação");
    public static final StockStatus N = new StockStatus(CoreConstants.Wrapper.Type.NONE, 4, "Intervenção Mercado");
    public static final StockStatus F = new StockStatus(CoreConstants.Wrapper.Type.FLUTTER, 5, "Fim do dia");
    public static final StockStatus E = new StockStatus("E", 6, "Intervenção Promotor");
    public static final StockStatus D = new StockStatus("D", 7, "Pré Fechamento");
    public static final StockStatus B = new StockStatus("B", 8, "Processamento Noturno");
    public static final StockStatus Z = new StockStatus("Z", 9, "Interrompido");
    public static final StockStatus I = new StockStatus("I", 10, "Impedido");
    public static final StockStatus R = new StockStatus(CoreConstants.Wrapper.Type.REACT_NATIVE, 11, "After Market");
    public static final StockStatus G = new StockStatus("G", 12, "Congelado");
    public static final StockStatus H = new StockStatus("H", 13, "Inibído");
    public static final StockStatus K = new StockStatus("K", 14, "Leilão");
    public static final StockStatus U = new StockStatus(CoreConstants.Wrapper.Type.UNITY, 15, "Suspenso");
    public static final StockStatus UNKNOWN = new StockStatus("UNKNOWN", 16, "");

    private StockStatus(String str, int i, String str2) {
        this.status = str2;
    }

    static {
        StockStatus[] stockStatusArr$values = $values();
        $VALUES = stockStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(stockStatusArr$values);
        int i = ColorUtilsCompanion + 35;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockStatus valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockStatus stockStatus = (StockStatus) Enum.valueOf(StockStatus.class, str);
        int i4 = ColorUtils + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
        return stockStatus;
    }

    public static StockStatus[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        StockStatus[] stockStatusArr = (StockStatus[]) $VALUES.clone();
        int i3 = ColorUtils + 123;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return stockStatusArr;
        }
        throw null;
    }

    public final String getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.status;
        if (i3 == 0) {
            int i4 = 70 / 0;
        }
        return str;
    }

    public static EnumEntries<StockStatus> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return $ENTRIES;
        }
        throw null;
    }

    private static final /* synthetic */ StockStatus[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        StockStatus[] stockStatusArr = {C, P, O, S, N, F, E, D, B, Z, I, R, G, H, K, U, UNKNOWN};
        int i5 = i3 + 109;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 67 / 0;
        }
        return stockStatusArr;
    }
}
