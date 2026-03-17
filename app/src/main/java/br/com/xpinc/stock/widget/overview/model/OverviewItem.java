package br.com.xpinc.stock.widget.overview.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÂ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0004HÂ\u0003¢\u0006\u0004\b\u000f\u0010\rJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010("}, d2 = {"Lbr/com/xpinc/stock/widget/overview/model/OverviewItem;", "", "", "description", "", "isDescriptionBold", "value", "isValueBold", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "component4", "copy", "(Ljava/lang/String;ZLjava/lang/String;Z)Lbr/com/xpinc/stock/widget/overview/model/OverviewItem;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "Z", "Lbr/com/xpinc/stock/widget/overview/model/ItemValue;", "itemValue", "Lbr/com/xpinc/stock/widget/overview/model/ItemValue;", "getItemValue", "()Lbr/com/xpinc/stock/widget/overview/model/ItemValue;", "setItemValue", "(Lbr/com/xpinc/stock/widget/overview/model/ItemValue;)V", "Lbr/com/xpinc/stock/widget/overview/model/ItemDescription;", "itemDescription", "Lbr/com/xpinc/stock/widget/overview/model/ItemDescription;", "getItemDescription", "()Lbr/com/xpinc/stock/widget/overview/model/ItemDescription;", "setItemDescription", "(Lbr/com/xpinc/stock/widget/overview/model/ItemDescription;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OverviewItem {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String description;
    private final boolean isDescriptionBold;
    private final boolean isValueBold;
    private ItemDescription itemDescription;
    private ItemValue itemValue;
    private final String value;

    public OverviewItem(String str, boolean z, String str2, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.description = str;
        this.isDescriptionBold = z;
        this.value = str2;
        this.isValueBold = z2;
        this.itemValue = new ItemValue(str2, z2);
        this.itemDescription = new ItemDescription(str, z, null, 4, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OverviewItem(String str, boolean z, String str2, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion + 45;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            z = false;
        }
        if ((i & 8) != 0) {
            int i5 = FlutterError + 63;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            z2 = false;
        }
        this(str, z, str2, z2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.description;
        boolean z = this.isDescriptionBold;
        String str2 = this.value;
        boolean z2 = this.isValueBold;
        StringBuilder sb = new StringBuilder("OverviewItem(description=");
        sb.append(str);
        sb.append(", isDescriptionBold=");
        sb.append(z);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", isValueBold=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final void setItemValue(ItemValue itemValue) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(itemValue, "");
        this.itemValue = itemValue;
        int i4 = ColorUtilsCompanion + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setItemDescription(ItemDescription itemDescription) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(itemDescription, "");
        this.itemDescription = itemDescription;
        int i4 = ColorUtilsCompanion + 97;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.description.hashCode();
        return i3 == 0 ? (((((iHashCode / 0) >> UByte$$ExternalSyntheticBackport0.m(this.isDescriptionBold)) << 70) % this.value.hashCode()) / 124) << UByte$$ExternalSyntheticBackport0.m(this.isValueBold) : (((((iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.isDescriptionBold)) * 31) + this.value.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isValueBold);
    }

    public final ItemValue getItemValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.itemValue;
        }
        throw null;
    }

    public final ItemDescription getItemDescription() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ItemDescription itemDescription = this.itemDescription;
        int i5 = i2 + 15;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return itemDescription;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverviewItem)) {
            int i2 = FlutterError + 81;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        OverviewItem overviewItem = (OverviewItem) other;
        if (!Intrinsics.areEqual(this.description, overviewItem.description)) {
            int i4 = ColorUtilsCompanion + 7;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.isDescriptionBold != overviewItem.isDescriptionBold || !Intrinsics.areEqual(this.value, overviewItem.value)) {
            return false;
        }
        if (this.isValueBold == overviewItem.isValueBold) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 87;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final OverviewItem copy(String description, boolean isDescriptionBold, String value, boolean isValueBold) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(value, "");
        OverviewItem overviewItem = new OverviewItem(description, isDescriptionBold, value, isValueBold);
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 33 / 0;
        }
        return overviewItem;
    }

    public static /* synthetic */ OverviewItem copy$default(OverviewItem overviewItem, String str, boolean z, String str2, boolean z2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i3 + 83;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                String str3 = overviewItem.description;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = overviewItem.description;
        }
        if ((i & 2) != 0) {
            z = overviewItem.isDescriptionBold;
            int i6 = i3 + 9;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 4) != 0) {
            str2 = overviewItem.value;
        }
        if ((i & 8) != 0) {
            z2 = overviewItem.isValueBold;
            int i8 = ColorUtilsCompanion + 19;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 4 / 3;
            }
        }
        return overviewItem.copy(str, z, str2, z2);
    }

    private final boolean component4() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            z = this.isValueBold;
            int i4 = 88 / 0;
        } else {
            z = this.isValueBold;
        }
        int i5 = i3 + 19;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    private final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 45;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.value;
        int i4 = i2 + 21;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    private final boolean component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isDescriptionBold;
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    private final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 21;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
