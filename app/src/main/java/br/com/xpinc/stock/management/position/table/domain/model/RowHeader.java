package br.com.xpinc.stock.management.position.table.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J:\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\fR&\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/management/position/table/domain/model/RowHeader;", "", "", "name", "", "Lbr/com/xpinc/stock/management/position/table/domain/model/Cell;", "cells", "", "showUndefinedPriceImage", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Z", "copy", "(Ljava/lang/String;Ljava/util/List;Z)Lbr/com/xpinc/stock/management/position/table/domain/model/RowHeader;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "Ljava/util/List;", "getCells", "Z", "getShowUndefinedPriceImage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RowHeader {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final List<List<Cell>> cells;
    private final String name;
    private final boolean showUndefinedPriceImage;

    /* JADX WARN: Multi-variable type inference failed */
    public RowHeader(String str, List<? extends List<? extends Cell>> list, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.name = str;
        this.cells = list;
        this.showUndefinedPriceImage = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        List<List<Cell>> list = this.cells;
        boolean z = this.showUndefinedPriceImage;
        StringBuilder sb = new StringBuilder("RowHeader(name=");
        sb.append(str);
        sb.append(", cells=");
        sb.append(list);
        sb.append(", showUndefinedPriceImage=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        ColorUtilsCompanion = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (this.name.hashCode() / 77) * this.cells.hashCode() * 37 * UByte$$ExternalSyntheticBackport0.m(this.showUndefinedPriceImage) : (((this.name.hashCode() * 31) + this.cells.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showUndefinedPriceImage);
        int i3 = ColorUtils + 71;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getShowUndefinedPriceImage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.showUndefinedPriceImage;
        int i5 = i3 + 97;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<List<Cell>> getCells() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 71;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<List<Cell>> list = this.cells;
        int i5 = i2 + 101;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof RowHeader)) {
            return false;
        }
        RowHeader rowHeader = (RowHeader) other;
        if (!Intrinsics.areEqual(this.name, rowHeader.name) || !Intrinsics.areEqual(this.cells, rowHeader.cells)) {
            return false;
        }
        if (this.showUndefinedPriceImage == rowHeader.showUndefinedPriceImage) {
            return true;
        }
        int i3 = ColorUtilsCompanion + 91;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    public final RowHeader copy(String name, List<? extends List<? extends Cell>> cells, boolean showUndefinedPriceImage) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(cells, "");
        RowHeader rowHeader = new RowHeader(name, cells, showUndefinedPriceImage);
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return rowHeader;
    }

    public final boolean component3() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 91;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.showUndefinedPriceImage;
            int i4 = 74 / 0;
        } else {
            z = this.showUndefinedPriceImage;
        }
        int i5 = i2 + 27;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final List<List<Cell>> component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<List<Cell>> list = this.cells;
        int i5 = i2 + 83;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 67;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RowHeader copy$default(RowHeader rowHeader, String str, List list, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 35;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = rowHeader.name;
            int i5 = i4 + 39;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = i4 + 69;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            list = rowHeader.cells;
            if (i8 == 0) {
                int i9 = 86 / 0;
            }
        }
        if ((i & 4) != 0) {
            z = rowHeader.showUndefinedPriceImage;
        }
        return rowHeader.copy(str, list, z);
    }
}
