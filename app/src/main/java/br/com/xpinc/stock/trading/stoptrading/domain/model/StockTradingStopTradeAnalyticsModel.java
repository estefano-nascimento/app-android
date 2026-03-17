package br.com.xpinc.stock.trading.stoptrading.domain.model;

import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001dJ\u0010\u0010!\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0010\u0010$\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b$\u0010\"J\u0010\u0010%\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b%\u0010\"J\u0012\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b(\u0010'Jx\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010,\u001a\u00020\u00142\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010/\u001a\u00020.HÖ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b1\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b4\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b5\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00102\u001a\u0004\b6\u0010\u001dR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00107\u001a\u0004\b8\u0010\"R\u001a\u0010\t\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00107\u001a\u0004\b9\u0010\"R\u001a\u0010\n\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00107\u001a\u0004\b:\u0010\"R\u001a\u0010\u000b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00107\u001a\u0004\b;\u0010\"R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010<\u001a\u0004\b=\u0010'R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010<\u001a\u0004\b>\u0010'"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopTradeAnalyticsModel;", "", "", "orderId", "totalValue", "ticker", "dueDate", "", FirebaseAnalytics.Param.PRICE, "priceStop", FirebaseAnalytics.Param.QUANTITY, "priceTrigger", "priceGain", "priceTriggerGain", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDDLjava/lang/Double;Ljava/lang/Double;)V", "errorType", "getBuyFeedbackMessage", "(Ljava/lang/String;)Ljava/lang/String;", "getSellFeedbackMessage", "", "isStopLossGain", "getStopType", "(Z)Ljava/lang/String;", "isBuySide", "getFeedbackValue", "getItemVariantFormatted", "(ZZ)Ljava/lang/String;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()D", "component6", "component7", "component8", "component9", "()Ljava/lang/Double;", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDDLjava/lang/Double;Ljava/lang/Double;)Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopTradeAnalyticsModel;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOrderId", "getTotalValue", "getTicker", "getDueDate", "D", "getPrice", "getPriceStop", "getQuantity", "getPriceTrigger", "Ljava/lang/Double;", "getPriceGain", "getPriceTriggerGain"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingStopTradeAnalyticsModel {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String dueDate;
    private final String orderId;
    private final double price;
    private final Double priceGain;
    private final double priceStop;
    private final double priceTrigger;
    private final Double priceTriggerGain;
    private final double quantity;
    private final String ticker;
    private final String totalValue;

    public StockTradingStopTradeAnalyticsModel(String str, String str2, String str3, String str4, double d, double d2, double d3, double d4, Double d5, Double d6) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.orderId = str;
        this.totalValue = str2;
        this.ticker = str3;
        this.dueDate = str4;
        this.price = d;
        this.priceStop = d2;
        this.quantity = d3;
        this.priceTrigger = d4;
        this.priceGain = d5;
        this.priceTriggerGain = d6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockTradingStopTradeAnalyticsModel(String str, String str2, String str3, String str4, double d, double d2, double d3, double d4, Double d5, Double d6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        String str6;
        double d7;
        Double d8;
        String str7 = "";
        String str8 = (i & 1) != 0 ? "" : str;
        if ((i & 2) != 0) {
            int i2 = 2 % 2;
            str5 = "";
        } else {
            str5 = str2;
        }
        if ((i & 4) != 0) {
            int i3 = ColorUtilsCompanion + 115;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 65 / 0;
            }
            str6 = "";
        } else {
            str6 = str3;
        }
        if ((i & 8) != 0) {
            int i5 = ColorUtilsCompanion + 29;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
        } else {
            str7 = str4;
        }
        int i8 = i & 16;
        double d9 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double d10 = i8 != 0 ? 0.0d : d;
        double d11 = (i & 32) != 0 ? 0.0d : d2;
        if ((i & 64) != 0) {
            int i9 = 2 % 2;
            d7 = 0.0d;
        } else {
            d7 = d3;
        }
        if ((i & 128) != 0) {
            int i10 = FlutterError + 3;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
        } else {
            d9 = d4;
        }
        Double d12 = (i & 256) != 0 ? null : d5;
        if ((i & 512) != 0) {
            int i12 = FlutterError + 113;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
            int i14 = 2 % 2;
            d8 = null;
        } else {
            d8 = d6;
        }
        this(str8, str5, str6, str7, d10, d11, d7, d9, d12, d8);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String getBuyFeedbackMessage(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel.ColorUtilsCompanion
            int r1 = r1 + 113
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            int r2 = r4.hashCode()
            switch(r2) {
                case -1387777140: goto L42;
                case -1387614416: goto L2e;
                case 1822252432: goto L22;
                case 1822415156: goto L19;
                default: goto L18;
            }
        L18:
            goto L55
        L19:
            java.lang.String r0 = "triggerPriceLoss"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L2b
            goto L55
        L22:
            java.lang.String r0 = "triggerPriceGain"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L2b
            goto L55
        L2b:
            java.lang.String r1 = "Preço Limite é menor que o de Disparo"
            goto L55
        L2e:
            java.lang.String r2 = "marketPriceLoss"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L55
            int r4 = br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel.FlutterError
            int r4 = r4 + 7
            int r1 = r4 % 128
            br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel.ColorUtilsCompanion = r1
            int r4 = r4 % r0
            java.lang.String r1 = "Preço Limite é menor que o de Mercado"
            goto L55
        L42:
            java.lang.String r2 = "marketPriceGain"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L55
            int r4 = br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel.ColorUtilsCompanion
            int r4 = r4 + 69
            int r1 = r4 % 128
            br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel.FlutterError = r1
            int r4 = r4 % r0
            java.lang.String r1 = "Preço Limite é maior que o de Mercado"
        L55:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel.getBuyFeedbackMessage(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String getSellFeedbackMessage(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            int r2 = r4.hashCode()
            switch(r2) {
                case -1387777140: goto L39;
                case -1387614416: goto L25;
                case 1822252432: goto L19;
                case 1822415156: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L4c
        L10:
            java.lang.String r0 = "triggerPriceLoss"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L22
            goto L4c
        L19:
            java.lang.String r0 = "triggerPriceGain"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L22
            goto L4c
        L22:
            java.lang.String r1 = "Preço Limite é maior que o de Disparo"
            goto L4c
        L25:
            java.lang.String r2 = "marketPriceLoss"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L4c
            int r4 = br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel.ColorUtilsCompanion
            int r4 = r4 + 115
            int r1 = r4 % 128
            br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel.FlutterError = r1
            int r4 = r4 % r0
            java.lang.String r1 = "Preço Limite é maior que o de Mercado"
            goto L4c
        L39:
            java.lang.String r2 = "marketPriceGain"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L4c
            int r4 = br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel.FlutterError
            int r4 = r4 + 63
            int r1 = r4 % 128
            br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel.ColorUtilsCompanion = r1
            int r4 = r4 % r0
            java.lang.String r1 = "Preço Limite é menor que o de Mercado"
        L4c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel.getSellFeedbackMessage(java.lang.String):java.lang.String");
    }

    public final String getItemVariantFormatted(boolean isBuySide, boolean isStopLossGain) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String stopType = getStopType(isStopLossGain);
        String str = isBuySide ? "compra" : "venda";
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" ");
        sb.append(stopType);
        String string = sb.toString();
        int i4 = FlutterError + 9;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.orderId;
        String str2 = this.totalValue;
        String str3 = this.ticker;
        String str4 = this.dueDate;
        double d = this.price;
        double d2 = this.priceStop;
        double d3 = this.quantity;
        double d4 = this.priceTrigger;
        Double d5 = this.priceGain;
        Double d6 = this.priceTriggerGain;
        StringBuilder sb = new StringBuilder("StockTradingStopTradeAnalyticsModel(orderId=");
        sb.append(str);
        sb.append(", totalValue=");
        sb.append(str2);
        sb.append(", ticker=");
        sb.append(str3);
        sb.append(", dueDate=");
        sb.append(str4);
        sb.append(", price=");
        sb.append(d);
        sb.append(", priceStop=");
        sb.append(d2);
        sb.append(", quantity=");
        sb.append(d3);
        sb.append(", priceTrigger=");
        sb.append(d4);
        sb.append(", priceGain=");
        sb.append(d5);
        sb.append(", priceTriggerGain=");
        sb.append(d6);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.orderId.hashCode();
        int iHashCode3 = this.totalValue.hashCode();
        int iHashCode4 = this.ticker.hashCode();
        int iHashCode5 = this.dueDate.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.price);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.priceStop);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.quantity);
        int iM4 = UByte$$ExternalSyntheticBackport0.m(this.priceTrigger);
        Double d = this.priceGain;
        int iHashCode6 = 0;
        if (d == null) {
            int i2 = FlutterError + 67;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
        }
        Double d2 = this.priceTriggerGain;
        if (d2 != null) {
            iHashCode6 = d2.hashCode();
            int i4 = FlutterError + 73;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return (((((((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iM) * 31) + iM2) * 31) + iM3) * 31) + iM4) * 31) + iHashCode) * 31) + iHashCode6;
    }

    public final String getTotalValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 95;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.totalValue;
        int i4 = i2 + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getTicker() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.ticker;
        int i5 = i3 + 81;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getStopType(boolean isStopLossGain) {
        int i = 2 % 2;
        if (!isStopLossGain) {
            int i2 = FlutterError + 115;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return "Stop Loss";
        }
        int i4 = FlutterError + 7;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return "Stop Loss/Gain";
    }

    public final double getQuantity() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 51;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.quantity;
        int i5 = i2 + 95;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getPriceTriggerGain() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 81;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.priceTriggerGain;
        int i5 = i2 + 37;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getPriceTrigger() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.priceTrigger;
        int i5 = i2 + 103;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getPriceStop() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.priceStop;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getPriceGain() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.priceGain;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getPrice() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.price;
        }
        int i3 = 26 / 0;
        return this.price;
    }

    public final String getOrderId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.orderId;
        int i4 = i3 + 61;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        return "Enviar ordem de compra -";
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 != true) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 != true) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return "Enviar ordem de venda -";
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r1 = r1 + 69;
        br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel.ColorUtilsCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String getFeedbackValue(boolean r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel.FlutterError
            int r2 = r1 + 87
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            r3 = 1
            if (r2 == 0) goto L16
            r2 = 45
            int r2 = r2 / 0
            if (r5 == r3) goto L1b
            goto L18
        L16:
            if (r5 == r3) goto L1b
        L18:
            java.lang.String r5 = "Enviar ordem de venda -"
            goto L24
        L1b:
            int r1 = r1 + 69
            int r5 = r1 % 128
            br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel.ColorUtilsCompanion = r5
            int r1 = r1 % r0
            java.lang.String r5 = "Enviar ordem de compra -"
        L24:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel.getFeedbackValue(boolean):java.lang.String");
    }

    public final String getDueDate() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.dueDate;
        int i5 = i3 + 79;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingStopTradeAnalyticsModel)) {
            int i2 = ColorUtilsCompanion + 21;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 11;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModel = (StockTradingStopTradeAnalyticsModel) other;
        if (!Intrinsics.areEqual(this.orderId, stockTradingStopTradeAnalyticsModel.orderId)) {
            int i7 = ColorUtilsCompanion + 1;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual(this.totalValue, stockTradingStopTradeAnalyticsModel.totalValue)) {
            int i8 = ColorUtilsCompanion + 25;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if ((!Intrinsics.areEqual(this.ticker, stockTradingStopTradeAnalyticsModel.ticker)) || !Intrinsics.areEqual(this.dueDate, stockTradingStopTradeAnalyticsModel.dueDate) || Double.compare(this.price, stockTradingStopTradeAnalyticsModel.price) != 0) {
            return false;
        }
        if (Double.compare(this.priceStop, stockTradingStopTradeAnalyticsModel.priceStop) != 0) {
            int i10 = FlutterError + 119;
            ColorUtilsCompanion = i10 % 128;
            return i10 % 2 != 0;
        }
        if (Double.compare(this.quantity, stockTradingStopTradeAnalyticsModel.quantity) != 0 || Double.compare(this.priceTrigger, stockTradingStopTradeAnalyticsModel.priceTrigger) != 0 || !Intrinsics.areEqual((Object) this.priceGain, (Object) stockTradingStopTradeAnalyticsModel.priceGain)) {
            return false;
        }
        if (!(!Intrinsics.areEqual((Object) this.priceTriggerGain, (Object) stockTradingStopTradeAnalyticsModel.priceTriggerGain))) {
            return true;
        }
        int i11 = ColorUtilsCompanion + 103;
        FlutterError = i11 % 128;
        return i11 % 2 == 0;
    }

    public final StockTradingStopTradeAnalyticsModel copy(String orderId, String totalValue, String ticker, String dueDate, double price, double priceStop, double quantity, double priceTrigger, Double priceGain, Double priceTriggerGain) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderId, "");
        Intrinsics.checkNotNullParameter(totalValue, "");
        Intrinsics.checkNotNullParameter(ticker, "");
        Intrinsics.checkNotNullParameter(dueDate, "");
        StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModel = new StockTradingStopTradeAnalyticsModel(orderId, totalValue, ticker, dueDate, price, priceStop, quantity, priceTrigger, priceGain, priceTriggerGain);
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingStopTradeAnalyticsModel;
    }

    public final Double component9() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.priceGain;
        int i5 = i3 + 123;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component8() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.priceTrigger;
        }
        throw null;
    }

    public final double component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        double d = this.quantity;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 40 / 0;
        }
        return d;
    }

    public final double component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.priceStop;
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.price;
        int i5 = i2 + 75;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.dueDate;
            int i4 = 31 / 0;
        } else {
            str = this.dueDate;
        }
        int i5 = i3 + 35;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.ticker;
        int i4 = i3 + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.totalValue;
        int i5 = i2 + 19;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double component10() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.priceTriggerGain;
        if (i3 == 0) {
            int i4 = 9 / 0;
        }
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 53;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.orderId;
        int i5 = i2 + 39;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ StockTradingStopTradeAnalyticsModel copy$default(StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModel, String str, String str2, String str3, String str4, double d, double d2, double d3, double d4, Double d5, Double d6, int i, Object obj) {
        double d7;
        String str5;
        double d8;
        int i2 = 2 % 2;
        String str6 = (i & 1) != 0 ? stockTradingStopTradeAnalyticsModel.orderId : str;
        String str7 = (i & 2) != 0 ? stockTradingStopTradeAnalyticsModel.totalValue : str2;
        String str8 = (i & 4) != 0 ? stockTradingStopTradeAnalyticsModel.ticker : str3;
        String str9 = (i & 8) != 0 ? stockTradingStopTradeAnalyticsModel.dueDate : str4;
        double d9 = (i & 16) != 0 ? stockTradingStopTradeAnalyticsModel.price : d;
        double d10 = (i & 32) != 0 ? stockTradingStopTradeAnalyticsModel.priceStop : d2;
        if ((i & 64) != 0) {
            int i3 = FlutterError + 37;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                d7 = stockTradingStopTradeAnalyticsModel.quantity;
                int i4 = 2 / 0;
            } else {
                d7 = stockTradingStopTradeAnalyticsModel.quantity;
            }
        } else {
            d7 = d3;
        }
        if ((i & 128) != 0) {
            int i5 = ColorUtilsCompanion + 107;
            int i6 = i5 % 128;
            FlutterError = i6;
            int i7 = i5 % 2;
            str5 = str6;
            d8 = stockTradingStopTradeAnalyticsModel.priceTrigger;
            if (i7 == 0) {
                int i8 = 86 / 0;
            }
            int i9 = i6 + 89;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
        } else {
            str5 = str6;
            d8 = d4;
        }
        return stockTradingStopTradeAnalyticsModel.copy(str5, str7, str8, str9, d9, d10, d7, d8, (i & 256) != 0 ? stockTradingStopTradeAnalyticsModel.priceGain : d5, (i & 512) != 0 ? stockTradingStopTradeAnalyticsModel.priceTriggerGain : d6);
    }

    public StockTradingStopTradeAnalyticsModel() {
        this(null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }
}
