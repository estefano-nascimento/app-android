package br.com.xpinc.stock.management.position.table.domain.model;

import br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/management/position/table/domain/model/StockTypeColumn;", "", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "type", "<init>", "(Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;)V", "component1", "()Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "copy", "(Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;)Lbr/com/xpinc/stock/management/position/table/domain/model/StockTypeColumn;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "getType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTypeColumn {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final StockPositionTypeColumnEnum type;

    public StockTypeColumn(StockPositionTypeColumnEnum stockPositionTypeColumnEnum) {
        Intrinsics.checkNotNullParameter(stockPositionTypeColumnEnum, "");
        this.type = stockPositionTypeColumnEnum;
    }

    public final String toString() {
        int i = 2 % 2;
        StockPositionTypeColumnEnum stockPositionTypeColumnEnum = this.type;
        StringBuilder sb = new StringBuilder("StockTypeColumn(type=");
        sb.append(stockPositionTypeColumnEnum);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.type.hashCode();
        int i4 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockPositionTypeColumnEnum getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.type;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r7 instanceof br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        r3 = r3 + 63;
        br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn.IsEnabledMessageCompanion = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if ((r3 % 2) == 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        if (r6.type == ((br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn) r7).type) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
    
        r1 = r1 + 63;
        br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn.ColorUtilsCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 75;
        br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn.ColorUtilsCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn.IsEnabledMessageCompanion
            int r2 = r1 + 123
            int r3 = r2 % 128
            br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 != 0) goto L16
            r2 = 27
            int r2 = r2 / r5
            if (r6 != r7) goto L20
            goto L18
        L16:
            if (r6 != r7) goto L20
        L18:
            int r1 = r1 + 75
            int r7 = r1 % 128
            br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn.ColorUtilsCompanion = r7
            int r1 = r1 % r0
            return r4
        L20:
            boolean r2 = r7 instanceof br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn
            if (r2 != 0) goto L2f
            int r3 = r3 + 63
            int r7 = r3 % 128
            br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn.IsEnabledMessageCompanion = r7
            int r3 = r3 % r0
            if (r3 == 0) goto L2e
            return r4
        L2e:
            return r5
        L2f:
            br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn r7 = (br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn) r7
            br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum r2 = r6.type
            br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum r7 = r7.type
            if (r2 == r7) goto L38
            return r5
        L38:
            int r1 = r1 + 63
            int r7 = r1 % 128
            br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn.ColorUtilsCompanion = r7
            int r1 = r1 % r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn.equals(java.lang.Object):boolean");
    }

    public final StockTypeColumn copy(StockPositionTypeColumnEnum type) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        StockTypeColumn stockTypeColumn = new StockTypeColumn(type);
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTypeColumn;
    }

    public final StockPositionTypeColumnEnum component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        StockPositionTypeColumnEnum stockPositionTypeColumnEnum = this.type;
        int i5 = i3 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return stockPositionTypeColumnEnum;
        }
        throw null;
    }

    public static /* synthetic */ StockTypeColumn copy$default(StockTypeColumn stockTypeColumn, StockPositionTypeColumnEnum stockPositionTypeColumnEnum, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i & 1;
        if (i3 % 2 != 0 ? i4 != 0 : i4 != 0) {
            stockPositionTypeColumnEnum = stockTypeColumn.type;
        }
        StockTypeColumn stockTypeColumnCopy = stockTypeColumn.copy(stockPositionTypeColumnEnum);
        int i5 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 9 / 0;
        }
        return stockTypeColumnCopy;
    }
}
