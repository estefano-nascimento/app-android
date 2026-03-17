package br.com.xpinc.stock.management.position.table.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u001c\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJF\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\rR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001e\u0010\rR&\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/management/position/table/domain/model/TableVO;", "", "", "Lbr/com/xpinc/stock/management/position/table/domain/model/RowHeader;", "rowHeader", "", "Lbr/com/xpinc/stock/management/position/table/domain/model/ColumnHeader;", "columnHeader", "Lbr/com/xpinc/stock/management/position/table/domain/model/Cell;", "cell", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "component3", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/stock/management/position/table/domain/model/TableVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getRowHeader", "getColumnHeader", "getCell"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TableVO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final List<List<Cell>> cell;
    private final List<ColumnHeader> columnHeader;
    private final List<RowHeader> rowHeader;

    public TableVO(List<RowHeader> list, List<ColumnHeader> list2, List<List<Cell>> list3) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(list3, "");
        this.rowHeader = list;
        this.columnHeader = list2;
        this.cell = list3;
    }

    public final String toString() {
        int i = 2 % 2;
        List<RowHeader> list = this.rowHeader;
        List<ColumnHeader> list2 = this.columnHeader;
        List<List<Cell>> list3 = this.cell;
        StringBuilder sb = new StringBuilder("TableVO(rowHeader=");
        sb.append(list);
        sb.append(", columnHeader=");
        sb.append(list2);
        sb.append(", cell=");
        sb.append(list3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        ColorUtilsCompanion = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (((this.rowHeader.hashCode() - 82) - this.columnHeader.hashCode()) * 32) >> this.cell.hashCode() : (((this.rowHeader.hashCode() * 31) + this.columnHeader.hashCode()) * 31) + this.cell.hashCode();
        int i3 = ColorUtils + 63;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 36 / 0;
        }
        return iHashCode;
    }

    public final List<RowHeader> getRowHeader() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<RowHeader> list = this.rowHeader;
        int i5 = i3 + 45;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 45 / 0;
        }
        return list;
    }

    public final List<ColumnHeader> getColumnHeader() {
        List<ColumnHeader> list;
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            list = this.columnHeader;
            int i4 = 47 / 0;
        } else {
            list = this.columnHeader;
        }
        int i5 = i3 + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 43 / 0;
        }
        return list;
    }

    public final List<List<Cell>> getCell() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.cell;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof TableVO)) {
            return false;
        }
        TableVO tableVO = (TableVO) other;
        if (!Intrinsics.areEqual(this.rowHeader, tableVO.rowHeader)) {
            int i3 = ColorUtils + 25;
            ColorUtilsCompanion = i3 % 128;
            return i3 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.columnHeader, tableVO.columnHeader) || !Intrinsics.areEqual(this.cell, tableVO.cell)) {
            return false;
        }
        int i4 = ColorUtilsCompanion + 35;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    public final TableVO copy(List<RowHeader> rowHeader, List<ColumnHeader> columnHeader, List<List<Cell>> cell) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rowHeader, "");
        Intrinsics.checkNotNullParameter(columnHeader, "");
        Intrinsics.checkNotNullParameter(cell, "");
        TableVO tableVO = new TableVO(rowHeader, columnHeader, cell);
        int i2 = ColorUtils + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return tableVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<List<Cell>> component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<List<Cell>> list = this.cell;
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<ColumnHeader> component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<ColumnHeader> list = this.columnHeader;
        int i5 = i2 + 77;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 87 / 0;
        }
        return list;
    }

    public final List<RowHeader> component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<RowHeader> list = this.rowHeader;
        int i5 = i2 + 43;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 42 / 0;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TableVO copy$default(TableVO tableVO, List list, List list2, List list3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            list = tableVO.rowHeader;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 115;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            list2 = tableVO.columnHeader;
        }
        if ((i & 4) != 0) {
            int i5 = ColorUtils + 31;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                list3 = tableVO.cell;
                int i6 = 70 / 0;
            } else {
                list3 = tableVO.cell;
            }
        }
        TableVO tableVOCopy = tableVO.copy(list, list2, list3);
        int i7 = ColorUtilsCompanion + 57;
        ColorUtils = i7 % 128;
        if (i7 % 2 != 0) {
            return tableVOCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
