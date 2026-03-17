package br.com.xpinc.stock.exchange.domain.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Date;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.domain.TypeOrderEnum;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b>\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\tHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\b,\u0010+J\u0082\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0013HÆ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00100\u001a\u00020\u00132\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b2\u0010\u0019J\u0010\u00103\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b3\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00108\u001a\u0004\b9\u0010\u001dR$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010:\u001a\u0004\b;\u0010\u001f\"\u0004\b<\u0010=R\"\u0010\n\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010>\u001a\u0004\b?\u0010!\"\u0004\b@\u0010AR\"\u0010\f\u001a\u00020\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010B\u001a\u0004\bC\u0010#\"\u0004\bD\u0010ER\"\u0010\u000e\u001a\u00020\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010F\u001a\u0004\bG\u0010%\"\u0004\bH\u0010IR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010J\u001a\u0004\bK\u0010'R\u001a\u0010\u0012\u001a\u00020\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010L\u001a\u0004\bM\u0010)R\"\u0010\u0014\u001a\u00020\u00138\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010N\u001a\u0004\b\u0014\u0010+\"\u0004\bO\u0010PR\"\u0010\u0015\u001a\u00020\u00138\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010N\u001a\u0004\b\u0015\u0010+\"\u0004\bQ\u0010P"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/OrderRequest;", "", "", "clientCode", "", "stock", "", "entryLimitPrice", FirebaseAnalytics.Param.QUANTITY, "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "side", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "module", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "timeInForce", "Ljava/util/Date;", "validityDate", "Lrico/com/br/library/bull/socketsdk/domain/TypeOrderEnum;", "typeOrder", "", "isSuitabilityByPass", "isCustomByPassIntention", "<init>", "(ILjava/lang/String;DLjava/lang/Double;Lbr/com/xpinc/stock/exchange/domain/model/Side;Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Ljava/util/Date;Lrico/com/br/library/bull/socketsdk/domain/TypeOrderEnum;ZZ)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()D", "component4", "()Ljava/lang/Double;", "component5", "()Lbr/com/xpinc/stock/exchange/domain/model/Side;", "component6", "()Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "component7", "()Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "component8", "()Ljava/util/Date;", "component9", "()Lrico/com/br/library/bull/socketsdk/domain/TypeOrderEnum;", "component10", "()Z", "component11", "copy", "(ILjava/lang/String;DLjava/lang/Double;Lbr/com/xpinc/stock/exchange/domain/model/Side;Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Ljava/util/Date;Lrico/com/br/library/bull/socketsdk/domain/TypeOrderEnum;ZZ)Lbr/com/xpinc/stock/exchange/domain/model/OrderRequest;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getClientCode", "Ljava/lang/String;", "getStock", "D", "getEntryLimitPrice", "Ljava/lang/Double;", "getQuantity", "setQuantity", "(Ljava/lang/Double;)V", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "getSide", "setSide", "(Lbr/com/xpinc/stock/exchange/domain/model/Side;)V", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "getModule", "setModule", "(Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;)V", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "getTimeInForce", "setTimeInForce", "(Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;)V", "Ljava/util/Date;", "getValidityDate", "Lrico/com/br/library/bull/socketsdk/domain/TypeOrderEnum;", "getTypeOrder", "Z", "setSuitabilityByPass", "(Z)V", "setCustomByPassIntention"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OrderRequest {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int clientCode;
    private final double entryLimitPrice;
    private boolean isCustomByPassIntention;
    private boolean isSuitabilityByPass;
    private TradeModule module;
    private Double quantity;
    private Side side;
    private final String stock;
    private OrderTimeInForce timeInForce;
    private final TypeOrderEnum typeOrder;
    private final Date validityDate;

    public OrderRequest(int i, String str, double d, Double d2, Side side, TradeModule tradeModule, OrderTimeInForce orderTimeInForce, Date date, TypeOrderEnum typeOrderEnum, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(side, "");
        Intrinsics.checkNotNullParameter(tradeModule, "");
        Intrinsics.checkNotNullParameter(orderTimeInForce, "");
        Intrinsics.checkNotNullParameter(typeOrderEnum, "");
        this.clientCode = i;
        this.stock = str;
        this.entryLimitPrice = d;
        this.quantity = d2;
        this.side = side;
        this.module = tradeModule;
        this.timeInForce = orderTimeInForce;
        this.validityDate = date;
        this.typeOrder = typeOrderEnum;
        this.isSuitabilityByPass = z;
        this.isCustomByPassIntention = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OrderRequest(int i, String str, double d, Double d2, Side side, TradeModule tradeModule, OrderTimeInForce orderTimeInForce, Date date, TypeOrderEnum typeOrderEnum, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        Date date2;
        boolean z3;
        boolean z4;
        if ((i2 & 128) != 0) {
            int i3 = 2 % 2;
            date2 = null;
        } else {
            date2 = date;
        }
        if ((i2 & 512) != 0) {
            int i4 = ColorUtils + 7;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            z3 = false;
        } else {
            z3 = z;
        }
        if ((i2 & 1024) != 0) {
            int i7 = ColorUtils + 115;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            z4 = false;
        } else {
            z4 = z2;
        }
        this(i, str, d, d2, side, tradeModule, orderTimeInForce, date2, typeOrderEnum, z3, z4);
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.clientCode;
        String str = this.stock;
        double d = this.entryLimitPrice;
        Double d2 = this.quantity;
        Side side = this.side;
        TradeModule tradeModule = this.module;
        OrderTimeInForce orderTimeInForce = this.timeInForce;
        Date date = this.validityDate;
        TypeOrderEnum typeOrderEnum = this.typeOrder;
        boolean z = this.isSuitabilityByPass;
        boolean z2 = this.isCustomByPassIntention;
        StringBuilder sb = new StringBuilder("OrderRequest(clientCode=");
        sb.append(i2);
        sb.append(", stock=");
        sb.append(str);
        sb.append(", entryLimitPrice=");
        sb.append(d);
        sb.append(", quantity=");
        sb.append(d2);
        sb.append(", side=");
        sb.append(side);
        sb.append(", module=");
        sb.append(tradeModule);
        sb.append(", timeInForce=");
        sb.append(orderTimeInForce);
        sb.append(", validityDate=");
        sb.append(date);
        sb.append(", typeOrder=");
        sb.append(typeOrderEnum);
        sb.append(", isSuitabilityByPass=");
        sb.append(z);
        sb.append(", isCustomByPassIntention=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 93;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final void setTimeInForce(OrderTimeInForce orderTimeInForce) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(orderTimeInForce, "");
        this.timeInForce = orderTimeInForce;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSuitabilityByPass(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.isSuitabilityByPass = z;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setSide(Side side) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(side, "");
        this.side = side;
        int i4 = IsEnabledMessageCompanion + 103;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setQuantity(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.quantity = d;
        int i5 = i3 + 65;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 87 / 0;
        }
    }

    public final void setModule(TradeModule tradeModule) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tradeModule, "");
        this.module = tradeModule;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setCustomByPassIntention(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.isCustomByPassIntention = z;
        int i5 = i3 + 27;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final boolean isSuitabilityByPass() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isSuitabilityByPass;
        }
        throw null;
    }

    public final boolean isCustomByPassIntention() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.isCustomByPassIntention;
        int i4 = i2 + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = this.clientCode;
        int iHashCode2 = this.stock.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.entryLimitPrice);
        Double d = this.quantity;
        if (d == null) {
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
            int i3 = IsEnabledMessageCompanion + 81;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        int iHashCode3 = this.side.hashCode();
        int iHashCode4 = this.module.hashCode();
        int iHashCode5 = this.timeInForce.hashCode();
        Date date = this.validityDate;
        int iHashCode6 = (((((((((((((((((((i2 * 31) + iHashCode2) * 31) + iM) * 31) + iHashCode) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + (date != null ? date.hashCode() : 0)) * 31) + this.typeOrder.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isSuitabilityByPass)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isCustomByPassIntention);
        int i5 = IsEnabledMessageCompanion + 9;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return iHashCode6;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Date getValidityDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.validityDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TypeOrderEnum getTypeOrder() {
        TypeOrderEnum typeOrderEnum;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            typeOrderEnum = this.typeOrder;
            int i4 = 51 / 0;
        } else {
            typeOrderEnum = this.typeOrder;
        }
        int i5 = i3 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return typeOrderEnum;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final OrderTimeInForce getTimeInForce() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        OrderTimeInForce orderTimeInForce = this.timeInForce;
        int i4 = i3 + 117;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return orderTimeInForce;
    }

    public final String getStock() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.stock;
        }
        throw null;
    }

    public final Side getSide() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.side;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Double d = this.quantity;
        int i4 = i2 + 119;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final TradeModule getModule() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TradeModule tradeModule = this.module;
        int i4 = i3 + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return tradeModule;
    }

    public final double getEntryLimitPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.entryLimitPrice;
        int i5 = i3 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final int getClientCode() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.clientCode;
        int i6 = i2 + 117;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderRequest)) {
            int i5 = i3 + 23;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        OrderRequest orderRequest = (OrderRequest) other;
        if (this.clientCode != orderRequest.clientCode || !Intrinsics.areEqual(this.stock, orderRequest.stock)) {
            return false;
        }
        if (Double.compare(this.entryLimitPrice, orderRequest.entryLimitPrice) != 0) {
            int i7 = ColorUtils + 23;
            IsEnabledMessageCompanion = i7 % 128;
            return i7 % 2 == 0;
        }
        if (!Intrinsics.areEqual((Object) this.quantity, (Object) orderRequest.quantity)) {
            return false;
        }
        if (this.side != orderRequest.side) {
            int i8 = ColorUtils + 35;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (this.module != orderRequest.module || this.timeInForce != orderRequest.timeInForce) {
            return false;
        }
        if (Intrinsics.areEqual(this.validityDate, orderRequest.validityDate)) {
            return this.typeOrder == orderRequest.typeOrder && this.isSuitabilityByPass == orderRequest.isSuitabilityByPass && this.isCustomByPassIntention == orderRequest.isCustomByPassIntention;
        }
        int i10 = ColorUtils + 41;
        IsEnabledMessageCompanion = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final OrderRequest copy(int clientCode, String stock, double entryLimitPrice, Double quantity, Side side, TradeModule module, OrderTimeInForce timeInForce, Date validityDate, TypeOrderEnum typeOrder, boolean isSuitabilityByPass, boolean isCustomByPassIntention) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stock, "");
        Intrinsics.checkNotNullParameter(side, "");
        Intrinsics.checkNotNullParameter(module, "");
        Intrinsics.checkNotNullParameter(timeInForce, "");
        Intrinsics.checkNotNullParameter(typeOrder, "");
        OrderRequest orderRequest = new OrderRequest(clientCode, stock, entryLimitPrice, quantity, side, module, timeInForce, validityDate, typeOrder, isSuitabilityByPass, isCustomByPassIntention);
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return orderRequest;
    }

    public final TypeOrderEnum component9() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        TypeOrderEnum typeOrderEnum = this.typeOrder;
        int i5 = i3 + 47;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return typeOrderEnum;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Date component8() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Date date = this.validityDate;
        int i4 = i3 + 7;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return date;
    }

    public final OrderTimeInForce component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        OrderTimeInForce orderTimeInForce = this.timeInForce;
        if (i3 == 0) {
            int i4 = 89 / 0;
        }
        return orderTimeInForce;
    }

    public final TradeModule component6() {
        TradeModule tradeModule;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            tradeModule = this.module;
            int i4 = 45 / 0;
        } else {
            tradeModule = this.module;
        }
        int i5 = i2 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return tradeModule;
    }

    public final Side component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Side side = this.side;
        int i5 = i3 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return side;
        }
        throw null;
    }

    public final Double component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.quantity;
        if (i3 != 0) {
            int i4 = 80 / 0;
        }
        return d;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.entryLimitPrice;
        int i5 = i3 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.stock;
        int i5 = i3 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean component11() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isCustomByPassIntention;
        int i5 = i3 + 21;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 9 / 0;
        }
        return z;
    }

    public final boolean component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.isSuitabilityByPass;
        int i4 = i3 + 117;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 7;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.clientCode;
        int i6 = i2 + 45;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ OrderRequest copy$default(OrderRequest orderRequest, int i, String str, double d, Double d2, Side side, TradeModule tradeModule, OrderTimeInForce orderTimeInForce, Date date, TypeOrderEnum typeOrderEnum, boolean z, boolean z2, int i2, Object obj) {
        double d3;
        Side side2;
        TradeModule tradeModule2;
        Date date2;
        TypeOrderEnum typeOrderEnum2;
        int i3 = 2 % 2;
        int i4 = (i2 & 1) != 0 ? orderRequest.clientCode : i;
        String str2 = (i2 & 2) != 0 ? orderRequest.stock : str;
        if ((i2 & 4) != 0) {
            int i5 = ColorUtils + 45;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            d3 = orderRequest.entryLimitPrice;
        } else {
            d3 = d;
        }
        Double d4 = (i2 & 8) != 0 ? orderRequest.quantity : d2;
        if ((i2 & 16) != 0) {
            int i7 = ColorUtils + 69;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            side2 = orderRequest.side;
        } else {
            side2 = side;
        }
        if ((i2 & 32) != 0) {
            int i9 = IsEnabledMessageCompanion + 19;
            ColorUtils = i9 % 128;
            if (i9 % 2 != 0) {
                TradeModule tradeModule3 = orderRequest.module;
                throw null;
            }
            tradeModule2 = orderRequest.module;
        } else {
            tradeModule2 = tradeModule;
        }
        OrderTimeInForce orderTimeInForce2 = (i2 & 64) != 0 ? orderRequest.timeInForce : orderTimeInForce;
        if ((i2 & 128) != 0) {
            int i10 = IsEnabledMessageCompanion + 57;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            date2 = orderRequest.validityDate;
        } else {
            date2 = date;
        }
        if ((i2 & 256) != 0) {
            int i12 = ColorUtils + 115;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            typeOrderEnum2 = orderRequest.typeOrder;
        } else {
            typeOrderEnum2 = typeOrderEnum;
        }
        return orderRequest.copy(i4, str2, d3, d4, side2, tradeModule2, orderTimeInForce2, date2, typeOrderEnum2, (i2 & 512) != 0 ? orderRequest.isSuitabilityByPass : z, (i2 & 1024) != 0 ? orderRequest.isCustomByPassIntention : z2);
    }
}
