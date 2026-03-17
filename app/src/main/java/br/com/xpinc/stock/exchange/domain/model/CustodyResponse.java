package br.com.xpinc.stock.exchange.domain.model;

import br.com.xpinc.stock.exchange.domain.model.TradeModule;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0002\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010 \u001a\u00020\u001f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0012\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b)\u0010&J\u0012\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b*\u0010&J\u0012\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b+\u0010&J\u0012\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b,\u0010&J\u0012\u0010-\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b/\u0010&J\u0012\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b0\u0010&J\u0012\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b1\u0010&J\u0012\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b2\u0010&J\u0012\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b3\u0010&J\u0012\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b4\u0010&J\u0012\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b5\u0010&J\u0012\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b6\u0010&J\u0012\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b7\u0010&J\u0012\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b8\u0010&J\u0012\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b9\u0010&J\u0012\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b:\u0010&J\u0012\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b;\u0010&J\u0096\u0002\u0010<\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b<\u0010=J\u001a\u0010@\u001a\u00020?2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b@\u0010AJ\u0010\u0010C\u001a\u00020BHÖ\u0001¢\u0006\u0004\bC\u0010DJ\u0010\u0010E\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bE\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010F\u001a\u0004\bG\u0010#R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010F\u001a\u0004\bH\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010I\u001a\u0004\bJ\u0010&R\u001a\u0010\u0007\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010K\u001a\u0004\bL\u0010(R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010I\u001a\u0004\bM\u0010&R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010I\u001a\u0004\bN\u0010&R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010I\u001a\u0004\bO\u0010&R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010I\u001a\u0004\bP\u0010&R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010Q\u001a\u0004\bR\u0010.R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010I\u001a\u0004\bS\u0010&R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010I\u001a\u0004\bT\u0010&R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010I\u001a\u0004\bU\u0010&R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010I\u001a\u0004\bV\u0010&R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010I\u001a\u0004\bW\u0010&R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010I\u001a\u0004\bX\u0010&R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010I\u001a\u0004\bY\u0010&R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010I\u001a\u0004\bZ\u0010&R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010I\u001a\u0004\b[\u0010&R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010I\u001a\u0004\b\\\u0010&R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010I\u001a\u0004\b]\u0010&R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010I\u001a\u0004\b^\u0010&R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010I\u001a\u0004\b_\u0010&"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/CustodyResponse;", "", "", "market", "module", "", FirebaseAnalytics.Param.QUANTITY, "gainLoss", "gainLossReported", "gainLossProjected", "average", "openingQuantity", "", "availableQuantity", "btcQuantity", "totalQuantity", "projectedQuantity", "termQuantity", "openBuyQuantity", "openBuyFilled", "executedBuyQuantity", "executedBuyFilled", "openSellQuantity", "openSellFilled", "executedSellQuantity", "executedSellFilled", "guaranteeBlockedQuantity", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;DLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "stock", "clientCode", "Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "toCustody", "(Ljava/lang/String;Ljava/lang/Long;)Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Double;", "component4", "()D", "component5", "component6", "component7", "component8", "component9", "()Ljava/lang/Long;", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;DLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lbr/com/xpinc/stock/exchange/domain/model/CustodyResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getMarket", "getModule", "Ljava/lang/Double;", "getQuantity", "D", "getGainLoss", "getGainLossReported", "getGainLossProjected", "getAverage", "getOpeningQuantity", "Ljava/lang/Long;", "getAvailableQuantity", "getBtcQuantity", "getTotalQuantity", "getProjectedQuantity", "getTermQuantity", "getOpenBuyQuantity", "getOpenBuyFilled", "getExecutedBuyQuantity", "getExecutedBuyFilled", "getOpenSellQuantity", "getOpenSellFilled", "getExecutedSellQuantity", "getExecutedSellFilled", "getGuaranteeBlockedQuantity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CustodyResponse {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Long availableQuantity;
    private final Double average;
    private final Double btcQuantity;
    private final Double executedBuyFilled;
    private final Double executedBuyQuantity;
    private final Double executedSellFilled;
    private final Double executedSellQuantity;
    private final double gainLoss;
    private final Double gainLossProjected;
    private final Double gainLossReported;
    private final Double guaranteeBlockedQuantity;
    private final String market;
    private final String module;
    private final Double openBuyFilled;
    private final Double openBuyQuantity;
    private final Double openSellFilled;
    private final Double openSellQuantity;
    private final Double openingQuantity;
    private final Double projectedQuantity;
    private final Double quantity;
    private final Double termQuantity;
    private final Double totalQuantity;

    public CustodyResponse(@Json(name = "market") String str, @Json(name = "module") String str2, @Json(name = FirebaseAnalytics.Param.QUANTITY) Double d, @Json(name = "gainLoss") double d2, @Json(name = "gainLossReported") Double d3, @Json(name = "gainLossProjected") Double d4, @Json(name = "average") Double d5, @Json(name = "openingQuantity") Double d6, @Json(name = "availableQuantity") Long l, @Json(name = "btcQuantity") Double d7, @Json(name = "totalQuantity") Double d8, @Json(name = "projectedQuantity") Double d9, @Json(name = "termQuantity") Double d10, @Json(name = "openBuyQuantity") Double d11, @Json(name = "openBuyFilled") Double d12, @Json(name = "executedBuyQuantity") Double d13, @Json(name = "executedBuyFilled") Double d14, @Json(name = "openSellQuantity") Double d15, @Json(name = "openSellFilled") Double d16, @Json(name = "executedSellQuantity") Double d17, @Json(name = "executedSellFilled") Double d18, @Json(name = "guaranteeBlockedQuantity") Double d19) {
        this.market = str;
        this.module = str2;
        this.quantity = d;
        this.gainLoss = d2;
        this.gainLossReported = d3;
        this.gainLossProjected = d4;
        this.average = d5;
        this.openingQuantity = d6;
        this.availableQuantity = l;
        this.btcQuantity = d7;
        this.totalQuantity = d8;
        this.projectedQuantity = d9;
        this.termQuantity = d10;
        this.openBuyQuantity = d11;
        this.openBuyFilled = d12;
        this.executedBuyQuantity = d13;
        this.executedBuyFilled = d14;
        this.openSellQuantity = d15;
        this.openSellFilled = d16;
        this.executedSellQuantity = d17;
        this.executedSellFilled = d18;
        this.guaranteeBlockedQuantity = d19;
    }

    public final Custody toCustody(String stock, Long clientCode) {
        long j;
        String str;
        double dDoubleValue;
        double dDoubleValue2;
        int i = 2 % 2;
        if (clientCode != null) {
            long jLongValue = clientCode.longValue();
            int i2 = FlutterError + 103;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            j = jLongValue;
        } else {
            j = 0;
        }
        if (stock == null) {
            int i4 = ColorUtilsCompanion + 7;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            str = "";
        } else {
            str = stock;
        }
        TradeModule.Companion companion = TradeModule.INSTANCE;
        TradeModule tradeModuleIsEnabledMessageCompanion = TradeModule.Companion.IsEnabledMessageCompanion(this.module);
        Double d = this.quantity;
        double dDoubleValue3 = d != null ? d.doubleValue() : 0.0d;
        double d2 = this.gainLoss;
        Double d3 = this.gainLossReported;
        double dDoubleValue4 = d3 != null ? d3.doubleValue() : 0.0d;
        Double d4 = this.gainLossProjected;
        if (d4 != null) {
            int i6 = FlutterError + 31;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            dDoubleValue = d4.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        Double d5 = this.average;
        if (d5 != null) {
            int i8 = FlutterError + 95;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                dDoubleValue2 = d5.doubleValue();
                int i9 = 69 / 0;
            } else {
                dDoubleValue2 = d5.doubleValue();
            }
        } else {
            dDoubleValue2 = 0.0d;
        }
        Double d6 = this.openingQuantity;
        double dDoubleValue5 = d6 != null ? d6.doubleValue() : 0.0d;
        Long l = this.availableQuantity;
        long jLongValue2 = l != null ? l.longValue() : 0L;
        Double d7 = this.btcQuantity;
        double dDoubleValue6 = d7 != null ? d7.doubleValue() : 0.0d;
        Double d8 = this.totalQuantity;
        double dDoubleValue7 = d8 != null ? d8.doubleValue() : 0.0d;
        Double d9 = this.projectedQuantity;
        return new Custody(j, str, null, tradeModuleIsEnabledMessageCompanion, dDoubleValue3, d2, dDoubleValue4, dDoubleValue, dDoubleValue2, dDoubleValue5, jLongValue2, dDoubleValue6, dDoubleValue7, d9 != null ? d9.doubleValue() : 0.0d);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.market;
        String str2 = this.module;
        Double d = this.quantity;
        double d2 = this.gainLoss;
        Double d3 = this.gainLossReported;
        Double d4 = this.gainLossProjected;
        Double d5 = this.average;
        Double d6 = this.openingQuantity;
        Long l = this.availableQuantity;
        Double d7 = this.btcQuantity;
        Double d8 = this.totalQuantity;
        Double d9 = this.projectedQuantity;
        Double d10 = this.termQuantity;
        Double d11 = this.openBuyQuantity;
        Double d12 = this.openBuyFilled;
        Double d13 = this.executedBuyQuantity;
        Double d14 = this.executedBuyFilled;
        Double d15 = this.openSellQuantity;
        Double d16 = this.openSellFilled;
        Double d17 = this.executedSellQuantity;
        Double d18 = this.executedSellFilled;
        Double d19 = this.guaranteeBlockedQuantity;
        StringBuilder sb = new StringBuilder("CustodyResponse(market=");
        sb.append(str);
        sb.append(", module=");
        sb.append(str2);
        sb.append(", quantity=");
        sb.append(d);
        sb.append(", gainLoss=");
        sb.append(d2);
        sb.append(", gainLossReported=");
        sb.append(d3);
        sb.append(", gainLossProjected=");
        sb.append(d4);
        sb.append(", average=");
        sb.append(d5);
        sb.append(", openingQuantity=");
        sb.append(d6);
        sb.append(", availableQuantity=");
        sb.append(l);
        sb.append(", btcQuantity=");
        sb.append(d7);
        sb.append(", totalQuantity=");
        sb.append(d8);
        sb.append(", projectedQuantity=");
        sb.append(d9);
        sb.append(", termQuantity=");
        sb.append(d10);
        sb.append(", openBuyQuantity=");
        sb.append(d11);
        sb.append(", openBuyFilled=");
        sb.append(d12);
        sb.append(", executedBuyQuantity=");
        sb.append(d13);
        sb.append(", executedBuyFilled=");
        sb.append(d14);
        sb.append(", openSellQuantity=");
        sb.append(d15);
        sb.append(", openSellFilled=");
        sb.append(d16);
        sb.append(", executedSellQuantity=");
        sb.append(d17);
        sb.append(", executedSellFilled=");
        sb.append(d18);
        sb.append(", guaranteeBlockedQuantity=");
        sb.append(d19);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 48 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i;
        int iHashCode4;
        int i2;
        int iHashCode5;
        int iHashCode6;
        int i3;
        int iHashCode7;
        int i4;
        int iHashCode8;
        int i5;
        int iHashCode9;
        int i6 = 2 % 2;
        String str = this.market;
        if (str == null) {
            int i7 = FlutterError + 95;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.module;
        int iHashCode10 = str2 == null ? 0 : str2.hashCode();
        Double d = this.quantity;
        if (d == null) {
            int i9 = FlutterError + 119;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = d.hashCode();
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.gainLoss);
        Double d2 = this.gainLossReported;
        int iHashCode11 = d2 == null ? 0 : d2.hashCode();
        Double d3 = this.gainLossProjected;
        int iHashCode12 = d3 == null ? 0 : d3.hashCode();
        Double d4 = this.average;
        int iHashCode13 = d4 == null ? 0 : d4.hashCode();
        Double d5 = this.openingQuantity;
        if (d5 == null) {
            int i11 = ColorUtilsCompanion + 109;
            int i12 = i11 % 128;
            FlutterError = i12;
            iHashCode3 = i11 % 2 != 0 ? 1 : 0;
            int i13 = i12 + 91;
            ColorUtilsCompanion = i13 % 128;
            int i14 = i13 % 2;
        } else {
            iHashCode3 = d5.hashCode();
        }
        Long l = this.availableQuantity;
        int iHashCode14 = l == null ? 0 : l.hashCode();
        Double d6 = this.btcQuantity;
        int iHashCode15 = d6 == null ? 0 : d6.hashCode();
        Double d7 = this.totalQuantity;
        int iHashCode16 = d7 == null ? 0 : d7.hashCode();
        Double d8 = this.projectedQuantity;
        int iHashCode17 = d8 == null ? 0 : d8.hashCode();
        Double d9 = this.termQuantity;
        int iHashCode18 = d9 == null ? 0 : d9.hashCode();
        Double d10 = this.openBuyQuantity;
        if (d10 == null) {
            int i15 = ColorUtilsCompanion + 97;
            i = iHashCode18;
            FlutterError = i15 % 128;
            int i16 = i15 % 2;
            iHashCode4 = 0;
        } else {
            i = iHashCode18;
            iHashCode4 = d10.hashCode();
        }
        Double d11 = this.openBuyFilled;
        if (d11 == null) {
            int i17 = ColorUtilsCompanion + 55;
            i2 = iHashCode4;
            FlutterError = i17 % 128;
            iHashCode5 = i17 % 2 != 0 ? 1 : 0;
        } else {
            i2 = iHashCode4;
            iHashCode5 = d11.hashCode();
        }
        Double d12 = this.executedBuyQuantity;
        if (d12 == null) {
            int i18 = FlutterError + 79;
            ColorUtilsCompanion = i18 % 128;
            int i19 = i18 % 2;
            iHashCode6 = 0;
        } else {
            iHashCode6 = d12.hashCode();
        }
        Double d13 = this.executedBuyFilled;
        if (d13 == null) {
            int i20 = FlutterError + 99;
            i3 = iHashCode6;
            ColorUtilsCompanion = i20 % 128;
            int i21 = i20 % 2;
            iHashCode7 = 0;
        } else {
            i3 = iHashCode6;
            iHashCode7 = d13.hashCode();
        }
        Double d14 = this.openSellQuantity;
        int iHashCode19 = d14 == null ? 0 : d14.hashCode();
        Double d15 = this.openSellFilled;
        if (d15 == null) {
            int i22 = FlutterError + 105;
            i4 = iHashCode7;
            ColorUtilsCompanion = i22 % 128;
            iHashCode8 = i22 % 2 == 0 ? 1 : 0;
        } else {
            i4 = iHashCode7;
            iHashCode8 = d15.hashCode();
        }
        Double d16 = this.executedSellQuantity;
        int iHashCode20 = d16 == null ? 0 : d16.hashCode();
        Double d17 = this.executedSellFilled;
        if (d17 == null) {
            int i23 = ColorUtilsCompanion + 123;
            i5 = iHashCode8;
            FlutterError = i23 % 128;
            iHashCode9 = i23 % 2 != 0 ? 1 : 0;
        } else {
            i5 = iHashCode8;
            iHashCode9 = d17.hashCode();
        }
        Double d18 = this.guaranteeBlockedQuantity;
        return (((((((((((((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode10) * 31) + iHashCode2) * 31) + iM) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode3) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode17) * 31) + i) * 31) + i2) * 31) + iHashCode5) * 31) + i3) * 31) + i4) * 31) + iHashCode19) * 31) + i5) * 31) + iHashCode20) * 31) + iHashCode9) * 31) + (d18 != null ? d18.hashCode() : 0);
    }

    public final Double getTotalQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.totalQuantity;
        int i5 = i2 + 41;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Double getTermQuantity() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Double d = this.termQuantity;
        int i4 = i3 + 57;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final Double getQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 95;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.quantity;
        int i5 = i2 + 73;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 91 / 0;
        }
        return d;
    }

    public final Double getProjectedQuantity() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.projectedQuantity;
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getOpeningQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.openingQuantity;
        int i5 = i3 + 23;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Double getOpenSellQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.openSellQuantity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getOpenSellFilled() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.openSellFilled;
        int i5 = i2 + 57;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getOpenBuyQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.openBuyQuantity;
        int i5 = i2 + 65;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getOpenBuyFilled() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.openBuyFilled;
        int i5 = i2 + 75;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getModule() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.module;
        int i5 = i3 + 121;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 95 / 0;
        }
        return str;
    }

    public final String getMarket() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.market;
        int i4 = i3 + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Double getGuaranteeBlockedQuantity() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.guaranteeBlockedQuantity;
        int i5 = i3 + 87;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 66 / 0;
        }
        return d;
    }

    public final Double getGainLossReported() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.gainLossReported;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getGainLossProjected() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.gainLossProjected;
        if (i3 == 0) {
            int i4 = 26 / 0;
        }
        return d;
    }

    public final double getGainLoss() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        double d = this.gainLoss;
        int i4 = i3 + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final Double getExecutedSellQuantity() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 111;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.executedSellQuantity;
        int i5 = i2 + 39;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 44 / 0;
        }
        return d;
    }

    public final Double getExecutedSellFilled() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.executedSellFilled;
        int i5 = i3 + 3;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 89 / 0;
        }
        return d;
    }

    public final Double getExecutedBuyQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.executedBuyQuantity;
        int i5 = i2 + 91;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 97 / 0;
        }
        return d;
    }

    public final Double getExecutedBuyFilled() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.executedBuyFilled;
        int i5 = i3 + 95;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getBtcQuantity() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Double d = this.btcQuantity;
        int i4 = i2 + 17;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 24 / 0;
        }
        return d;
    }

    public final Double getAverage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.average;
        int i5 = i3 + 45;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Long getAvailableQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.availableQuantity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 67;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof CustodyResponse)) {
            return false;
        }
        CustodyResponse custodyResponse = (CustodyResponse) other;
        if (!Intrinsics.areEqual(this.market, custodyResponse.market) || !Intrinsics.areEqual(this.module, custodyResponse.module) || !Intrinsics.areEqual((Object) this.quantity, (Object) custodyResponse.quantity) || Double.compare(this.gainLoss, custodyResponse.gainLoss) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.gainLossReported, (Object) custodyResponse.gainLossReported)) {
            int i3 = ColorUtilsCompanion + 57;
            FlutterError = i3 % 128;
            return i3 % 2 != 0;
        }
        if (!Intrinsics.areEqual((Object) this.gainLossProjected, (Object) custodyResponse.gainLossProjected)) {
            int i4 = FlutterError + 27;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.average, (Object) custodyResponse.average) || !Intrinsics.areEqual((Object) this.openingQuantity, (Object) custodyResponse.openingQuantity)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.availableQuantity, custodyResponse.availableQuantity)) {
            int i6 = FlutterError + 87;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 == 0;
        }
        if (!Intrinsics.areEqual((Object) this.btcQuantity, (Object) custodyResponse.btcQuantity)) {
            int i7 = FlutterError + 67;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.totalQuantity, (Object) custodyResponse.totalQuantity)) {
            int i9 = ColorUtilsCompanion + 93;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.projectedQuantity, (Object) custodyResponse.projectedQuantity) || !Intrinsics.areEqual((Object) this.termQuantity, (Object) custodyResponse.termQuantity) || !Intrinsics.areEqual((Object) this.openBuyQuantity, (Object) custodyResponse.openBuyQuantity)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.openBuyFilled, (Object) custodyResponse.openBuyFilled)) {
            int i11 = ColorUtilsCompanion + 3;
            FlutterError = i11 % 128;
            return i11 % 2 != 0;
        }
        if (!Intrinsics.areEqual((Object) this.executedBuyQuantity, (Object) custodyResponse.executedBuyQuantity)) {
            int i12 = FlutterError + 59;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.executedBuyFilled, (Object) custodyResponse.executedBuyFilled)) {
            int i14 = ColorUtilsCompanion + 5;
            FlutterError = i14 % 128;
            int i15 = i14 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.openSellQuantity, (Object) custodyResponse.openSellQuantity) || !Intrinsics.areEqual((Object) this.openSellFilled, (Object) custodyResponse.openSellFilled)) {
            return false;
        }
        if (Intrinsics.areEqual((Object) this.executedSellQuantity, (Object) custodyResponse.executedSellQuantity)) {
            return Intrinsics.areEqual((Object) this.executedSellFilled, (Object) custodyResponse.executedSellFilled) && Intrinsics.areEqual((Object) this.guaranteeBlockedQuantity, (Object) custodyResponse.guaranteeBlockedQuantity);
        }
        int i16 = ColorUtilsCompanion + 5;
        FlutterError = i16 % 128;
        int i17 = i16 % 2;
        return false;
    }

    public final CustodyResponse copy(@Json(name = "market") String market, @Json(name = "module") String module, @Json(name = FirebaseAnalytics.Param.QUANTITY) Double quantity, @Json(name = "gainLoss") double gainLoss, @Json(name = "gainLossReported") Double gainLossReported, @Json(name = "gainLossProjected") Double gainLossProjected, @Json(name = "average") Double average, @Json(name = "openingQuantity") Double openingQuantity, @Json(name = "availableQuantity") Long availableQuantity, @Json(name = "btcQuantity") Double btcQuantity, @Json(name = "totalQuantity") Double totalQuantity, @Json(name = "projectedQuantity") Double projectedQuantity, @Json(name = "termQuantity") Double termQuantity, @Json(name = "openBuyQuantity") Double openBuyQuantity, @Json(name = "openBuyFilled") Double openBuyFilled, @Json(name = "executedBuyQuantity") Double executedBuyQuantity, @Json(name = "executedBuyFilled") Double executedBuyFilled, @Json(name = "openSellQuantity") Double openSellQuantity, @Json(name = "openSellFilled") Double openSellFilled, @Json(name = "executedSellQuantity") Double executedSellQuantity, @Json(name = "executedSellFilled") Double executedSellFilled, @Json(name = "guaranteeBlockedQuantity") Double guaranteeBlockedQuantity) {
        int i = 2 % 2;
        CustodyResponse custodyResponse = new CustodyResponse(market, module, quantity, gainLoss, gainLossReported, gainLossProjected, average, openingQuantity, availableQuantity, btcQuantity, totalQuantity, projectedQuantity, termQuantity, openBuyQuantity, openBuyFilled, executedBuyQuantity, executedBuyFilled, openSellQuantity, openSellFilled, executedSellQuantity, executedSellFilled, guaranteeBlockedQuantity);
        int i2 = FlutterError + 5;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 29 / 0;
        }
        return custodyResponse;
    }

    public final Long component9() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Long l = this.availableQuantity;
        int i4 = i3 + 47;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return l;
    }

    public final Double component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Double d = this.openingQuantity;
        int i4 = i2 + 65;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.average;
        int i5 = i2 + 119;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 28 / 0;
        }
        return d;
    }

    public final Double component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.gainLossProjected;
        int i5 = i3 + 77;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.gainLossReported;
        int i5 = i2 + 75;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 61;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        double d = this.gainLoss;
        int i4 = i2 + 15;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.quantity;
        int i5 = i3 + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component22() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.guaranteeBlockedQuantity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component21() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Double d = this.executedSellFilled;
        int i4 = i2 + 29;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double component20() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Double d = this.executedSellQuantity;
        int i4 = i3 + 91;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.module;
            int i4 = 25 / 0;
        } else {
            str = this.module;
        }
        int i5 = i3 + 73;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double component19() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.openSellFilled;
        int i5 = i2 + 117;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component18() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.openSellQuantity;
        int i5 = i3 + 93;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component17() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 13;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.executedBuyFilled;
        int i5 = i2 + 5;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 94 / 0;
        }
        return d;
    }

    public final Double component16() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.executedBuyQuantity;
        int i5 = i3 + 101;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component15() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.openBuyFilled;
        }
        throw null;
    }

    public final Double component14() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Double d = this.openBuyQuantity;
        int i4 = i3 + 35;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double component13() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.termQuantity;
        int i4 = i3 + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double component12() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.projectedQuantity;
        if (i3 == 0) {
            int i4 = 78 / 0;
        }
        return d;
    }

    public final Double component11() {
        Double d;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 31;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            d = this.totalQuantity;
            int i4 = 50 / 0;
        } else {
            d = this.totalQuantity;
        }
        int i5 = i2 + 17;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 24 / 0;
        }
        return d;
    }

    public final Double component10() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.btcQuantity;
        int i5 = i3 + 39;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 64 / 0;
        }
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.market;
        int i4 = i3 + 19;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 44 / 0;
        }
        return str;
    }

    public static /* synthetic */ CustodyResponse copy$default(CustodyResponse custodyResponse, String str, String str2, Double d, double d2, Double d3, Double d4, Double d5, Double d6, Long l, Double d7, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, Double d14, Double d15, Double d16, Double d17, Double d18, Double d19, int i, Object obj) {
        Double d20;
        Double d21;
        Double d22;
        Double d23;
        Double d24;
        Double d25;
        Double d26;
        Double d27;
        Double d28;
        int i2 = 2 % 2;
        int i3 = FlutterError + 49;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        String str3 = (i3 % 2 == 0 || (i & 1) == 0) ? str : custodyResponse.market;
        String str4 = (i & 2) != 0 ? custodyResponse.module : str2;
        if ((i & 4) != 0) {
            int i5 = i4 + 1;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                Double d29 = custodyResponse.quantity;
                throw null;
            }
            d20 = custodyResponse.quantity;
        } else {
            d20 = d;
        }
        double d30 = (i & 8) != 0 ? custodyResponse.gainLoss : d2;
        Double d31 = (i & 16) != 0 ? custodyResponse.gainLossReported : d3;
        Double d32 = (i & 32) != 0 ? custodyResponse.gainLossProjected : d4;
        if ((i & 64) != 0) {
            int i6 = i4 + 67;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                Double d33 = custodyResponse.average;
                throw null;
            }
            d21 = custodyResponse.average;
        } else {
            d21 = d5;
        }
        Double d34 = (i & 128) != 0 ? custodyResponse.openingQuantity : d6;
        Long l2 = (i & 256) != 0 ? custodyResponse.availableQuantity : l;
        Double d35 = (i & 512) != 0 ? custodyResponse.btcQuantity : d7;
        Double d36 = (i & 1024) != 0 ? custodyResponse.totalQuantity : d8;
        Double d37 = (i & 2048) != 0 ? custodyResponse.projectedQuantity : d9;
        Double d38 = (i & 4096) != 0 ? custodyResponse.termQuantity : d10;
        Double d39 = (i & 8192) != 0 ? custodyResponse.openBuyQuantity : d11;
        if ((i & 16384) != 0) {
            int i7 = FlutterError + 17;
            d22 = d37;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            d23 = custodyResponse.openBuyFilled;
        } else {
            d22 = d37;
            d23 = d12;
        }
        Double d40 = (32768 & i) != 0 ? custodyResponse.executedBuyQuantity : d13;
        if ((i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            d25 = d40;
            int i9 = ColorUtilsCompanion + 61;
            d24 = d23;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                Double d41 = custodyResponse.executedBuyFilled;
                throw null;
            }
            d26 = custodyResponse.executedBuyFilled;
        } else {
            d24 = d23;
            d25 = d40;
            d26 = d14;
        }
        Double d42 = (131072 & i) != 0 ? custodyResponse.openSellQuantity : d15;
        Double d43 = (i & 262144) != 0 ? custodyResponse.openSellFilled : d16;
        Double d44 = (i & 524288) != 0 ? custodyResponse.executedSellQuantity : d17;
        Double d45 = (i & 1048576) != 0 ? custodyResponse.executedSellFilled : d18;
        if ((i & 2097152) != 0) {
            int i10 = FlutterError + 69;
            d27 = d45;
            ColorUtilsCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                Double d46 = custodyResponse.guaranteeBlockedQuantity;
                throw null;
            }
            d28 = custodyResponse.guaranteeBlockedQuantity;
        } else {
            d27 = d45;
            d28 = d19;
        }
        return custodyResponse.copy(str3, str4, d20, d30, d31, d32, d21, d34, l2, d35, d36, d22, d38, d39, d24, d25, d26, d42, d43, d44, d27, d28);
    }
}
