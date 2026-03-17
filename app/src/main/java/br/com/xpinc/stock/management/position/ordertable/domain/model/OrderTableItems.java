package br.com.xpinc.stock.management.position.ordertable.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000bR\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0003\u0010\t\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/management/position/ordertable/domain/model/OrderTableItems;", "", "", "isChecked", "", "title", "<init>", "(ZLjava/lang/String;)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "copy", "(ZLjava/lang/String;)Lbr/com/xpinc/stock/management/position/ordertable/domain/model/OrderTableItems;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Z", "setChecked", "(Z)V", "Ljava/lang/String;", "getTitle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OrderTableItems {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private boolean isChecked;
    private final String title;

    public OrderTableItems(boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.isChecked = z;
        this.title = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OrderTableItems(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 9;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 113;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            z = false;
        }
        this(z, str);
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.isChecked;
        String str = this.title;
        StringBuilder sb = new StringBuilder("OrderTableItems(isChecked=");
        sb.append(z);
        sb.append(", title=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final void setChecked(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.isChecked = z;
        int i5 = i2 + 17;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 11 / 0;
        }
    }

    public final boolean isChecked() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isChecked;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        FlutterError = i2 % 128;
        int iM = i2 % 2 == 0 ? (UByte$$ExternalSyntheticBackport0.m(this.isChecked) - 13) - this.title.hashCode() : (UByte$$ExternalSyntheticBackport0.m(this.isChecked) * 31) + this.title.hashCode();
        int i3 = FlutterError + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iM;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderTableItems)) {
            int i2 = ColorUtilsCompanion + 111;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 35;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return false;
            }
            throw null;
        }
        OrderTableItems orderTableItems = (OrderTableItems) other;
        if (this.isChecked != orderTableItems.isChecked) {
            int i6 = FlutterError + 55;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, orderTableItems.title)) {
            return false;
        }
        int i8 = FlutterError + 31;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            return true;
        }
        throw null;
    }

    public final OrderTableItems copy(boolean isChecked, String title) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        OrderTableItems orderTableItems = new OrderTableItems(isChecked, title);
        int i2 = FlutterError + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return orderTableItems;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 109;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isChecked;
        int i5 = i3 + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public static /* synthetic */ OrderTableItems copy$default(OrderTableItems orderTableItems, boolean z, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 43;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                z = orderTableItems.isChecked;
                int i4 = 9 / 0;
            } else {
                z = orderTableItems.isChecked;
            }
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 21;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str = orderTableItems.title;
        }
        return orderTableItems.copy(z, str);
    }
}
