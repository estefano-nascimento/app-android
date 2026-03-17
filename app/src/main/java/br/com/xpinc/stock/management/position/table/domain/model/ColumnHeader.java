package br.com.xpinc.stock.management.position.table.domain.model;

import br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/management/position/table/domain/model/ColumnHeader;", "", "", "name", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "typeColumnEnum", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;)Lbr/com/xpinc/stock/management/position/table/domain/model/ColumnHeader;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "getTypeColumnEnum"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ColumnHeader {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String name;
    private final StockPositionTypeColumnEnum typeColumnEnum;

    public ColumnHeader(String str, StockPositionTypeColumnEnum stockPositionTypeColumnEnum) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(stockPositionTypeColumnEnum, "");
        this.name = str;
        this.typeColumnEnum = stockPositionTypeColumnEnum;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        StockPositionTypeColumnEnum stockPositionTypeColumnEnum = this.typeColumnEnum;
        StringBuilder sb = new StringBuilder("ColumnHeader(name=");
        sb.append(str);
        sb.append(", typeColumnEnum=");
        sb.append(stockPositionTypeColumnEnum);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        ColorUtilsCompanion = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (this.name.hashCode() / 80) / this.typeColumnEnum.hashCode() : (this.name.hashCode() * 31) + this.typeColumnEnum.hashCode();
        int i3 = ColorUtils + 43;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockPositionTypeColumnEnum getTypeColumnEnum() {
        StockPositionTypeColumnEnum stockPositionTypeColumnEnum;
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            stockPositionTypeColumnEnum = this.typeColumnEnum;
            int i4 = 69 / 0;
        } else {
            stockPositionTypeColumnEnum = this.typeColumnEnum;
        }
        int i5 = i3 + 119;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return stockPositionTypeColumnEnum;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r6 = (br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.name, r6.name) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        r6 = br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader.ColorUtilsCompanion + 53;
        br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        if (r5.typeColumnEnum == r6.typeColumnEnum) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        r6 = br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader.ColorUtilsCompanion + 87;
        br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader.ColorUtils = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if ((r6 % 2) != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        r6 = br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader.ColorUtils + 75;
        br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader.ColorUtilsCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader.ColorUtilsCompanion
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L16
            r1 = 19
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader r6 = (br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader) r6
            java.lang.String r1 = r5.name
            java.lang.String r4 = r6.name
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L34
            int r6 = br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader.ColorUtilsCompanion
            int r6 = r6 + 53
            int r1 = r6 % 128
            br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader.ColorUtils = r1
            int r6 = r6 % r0
            return r3
        L34:
            br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum r1 = r5.typeColumnEnum
            br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum r6 = r6.typeColumnEnum
            if (r1 == r6) goto L47
            int r6 = br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader.ColorUtilsCompanion
            int r6 = r6 + 87
            int r1 = r6 % 128
            br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader.ColorUtils = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L46
            return r2
        L46:
            return r3
        L47:
            int r6 = br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader.ColorUtils
            int r6 = r6 + 75
            int r1 = r6 % 128
            br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader.equals(java.lang.Object):boolean");
    }

    public final ColumnHeader copy(String name, StockPositionTypeColumnEnum typeColumnEnum) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(typeColumnEnum, "");
        ColumnHeader columnHeader = new ColumnHeader(name, typeColumnEnum);
        int i2 = ColorUtils + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 75 / 0;
        }
        return columnHeader;
    }

    public final StockPositionTypeColumnEnum component2() {
        StockPositionTypeColumnEnum stockPositionTypeColumnEnum;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 83;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            stockPositionTypeColumnEnum = this.typeColumnEnum;
            int i4 = 62 / 0;
        } else {
            stockPositionTypeColumnEnum = this.typeColumnEnum;
        }
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return stockPositionTypeColumnEnum;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 113;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 69 / 0;
        }
        return str;
    }

    public static /* synthetic */ ColumnHeader copy$default(ColumnHeader columnHeader, String str, StockPositionTypeColumnEnum stockPositionTypeColumnEnum, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = columnHeader.name;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 63;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            stockPositionTypeColumnEnum = columnHeader.typeColumnEnum;
            int i6 = i4 + 61;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return columnHeader.copy(str, stockPositionTypeColumnEnum);
    }
}
