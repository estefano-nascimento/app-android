package br.com.xpinc.stock.trading.stoptrading.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b4\b\u0086\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\u0006\u0010\u0012\u001a\u00020\n\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0010\u0010 \u001a\u00020\nHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJ\u0010\u0010#\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b#\u0010\u001eJ\u0012\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b&\u0010%J\u0010\u0010'\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b'\u0010!J\u0010\u0010(\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b(\u0010!J\u0010\u0010)\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b)\u0010!J\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u0019J\u0010\u0010+\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b+\u0010,J¶\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u0014HÆ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00100\u001a\u00020\u00142\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b2\u0010\u0019J\u0010\u00103\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b3\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00104\u001a\u0004\b6\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b7\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b8\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b:\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00109\u001a\u0004\b;\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010<\u001a\u0004\b=\u0010!R\u001a\u0010\f\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00109\u001a\u0004\b>\u0010\u001eR\u001a\u0010\r\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00109\u001a\u0004\b?\u0010\u001eR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010@\u001a\u0004\bA\u0010%R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010@\u001a\u0004\bB\u0010%R\u001a\u0010\u0010\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010<\u001a\u0004\bC\u0010!R\u001a\u0010\u0011\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010<\u001a\u0004\bD\u0010!R\u001a\u0010\u0012\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010<\u001a\u0004\bE\u0010!R\u001a\u0010\u0013\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00104\u001a\u0004\bF\u0010\u0019R\u001a\u0010\u0015\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010G\u001a\u0004\bH\u0010,"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/data/model/StockTradingSendStopOrderRequest;", "", "", FirebaseAnalytics.Param.QUANTITY, "module", "timeInForce", "side", "", "symbol", "expireDate", "", FirebaseAnalytics.Param.PRICE, "uniqueId", "securityType", "gainTriggerPrice", "gainOrderPrice", "lossTriggerPrice", "lossOrderPrice", "stopPrice", "stopType", "", "inCheckAssignTerm", "<init>", "(IIIILjava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;DDDIZ)V", "component1", "()I", "component2", "component3", "component4", "component5", "()Ljava/lang/String;", "component6", "component7", "()D", "component8", "component9", "component10", "()Ljava/lang/Double;", "component11", "component12", "component13", "component14", "component15", "component16", "()Z", "copy", "(IIIILjava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;DDDIZ)Lbr/com/xpinc/stock/trading/stoptrading/data/model/StockTradingSendStopOrderRequest;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getQuantity", "getModule", "getTimeInForce", "getSide", "Ljava/lang/String;", "getSymbol", "getExpireDate", "D", "getPrice", "getUniqueId", "getSecurityType", "Ljava/lang/Double;", "getGainTriggerPrice", "getGainOrderPrice", "getLossTriggerPrice", "getLossOrderPrice", "getStopPrice", "getStopType", "Z", "getInCheckAssignTerm"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingSendStopOrderRequest {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String expireDate;
    private final Double gainOrderPrice;
    private final Double gainTriggerPrice;
    private final boolean inCheckAssignTerm;
    private final double lossOrderPrice;
    private final double lossTriggerPrice;
    private final int module;
    private final double price;
    private final int quantity;
    private final String securityType;
    private final int side;
    private final double stopPrice;
    private final int stopType;
    private final String symbol;
    private final int timeInForce;
    private final String uniqueId;

    public StockTradingSendStopOrderRequest(int i, int i2, int i3, int i4, String str, String str2, double d, String str3, String str4, Double d2, Double d3, double d4, double d5, double d6, int i5, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.quantity = i;
        this.module = i2;
        this.timeInForce = i3;
        this.side = i4;
        this.symbol = str;
        this.expireDate = str2;
        this.price = d;
        this.uniqueId = str3;
        this.securityType = str4;
        this.gainTriggerPrice = d2;
        this.gainOrderPrice = d3;
        this.lossTriggerPrice = d4;
        this.lossOrderPrice = d5;
        this.stopPrice = d6;
        this.stopType = i5;
        this.inCheckAssignTerm = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockTradingSendStopOrderRequest(int i, int i2, int i3, int i4, String str, String str2, double d, String str3, String str4, Double d2, Double d3, double d4, double d5, double d6, int i5, boolean z, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        if ((i6 & 128) != 0) {
            int i7 = FlutterError;
            int i8 = i7 + 37;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                throw null;
            }
            int i9 = i7 + 61;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            str5 = "AXA";
        } else {
            str5 = str3;
        }
        this(i, i2, i3, i4, str, str2, d, str5, str4, d2, d3, d4, d5, d6, i5, z);
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.quantity;
        int i3 = this.module;
        int i4 = this.timeInForce;
        int i5 = this.side;
        String str = this.symbol;
        String str2 = this.expireDate;
        double d = this.price;
        String str3 = this.uniqueId;
        String str4 = this.securityType;
        Double d2 = this.gainTriggerPrice;
        Double d3 = this.gainOrderPrice;
        double d4 = this.lossTriggerPrice;
        double d5 = this.lossOrderPrice;
        double d6 = this.stopPrice;
        int i6 = this.stopType;
        boolean z = this.inCheckAssignTerm;
        StringBuilder sb = new StringBuilder("StockTradingSendStopOrderRequest(quantity=");
        sb.append(i2);
        sb.append(", module=");
        sb.append(i3);
        sb.append(", timeInForce=");
        sb.append(i4);
        sb.append(", side=");
        sb.append(i5);
        sb.append(", symbol=");
        sb.append(str);
        sb.append(", expireDate=");
        sb.append(str2);
        sb.append(", price=");
        sb.append(d);
        sb.append(", uniqueId=");
        sb.append(str3);
        sb.append(", securityType=");
        sb.append(str4);
        sb.append(", gainTriggerPrice=");
        sb.append(d2);
        sb.append(", gainOrderPrice=");
        sb.append(d3);
        sb.append(", lossTriggerPrice=");
        sb.append(d4);
        sb.append(", lossOrderPrice=");
        sb.append(d5);
        sb.append(", stopPrice=");
        sb.append(d6);
        sb.append(", stopType=");
        sb.append(i6);
        sb.append(", inCheckAssignTerm=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i7 = IsEnabledMessageCompanion + 3;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = this.quantity;
        int i3 = this.module;
        int i4 = this.timeInForce;
        int i5 = this.side;
        int iHashCode3 = this.symbol.hashCode();
        String str = this.expireDate;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.price);
        int iHashCode5 = this.uniqueId.hashCode();
        int iHashCode6 = this.securityType.hashCode();
        Double d = this.gainTriggerPrice;
        if (d == null) {
            int i6 = IsEnabledMessageCompanion + 119;
            FlutterError = i6 % 128;
            iHashCode = i6 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = d.hashCode();
        }
        Double d2 = this.gainOrderPrice;
        if (d2 != null) {
            int i7 = IsEnabledMessageCompanion + 17;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                d2.hashCode();
                throw null;
            }
            iHashCode2 = d2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int iM2 = (((((((((((((((((((((((((((((i2 * 31) + i3) * 31) + i4) * 31) + i5) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iM) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode) * 31) + iHashCode2) * 31) + UByte$$ExternalSyntheticBackport0.m(this.lossTriggerPrice)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.lossOrderPrice)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.stopPrice)) * 31) + this.stopType) * 31) + UByte$$ExternalSyntheticBackport0.m(this.inCheckAssignTerm);
        int i8 = FlutterError + 93;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 3 / 0;
        }
        return iM2;
    }

    public final String getUniqueId() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.uniqueId;
            int i4 = 18 / 0;
        } else {
            str = this.uniqueId;
        }
        int i5 = i3 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getTimeInForce() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.timeInForce;
        int i6 = i2 + 111;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getSymbol() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.symbol;
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getStopType() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.stopType;
        if (i3 == 0) {
            int i5 = 37 / 0;
        }
        return i4;
    }

    public final double getStopPrice() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        double d = this.stopPrice;
        int i4 = i3 + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final int getSide() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.side;
        int i6 = i3 + 23;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 70 / 0;
        }
        return i5;
    }

    public final String getSecurityType() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.securityType;
        int i5 = i3 + 63;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getQuantity() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.quantity;
        if (i3 == 0) {
            int i5 = 50 / 0;
        }
        return i4;
    }

    public final double getPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 49;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        double d = this.price;
        int i4 = i2 + 123;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final int getModule() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 125;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 != 0) {
            i = this.module;
            int i5 = 58 / 0;
        } else {
            i = this.module;
        }
        int i6 = i4 + 83;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getLossTriggerPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.lossTriggerPrice;
        int i5 = i2 + 73;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getLossOrderPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        double d = this.lossOrderPrice;
        int i4 = i3 + 33;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean getInCheckAssignTerm() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.inCheckAssignTerm;
        int i5 = i3 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final Double getGainTriggerPrice() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.gainTriggerPrice;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getGainOrderPrice() {
        Double d;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            d = this.gainOrderPrice;
            int i4 = 22 / 0;
        } else {
            d = this.gainOrderPrice;
        }
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getExpireDate() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.expireDate;
        int i4 = i2 + 43;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(!(other instanceof StockTradingSendStopOrderRequest))) {
            StockTradingSendStopOrderRequest stockTradingSendStopOrderRequest = (StockTradingSendStopOrderRequest) other;
            if (this.quantity != stockTradingSendStopOrderRequest.quantity || this.module != stockTradingSendStopOrderRequest.module || this.timeInForce != stockTradingSendStopOrderRequest.timeInForce) {
                return false;
            }
            if (this.side != stockTradingSendStopOrderRequest.side) {
                int i2 = FlutterError + 117;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.symbol, stockTradingSendStopOrderRequest.symbol)) {
                int i4 = FlutterError + 115;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.expireDate, stockTradingSendStopOrderRequest.expireDate)) {
                int i6 = FlutterError + 37;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (Double.compare(this.price, stockTradingSendStopOrderRequest.price) != 0) {
                return false;
            }
            if (!Intrinsics.areEqual(this.uniqueId, stockTradingSendStopOrderRequest.uniqueId)) {
                int i8 = IsEnabledMessageCompanion + 113;
                FlutterError = i8 % 128;
                return i8 % 2 != 0;
            }
            if (!Intrinsics.areEqual(this.securityType, stockTradingSendStopOrderRequest.securityType)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object) this.gainTriggerPrice, (Object) stockTradingSendStopOrderRequest.gainTriggerPrice)) {
                int i9 = FlutterError + 47;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                return false;
            }
            if (!Intrinsics.areEqual((Object) this.gainOrderPrice, (Object) stockTradingSendStopOrderRequest.gainOrderPrice) || Double.compare(this.lossTriggerPrice, stockTradingSendStopOrderRequest.lossTriggerPrice) != 0 || Double.compare(this.lossOrderPrice, stockTradingSendStopOrderRequest.lossOrderPrice) != 0 || Double.compare(this.stopPrice, stockTradingSendStopOrderRequest.stopPrice) != 0 || this.stopType != stockTradingSendStopOrderRequest.stopType) {
                return false;
            }
            if (this.inCheckAssignTerm == stockTradingSendStopOrderRequest.inCheckAssignTerm) {
                return true;
            }
            int i11 = FlutterError + 125;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        return false;
    }

    public final StockTradingSendStopOrderRequest copy(int quantity, int module, int timeInForce, int side, String symbol, String expireDate, double price, String uniqueId, String securityType, Double gainTriggerPrice, Double gainOrderPrice, double lossTriggerPrice, double lossOrderPrice, double stopPrice, int stopType, boolean inCheckAssignTerm) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(symbol, "");
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(securityType, "");
        StockTradingSendStopOrderRequest stockTradingSendStopOrderRequest = new StockTradingSendStopOrderRequest(quantity, module, timeInForce, side, symbol, expireDate, price, uniqueId, securityType, gainTriggerPrice, gainOrderPrice, lossTriggerPrice, lossOrderPrice, stopPrice, stopType, inCheckAssignTerm);
        int i2 = FlutterError + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingSendStopOrderRequest;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.securityType;
        int i5 = i2 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 111;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.uniqueId;
        int i4 = i2 + 43;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final double component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        double d = this.price;
        int i4 = i3 + 1;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.expireDate;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 27 / 0;
        }
        return str;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.symbol;
            int i4 = 35 / 0;
        } else {
            str = this.symbol;
        }
        int i5 = i2 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.side;
        int i6 = i3 + 1;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.timeInForce;
        int i6 = i3 + 37;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.module;
        int i6 = i3 + 23;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final boolean component16() {
        boolean z;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.inCheckAssignTerm;
            int i4 = 88 / 0;
        } else {
            z = this.inCheckAssignTerm;
        }
        int i5 = i2 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int component15() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.stopType;
        int i6 = i2 + 73;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final double component14() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.stopPrice;
        }
        throw null;
    }

    public final double component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.lossOrderPrice;
        int i5 = i2 + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component12() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 69;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.lossTriggerPrice;
        int i5 = i2 + 93;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component11() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.gainOrderPrice;
        int i5 = i3 + 93;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.gainTriggerPrice;
        int i5 = i3 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.quantity;
        int i6 = i2 + 103;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static /* synthetic */ StockTradingSendStopOrderRequest copy$default(StockTradingSendStopOrderRequest stockTradingSendStopOrderRequest, int i, int i2, int i3, int i4, String str, String str2, double d, String str3, String str4, Double d2, Double d3, double d4, double d5, double d6, int i5, boolean z, int i6, Object obj) {
        int i7;
        int i8;
        int i9;
        String str5;
        String str6;
        int i10;
        double d7;
        double d8;
        boolean z2;
        int i11 = 2 % 2;
        if ((i6 & 1) != 0) {
            int i12 = IsEnabledMessageCompanion + 3;
            FlutterError = i12 % 128;
            int i13 = i12 % 2;
            i7 = stockTradingSendStopOrderRequest.quantity;
        } else {
            i7 = i;
        }
        if ((i6 & 2) != 0) {
            int i14 = IsEnabledMessageCompanion + 111;
            FlutterError = i14 % 128;
            int i15 = i14 % 2;
            i8 = stockTradingSendStopOrderRequest.module;
        } else {
            i8 = i2;
        }
        int i16 = (i6 & 4) != 0 ? stockTradingSendStopOrderRequest.timeInForce : i3;
        if ((i6 & 8) != 0) {
            int i17 = IsEnabledMessageCompanion + 109;
            FlutterError = i17 % 128;
            if (i17 % 2 != 0) {
                int i18 = stockTradingSendStopOrderRequest.side;
                throw null;
            }
            i9 = stockTradingSendStopOrderRequest.side;
        } else {
            i9 = i4;
        }
        String str7 = (i6 & 16) != 0 ? stockTradingSendStopOrderRequest.symbol : str;
        if ((i6 & 32) != 0) {
            str5 = stockTradingSendStopOrderRequest.expireDate;
            int i19 = FlutterError + 37;
            IsEnabledMessageCompanion = i19 % 128;
            int i20 = i19 % 2;
        } else {
            str5 = str2;
        }
        double d9 = (i6 & 64) != 0 ? stockTradingSendStopOrderRequest.price : d;
        if ((i6 & 128) != 0) {
            str6 = stockTradingSendStopOrderRequest.uniqueId;
            int i21 = FlutterError + 99;
            IsEnabledMessageCompanion = i21 % 128;
            int i22 = i21 % 2;
        } else {
            str6 = str3;
        }
        String str8 = (i6 & 256) != 0 ? stockTradingSendStopOrderRequest.securityType : str4;
        Double d10 = (i6 & 512) != 0 ? stockTradingSendStopOrderRequest.gainTriggerPrice : d2;
        Double d11 = (i6 & 1024) != 0 ? stockTradingSendStopOrderRequest.gainOrderPrice : d3;
        if ((i6 & 2048) != 0) {
            i10 = i7;
            d7 = stockTradingSendStopOrderRequest.lossTriggerPrice;
        } else {
            i10 = i7;
            d7 = d4;
        }
        double d12 = d7;
        double d13 = (i6 & 4096) != 0 ? stockTradingSendStopOrderRequest.lossOrderPrice : d5;
        if ((i6 & 8192) != 0) {
            int i23 = IsEnabledMessageCompanion + 59;
            FlutterError = i23 % 128;
            int i24 = i23 % 2;
            d8 = stockTradingSendStopOrderRequest.stopPrice;
        } else {
            d8 = d6;
        }
        double d14 = d8;
        int i25 = (i6 & 16384) != 0 ? stockTradingSendStopOrderRequest.stopType : i5;
        if ((i6 & 32768) != 0) {
            int i26 = FlutterError + 83;
            IsEnabledMessageCompanion = i26 % 128;
            if (i26 % 2 == 0) {
                boolean z3 = stockTradingSendStopOrderRequest.inCheckAssignTerm;
                throw null;
            }
            z2 = stockTradingSendStopOrderRequest.inCheckAssignTerm;
        } else {
            z2 = z;
        }
        return stockTradingSendStopOrderRequest.copy(i10, i8, i16, i9, str7, str5, d9, str6, str8, d10, d11, d12, d13, d14, i25, z2);
    }
}
