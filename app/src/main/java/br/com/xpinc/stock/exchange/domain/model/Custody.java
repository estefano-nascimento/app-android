package br.com.xpinc.stock.exchange.domain.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\n\u0012\u0006\u0010\u0013\u001a\u00020\n\u0012\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\"\u0010 J\u0010\u0010#\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b#\u0010 J\u0010\u0010$\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b$\u0010 J\u0010\u0010%\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b%\u0010 J\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u0018J\u0010\u0010'\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b'\u0010 J\u0010\u0010(\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b(\u0010 J\u0010\u0010)\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b)\u0010 J \u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/J\u0010\u00101\u001a\u000200HÖ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b3\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00108\u001a\u0004\b9\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010:\u001a\u0004\b;\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010<\u001a\u0004\b=\u0010 R\u001a\u0010\f\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010<\u001a\u0004\b>\u0010 R\u001a\u0010\r\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010<\u001a\u0004\b?\u0010 R\u001a\u0010\u000e\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010<\u001a\u0004\b@\u0010 R\u001a\u0010\u000f\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010<\u001a\u0004\bA\u0010 R\u001a\u0010\u0010\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010<\u001a\u0004\bB\u0010 R\u001a\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00104\u001a\u0004\bC\u0010\u0018R\u001a\u0010\u0012\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010<\u001a\u0004\bD\u0010 R\u001a\u0010\u0013\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010<\u001a\u0004\bE\u0010 R\u001a\u0010\u0014\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010<\u001a\u0004\bF\u0010 "}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "", "", "clientCode", "", "stock", "Lbr/com/xpinc/stock/exchange/domain/model/Exchange;", "exchange", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "module", "", FirebaseAnalytics.Param.QUANTITY, "gainLoss", "gainLossReported", "gainLossProjected", "average", "openingQuantity", "availableQuantity", "btcQuantity", "totalQuantity", "projectedQuantity", "<init>", "(JLjava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/Exchange;Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;DDDDDDJDDD)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Lbr/com/xpinc/stock/exchange/domain/model/Exchange;", "component4", "()Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "component5", "()D", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(JLjava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/Exchange;Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;DDDDDDJDDD)Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "J", "getClientCode", "Ljava/lang/String;", "getStock", "Lbr/com/xpinc/stock/exchange/domain/model/Exchange;", "getExchange", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "getModule", "D", "getQuantity", "getGainLoss", "getGainLossReported", "getGainLossProjected", "getAverage", "getOpeningQuantity", "getAvailableQuantity", "getBtcQuantity", "getTotalQuantity", "getProjectedQuantity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Custody {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final long availableQuantity;
    private final double average;
    private final double btcQuantity;
    private final long clientCode;
    private final Exchange exchange;
    private final double gainLoss;
    private final double gainLossProjected;
    private final double gainLossReported;
    private final TradeModule module;
    private final double openingQuantity;
    private final double projectedQuantity;
    private final double quantity;
    private final String stock;
    private final double totalQuantity;

    public Custody(long j, String str, Exchange exchange, TradeModule tradeModule, double d, double d2, double d3, double d4, double d5, double d6, long j2, double d7, double d8, double d9) {
        Intrinsics.checkNotNullParameter(str, "");
        this.clientCode = j;
        this.stock = str;
        this.exchange = exchange;
        this.module = tradeModule;
        this.quantity = d;
        this.gainLoss = d2;
        this.gainLossReported = d3;
        this.gainLossProjected = d4;
        this.average = d5;
        this.openingQuantity = d6;
        this.availableQuantity = j2;
        this.btcQuantity = d7;
        this.totalQuantity = d8;
        this.projectedQuantity = d9;
    }

    public final String toString() {
        int i = 2 % 2;
        long j = this.clientCode;
        String str = this.stock;
        Exchange exchange = this.exchange;
        TradeModule tradeModule = this.module;
        double d = this.quantity;
        double d2 = this.gainLoss;
        double d3 = this.gainLossReported;
        double d4 = this.gainLossProjected;
        double d5 = this.average;
        double d6 = this.openingQuantity;
        long j2 = this.availableQuantity;
        double d7 = this.btcQuantity;
        double d8 = this.totalQuantity;
        double d9 = this.projectedQuantity;
        StringBuilder sb = new StringBuilder("Custody(clientCode=");
        sb.append(j);
        sb.append(", stock=");
        sb.append(str);
        sb.append(", exchange=");
        sb.append(exchange);
        sb.append(", module=");
        sb.append(tradeModule);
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
        sb.append(j2);
        sb.append(", btcQuantity=");
        sb.append(d7);
        sb.append(", totalQuantity=");
        sb.append(d8);
        sb.append(", projectedQuantity=");
        sb.append(d9);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iM;
        int iHashCode;
        Exchange exchange;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode3 = 0;
        long j = this.clientCode;
        if (i3 != 0) {
            iM = UByte$$ExternalSyntheticBackport0.m(j);
            iHashCode = this.stock.hashCode();
            exchange = this.exchange;
            iHashCode2 = 1;
            if (exchange != null) {
                iHashCode3 = 1;
                iHashCode2 = iHashCode3;
                iHashCode3 = exchange.hashCode();
            }
        } else {
            iM = UByte$$ExternalSyntheticBackport0.m(j);
            iHashCode = this.stock.hashCode();
            exchange = this.exchange;
            if (exchange == null) {
                iHashCode2 = 0;
            } else {
                iHashCode2 = iHashCode3;
                iHashCode3 = exchange.hashCode();
            }
        }
        TradeModule tradeModule = this.module;
        if (tradeModule != null) {
            iHashCode2 = tradeModule.hashCode();
            int i4 = FlutterError + 71;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        int iM2 = (((((((((((((((((((((((((iM * 31) + iHashCode) * 31) + iHashCode3) * 31) + iHashCode2) * 31) + UByte$$ExternalSyntheticBackport0.m(this.quantity)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.gainLoss)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.gainLossReported)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.gainLossProjected)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.average)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.openingQuantity)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.availableQuantity)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.btcQuantity)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.totalQuantity)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.projectedQuantity);
        int i6 = FlutterError + 3;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return iM2;
    }

    public final double getTotalQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.totalQuantity;
        int i5 = i2 + 29;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getStock() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.stock;
        int i5 = i3 + 9;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double getQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.quantity;
        int i5 = i2 + 109;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 41 / 0;
        }
        return d;
    }

    public final double getProjectedQuantity() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.projectedQuantity;
        }
        int i3 = 93 / 0;
        return this.projectedQuantity;
    }

    public final double getOpeningQuantity() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.openingQuantity;
        int i5 = i2 + 13;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final TradeModule getModule() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        TradeModule tradeModule = this.module;
        int i5 = i3 + 13;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return tradeModule;
    }

    public final double getGainLossReported() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.gainLossReported;
        int i5 = i2 + 85;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 1 / 0;
        }
        return d;
    }

    public final double getGainLossProjected() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.gainLossProjected;
        int i5 = i3 + 85;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getGainLoss() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        double d = this.gainLoss;
        int i4 = i2 + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Exchange getExchange() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Exchange exchange = this.exchange;
        int i5 = i3 + 61;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return exchange;
    }

    public final long getClientCode() {
        long j;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 37;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            j = this.clientCode;
            int i4 = 65 / 0;
        } else {
            j = this.clientCode;
        }
        int i5 = i2 + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getBtcQuantity() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.btcQuantity;
        int i5 = i2 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getAverage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 101;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.average;
        int i4 = i2 + 121;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final long getAvailableQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.availableQuantity;
        }
        int i3 = 38 / 0;
        return this.availableQuantity;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 49;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof Custody)) {
            int i4 = ColorUtils;
            int i5 = i4 + 5;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 19;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 82 / 0;
            }
            return false;
        }
        Custody custody = (Custody) other;
        if (this.clientCode != custody.clientCode) {
            return false;
        }
        if (!Intrinsics.areEqual(this.stock, custody.stock)) {
            int i9 = FlutterError + 121;
            ColorUtils = i9 % 128;
            return i9 % 2 == 0;
        }
        if (this.exchange != custody.exchange) {
            int i10 = ColorUtils + 71;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (this.module == custody.module) {
            return Double.compare(this.quantity, custody.quantity) == 0 && Double.compare(this.gainLoss, custody.gainLoss) == 0 && Double.compare(this.gainLossReported, custody.gainLossReported) == 0 && Double.compare(this.gainLossProjected, custody.gainLossProjected) == 0 && Double.compare(this.average, custody.average) == 0 && Double.compare(this.openingQuantity, custody.openingQuantity) == 0 && this.availableQuantity == custody.availableQuantity && Double.compare(this.btcQuantity, custody.btcQuantity) == 0 && Double.compare(this.totalQuantity, custody.totalQuantity) == 0 && Double.compare(this.projectedQuantity, custody.projectedQuantity) == 0;
        }
        int i12 = FlutterError + 101;
        ColorUtils = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    public final Custody copy(long clientCode, String stock, Exchange exchange, TradeModule module, double quantity, double gainLoss, double gainLossReported, double gainLossProjected, double average, double openingQuantity, long availableQuantity, double btcQuantity, double totalQuantity, double projectedQuantity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stock, "");
        Custody custody = new Custody(clientCode, stock, exchange, module, quantity, gainLoss, gainLossReported, gainLossProjected, average, openingQuantity, availableQuantity, btcQuantity, totalQuantity, projectedQuantity);
        int i2 = FlutterError + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return custody;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component9() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.average;
        int i5 = i2 + 53;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 53 / 0;
        }
        return d;
    }

    public final double component8() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.gainLossProjected;
        }
        throw null;
    }

    public final double component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.gainLossReported;
        int i5 = i2 + 7;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.gainLoss;
        int i5 = i3 + 73;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.quantity;
        }
        throw null;
    }

    public final TradeModule component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.module;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Exchange component3() {
        Exchange exchange;
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            exchange = this.exchange;
            int i4 = 73 / 0;
        } else {
            exchange = this.exchange;
        }
        int i5 = i3 + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return exchange;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.stock;
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        return str;
    }

    public final double component14() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.projectedQuantity;
        int i5 = i3 + 57;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component13() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.totalQuantity;
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component12() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.btcQuantity;
        }
        int i3 = 80 / 0;
        return this.btcQuantity;
    }

    public final long component11() {
        long j;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 121;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            j = this.availableQuantity;
            int i4 = 32 / 0;
        } else {
            j = this.availableQuantity;
        }
        int i5 = i2 + 59;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final double component10() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.openingQuantity;
        int i4 = i3 + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 48 / 0;
        }
        return d;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        long j = this.clientCode;
        int i5 = i3 + 87;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 80 / 0;
        }
        return j;
    }

    public static /* synthetic */ Custody copy$default(Custody custody, long j, String str, Exchange exchange, TradeModule tradeModule, double d, double d2, double d3, double d4, double d5, double d6, long j2, double d7, double d8, double d9, int i, Object obj) {
        long j3;
        TradeModule tradeModule2;
        double d10;
        double d11;
        double d12;
        double d13;
        double d14;
        long j4;
        long j5;
        double d15;
        double d16;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            j3 = custody.clientCode;
            int i3 = ColorUtils + 75;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        } else {
            j3 = j;
        }
        String str2 = (i & 2) != 0 ? custody.stock : str;
        Exchange exchange2 = (i & 4) != 0 ? custody.exchange : exchange;
        if ((i & 8) != 0) {
            int i5 = ColorUtils + 81;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            tradeModule2 = custody.module;
        } else {
            tradeModule2 = tradeModule;
        }
        if ((i & 16) != 0) {
            int i7 = ColorUtils + 63;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                double d17 = custody.quantity;
                throw null;
            }
            d10 = custody.quantity;
        } else {
            d10 = d;
        }
        double d18 = (i & 32) != 0 ? custody.gainLoss : d2;
        double d19 = (i & 64) != 0 ? custody.gainLossReported : d3;
        double d20 = (i & 128) != 0 ? custody.gainLossProjected : d4;
        if ((i & 256) != 0) {
            int i8 = FlutterError + 123;
            d11 = d20;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            d12 = custody.average;
            if (i9 == 0) {
                int i10 = 76 / 0;
            }
        } else {
            d11 = d20;
            d12 = d5;
        }
        double d21 = d12;
        if ((i & 512) != 0) {
            double d22 = custody.openingQuantity;
            int i11 = FlutterError + 107;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
            d13 = d22;
        } else {
            d13 = d6;
        }
        if ((i & 1024) != 0) {
            int i13 = FlutterError + 81;
            d14 = d13;
            ColorUtils = i13 % 128;
            int i14 = i13 % 2;
            j4 = custody.availableQuantity;
        } else {
            d14 = d13;
            j4 = j2;
        }
        if ((i & 2048) != 0) {
            int i15 = ColorUtils + 7;
            j5 = j4;
            FlutterError = i15 % 128;
            int i16 = i15 % 2;
            d15 = custody.btcQuantity;
            if (i16 != 0) {
                int i17 = 42 / 0;
            }
        } else {
            j5 = j4;
            d15 = d7;
        }
        double d23 = d15;
        double d24 = (i & 4096) != 0 ? custody.totalQuantity : d8;
        if ((i & 8192) != 0) {
            int i18 = ColorUtils + 99;
            FlutterError = i18 % 128;
            int i19 = i18 % 2;
            d16 = custody.projectedQuantity;
        } else {
            d16 = d9;
        }
        return custody.copy(j3, str2, exchange2, tradeModule2, d10, d18, d19, d11, d21, d14, j5, d23, d24, d16);
    }
}
