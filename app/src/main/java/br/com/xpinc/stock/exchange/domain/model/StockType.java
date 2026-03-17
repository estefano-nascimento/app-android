package br.com.xpinc.stock.exchange.domain.model;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0015\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001f\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/StockType;", "", "", "codes", "<init>", "(Ljava/lang/String;I[Ljava/lang/String;)V", "", "[Ljava/lang/String;", "getCodes", "()[Ljava/lang/String;", "Companion", "COMMON_STOCK", "PREFERRED_STOCK", "OTHER_STOCKS", "OPTION", "TERM_LOAN", "FRACTIONARY", "AUCTION", "OPTION_EXERCISE", "FUTURE", "SPOT_MARKET", "SPOT_OPTIONS", "FUTURE_OPTIONS", "FORWARD_MARKETS", "INDEX", "OTHER", "CORP", "EXCHANGE_TRADE_FUND"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StockType[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String[] codes;
    public static final StockType COMMON_STOCK = new StockType("COMMON_STOCK", 0, "CS");
    public static final StockType PREFERRED_STOCK = new StockType("PREFERRED_STOCK", 1, "PS");
    public static final StockType OTHER_STOCKS = new StockType("OTHER_STOCKS", 2, "OS");
    public static final StockType OPTION = new StockType("OPTION", 3, "OPT");
    public static final StockType TERM_LOAN = new StockType("TERM_LOAN", 4, "TERM");
    public static final StockType FRACTIONARY = new StockType("FRACTIONARY", 5, "FRAC");
    public static final StockType AUCTION = new StockType("AUCTION", 6, "AUCT");
    public static final StockType OPTION_EXERCISE = new StockType("OPTION_EXERCISE", 7, "OPTEXEC");
    public static final StockType FUTURE = new StockType("FUTURE", 8, Quote.FUT);
    public static final StockType SPOT_MARKET = new StockType("SPOT_MARKET", 9, "SPOT");
    public static final StockType SPOT_OPTIONS = new StockType("SPOT_OPTIONS", 10, "SOPT");
    public static final StockType FUTURE_OPTIONS = new StockType("FUTURE_OPTIONS", 11, "FOPT");
    public static final StockType FORWARD_MARKETS = new StockType("FORWARD_MARKETS", 12, "DTERM");
    public static final StockType INDEX = new StockType("INDEX", 13, "IDX");
    public static final StockType OTHER = new StockType("OTHER", 14, "OTHR");
    public static final StockType CORP = new StockType("CORP", 15, "CORP");
    public static final StockType EXCHANGE_TRADE_FUND = new StockType("EXCHANGE_TRADE_FUND", 16, "ETF");

    private StockType(String str, int i, String... strArr) {
        this.codes = strArr;
    }

    static {
        StockType[] stockTypeArr$values = $values();
        $VALUES = stockTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(stockTypeArr$values);
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 29;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/StockType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/stock/exchange/domain/model/StockType;", "IsEnabledMessage", "(Ljava/lang/String;)Lbr/com/xpinc/stock/exchange/domain/model/StockType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static StockType IsEnabledMessage(String p0) {
            StockType stockType;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 71;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            StockType[] stockTypeArrValues = StockType.values();
            int length = stockTypeArrValues.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    int i5 = IsEnabledMessage + 71;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    stockType = null;
                    break;
                }
                stockType = stockTypeArrValues[i4];
                if (!(!ArraysKt.contains(stockType.getCodes(), p0))) {
                    int i7 = IsEnabledMessage + 103;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    break;
                }
                i4++;
            }
            if (stockType == null) {
                int i9 = IsEnabledMessage + 11;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                stockType = StockType.COMMON_STOCK;
            }
            int i11 = IsEnabledMessage + 63;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            return stockType;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static StockType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockType stockType = (StockType) Enum.valueOf(StockType.class, str);
        int i4 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockType;
        }
        throw null;
    }

    public static StockType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockType[] stockTypeArr = (StockType[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTypeArr;
    }

    public final String[] getCodes() {
        String[] strArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            strArr = this.codes;
            int i4 = 73 / 0;
        } else {
            strArr = this.codes;
        }
        int i5 = i2 + 103;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return strArr;
    }

    public static EnumEntries<StockType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        EnumEntries<StockType> enumEntries = $ENTRIES;
        int i4 = i2 + 71;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ StockType[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        StockType[] stockTypeArr = {COMMON_STOCK, PREFERRED_STOCK, OTHER_STOCKS, OPTION, TERM_LOAN, FRACTIONARY, AUCTION, OPTION_EXERCISE, FUTURE, SPOT_MARKET, SPOT_OPTIONS, FUTURE_OPTIONS, FORWARD_MARKETS, INDEX, OTHER, CORP, EXCHANGE_TRADE_FUND};
        int i5 = i3 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return stockTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
