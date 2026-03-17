package br.com.xpinc.stock.widget.overview.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\fJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b\b\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "", "", "titleResource", "messageResource", "iconColorResource", "iconResource", "", "isVisible", "<init>", "(IIIIZ)V", "component1", "()I", "component2", "component3", "component4", "component5", "()Z", "copy", "(IIIIZ)Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getTitleResource", "getMessageResource", "getIconColorResource", "getIconResource", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OverviewInfoView {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final int iconColorResource;
    private final int iconResource;
    private final boolean isVisible;
    private final int messageResource;
    private final int titleResource;

    public OverviewInfoView(int i, int i2, int i3, int i4, boolean z) {
        this.titleResource = i;
        this.messageResource = i2;
        this.iconColorResource = i3;
        this.iconResource = i4;
        this.isVisible = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OverviewInfoView(int i, int i2, int i3, int i4, boolean z, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i5 & 16) != 0) {
            int i6 = ColorUtils + 55;
            int i7 = i6 % 128;
            IsEnabledMessage = i7;
            z = i6 % 2 == 0;
            int i8 = i7 + 25;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 5 / 4;
            } else {
                int i10 = 2 % 2;
            }
        }
        this(i, i2, i3, i4, z);
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.titleResource;
        int i3 = this.messageResource;
        int i4 = this.iconColorResource;
        int i5 = this.iconResource;
        boolean z = this.isVisible;
        StringBuilder sb = new StringBuilder("OverviewInfoView(titleResource=");
        sb.append(i2);
        sb.append(", messageResource=");
        sb.append(i3);
        sb.append(", iconColorResource=");
        sb.append(i4);
        sb.append(", iconResource=");
        sb.append(i5);
        sb.append(", isVisible=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i6 = IsEnabledMessage + 3;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return string;
    }

    public final boolean isVisible() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.isVisible;
        int i5 = i3 + 55;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        ColorUtils = i2 % 128;
        int iM = i2 % 2 != 0 ? (((((((this.titleResource << 31) >> this.messageResource) / 100) >> this.iconColorResource) >> 94) / this.iconResource) << 53) >>> UByte$$ExternalSyntheticBackport0.m(this.isVisible) : (((((((this.titleResource * 31) + this.messageResource) * 31) + this.iconColorResource) * 31) + this.iconResource) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isVisible);
        int i3 = IsEnabledMessage + 79;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iM;
    }

    public final int getTitleResource() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.titleResource;
        int i6 = i2 + 51;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getMessageResource() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.messageResource;
        int i6 = i2 + 35;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getIconResource() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.iconResource;
        int i6 = i3 + 21;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 10 / 0;
        }
        return i5;
    }

    public final int getIconColorResource() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.iconColorResource;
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
        if (!(other instanceof OverviewInfoView)) {
            int i2 = IsEnabledMessage + 33;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        OverviewInfoView overviewInfoView = (OverviewInfoView) other;
        if (this.titleResource == overviewInfoView.titleResource) {
            return this.messageResource == overviewInfoView.messageResource && this.iconColorResource == overviewInfoView.iconColorResource && this.iconResource == overviewInfoView.iconResource && this.isVisible == overviewInfoView.isVisible;
        }
        int i4 = IsEnabledMessage + 47;
        ColorUtils = i4 % 128;
        return i4 % 2 != 0;
    }

    public final OverviewInfoView copy(int titleResource, int messageResource, int iconColorResource, int iconResource, boolean isVisible) {
        int i = 2 % 2;
        OverviewInfoView overviewInfoView = new OverviewInfoView(titleResource, messageResource, iconColorResource, iconResource, isVisible);
        int i2 = ColorUtils + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 11 / 0;
        }
        return overviewInfoView;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isVisible;
        }
        throw null;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.iconResource;
        int i6 = i2 + 9;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.iconColorResource;
        int i6 = i3 + 41;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.messageResource;
        int i6 = i2 + 119;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.titleResource;
        int i5 = i3 + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    public static /* synthetic */ OverviewInfoView copy$default(OverviewInfoView overviewInfoView, int i, int i2, int i3, int i4, boolean z, int i5, Object obj) {
        int i6 = 2 % 2;
        int i7 = ColorUtils;
        int i8 = i7 + 85;
        IsEnabledMessage = i8 % 128;
        if (i8 % 2 != 0 && (i5 & 1) != 0) {
            i = overviewInfoView.titleResource;
        }
        int i9 = i;
        if ((i5 & 2) != 0) {
            int i10 = i7 + 23;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            i2 = overviewInfoView.messageResource;
        }
        int i12 = i2;
        if ((i5 & 4) != 0) {
            int i13 = IsEnabledMessage + 3;
            ColorUtils = i13 % 128;
            int i14 = i13 % 2;
            i3 = overviewInfoView.iconColorResource;
            if (i14 != 0) {
                int i15 = 97 / 0;
            }
        }
        int i16 = i3;
        if ((i5 & 8) != 0) {
            int i17 = IsEnabledMessage + 7;
            ColorUtils = i17 % 128;
            int i18 = i17 % 2;
            i4 = overviewInfoView.iconResource;
            if (i18 != 0) {
                int i19 = 59 / 0;
            }
        }
        int i20 = i4;
        if ((i5 & 16) != 0) {
            z = overviewInfoView.isVisible;
        }
        return overviewInfoView.copy(i9, i12, i16, i20, z);
    }
}
