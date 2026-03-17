package br.com.xpinc.stock.management.position.positiontab.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00018\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/data/model/StockPositionSSE;", "T", "", "", "type", "data", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Object;", "copy", "(Ljava/lang/String;Ljava/lang/Object;)Lbr/com/xpinc/stock/management/position/positiontab/data/model/StockPositionSSE;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType", "Ljava/lang/Object;", "getData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockPositionSSE<T> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final T data;
    private final String type;

    public StockPositionSSE(String str, T t) {
        this.type = str;
        this.data = t;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.type;
        T t = this.data;
        StringBuilder sb = new StringBuilder("StockPositionSSE(type=");
        sb.append(str);
        sb.append(", data=");
        sb.append(t);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.type;
        int iHashCode2 = 0;
        if (str == null) {
            int i2 = ColorUtils + 55;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        T t = this.data;
        if (t != null) {
            int i4 = ColorUtils + 99;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int iHashCode3 = t.hashCode();
                int i5 = 40 / 0;
                iHashCode2 = iHashCode3;
            } else {
                iHashCode2 = t.hashCode();
            }
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 77;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 26 / 0;
        }
        return str;
    }

    public final T getData() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        T t = this.data;
        int i5 = i3 + 43;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return t;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (other instanceof StockPositionSSE) {
            StockPositionSSE stockPositionSSE = (StockPositionSSE) other;
            return Intrinsics.areEqual(this.type, stockPositionSSE.type) && Intrinsics.areEqual(this.data, stockPositionSSE.data);
        }
        int i5 = i2 + 79;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final StockPositionSSE<T> copy(String type, T data) {
        int i = 2 % 2;
        StockPositionSSE<T> stockPositionSSE = new StockPositionSSE<>(type, data);
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockPositionSSE;
    }

    public final T component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 83;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        T t = this.data;
        int i5 = i2 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return t;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 53;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StockPositionSSE copy$default(StockPositionSSE stockPositionSSE, String str, Object obj, int i, Object obj2) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 41;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                String str2 = stockPositionSSE.type;
                throw null;
            }
            str = stockPositionSSE.type;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtils + 19;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                T t = stockPositionSSE.data;
                throw null;
            }
            obj = stockPositionSSE.data;
        }
        StockPositionSSE stockPositionSSECopy = stockPositionSSE.copy(str, obj);
        int i5 = ColorUtils + 107;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockPositionSSECopy;
    }
}
