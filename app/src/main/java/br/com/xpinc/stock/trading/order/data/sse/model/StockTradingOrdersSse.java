package br.com.xpinc.stock.trading.order.data.sse.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ6\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00018\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/sse/model/StockTradingOrdersSse;", "T", "", "", "type", "data", "", "currentTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/Object;J)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Object;", "component3", "()J", "copy", "(Ljava/lang/String;Ljava/lang/Object;J)Lbr/com/xpinc/stock/trading/order/data/sse/model/StockTradingOrdersSse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType", "Ljava/lang/Object;", "getData", "J", "getCurrentTimestamp"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrdersSse<T> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final long currentTimestamp;
    private final T data;
    private final String type;

    public StockTradingOrdersSse(String str, T t, long j) {
        Intrinsics.checkNotNullParameter(str, "");
        this.type = str;
        this.data = t;
        this.currentTimestamp = j;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockTradingOrdersSse(String str, Object obj, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = ColorUtils + 37;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                System.currentTimeMillis();
                throw null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i3 = IsEnabledMessageCompanion + 73;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            j = jCurrentTimeMillis;
        }
        this(str, obj, j);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.type;
        T t = this.data;
        long j = this.currentTimestamp;
        StringBuilder sb = new StringBuilder("StockTradingOrdersSse(type=");
        sb.append(str);
        sb.append(", data=");
        sb.append(t);
        sb.append(", currentTimestamp=");
        sb.append(j);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.type.hashCode();
        T t = this.data;
        if (t == null) {
            int i4 = ColorUtils + 83;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = t.hashCode();
        }
        return (((iHashCode2 * 31) + iHashCode) * 31) + UByte$$ExternalSyntheticBackport0.m(this.currentTimestamp);
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 53;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 71;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final T getData() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        T t = this.data;
        int i4 = i3 + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return t;
        }
        obj.hashCode();
        throw null;
    }

    public final long getCurrentTimestamp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        long j = this.currentTimestamp;
        int i5 = i3 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return j;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingOrdersSse)) {
            return false;
        }
        StockTradingOrdersSse stockTradingOrdersSse = (StockTradingOrdersSse) other;
        if (Intrinsics.areEqual(this.type, stockTradingOrdersSse.type)) {
            if (Intrinsics.areEqual(this.data, stockTradingOrdersSse.data)) {
                return this.currentTimestamp == stockTradingOrdersSse.currentTimestamp;
            }
            int i2 = IsEnabledMessageCompanion + 45;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        int i4 = ColorUtils + 61;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingOrdersSse<T> copy(String type, T data, long currentTimestamp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        StockTradingOrdersSse<T> stockTradingOrdersSse = new StockTradingOrdersSse<>(type, data, currentTimestamp);
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrdersSse;
    }

    public final long component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 95;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        long j = this.currentTimestamp;
        int i4 = i2 + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return j;
        }
        throw null;
    }

    public final T component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        T t = this.data;
        int i4 = i3 + 23;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return t;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 13;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StockTradingOrdersSse copy$default(StockTradingOrdersSse stockTradingOrdersSse, String str, Object obj, long j, int i, Object obj2) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 3;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            str = stockTradingOrdersSse.type;
            int i6 = i4 + 21;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            int i8 = ColorUtils + 47;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            obj = stockTradingOrdersSse.data;
        }
        if ((i & 4) != 0) {
            int i10 = ColorUtils + 29;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                long j2 = stockTradingOrdersSse.currentTimestamp;
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
            j = stockTradingOrdersSse.currentTimestamp;
        }
        return stockTradingOrdersSse.copy(str, obj, j);
    }
}
