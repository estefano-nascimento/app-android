package br.com.xpinc.stock.exchange.domain.model;

import br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum;
import br.com.xpinc.stock.exchange.data.model.StockPositionAveragePriceResponse;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.extentions.DoubleExtentionKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\bQ\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001c\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001c\u0010\u001fJ\u0019\u0010!\u001a\u00020 2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010!\u001a\u00020 2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b!\u0010#J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010'J\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010'J\u0012\u0010*\u001a\u0004\u0018\u00010\u0004HÂ\u0003¢\u0006\u0004\b*\u0010'J\u0012\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u000bHÂ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u000bHÂ\u0003¢\u0006\u0004\b/\u0010.J\u0012\u00100\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b0\u0010'J\u0012\u00101\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b3\u0010'J\u0012\u00104\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b4\u0010'J\u0012\u00105\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b5\u0010'Jª\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b6\u00107J\u001a\u00109\u001a\u00020\t2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b9\u0010:J\u0010\u0010<\u001a\u00020;HÖ\u0001¢\u0006\u0004\b<\u0010=J\u0010\u0010>\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b>\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010?\u001a\u0004\b@\u0010%R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010A\u001a\u0004\bB\u0010'\"\u0004\bC\u0010DR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010A\u001a\u0004\bE\u0010'\"\u0004\bF\u0010DR$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010A\u001a\u0004\bG\u0010'\"\u0004\bH\u0010DR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010AR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010I\u001a\u0004\bJ\u0010,\"\u0004\bK\u0010LR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010MR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010MR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010A\u001a\u0004\bN\u0010'\"\u0004\bO\u0010DR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010P\u001a\u0004\bQ\u00102\"\u0004\bR\u0010SR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010A\u001a\u0004\bT\u0010'\"\u0004\bU\u0010DR$\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010A\u001a\u0004\bV\u0010'\"\u0004\bW\u0010DR$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010A\u001a\u0004\bX\u0010'\"\u0004\bY\u0010DR\u001c\u0010Z\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\bZ\u0010A\u001a\u0004\b[\u0010'R\u001c\u0010\\\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\\\u0010M\u001a\u0004\b]\u0010.R\u001c\u0010^\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b^\u0010M\u001a\u0004\b_\u0010.R$\u0010`\u001a\u0004\u0018\u00010\u00048G@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b`\u0010A\u001a\u0004\ba\u0010'\"\u0004\bb\u0010DR$\u0010c\u001a\u0004\u0018\u00010\u00048G@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bc\u0010A\u001a\u0004\bd\u0010'\"\u0004\be\u0010DR$\u0010f\u001a\u0004\u0018\u00010\u00048G@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bf\u0010A\u001a\u0004\bg\u0010'\"\u0004\bh\u0010DR$\u0010i\u001a\u0004\u0018\u00010\u00048G@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bi\u0010A\u001a\u0004\bj\u0010'\"\u0004\bk\u0010DR$\u0010l\u001a\u0004\u0018\u00010\u00048G@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bl\u0010A\u001a\u0004\bm\u0010'\"\u0004\bn\u0010DR$\u0010o\u001a\u0004\u0018\u00010\u00048G@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bo\u0010A\u001a\u0004\bp\u0010'\"\u0004\bq\u0010DR$\u0010r\u001a\u0004\u0018\u00010\u00048G@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\br\u0010A\u001a\u0004\bs\u0010'\"\u0004\bt\u0010DR$\u0010u\u001a\u0004\u0018\u00010\u00048G@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bu\u0010A\u001a\u0004\bv\u0010'\"\u0004\bw\u0010DR$\u0010x\u001a\u0004\u0018\u00010\u00048G@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bx\u0010A\u001a\u0004\by\u0010'\"\u0004\bz\u0010DR$\u0010{\u001a\u0004\u0018\u00010\u00048G@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b{\u0010A\u001a\u0004\b|\u0010'\"\u0004\b}\u0010DR%\u0010~\u001a\u0004\u0018\u00010\u00048G@\u0007X\u0087\u000e¢\u0006\u0013\n\u0004\b~\u0010A\u001a\u0004\b\u007f\u0010'\"\u0005\b\u0080\u0001\u0010DR(\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00048G@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010A\u001a\u0005\b\u0082\u0001\u0010'\"\u0005\b\u0083\u0001\u0010DR(\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00048G@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010A\u001a\u0005\b\u0085\u0001\u0010'\"\u0005\b\u0086\u0001\u0010DR(\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00048G@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010A\u001a\u0005\b\u0088\u0001\u0010'\"\u0005\b\u0089\u0001\u0010DR(\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00048G@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010A\u001a\u0005\b\u008b\u0001\u0010'\"\u0005\b\u008c\u0001\u0010D"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "", "", "stock", "", "lastPrice", "bestSellPrice", "bestBuyPrice", "multiplier", "", "shouldUseProfitLossV2", "Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "swingTradeCustody", "dayTradeCustody", "averagePrice", "Lbr/com/xpinc/stock/exchange/data/model/AveragePriceStatusEnum;", "averagePriceStatus", "dayTradeQuantity", "dayTradeAverage", "dayTradeRealizedProfitLoss", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Lbr/com/xpinc/stock/exchange/domain/model/Custody;Lbr/com/xpinc/stock/exchange/domain/model/Custody;Ljava/lang/Double;Lbr/com/xpinc/stock/exchange/data/model/AveragePriceStatusEnum;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "quote", "updateQuote", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;)Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "Lbr/com/xpinc/stock/exchange/data/model/StockPositionAveragePriceResponse;", "averagePriceResponse", "updateAveragePrice", "(Lbr/com/xpinc/stock/exchange/data/model/StockPositionAveragePriceResponse;)Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "Lbr/com/xpinc/stock/exchange/domain/model/StockPositionAveragePrice;", "(Lbr/com/xpinc/stock/exchange/domain/model/StockPositionAveragePrice;)Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "", "updateAveragePriceNotDayTrade", "(Lbr/com/xpinc/stock/exchange/data/model/StockPositionAveragePriceResponse;)V", "(Lbr/com/xpinc/stock/exchange/domain/model/StockPositionAveragePrice;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "component3", "component4", "component5", "component6", "()Ljava/lang/Boolean;", "component7", "()Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "component8", "component9", "component10", "()Lbr/com/xpinc/stock/exchange/data/model/AveragePriceStatusEnum;", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Lbr/com/xpinc/stock/exchange/domain/model/Custody;Lbr/com/xpinc/stock/exchange/domain/model/Custody;Ljava/lang/Double;Lbr/com/xpinc/stock/exchange/data/model/AveragePriceStatusEnum;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getStock", "Ljava/lang/Double;", "getLastPrice", "setLastPrice", "(Ljava/lang/Double;)V", "getBestSellPrice", "setBestSellPrice", "getBestBuyPrice", "setBestBuyPrice", "Ljava/lang/Boolean;", "getShouldUseProfitLossV2", "setShouldUseProfitLossV2", "(Ljava/lang/Boolean;)V", "Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "getAveragePrice", "setAveragePrice", "Lbr/com/xpinc/stock/exchange/data/model/AveragePriceStatusEnum;", "getAveragePriceStatus", "setAveragePriceStatus", "(Lbr/com/xpinc/stock/exchange/data/model/AveragePriceStatusEnum;)V", "getDayTradeQuantity", "setDayTradeQuantity", "getDayTradeAverage", "setDayTradeAverage", "getDayTradeRealizedProfitLoss", "setDayTradeRealizedProfitLoss", "_multiplier", "get_multiplier", "_swingTradeCustody", "get_swingTradeCustody", "_dayTradeCustody", "get_dayTradeCustody", "totalQuantity", "getTotalQuantity", "setTotalQuantity", "openingQuantity", "getOpeningQuantity", "setOpeningQuantity", "totalAveragePrice", "getTotalAveragePrice", "setTotalAveragePrice", "totalPosition", "getTotalPosition", "setTotalPosition", "totalPositionVariation", "getTotalPositionVariation", "setTotalPositionVariation", "totalProfitLoss", "getTotalProfitLoss", "setTotalProfitLoss", "dayTradeProfitLossV2", "getDayTradeProfitLossV2", "setDayTradeProfitLossV2", "swingTradeProfitLossV2", "getSwingTradeProfitLossV2", "setSwingTradeProfitLossV2", "openingPosition", "getOpeningPosition", "setOpeningPosition", "openingPositionVariation", "getOpeningPositionVariation", "setOpeningPositionVariation", "openingProfitLoss", "getOpeningProfitLoss", "setOpeningProfitLoss", "dayTradePosition", "getDayTradePosition", "setDayTradePosition", "dayTradeVariation", "getDayTradeVariation", "setDayTradeVariation", "dayTradeProfitLoss", "getDayTradeProfitLoss", "setDayTradeProfitLoss", "projectedProfitLoss", "getProjectedProfitLoss", "setProjectedProfitLoss"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockPosition {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Custody _dayTradeCustody;
    private final Double _multiplier;
    private final Custody _swingTradeCustody;
    private Double averagePrice;
    private AveragePriceStatusEnum averagePriceStatus;
    private Double bestBuyPrice;
    private Double bestSellPrice;
    private Double dayTradeAverage;
    private Custody dayTradeCustody;
    private Double dayTradePosition;
    private Double dayTradeProfitLoss;
    private Double dayTradeProfitLossV2;
    private Double dayTradeQuantity;
    private Double dayTradeRealizedProfitLoss;
    private Double dayTradeVariation;
    private Double lastPrice;
    private Double multiplier;
    private Double openingPosition;
    private Double openingPositionVariation;
    private Double openingProfitLoss;
    private Double openingQuantity;
    private Double projectedProfitLoss;
    private Boolean shouldUseProfitLossV2;
    private final String stock;
    private Custody swingTradeCustody;
    private Double swingTradeProfitLossV2;
    private Double totalAveragePrice;
    private Double totalPosition;
    private Double totalPositionVariation;
    private Double totalProfitLoss;
    private Double totalQuantity;

    public StockPosition(String str, Double d, Double d2, Double d3, Double d4, Boolean bool, Custody custody, Custody custody2, Double d5, AveragePriceStatusEnum averagePriceStatusEnum, Double d6, Double d7, Double d8) {
        Intrinsics.checkNotNullParameter(str, "");
        this.stock = str;
        this.lastPrice = d;
        this.bestSellPrice = d2;
        this.bestBuyPrice = d3;
        this.multiplier = d4;
        this.shouldUseProfitLossV2 = bool;
        this.swingTradeCustody = custody;
        this.dayTradeCustody = custody2;
        this.averagePrice = d5;
        this.averagePriceStatus = averagePriceStatusEnum;
        this.dayTradeQuantity = d6;
        this.dayTradeAverage = d7;
        this.dayTradeRealizedProfitLoss = d8;
        this._multiplier = d4;
        this._swingTradeCustody = custody;
        this._dayTradeCustody = custody2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockPosition(String str, Double d, Double d2, Double d3, Double d4, Boolean bool, Custody custody, Custody custody2, Double d5, AveragePriceStatusEnum averagePriceStatusEnum, Double d6, Double d7, Double d8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Double d9;
        Boolean bool2;
        AveragePriceStatusEnum averagePriceStatusEnum2;
        Double dValueOf;
        Double dValueOf2;
        Double dValueOf3;
        Double d10 = (i & 4) != 0 ? null : d2;
        if ((i & 8) != 0) {
            int i2 = IsEnabledMessageCompanion + 61;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 52 / 0;
            }
            d9 = null;
        } else {
            d9 = d3;
        }
        if ((i & 32) != 0) {
            int i4 = IsEnabledMessage + 97;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            bool2 = Boolean.FALSE;
        } else {
            bool2 = bool;
        }
        Double d11 = (i & 256) != 0 ? null : d5;
        if ((i & 512) != 0) {
            int i6 = IsEnabledMessageCompanion + 9;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 75 / 0;
            }
            int i8 = 2 % 2;
            averagePriceStatusEnum2 = null;
        } else {
            averagePriceStatusEnum2 = averagePriceStatusEnum;
        }
        if ((i & 1024) != 0) {
            dValueOf = custody2 != null ? Double.valueOf(custody2.getTotalQuantity()) : null;
        } else {
            dValueOf = d6;
        }
        if ((i & 2048) != 0) {
            dValueOf2 = custody2 != null ? Double.valueOf(custody2.getAverage()) : null;
        } else {
            dValueOf2 = d7;
        }
        if ((i & 4096) != 0) {
            dValueOf3 = custody2 != null ? Double.valueOf(custody2.getGainLossReported()) : null;
        } else {
            dValueOf3 = d8;
        }
        this(str, d, d10, d9, d4, bool2, custody, custody2, d11, averagePriceStatusEnum2, dValueOf, dValueOf2, dValueOf3);
    }

    public final Double getTotalQuantity() {
        double dDoubleValue;
        int i = 2 % 2;
        Double openingQuantity = getOpeningQuantity();
        Double d = this.dayTradeQuantity;
        if (openingQuantity == null) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 1;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (d == null) {
                int i5 = i2 + 119;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return null;
            }
        }
        double dDoubleValue2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (openingQuantity != null) {
            dDoubleValue = openingQuantity.doubleValue();
        } else {
            int i7 = IsEnabledMessageCompanion + 121;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            dDoubleValue = 0.0d;
        }
        if (d != null) {
            dDoubleValue2 = d.doubleValue();
        }
        return Double.valueOf(dDoubleValue + dDoubleValue2);
    }

    public final Double getOpeningQuantity() {
        Double dValueOf;
        double dDoubleValue;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        Custody custody = this.swingTradeCustody;
        if (custody != null) {
            int i6 = i2 + 83;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                dValueOf = Double.valueOf(custody.getQuantity());
                int i7 = 73 / 0;
            } else {
                dValueOf = Double.valueOf(custody.getQuantity());
            }
            int i8 = IsEnabledMessage + 109;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
        } else {
            int i10 = i4 + 29;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            dValueOf = null;
        }
        Custody custody2 = this.dayTradeCustody;
        Double dValueOf2 = custody2 != null ? Double.valueOf(custody2.getQuantity()) : null;
        double dDoubleValue2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (dValueOf != null) {
            dDoubleValue = dValueOf.doubleValue();
            int i12 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i12 % 128;
            if (i12 % 2 == 0) {
                int i13 = 3 % 2;
            }
        } else {
            dDoubleValue = 0.0d;
        }
        if (dValueOf2 != null) {
            dDoubleValue2 = dValueOf2.doubleValue();
        }
        return Double.valueOf(dDoubleValue - dDoubleValue2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0105, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7, com.google.firebase.remoteconfig.FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) != false) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Double getTotalAveragePrice() {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.domain.model.StockPosition.getTotalAveragePrice():java.lang.Double");
    }

    public final Double getTotalPosition() {
        double dDoubleValue;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Double openingPosition = getOpeningPosition();
            Double dayTradePosition = getDayTradePosition();
            if (openingPosition == null && dayTradePosition == null) {
                return null;
            }
            double dDoubleValue2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            if (openingPosition != null) {
                int i3 = IsEnabledMessageCompanion + 89;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                dDoubleValue = openingPosition.doubleValue();
            } else {
                dDoubleValue = 0.0d;
            }
            if (dayTradePosition != null) {
                int i5 = IsEnabledMessage + 13;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                dDoubleValue2 = dayTradePosition.doubleValue();
            }
            return Double.valueOf(dDoubleValue + dDoubleValue2);
        }
        getOpeningPosition();
        getDayTradePosition();
        obj.hashCode();
        throw null;
    }

    public final Double getTotalPositionVariation() {
        int i = 2 % 2;
        Double d = this.lastPrice;
        Double totalAveragePrice = getTotalAveragePrice();
        Double totalQuantity = getTotalQuantity();
        Object obj = null;
        if (d != null) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 65;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            if (totalAveragePrice != null) {
                int i4 = i2 + 67;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                if (!Intrinsics.areEqual(totalAveragePrice, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
                    int i6 = IsEnabledMessageCompanion + 111;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    double dDoubleValue = (d.doubleValue() / Math.abs(totalAveragePrice.doubleValue())) - 1.0d;
                    return (totalQuantity == null || !(Intrinsics.areEqual(totalQuantity, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ^ true)) ? Double.valueOf(dDoubleValue) : Double.valueOf(dDoubleValue * (totalQuantity.doubleValue() / Math.abs(totalQuantity.doubleValue())));
                }
            }
        }
        return null;
    }

    public final Double getTotalProfitLoss() {
        double dDoubleValue;
        int i = 2 % 2;
        Boolean bool = this.shouldUseProfitLossV2;
        Boolean bool2 = Boolean.TRUE;
        Double swingTradeProfitLossV2 = Intrinsics.areEqual(bool, bool2) ? getSwingTradeProfitLossV2() : getOpeningProfitLoss();
        Double dayTradeProfitLossV2 = Intrinsics.areEqual(this.shouldUseProfitLossV2, bool2) ? getDayTradeProfitLossV2() : getDayTradeProfitLoss();
        if (swingTradeProfitLossV2 == null && dayTradeProfitLossV2 == null) {
            int i2 = IsEnabledMessageCompanion + 11;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 55 / 0;
            }
            return null;
        }
        double dDoubleValue2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (swingTradeProfitLossV2 != null) {
            dDoubleValue = swingTradeProfitLossV2.doubleValue();
        } else {
            int i4 = IsEnabledMessage + 75;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            dDoubleValue = 0.0d;
        }
        if (dayTradeProfitLossV2 != null) {
            dDoubleValue2 = dayTradeProfitLossV2.doubleValue();
            int i6 = IsEnabledMessageCompanion + 11;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        return Double.valueOf(dDoubleValue + dDoubleValue2);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Double getDayTradeProfitLossV2() {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.domain.model.StockPosition.getDayTradeProfitLossV2():java.lang.Double");
    }

    public final Double getSwingTradeProfitLossV2() {
        int i = 2 % 2;
        Double openingQuantity = getOpeningQuantity();
        Double d = this.lastPrice;
        Double d2 = this.averagePrice;
        Double d3 = this.multiplier;
        if (d == null) {
            return null;
        }
        int i2 = IsEnabledMessageCompanion + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (openingQuantity == null || d2 == null || d3 == null) {
            return null;
        }
        int i5 = i3 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        return Double.valueOf(i5 % 2 == 0 ? ((d.doubleValue() * d2.doubleValue()) + openingQuantity.doubleValue()) % d3.doubleValue() : (d.doubleValue() - d2.doubleValue()) * openingQuantity.doubleValue() * d3.doubleValue());
    }

    public final Double getOpeningPosition() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Double openingQuantity = getOpeningQuantity();
            Double d = this.lastPrice;
            Double d2 = this.multiplier;
            if (openingQuantity != null) {
                int i3 = IsEnabledMessage + 35;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    obj.hashCode();
                    throw null;
                }
                if (d != null && d2 != null) {
                    Double dValueOf = Double.valueOf(openingQuantity.doubleValue() * d.doubleValue() * d2.doubleValue());
                    int i4 = IsEnabledMessageCompanion + 93;
                    IsEnabledMessage = i4 % 128;
                    if (i4 % 2 == 0) {
                        return dValueOf;
                    }
                    throw null;
                }
            }
            return null;
        }
        getOpeningQuantity();
        throw null;
    }

    public final Double getOpeningPositionVariation() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            getOpeningQuantity();
            obj.hashCode();
            throw null;
        }
        Double d = this.lastPrice;
        Double d2 = this.averagePrice;
        Double openingQuantity = getOpeningQuantity();
        if (d != null && d2 != null) {
            int i3 = IsEnabledMessage + 35;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0 ? (!Intrinsics.areEqual(d2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) : !Intrinsics.areEqual(d2, 1.0d)) {
                double dDoubleValue = (d.doubleValue() / Math.abs(d2.doubleValue())) - 1.0d;
                if (openingQuantity != null) {
                    int i4 = IsEnabledMessage + 35;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 != 0 ? !Intrinsics.areEqual(openingQuantity, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) : !Intrinsics.areEqual(openingQuantity, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
                        return Double.valueOf(dDoubleValue * (openingQuantity.doubleValue() / Math.abs(openingQuantity.doubleValue())));
                    }
                }
                return Double.valueOf(dDoubleValue);
            }
        }
        return null;
    }

    public final Double getOpeningProfitLoss() {
        int i = 2 % 2;
        if (Intrinsics.areEqual(this.shouldUseProfitLossV2, Boolean.TRUE)) {
            int i2 = IsEnabledMessageCompanion + 105;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return getSwingTradeProfitLossV2();
        }
        Double openingQuantity = getOpeningQuantity();
        Double d = this.lastPrice;
        Double d2 = this.averagePrice;
        Double d3 = this.multiplier;
        Object obj = null;
        if (d != null) {
            int i4 = IsEnabledMessageCompanion + 109;
            int i5 = i4 % 128;
            IsEnabledMessage = i5;
            if (i4 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            if (openingQuantity != null && d2 != null && d3 != null) {
                int i6 = i5 + 79;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return Double.valueOf(openingQuantity.doubleValue() * (d.doubleValue() - d2.doubleValue()) * d3.doubleValue());
            }
        }
        return null;
    }

    public final Double getDayTradePosition() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 29;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Double d = this.lastPrice;
        Double d2 = this.dayTradeQuantity;
        Double d3 = this.multiplier;
        if (d != null) {
            int i4 = i2 + 115;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            if (d2 != null) {
                int i6 = i2 + 59;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                if (d3 != null) {
                    int i8 = i2 + 75;
                    IsEnabledMessage = i8 % 128;
                    int i9 = i8 % 2;
                    Double dValueOf = Double.valueOf(d.doubleValue() * d2.doubleValue() * d3.doubleValue());
                    int i10 = IsEnabledMessageCompanion + 125;
                    IsEnabledMessage = i10 % 128;
                    int i11 = i10 % 2;
                    return dValueOf;
                }
            }
        }
        return null;
    }

    public final Double getDayTradeVariation() {
        int i = 2 % 2;
        Double d = this.lastPrice;
        Double d2 = this.dayTradeAverage;
        Double d3 = this.dayTradeQuantity;
        if (d == null || d2 == null) {
            return null;
        }
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (Intrinsics.areEqual(d2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
            return null;
        }
        double dDoubleValue = (d.doubleValue() / Math.abs(d2.doubleValue())) - 1.0d;
        if (d3 != null) {
            int i4 = IsEnabledMessage + 73;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (!Intrinsics.areEqual(d3, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
                int i6 = IsEnabledMessage + 11;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return Double.valueOf(dDoubleValue * (d3.doubleValue() / Math.abs(d3.doubleValue())));
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    public final Double getDayTradeProfitLoss() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (Intrinsics.areEqual(this.shouldUseProfitLossV2, Boolean.TRUE)) {
            return getDayTradeProfitLossV2();
        }
        Double d = this.dayTradeRealizedProfitLoss;
        Double projectedProfitLoss = getProjectedProfitLoss();
        if (d == null) {
            int i4 = IsEnabledMessageCompanion + 73;
            IsEnabledMessage = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            if (projectedProfitLoss == null) {
                return null;
            }
        }
        double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double dDoubleValue2 = d != null ? d.doubleValue() : 0.0d;
        if (projectedProfitLoss != null) {
            int i5 = IsEnabledMessage + 105;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            dDoubleValue = projectedProfitLoss.doubleValue();
            if (i6 == 0) {
                int i7 = 98 / 0;
            }
        }
        return Double.valueOf(dDoubleValue2 + dDoubleValue);
    }

    public final Double getProjectedProfitLoss() {
        int i = 2 % 2;
        Double d = this.dayTradeQuantity;
        Double d2 = this.dayTradeAverage;
        Double d3 = this.lastPrice;
        Double d4 = this.multiplier;
        if (d == null) {
            return null;
        }
        int i2 = IsEnabledMessageCompanion + 97;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (d2 == null) {
            return null;
        }
        int i5 = i3 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        if (d3 == null || d4 == null) {
            return null;
        }
        return Double.valueOf(d.doubleValue() * (d3.doubleValue() - d2.doubleValue()) * d4.doubleValue());
    }

    public final StockPosition updateQuote(Quote quote) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quote, "");
        if (quote.getValue() != null && DoubleExtentionKt.FlutterError(quote.getValue())) {
            this.lastPrice = quote.getValue();
        }
        if (quote.getBestBuyValue() != null && !(!DoubleExtentionKt.FlutterError(quote.getBestBuyValue()))) {
            int i2 = IsEnabledMessage + 53;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                this.bestBuyPrice = quote.getBestBuyValue();
                throw null;
            }
            this.bestBuyPrice = quote.getBestBuyValue();
        }
        if (quote.getBestSellValue() != null && DoubleExtentionKt.FlutterError(quote.getBestSellValue())) {
            int i3 = IsEnabledMessage + 85;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            this.bestSellPrice = quote.getBestSellValue();
        }
        if (quote.getMultiplier() != null) {
            int i5 = IsEnabledMessageCompanion + 39;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            this.multiplier = quote.getMultiplier();
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001d A[PHI: r1
      0x001d: PHI (r1v5 br.com.xpinc.stock.exchange.domain.model.Custody) = (r1v4 br.com.xpinc.stock.exchange.domain.model.Custody), (r1v17 br.com.xpinc.stock.exchange.domain.model.Custody) binds: [B:8:0x001b, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.stock.exchange.domain.model.StockPosition updateAveragePrice(br.com.xpinc.stock.exchange.data.model.StockPositionAveragePriceResponse r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.exchange.domain.model.StockPosition.IsEnabledMessageCompanion
            int r1 = r1 + 93
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.domain.model.StockPosition.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L19
            br.com.xpinc.stock.exchange.domain.model.Custody r1 = r6.dayTradeCustody
            r4 = 28
            int r4 = r4 / 0
            if (r1 == 0) goto L51
            goto L1d
        L19:
            br.com.xpinc.stock.exchange.domain.model.Custody r1 = r6.dayTradeCustody
            if (r1 == 0) goto L51
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            double r4 = r1.getQuantity()
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 == 0) goto L51
            int r1 = br.com.xpinc.stock.exchange.domain.model.StockPosition.IsEnabledMessage
            int r1 = r1 + 11
            int r4 = r1 % 128
            br.com.xpinc.stock.exchange.domain.model.StockPosition.IsEnabledMessageCompanion = r4
            int r1 = r1 % r0
            br.com.xpinc.stock.exchange.domain.model.Custody r1 = r6.swingTradeCustody
            if (r1 == 0) goto L51
            java.lang.Double r1 = r6.getOpeningQuantity()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L51
            int r7 = br.com.xpinc.stock.exchange.domain.model.StockPosition.IsEnabledMessage
            int r7 = r7 + 31
            int r1 = r7 % 128
            br.com.xpinc.stock.exchange.domain.model.StockPosition.IsEnabledMessageCompanion = r1
            int r7 = r7 % r0
            java.lang.Double r7 = r6.dayTradeAverage
            r6.averagePrice = r7
            br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum r7 = br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum.PROCESSED
            r6.averagePriceStatus = r7
            goto L73
        L51:
            java.lang.Double r1 = r6.getTotalQuantity()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r4 = 1
            if (r1 == r4) goto L60
            r6.updateAveragePriceNotDayTrade(r7)
            goto L73
        L60:
            int r7 = br.com.xpinc.stock.exchange.domain.model.StockPosition.IsEnabledMessage
            int r7 = r7 + 109
            int r1 = r7 % 128
            br.com.xpinc.stock.exchange.domain.model.StockPosition.IsEnabledMessageCompanion = r1
            int r7 = r7 % r0
            java.lang.Double r7 = java.lang.Double.valueOf(r2)
            r6.averagePrice = r7
            br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum r7 = br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum.PROCESSED
            r6.averagePriceStatus = r7
        L73:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.domain.model.StockPosition.updateAveragePrice(br.com.xpinc.stock.exchange.data.model.StockPositionAveragePriceResponse):br.com.xpinc.stock.exchange.domain.model.StockPosition");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.stock.exchange.domain.model.StockPosition updateAveragePrice(br.com.xpinc.stock.exchange.domain.model.StockPositionAveragePrice r9) {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.stock.exchange.domain.model.Custody r1 = r8.dayTradeCustody
            r2 = 0
            if (r1 == 0) goto L4d
            int r4 = br.com.xpinc.stock.exchange.domain.model.StockPosition.IsEnabledMessage
            int r4 = r4 + 97
            int r5 = r4 % 128
            br.com.xpinc.stock.exchange.domain.model.StockPosition.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            double r4 = r1.getQuantity()
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 == 0) goto L4d
            goto L2d
        L22:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            double r4 = r1.getQuantity()
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 == 0) goto L4d
        L2d:
            br.com.xpinc.stock.exchange.domain.model.Custody r1 = r8.swingTradeCustody
            if (r1 == 0) goto L4d
            java.lang.Double r1 = r8.getOpeningQuantity()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L4d
            java.lang.Double r9 = r8.dayTradeAverage
            r8.averagePrice = r9
            br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum r9 = br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum.PROCESSED
            r8.averagePriceStatus = r9
            int r9 = br.com.xpinc.stock.exchange.domain.model.StockPosition.IsEnabledMessage
            int r9 = r9 + 19
            int r1 = r9 % 128
            br.com.xpinc.stock.exchange.domain.model.StockPosition.IsEnabledMessageCompanion = r1
        L4b:
            int r9 = r9 % r0
            goto L6d
        L4d:
            java.lang.Double r1 = r8.getTotalQuantity()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L6a
            java.lang.Double r9 = java.lang.Double.valueOf(r2)
            r8.averagePrice = r9
            br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum r9 = br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum.PROCESSED
            r8.averagePriceStatus = r9
            int r9 = br.com.xpinc.stock.exchange.domain.model.StockPosition.IsEnabledMessageCompanion
            int r9 = r9 + 19
            int r1 = r9 % 128
            br.com.xpinc.stock.exchange.domain.model.StockPosition.IsEnabledMessage = r1
            goto L4b
        L6a:
            r8.updateAveragePriceNotDayTrade(r9)
        L6d:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.domain.model.StockPosition.updateAveragePrice(br.com.xpinc.stock.exchange.domain.model.StockPositionAveragePrice):br.com.xpinc.stock.exchange.domain.model.StockPosition");
    }

    private final void updateAveragePriceNotDayTrade(StockPositionAveragePriceResponse averagePrice) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if (averagePrice != null) {
            int i5 = i3 + 3;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            Integer status = averagePrice.getStatus();
            int code = AveragePriceStatusEnum.PROCESSED.getCode();
            if (status != null && status.intValue() == code) {
                this.averagePrice = averagePrice.getPrice();
                this.averagePriceStatus = AveragePriceStatusEnum.PROCESSED;
                return;
            }
        }
        if (averagePrice != null) {
            int i7 = IsEnabledMessage + 19;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                Integer status2 = averagePrice.getStatus();
                int code2 = AveragePriceStatusEnum.UNDEFINED.getCode();
                if (status2 != null && status2.intValue() == code2) {
                    this.averagePrice = null;
                    this.averagePriceStatus = AveragePriceStatusEnum.UNDEFINED;
                    return;
                }
            } else {
                averagePrice.getStatus();
                AveragePriceStatusEnum.UNDEFINED.getCode();
                throw null;
            }
        }
        this.averagePrice = null;
        this.averagePriceStatus = AveragePriceStatusEnum.PROCESSING;
    }

    private final void updateAveragePriceNotDayTrade(StockPositionAveragePrice averagePrice) {
        int i = 2 % 2;
        Object obj = null;
        if (averagePrice != null) {
            Integer status = averagePrice.getStatus();
            int code = AveragePriceStatusEnum.PROCESSED.getCode();
            if (status != null) {
                int i2 = IsEnabledMessageCompanion + 121;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    status.intValue();
                    obj.hashCode();
                    throw null;
                }
                if (status.intValue() == code) {
                    int i3 = IsEnabledMessage + 3;
                    IsEnabledMessageCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        this.averagePrice = averagePrice.getPrice();
                        this.averagePriceStatus = AveragePriceStatusEnum.PROCESSED;
                        return;
                    } else {
                        this.averagePrice = averagePrice.getPrice();
                        this.averagePriceStatus = AveragePriceStatusEnum.PROCESSED;
                        throw null;
                    }
                }
            }
        }
        if (averagePrice != null) {
            int i4 = IsEnabledMessageCompanion + 41;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            Integer status2 = averagePrice.getStatus();
            int code2 = AveragePriceStatusEnum.UNDEFINED.getCode();
            if (status2 != null && status2.intValue() == code2) {
                int i6 = IsEnabledMessage + 59;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                this.averagePrice = null;
                this.averagePriceStatus = AveragePriceStatusEnum.UNDEFINED;
                return;
            }
        }
        this.averagePrice = null;
        this.averagePriceStatus = AveragePriceStatusEnum.PROCESSING;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.stock;
        Double d = this.lastPrice;
        Double d2 = this.bestSellPrice;
        Double d3 = this.bestBuyPrice;
        Double d4 = this.multiplier;
        Boolean bool = this.shouldUseProfitLossV2;
        Custody custody = this.swingTradeCustody;
        Custody custody2 = this.dayTradeCustody;
        Double d5 = this.averagePrice;
        AveragePriceStatusEnum averagePriceStatusEnum = this.averagePriceStatus;
        Double d6 = this.dayTradeQuantity;
        Double d7 = this.dayTradeAverage;
        Double d8 = this.dayTradeRealizedProfitLoss;
        StringBuilder sb = new StringBuilder("StockPosition(stock=");
        sb.append(str);
        sb.append(", lastPrice=");
        sb.append(d);
        sb.append(", bestSellPrice=");
        sb.append(d2);
        sb.append(", bestBuyPrice=");
        sb.append(d3);
        sb.append(", multiplier=");
        sb.append(d4);
        sb.append(", shouldUseProfitLossV2=");
        sb.append(bool);
        sb.append(", swingTradeCustody=");
        sb.append(custody);
        sb.append(", dayTradeCustody=");
        sb.append(custody2);
        sb.append(", averagePrice=");
        sb.append(d5);
        sb.append(", averagePriceStatus=");
        sb.append(averagePriceStatusEnum);
        sb.append(", dayTradeQuantity=");
        sb.append(d6);
        sb.append(", dayTradeAverage=");
        sb.append(d7);
        sb.append(", dayTradeRealizedProfitLoss=");
        sb.append(d8);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setTotalQuantity(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.totalQuantity = d;
        if (i4 != 0) {
            int i5 = 91 / 0;
        }
        int i6 = i2 + 87;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 42 / 0;
        }
    }

    public final void setTotalProfitLoss(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.totalProfitLoss = d;
        int i5 = i3 + 91;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setTotalPositionVariation(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.totalPositionVariation = d;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 111;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setTotalPosition(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.totalPosition = d;
        if (i3 == 0) {
            int i4 = 53 / 0;
        }
    }

    public final void setTotalAveragePrice(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.totalAveragePrice = d;
        int i5 = i3 + 55;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setSwingTradeProfitLossV2(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.swingTradeProfitLossV2 = d;
        if (i3 == 0) {
            int i4 = 86 / 0;
        }
    }

    public final void setShouldUseProfitLossV2(Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.shouldUseProfitLossV2 = bool;
        int i5 = i2 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setProjectedProfitLoss(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.projectedProfitLoss = d;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setOpeningQuantity(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.openingQuantity = d;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setOpeningProfitLoss(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.openingProfitLoss = d;
        if (i3 == 0) {
            int i4 = 40 / 0;
        }
    }

    public final void setOpeningPositionVariation(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.openingPositionVariation = d;
        int i5 = i3 + 87;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 50 / 0;
        }
    }

    public final void setOpeningPosition(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.openingPosition = d;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setLastPrice(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.lastPrice = d;
        int i5 = i3 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setDayTradeVariation(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.dayTradeVariation = d;
        int i5 = i3 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setDayTradeRealizedProfitLoss(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.dayTradeRealizedProfitLoss = d;
        int i5 = i3 + 33;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setDayTradeQuantity(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 29;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.dayTradeQuantity = d;
        int i5 = i2 + 73;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 48 / 0;
        }
    }

    public final void setDayTradeProfitLossV2(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.dayTradeProfitLossV2 = d;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 13;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setDayTradeProfitLoss(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.dayTradeProfitLoss = d;
        int i5 = i2 + 83;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setDayTradePosition(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.dayTradePosition = d;
        int i5 = i2 + 37;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setDayTradeAverage(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.dayTradeAverage = d;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setBestSellPrice(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.bestSellPrice = d;
        int i5 = i3 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setBestBuyPrice(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.bestBuyPrice = d;
        if (i4 != 0) {
            int i5 = 7 / 0;
        }
        int i6 = i2 + 93;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setAveragePriceStatus(AveragePriceStatusEnum averagePriceStatusEnum) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.averagePriceStatus = averagePriceStatusEnum;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setAveragePrice(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.averagePrice = d;
        int i5 = i3 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 38 / 0;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = 2 % 2;
        int iHashCode5 = this.stock.hashCode();
        Double d = this.lastPrice;
        int iHashCode6 = d == null ? 0 : d.hashCode();
        Double d2 = this.bestSellPrice;
        if (d2 == null) {
            int i2 = IsEnabledMessage + 117;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = d2.hashCode();
        }
        Double d3 = this.bestBuyPrice;
        int iHashCode7 = d3 == null ? 0 : d3.hashCode();
        Double d4 = this.multiplier;
        if (d4 == null) {
            int i4 = IsEnabledMessage + 79;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = d4.hashCode();
        }
        Boolean bool = this.shouldUseProfitLossV2;
        int iHashCode8 = bool == null ? 0 : bool.hashCode();
        Custody custody = this.swingTradeCustody;
        if (custody == null) {
            int i6 = IsEnabledMessage + 109;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = custody.hashCode();
        }
        Custody custody2 = this.dayTradeCustody;
        int iHashCode9 = custody2 == null ? 0 : custody2.hashCode();
        Double d5 = this.averagePrice;
        int iHashCode10 = d5 == null ? 0 : d5.hashCode();
        AveragePriceStatusEnum averagePriceStatusEnum = this.averagePriceStatus;
        int iHashCode11 = averagePriceStatusEnum == null ? 0 : averagePriceStatusEnum.hashCode();
        Double d6 = this.dayTradeQuantity;
        if (d6 == null) {
            int i8 = IsEnabledMessageCompanion + 87;
            IsEnabledMessage = i8 % 128;
            iHashCode4 = i8 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode4 = d6.hashCode();
        }
        Double d7 = this.dayTradeAverage;
        int iHashCode12 = d7 == null ? 0 : d7.hashCode();
        Double d8 = this.dayTradeRealizedProfitLoss;
        return (((((((((((((((((((((((iHashCode5 * 31) + iHashCode6) * 31) + iHashCode) * 31) + iHashCode7) * 31) + iHashCode2) * 31) + iHashCode8) * 31) + iHashCode3) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode4) * 31) + iHashCode12) * 31) + (d8 != null ? d8.hashCode() : 0);
    }

    public final Custody get_swingTradeCustody() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Custody custody = this._swingTradeCustody;
        int i5 = i2 + 79;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return custody;
    }

    public final Double get_multiplier() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this._multiplier;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Custody get_dayTradeCustody() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        Custody custody = this._dayTradeCustody;
        int i4 = i3 + 51;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return custody;
        }
        obj.hashCode();
        throw null;
    }

    public final String getStock() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.stock;
            int i4 = 79 / 0;
        } else {
            str = this.stock;
        }
        int i5 = i3 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 79 / 0;
        }
        return str;
    }

    public final Boolean getShouldUseProfitLossV2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        Boolean bool = this.shouldUseProfitLossV2;
        int i4 = i2 + 25;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return bool;
        }
        obj.hashCode();
        throw null;
    }

    public final Double getLastPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.lastPrice;
        int i5 = i3 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 92 / 0;
        }
        return d;
    }

    public final Double getDayTradeRealizedProfitLoss() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.dayTradeRealizedProfitLoss;
        int i5 = i2 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getDayTradeQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.dayTradeQuantity;
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        return d;
    }

    public final Double getDayTradeAverage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 79;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Double d = this.dayTradeAverage;
        int i4 = i2 + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double getBestSellPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 87;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Double d = this.bestSellPrice;
        int i4 = i2 + 97;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double getBestBuyPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Double d = this.bestBuyPrice;
        int i4 = i3 + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final AveragePriceStatusEnum getAveragePriceStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 79;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AveragePriceStatusEnum averagePriceStatusEnum = this.averagePriceStatus;
        int i5 = i2 + 27;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return averagePriceStatusEnum;
    }

    public final Double getAveragePrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        Double d = this.averagePrice;
        int i4 = i3 + 121;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockPosition)) {
            int i2 = IsEnabledMessageCompanion + 17;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        StockPosition stockPosition = (StockPosition) other;
        if ((!Intrinsics.areEqual(this.stock, stockPosition.stock)) || !Intrinsics.areEqual((Object) this.lastPrice, (Object) stockPosition.lastPrice)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.bestSellPrice, (Object) stockPosition.bestSellPrice)) {
            int i4 = IsEnabledMessage + 99;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.bestBuyPrice, (Object) stockPosition.bestBuyPrice) || !Intrinsics.areEqual((Object) this.multiplier, (Object) stockPosition.multiplier) || !Intrinsics.areEqual(this.shouldUseProfitLossV2, stockPosition.shouldUseProfitLossV2) || !Intrinsics.areEqual(this.swingTradeCustody, stockPosition.swingTradeCustody)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.dayTradeCustody, stockPosition.dayTradeCustody)) {
            int i6 = IsEnabledMessageCompanion;
            int i7 = i6 + 103;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i6 + 27;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 14 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.averagePrice, (Object) stockPosition.averagePrice)) {
            int i11 = IsEnabledMessageCompanion + 9;
            IsEnabledMessage = i11 % 128;
            return i11 % 2 != 0;
        }
        if (this.averagePriceStatus != stockPosition.averagePriceStatus) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.dayTradeQuantity, (Object) stockPosition.dayTradeQuantity)) {
            int i12 = IsEnabledMessage + 33;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (Intrinsics.areEqual((Object) this.dayTradeAverage, (Object) stockPosition.dayTradeAverage)) {
            return Intrinsics.areEqual((Object) this.dayTradeRealizedProfitLoss, (Object) stockPosition.dayTradeRealizedProfitLoss);
        }
        int i14 = IsEnabledMessage + 7;
        int i15 = i14 % 128;
        IsEnabledMessageCompanion = i15;
        int i16 = i14 % 2;
        int i17 = i15 + 125;
        IsEnabledMessage = i17 % 128;
        int i18 = i17 % 2;
        return false;
    }

    public final StockPosition copy(String stock, Double lastPrice, Double bestSellPrice, Double bestBuyPrice, Double multiplier, Boolean shouldUseProfitLossV2, Custody swingTradeCustody, Custody dayTradeCustody, Double averagePrice, AveragePriceStatusEnum averagePriceStatus, Double dayTradeQuantity, Double dayTradeAverage, Double dayTradeRealizedProfitLoss) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stock, "");
        StockPosition stockPosition = new StockPosition(stock, lastPrice, bestSellPrice, bestBuyPrice, multiplier, shouldUseProfitLossV2, swingTradeCustody, dayTradeCustody, averagePrice, averagePriceStatus, dayTradeQuantity, dayTradeAverage, dayTradeRealizedProfitLoss);
        int i2 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockPosition;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component9() {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.averagePrice;
            int i4 = 13 / 0;
        } else {
            d = this.averagePrice;
        }
        int i5 = i2 + 57;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Boolean component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.shouldUseProfitLossV2;
        }
        throw null;
    }

    public final Double component4() {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            d = this.bestBuyPrice;
            int i4 = 54 / 0;
        } else {
            d = this.bestBuyPrice;
        }
        int i5 = i3 + 61;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        Double d = this.bestSellPrice;
        int i4 = i3 + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final Double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.lastPrice;
        int i5 = i2 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 23;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.dayTradeRealizedProfitLoss;
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.dayTradeAverage;
        }
        throw null;
    }

    public final Double component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Double d = this.dayTradeQuantity;
        int i4 = i2 + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 51 / 0;
        }
        return d;
    }

    public final AveragePriceStatusEnum component10() {
        AveragePriceStatusEnum averagePriceStatusEnum;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            averagePriceStatusEnum = this.averagePriceStatus;
            int i4 = 80 / 0;
        } else {
            averagePriceStatusEnum = this.averagePriceStatus;
        }
        int i5 = i2 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 6 / 0;
        }
        return averagePriceStatusEnum;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.stock;
        int i5 = i3 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 45 / 0;
        }
        return str;
    }

    public static /* synthetic */ StockPosition copy$default(StockPosition stockPosition, String str, Double d, Double d2, Double d3, Double d4, Boolean bool, Custody custody, Custody custody2, Double d5, AveragePriceStatusEnum averagePriceStatusEnum, Double d6, Double d7, Double d8, int i, Object obj) {
        Double d9;
        Double d10;
        Boolean bool2;
        Custody custody3;
        Custody custody4;
        Double d11;
        int i2 = 2 % 2;
        String str2 = (i & 1) != 0 ? stockPosition.stock : str;
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 119;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            d9 = stockPosition.lastPrice;
            int i6 = i3 + 45;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        } else {
            d9 = d;
        }
        Double d12 = (i & 4) != 0 ? stockPosition.bestSellPrice : d2;
        Double d13 = (i & 8) != 0 ? stockPosition.bestBuyPrice : d3;
        if ((i & 16) != 0) {
            int i8 = IsEnabledMessage + 71;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                d10 = stockPosition.multiplier;
                int i9 = 81 / 0;
            } else {
                d10 = stockPosition.multiplier;
            }
        } else {
            d10 = d4;
        }
        if ((i & 32) != 0) {
            int i10 = IsEnabledMessageCompanion + 75;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            bool2 = stockPosition.shouldUseProfitLossV2;
        } else {
            bool2 = bool;
        }
        if ((i & 64) != 0) {
            int i12 = IsEnabledMessageCompanion + 27;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
            custody3 = stockPosition.swingTradeCustody;
        } else {
            custody3 = custody;
        }
        if ((i & 128) != 0) {
            int i14 = IsEnabledMessageCompanion + 1;
            IsEnabledMessage = i14 % 128;
            if (i14 % 2 != 0) {
                custody4 = stockPosition.dayTradeCustody;
                int i15 = 43 / 0;
            } else {
                custody4 = stockPosition.dayTradeCustody;
            }
        } else {
            custody4 = custody2;
        }
        Double d14 = (i & 256) != 0 ? stockPosition.averagePrice : d5;
        AveragePriceStatusEnum averagePriceStatusEnum2 = (i & 512) != 0 ? stockPosition.averagePriceStatus : averagePriceStatusEnum;
        Double d15 = (i & 1024) != 0 ? stockPosition.dayTradeQuantity : d6;
        if ((i & 2048) != 0) {
            Double d16 = stockPosition.dayTradeAverage;
            int i16 = IsEnabledMessage + 95;
            IsEnabledMessageCompanion = i16 % 128;
            int i17 = i16 % 2;
            d11 = d16;
        } else {
            d11 = d7;
        }
        return stockPosition.copy(str2, d9, d12, d13, d10, bool2, custody3, custody4, d14, averagePriceStatusEnum2, d15, d11, (i & 4096) != 0 ? stockPosition.dayTradeRealizedProfitLoss : d8);
    }

    private final Custody component8() {
        Custody custody;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            custody = this.dayTradeCustody;
            int i4 = 60 / 0;
        } else {
            custody = this.dayTradeCustody;
        }
        int i5 = i3 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return custody;
    }

    private final Custody component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.swingTradeCustody;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final Double component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.multiplier;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }
}
