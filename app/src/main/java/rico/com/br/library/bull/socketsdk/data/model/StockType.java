package rico.com.br.library.bull.socketsdk.data.model;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0015\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001f\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/StockType;", "", "", "codes", "<init>", "(Ljava/lang/String;I[Ljava/lang/String;)V", "", "[Ljava/lang/String;", "getCodes", "()[Ljava/lang/String;", "Companion", "COMMON_STOCK", "PREFERRED_STOCK", "OTHER_STOCKS", "OPTION", "TERM_LOAN", "FRACTIONARY", "AUCTION", "OPTION_EXERCISE", "FUTURE", "SPOT_MARKET", "SPOT_OPTIONS", "FUTURE_OPTIONS", "FORWARD_MARKETS", "INDEX", "OTHER", "CORP", "EXCHANGE_TRADE_FUND"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StockType[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String[] codes;
    public static final StockType COMMON_STOCK = new StockType("COMMON_STOCK", 0, "CS");
    public static final StockType PREFERRED_STOCK = new StockType("PREFERRED_STOCK", 1, "PS");
    public static final StockType OTHER_STOCKS = new StockType("OTHER_STOCKS", 2, "OS");
    public static final StockType OPTION = new StockType("OPTION", 3, "OPT");
    public static final StockType TERM_LOAN = new StockType("TERM_LOAN", 4, "TERM");
    public static final StockType FRACTIONARY = new StockType("FRACTIONARY", 5, "FRAC");
    public static final StockType AUCTION = new StockType("AUCTION", 6, "AUCT");
    public static final StockType OPTION_EXERCISE = new StockType("OPTION_EXERCISE", 7, "OPTEXEC");
    public static final StockType FUTURE = new StockType("FUTURE", 8, br.com.xpinc.stock.exchange.domain.model.Quote.FUT);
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
        INSTANCE = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/StockType$Companion;", "", "<init>", "()V", "", "value", "Lrico/com/br/library/bull/socketsdk/data/model/StockType;", "fromString", "(Ljava/lang/String;)Lrico/com/br/library/bull/socketsdk/data/model/StockType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final StockType fromString(String value) {
            StockType stockType;
            Intrinsics.checkNotNullParameter(value, "");
            StockType[] stockTypeArrValues = StockType.values();
            int length = stockTypeArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    stockType = null;
                    break;
                }
                stockType = stockTypeArrValues[i];
                if (ArraysKt.contains(stockType.getCodes(), value)) {
                    break;
                }
                i++;
            }
            return stockType == null ? StockType.COMMON_STOCK : stockType;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static StockType valueOf(String str) {
        return (StockType) Enum.valueOf(StockType.class, str);
    }

    public static StockType[] values() {
        return (StockType[]) $VALUES.clone();
    }

    public final String[] getCodes() {
        return this.codes;
    }

    public static EnumEntries<StockType> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ StockType[] $values() {
        return new StockType[]{COMMON_STOCK, PREFERRED_STOCK, OTHER_STOCKS, OPTION, TERM_LOAN, FRACTIONARY, AUCTION, OPTION_EXERCISE, FUTURE, SPOT_MARKET, SPOT_OPTIONS, FUTURE_OPTIONS, FORWARD_MARKETS, INDEX, OTHER, CORP, EXCHANGE_TRADE_FUND};
    }
}
