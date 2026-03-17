package br.com.xpinc.stock.widget.overview.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u0005\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001a\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/widget/overview/model/ItemDescription;", "", "", "string", "", "isBold", "toolTipText", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "copy", "(Ljava/lang/String;ZLjava/lang/String;)Lbr/com/xpinc/stock/widget/overview/model/ItemDescription;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getString", "Z", "getToolTipText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ItemDescription {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final boolean isBold;
    private final String string;
    private final String toolTipText;

    public ItemDescription(String str, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.string = str;
        this.isBold = z;
        this.toolTipText = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ItemDescription(String str, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 73;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            str = "";
            int i4 = i3 + 35;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = IsEnabledMessageCompanion + 107;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            z = false;
        }
        if ((i & 4) != 0) {
            int i10 = IsEnabledMessageCompanion + 79;
            ColorUtilsCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 93 / 0;
            }
            str2 = null;
        }
        this(str, z, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.string;
        boolean z = this.isBold;
        String str2 = this.toolTipText;
        StringBuilder sb = new StringBuilder("ItemDescription(string=");
        sb.append(str);
        sb.append(", isBold=");
        sb.append(z);
        sb.append(", toolTipText=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final boolean isBold() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 121;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isBold;
        int i5 = i2 + 27;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.string.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isBold);
        String str = this.toolTipText;
        if (str == null) {
            int i4 = ColorUtilsCompanion + 95;
            IsEnabledMessageCompanion = i4 % 128;
            iHashCode = i4 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (((iHashCode2 * 31) + iM) * 31) + iHashCode;
    }

    public final String getToolTipText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.toolTipText;
        int i5 = i2 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 44 / 0;
        }
        return str;
    }

    public final String getString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.string;
        int i5 = i3 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 71;
            IsEnabledMessageCompanion = i3 % 128;
            boolean z = i3 % 2 != 0;
            int i4 = i2 + 93;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof ItemDescription)) {
            int i5 = ColorUtilsCompanion + 91;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        ItemDescription itemDescription = (ItemDescription) other;
        if (!Intrinsics.areEqual(this.string, itemDescription.string)) {
            int i7 = ColorUtilsCompanion + 77;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.isBold != itemDescription.isBold) {
            return false;
        }
        if (Intrinsics.areEqual(this.toolTipText, itemDescription.toolTipText)) {
            return true;
        }
        int i9 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final ItemDescription copy(String string, boolean isBold, String toolTipText) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(string, "");
        ItemDescription itemDescription = new ItemDescription(string, isBold, toolTipText);
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 66 / 0;
        }
        return itemDescription;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.toolTipText;
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isBold;
        if (i3 == 0) {
            int i4 = 49 / 0;
        }
        return z;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.string;
        int i5 = i3 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ItemDescription copy$default(ItemDescription itemDescription, String str, boolean z, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 79;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                String str3 = itemDescription.string;
                throw null;
            }
            str = itemDescription.string;
        }
        if ((i & 2) != 0) {
            z = itemDescription.isBold;
            int i4 = ColorUtilsCompanion + 115;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        if ((i & 4) != 0) {
            str2 = itemDescription.toolTipText;
        }
        return itemDescription.copy(str, z, str2);
    }

    public ItemDescription() {
        this(null, false, null, 7, null);
    }
}
