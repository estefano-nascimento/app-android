package br.com.xpinc.stock.exchange.domain.model;

import android.content.res.Resources;
import br.com.xpinc.stock.exchange.R;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import com.dynatrace.android.agent.Global;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u000e\u0010\u0006\u001a\u00020\u0007*\u0004\u0018\u00010\u0001H\u0000\u001a\n\u0010\b\u001a\u00020\t*\u00020\n\u001a\n\u0010\u000b\u001a\u00020\n*\u00020\t\u001a\u0019\u0010\f\u001a\u00020\u0007*\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0002\u0010\u000f\u001a\u0016\u0010\u0010\u001a\u00020\u0011*\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¨\u0006\u0015"}, d2 = {"getSecurityTypeString", "", "stockType", "Lbr/com/xpinc/stock/exchange/domain/model/StockType;", "resources", "Landroid/content/res/Resources;", "isNotNullOrHifen", "", "toExchange", "Lbr/com/xpinc/stock/exchange/domain/model/Exchange;", "Lrico/com/br/library/bull/socketsdk/data/model/Exchange;", "toExchangeBull", "biggerThen", "", "value", "(Ljava/lang/Double;D)Z", "toQuote", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "Lrico/com/br/library/bull/socketsdk/data/model/Quote;", "sec", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "exchange_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class QuoteKt {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public static final String ColorUtils(StockType stockType, Resources resources) {
        String string;
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(resources, "");
        switch (stockType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[stockType.ordinal()]) {
            case 1:
                String string2 = resources.getString(R.string._CREATION);
                Intrinsics.checkNotNullExpressionValue(string2, "");
                return string2;
            case 2:
                string = resources.getString(R.string.ArtificialStackFrames);
                Intrinsics.checkNotNullExpressionValue(string, "");
                i = FlutterError + 85;
                break;
            case 3:
                String string3 = resources.getString(R.string.WakelockPlusApiCodec);
                Intrinsics.checkNotNullExpressionValue(string3, "");
                return string3;
            case 4:
                String string4 = resources.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
                Intrinsics.checkNotNullExpressionValue(string4, "");
                return string4;
            case 5:
                String string5 = resources.getString(R.string.CoroutineDebuggingKt);
                Intrinsics.checkNotNullExpressionValue(string5, "");
                return string5;
            case 6:
                String string6 = resources.getString(R.string.ToggleMessageCompanion);
                Intrinsics.checkNotNullExpressionValue(string6, "");
                return string6;
            case 7:
                String string7 = resources.getString(R.string.ToggleMessage);
                Intrinsics.checkNotNullExpressionValue(string7, "");
                return string7;
            case 8:
                String string8 = resources.getString(R.string.Messages_gKt);
                Intrinsics.checkNotNullExpressionValue(string8, "");
                return string8;
            case 9:
                String string9 = resources.getString(R.string._BOUNDARY);
                Intrinsics.checkNotNullExpressionValue(string9, "");
                return string9;
            case 10:
                String string10 = resources.getString(R.string.ICustomTabsCallbackDefault);
                Intrinsics.checkNotNullExpressionValue(string10, "");
                return string10;
            case 11:
                String string11 = resources.getString(R.string.WakelockPlusApiCompanioncodec2);
                Intrinsics.checkNotNullExpressionValue(string11, "");
                return string11;
            case 12:
                String string12 = resources.getString(R.string.WakelockPlusApi);
                Intrinsics.checkNotNullExpressionValue(string12, "");
                return string12;
            case 13:
                String string13 = resources.getString(R.string.WakelockPlusApiCompanion);
                Intrinsics.checkNotNullExpressionValue(string13, "");
                return string13;
            case 14:
                string = resources.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1);
                Intrinsics.checkNotNullExpressionValue(string, "");
                i = FlutterError + 95;
                break;
            case 15:
                String string14 = resources.getString(R.string.ColorUtilsCompanion);
                Intrinsics.checkNotNullExpressionValue(string14, "");
                return string14;
            case 16:
                String string15 = resources.getString(R.string.IsEnabledMessage);
                Intrinsics.checkNotNullExpressionValue(string15, "");
                return string15;
            default:
                String string16 = resources.getString(R.string._CREATION);
                Intrinsics.checkNotNullExpressionValue(string16, "");
                return string16;
        }
        ColorUtils = i % 128;
        int i3 = i % 2;
        return string;
    }

    public static final boolean ColorUtils(String str) {
        int i = 2 % 2;
        boolean z = true;
        if (str != null) {
            int i2 = ColorUtils + 37;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            z = !Intrinsics.areEqual(str, Global.HYPHEN);
        }
        int i4 = ColorUtils + 87;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public static final Exchange ColorUtilsCompanion(rico.com.br.library.bull.socketsdk.data.model.Exchange exchange) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(exchange, "");
        int code = exchange.getCode();
        if (code != 0) {
            int i2 = ColorUtils + 87;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return code != 1 ? Exchange.XPBMF : Exchange.XPBSP;
        }
        Exchange exchange2 = Exchange.UNKNOW;
        int i4 = ColorUtils + 57;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return exchange2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean IsEnabledMessageCompanion(java.lang.Double r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.exchange.domain.model.QuoteKt.FlutterError
            int r1 = r1 + 61
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.domain.model.QuoteKt.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L12
            if (r7 == 0) goto L2b
            goto L14
        L12:
            if (r7 == 0) goto L2b
        L14:
            java.lang.Number r7 = (java.lang.Number) r7
            double r3 = r7.doubleValue()
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 <= 0) goto L2b
            int r7 = br.com.xpinc.stock.exchange.domain.model.QuoteKt.ColorUtils
            int r7 = r7 + 101
            int r1 = r7 % 128
            br.com.xpinc.stock.exchange.domain.model.QuoteKt.FlutterError = r1
            int r7 = r7 % r0
            r7 = 1
            goto L2c
        L2b:
            r7 = r2
        L2c:
            int r1 = br.com.xpinc.stock.exchange.domain.model.QuoteKt.ColorUtils
            int r1 = r1 + 73
            int r3 = r1 % 128
            br.com.xpinc.stock.exchange.domain.model.QuoteKt.FlutterError = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L3a
            r0 = 97
            int r0 = r0 / r2
        L3a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.domain.model.QuoteKt.IsEnabledMessageCompanion(java.lang.Double):boolean");
    }

    public static /* synthetic */ Quote IsEnabledMessage(rico.com.br.library.bull.socketsdk.data.model.Quote quote) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Quote quoteColorUtilsCompanion = ColorUtilsCompanion(quote, null);
        int i4 = FlutterError + 77;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return quoteColorUtilsCompanion;
    }

    private static Quote ColorUtilsCompanion(rico.com.br.library.bull.socketsdk.data.model.Quote quote, SecurityListResponse securityListResponse) {
        StockDetail stockDetail;
        Exchange exchange;
        rico.com.br.library.bull.socketsdk.data.model.Exchange exchange2;
        Exchange exchangeColorUtilsCompanion;
        StockDetail stockDetailColorUtilsCompanion;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quote, "");
        Double previousClosing = quote.getPreviousClosing();
        String name = quote.getName();
        String name2 = quote.getName();
        Double netChange = quote.getNetChange();
        String name3 = quote.getName();
        Double value = quote.getValue();
        Double opening = quote.getOpening();
        Double bestBuyValue = quote.getBestBuyValue();
        Double bestBuyQuantity = quote.getBestBuyQuantity();
        Double bestSellValue = quote.getBestSellValue();
        Double bestSellQuantity = quote.getBestSellQuantity();
        Double lowValue = quote.getLowValue();
        Double highValue = quote.getHighValue();
        String status = quote.getStatus();
        String lastTime = quote.getLastTime();
        double availableQuantity = quote.getAvailableQuantity();
        double winLossValue = quote.getWinLossValue();
        int tickDirection = quote.getTickDirection();
        Double vWap = quote.getVWap();
        Double financialVolume = quote.getFinancialVolume();
        Double numberOfTrades = quote.getNumberOfTrades();
        Double theoreticalOpeningQty = quote.getTheoreticalOpeningQty();
        Double theoreticalOpeningPrice = quote.getTheoreticalOpeningPrice();
        rico.com.br.library.bull.socketsdk.data.model.StockDetail detail = quote.getDetail();
        Object obj = null;
        if (detail != null) {
            int i2 = FlutterError + 71;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                stockDetailColorUtilsCompanion = StockDetailKt.ColorUtilsCompanion(detail);
                int i3 = 82 / 0;
            } else {
                stockDetailColorUtilsCompanion = StockDetailKt.ColorUtilsCompanion(detail);
            }
            stockDetail = stockDetailColorUtilsCompanion;
        } else {
            int i4 = FlutterError + 111;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            stockDetail = null;
        }
        if (quote.getDetail() != null) {
            rico.com.br.library.bull.socketsdk.data.model.StockDetail detail2 = quote.getDetail();
            if (detail2 == null || (exchange2 = detail2.getExchange()) == null) {
                exchange = null;
                return new Quote(previousClosing, null, name, name2, netChange, null, name3, value, null, "", opening, null, bestBuyValue, null, bestBuyQuantity, null, bestSellValue, null, bestSellQuantity, null, lowValue, null, highValue, null, status, null, lastTime, null, Double.valueOf(availableQuantity), Double.valueOf(winLossValue), Integer.valueOf(tickDirection), null, vWap, null, financialVolume, null, numberOfTrades, null, theoreticalOpeningQty, null, theoreticalOpeningPrice, null, exchange, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, null, null, null, stockDetail, -1968527070, 260778, null);
            }
            int i6 = ColorUtils + 11;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                ColorUtilsCompanion(exchange2);
                obj.hashCode();
                throw null;
            }
            exchangeColorUtilsCompanion = ColorUtilsCompanion(exchange2);
        } else if (!Intrinsics.areEqual((Object) null, Exchange.XPBSP.toString())) {
            exchangeColorUtilsCompanion = Exchange.XPBMF;
        } else {
            int i7 = FlutterError + 39;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                exchangeColorUtilsCompanion = Exchange.XPBSP;
                int i8 = 55 / 0;
            } else {
                exchangeColorUtilsCompanion = Exchange.XPBSP;
            }
        }
        exchange = exchangeColorUtilsCompanion;
        return new Quote(previousClosing, null, name, name2, netChange, null, name3, value, null, "", opening, null, bestBuyValue, null, bestBuyQuantity, null, bestSellValue, null, bestSellQuantity, null, lowValue, null, highValue, null, status, null, lastTime, null, Double.valueOf(availableQuantity), Double.valueOf(winLossValue), Integer.valueOf(tickDirection), null, vWap, null, financialVolume, null, numberOfTrades, null, theoreticalOpeningQty, null, theoreticalOpeningPrice, null, exchange, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, null, null, null, stockDetail, -1968527070, 260778, null);
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[StockType.values().length];
            try {
                iArr[StockType.PREFERRED_STOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StockType.COMMON_STOCK.ordinal()] = 2;
                int i = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StockType.OTHER_STOCKS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StockType.OPTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StockType.TERM_LOAN.ordinal()] = 5;
                int i2 = 2 % 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StockType.FRACTIONARY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[StockType.AUCTION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[StockType.OPTION_EXERCISE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[StockType.SPOT_MARKET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[StockType.SPOT_OPTIONS.ordinal()] = 10;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[StockType.FUTURE_OPTIONS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[StockType.FORWARD_MARKETS.ordinal()] = 12;
                int i4 = IsEnabledMessageCompanion + 59;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[StockType.INDEX.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[StockType.OTHER.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[StockType.CORP.ordinal()] = 15;
                int i7 = IsEnabledMessageCompanion + 25;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                int i9 = 2 % 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[StockType.EXCHANGE_TRADE_FUND.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
