package br.com.xpinc.stock.exchange.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/StockType;", "Lbr/com/xpinc/stock/exchange/domain/model/StockType;", "IsEnabledMessage", "(Lrico/com/br/library/bull/socketsdk/data/model/StockType;)Lbr/com/xpinc/stock/exchange/domain/model/StockType;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockTypeKt {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public static final StockType IsEnabledMessage(rico.com.br.library.bull.socketsdk.data.model.StockType stockType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockType, "");
        String strName = stockType.name();
        Object obj = null;
        switch (strName.hashCode()) {
            case -531603036:
                if (strName.equals("OPTEXEC")) {
                    return StockType.OPTION_EXERCISE;
                }
                break;
            case 2160:
                strName.equals("CS");
                break;
            case 2532:
                if (!(!strName.equals("OS"))) {
                    int i2 = ColorUtilsCompanion + 7;
                    ColorUtils = i2 % 128;
                    if (i2 % 2 == 0) {
                        return StockType.OTHER_STOCKS;
                    }
                    StockType stockType2 = StockType.OTHER_STOCKS;
                    obj.hashCode();
                    throw null;
                }
                break;
            case 2563:
                if (strName.equals("PS")) {
                    int i3 = ColorUtils + 7;
                    ColorUtilsCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        return StockType.PREFERRED_STOCK;
                    }
                    StockType stockType3 = StockType.PREFERRED_STOCK;
                    throw null;
                }
                break;
            case 68983:
                if (strName.equals("ETF")) {
                    int i4 = ColorUtils + 7;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return StockType.EXCHANGE_TRADE_FUND;
                }
                break;
            case 69989:
                if (strName.equals(Quote.FUT)) {
                    int i6 = ColorUtils + 55;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    return StockType.FUTURE;
                }
                break;
            case 72349:
                if (strName.equals("IDX")) {
                    int i8 = ColorUtils + 7;
                    ColorUtilsCompanion = i8 % 128;
                    if (i8 % 2 != 0) {
                        return StockType.INDEX;
                    }
                    int i9 = 15 / 0;
                    return StockType.INDEX;
                }
                break;
            case 78483:
                if (strName.equals("OPT")) {
                    int i10 = ColorUtils + 77;
                    ColorUtilsCompanion = i10 % 128;
                    int i11 = i10 % 2;
                    return StockType.OPTION;
                }
                break;
            case 2020261:
                if (strName.equals("AUCT")) {
                    return StockType.AUCTION;
                }
                break;
            case 2074538:
                if (strName.equals("CORP")) {
                    return StockType.CORP;
                }
                break;
            case 2163853:
                if (strName.equals("FOPT")) {
                    StockType stockType4 = StockType.FUTURE_OPTIONS;
                    int i12 = ColorUtilsCompanion + 111;
                    ColorUtils = i12 % 128;
                    int i13 = i12 % 2;
                    return stockType4;
                }
                break;
            case 2166254:
                if (strName.equals("FRAC")) {
                    return StockType.FRACTIONARY;
                }
                break;
            case 2436527:
                if (!(!strName.equals("OTHR"))) {
                    return StockType.OTHER;
                }
                break;
            case 2551136:
                if (strName.equals("SOPT")) {
                    return StockType.SPOT_OPTIONS;
                }
                break;
            case 2552066:
                if (!(!strName.equals("SPOT"))) {
                    int i14 = ColorUtilsCompanion + 57;
                    ColorUtils = i14 % 128;
                    int i15 = i14 % 2;
                    return StockType.SPOT_MARKET;
                }
                break;
            case 2571372:
                if (strName.equals("TERM")) {
                    int i16 = ColorUtils + 35;
                    ColorUtilsCompanion = i16 % 128;
                    if (i16 % 2 != 0) {
                        return StockType.TERM_LOAN;
                    }
                    StockType stockType5 = StockType.TERM_LOAN;
                    obj.hashCode();
                    throw null;
                }
                break;
            case 65370800:
                if (strName.equals("DTERM")) {
                    int i17 = ColorUtilsCompanion + 37;
                    ColorUtils = i17 % 128;
                    if (i17 % 2 == 0) {
                        return StockType.FORWARD_MARKETS;
                    }
                    StockType stockType6 = StockType.FORWARD_MARKETS;
                    obj.hashCode();
                    throw null;
                }
                break;
        }
        return StockType.COMMON_STOCK;
    }
}
