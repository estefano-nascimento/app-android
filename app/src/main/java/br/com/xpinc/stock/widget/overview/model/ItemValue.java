package br.com.xpinc.stock.widget.overview.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0005\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/widget/overview/model/ItemValue;", "", "", "string", "", "isBold", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lbr/com/xpinc/stock/widget/overview/model/ItemValue;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getString", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ItemValue {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final boolean isBold;
    private final String string;

    public ItemValue(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.string = str;
        this.isBold = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ItemValue(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 67;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 27;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 4 % 2;
            } else {
                int i7 = 2 % 2;
            }
            str = "";
        }
        if ((i & 2) != 0) {
            int i8 = FlutterError + 27;
            ColorUtils = i8 % 128;
            z = i8 % 2 == 0;
            int i9 = 2 % 2;
        }
        this(str, z);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.string;
        boolean z = this.isBold;
        StringBuilder sb = new StringBuilder("ItemValue(string=");
        sb.append(str);
        sb.append(", isBold=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isBold() {
        boolean z;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.isBold;
            int i4 = 95 / 0;
        } else {
            z = this.isBold;
        }
        int i5 = i2 + 53;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (this.string.hashCode() >> 127) >>> UByte$$ExternalSyntheticBackport0.m(this.isBold) : (this.string.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.isBold);
        int i3 = FlutterError + 9;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 67 / 0;
        }
        return iHashCode;
    }

    public final String getString() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 25;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.string;
        int i5 = i2 + 93;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 75;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ItemValue)) {
            int i4 = ColorUtils + 117;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        ItemValue itemValue = (ItemValue) other;
        if (Intrinsics.areEqual(this.string, itemValue.string)) {
            return this.isBold == itemValue.isBold;
        }
        int i6 = FlutterError + 93;
        int i7 = i6 % 128;
        ColorUtils = i7;
        boolean z = i6 % 2 == 0;
        int i8 = i7 + 121;
        FlutterError = i8 % 128;
        if (i8 % 2 != 0) {
            int i9 = 16 / 0;
        }
        return z;
    }

    public final ItemValue copy(String string, boolean isBold) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(string, "");
        ItemValue itemValue = new ItemValue(string, isBold);
        int i2 = FlutterError + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return itemValue;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isBold;
        int i5 = i2 + 65;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 41 / 0;
        }
        return z;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.string;
        }
        throw null;
    }

    public static /* synthetic */ ItemValue copy$default(ItemValue itemValue, String str, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = itemValue.string;
        }
        if ((i & 2) != 0) {
            int i3 = FlutterError + 99;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            z = itemValue.isBold;
        }
        ItemValue itemValueCopy = itemValue.copy(str, z);
        int i5 = FlutterError + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return itemValueCopy;
        }
        throw null;
    }

    public ItemValue() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }
}
