package br.com.xp.components.chart.bar;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lbr/com/xp/components/chart/bar/BarChartItem;", "", "value", "", "label", "", "enabled", "", "<init>", "(FLjava/lang/String;Z)V", "getValue", "()F", "getLabel", "()Ljava/lang/String;", "getEnabled", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "xpviewcomponents_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BarChartItem {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final boolean ColorUtils;
    private final float ColorUtilsCompanion;
    private final String IsEnabledMessageCompanion;

    public BarChartItem(float f, String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtilsCompanion = f;
        this.IsEnabledMessageCompanion = str;
        this.ColorUtils = z;
    }

    public final String toString() {
        int i = 2 % 2;
        float f = this.ColorUtilsCompanion;
        String str = this.IsEnabledMessageCompanion;
        boolean z = this.ColorUtils;
        StringBuilder sb = new StringBuilder("BarChartItem(value=");
        sb.append(f);
        sb.append(", label=");
        sb.append(str);
        sb.append(", enabled=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        int iFloatToIntBits = i2 % 2 != 0 ? (((Float.floatToIntBits(this.ColorUtilsCompanion) >>> 55) << this.IsEnabledMessageCompanion.hashCode()) >>> 9) / ResponseStatus$$ExternalSyntheticBackport0.m(this.ColorUtils) : (((Float.floatToIntBits(this.ColorUtilsCompanion) * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.ColorUtils);
        int i3 = IsEnabledMessage + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iFloatToIntBits;
    }

    public final float ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        float f = this.ColorUtilsCompanion;
        if (i3 != 0) {
            int i4 = 71 / 0;
        }
        return f;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.IsEnabledMessageCompanion;
        int i5 = i2 + 29;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 40 / 0;
        }
        return str;
    }

    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.ColorUtils;
        int i4 = i2 + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof BarChartItem)) {
            int i2 = IsEnabledMessage + 9;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        BarChartItem barChartItem = (BarChartItem) other;
        if (Float.compare(this.ColorUtilsCompanion, barChartItem.ColorUtilsCompanion) == 0) {
            return Intrinsics.areEqual(this.IsEnabledMessageCompanion, barChartItem.IsEnabledMessageCompanion) && this.ColorUtils == barChartItem.ColorUtils;
        }
        int i4 = IsEnabledMessage + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    private static BarChartItem ColorUtils(float f, String str, boolean z) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        BarChartItem barChartItem = new BarChartItem(f, str, z);
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return barChartItem;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ BarChartItem copy$default(BarChartItem barChartItem, float f, String str, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            f = barChartItem.ColorUtilsCompanion;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 113;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                str = barChartItem.IsEnabledMessageCompanion;
                int i4 = 78 / 0;
            } else {
                str = barChartItem.IsEnabledMessageCompanion;
            }
        }
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessage + 121;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            z = barChartItem.ColorUtils;
        }
        return ColorUtils(f, str, z);
    }
}
