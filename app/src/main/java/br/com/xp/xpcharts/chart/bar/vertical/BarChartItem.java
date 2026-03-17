package br.com.xp.xpcharts.chart.bar.vertical;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lbr/com/xp/xpcharts/chart/bar/vertical/BarChartItem;", "", "value", "", "label", "", "enabled", "", "<init>", "(FLjava/lang/String;Z)V", "getValue", "()F", "setValue", "(F)V", "getLabel", "()Ljava/lang/String;", "getEnabled", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "xpcharts_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BarChartItem {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private float ColorUtils;
    private final boolean IsEnabledMessage;
    private final String IsEnabledMessageCompanion;

    private BarChartItem(float f, String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils = f;
        this.IsEnabledMessageCompanion = str;
        this.IsEnabledMessage = z;
    }

    public final String toString() {
        int i = 2 % 2;
        float f = this.ColorUtils;
        String str = this.IsEnabledMessageCompanion;
        boolean z = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("BarChartItem(value=");
        sb.append(f);
        sb.append(", label=");
        sb.append(str);
        sb.append(", enabled=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void IsEnabledMessageCompanion(float f) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.ColorUtils = f;
        int i5 = i2 + 75;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iFloatToIntBits = Float.floatToIntBits(this.ColorUtils);
        return i3 != 0 ? (((iFloatToIntBits >>> 51) << this.IsEnabledMessageCompanion.hashCode()) + 33) >>> UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage) : (((iFloatToIntBits * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
    }

    public final float ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.IsEnabledMessageCompanion;
        int i5 = i3 + 57;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.IsEnabledMessage;
        int i5 = i3 + 5;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r6 instanceof br.com.xp.xpcharts.chart.bar.vertical.BarChartItem) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xp.xpcharts.chart.bar.vertical.BarChartItem) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (java.lang.Float.compare(r5.ColorUtils, r6.ColorUtils) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        r6 = br.com.xp.xpcharts.chart.bar.vertical.BarChartItem.ColorUtilsCompanion + 37;
        r1 = r6 % 128;
        br.com.xp.xpcharts.chart.bar.vertical.BarChartItem.FlutterError = r1;
        r6 = r6 % 2;
        r1 = r1 + 53;
        br.com.xp.xpcharts.chart.bar.vertical.BarChartItem.ColorUtilsCompanion = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if ((r1 % 2) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        r6 = null;
        r6.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.IsEnabledMessageCompanion, r6.IsEnabledMessageCompanion) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        if (r5.IsEnabledMessage == r6.IsEnabledMessage) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r6 = br.com.xp.xpcharts.chart.bar.vertical.BarChartItem.FlutterError + 85;
        br.com.xp.xpcharts.chart.bar.vertical.BarChartItem.ColorUtilsCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0063, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r2 = r2 + 115;
        br.com.xp.xpcharts.chart.bar.vertical.BarChartItem.ColorUtilsCompanion = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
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
            int r1 = br.com.xp.xpcharts.chart.bar.vertical.BarChartItem.ColorUtilsCompanion
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xp.xpcharts.chart.bar.vertical.BarChartItem.FlutterError = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L16
            r1 = 85
            int r1 = r1 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r2 = r2 + 115
            int r6 = r2 % 128
            br.com.xp.xpcharts.chart.bar.vertical.BarChartItem.ColorUtilsCompanion = r6
            int r2 = r2 % r0
            return r3
        L20:
            boolean r1 = r6 instanceof br.com.xp.xpcharts.chart.bar.vertical.BarChartItem
            if (r1 != 0) goto L25
            return r4
        L25:
            br.com.xp.xpcharts.chart.bar.vertical.BarChartItem r6 = (br.com.xp.xpcharts.chart.bar.vertical.BarChartItem) r6
            float r1 = r5.ColorUtils
            float r2 = r6.ColorUtils
            int r1 = java.lang.Float.compare(r1, r2)
            if (r1 == 0) goto L49
            int r6 = br.com.xp.xpcharts.chart.bar.vertical.BarChartItem.ColorUtilsCompanion
            int r6 = r6 + 37
            int r1 = r6 % 128
            br.com.xp.xpcharts.chart.bar.vertical.BarChartItem.FlutterError = r1
            int r6 = r6 % r0
            int r1 = r1 + 53
            int r6 = r1 % 128
            br.com.xp.xpcharts.chart.bar.vertical.BarChartItem.ColorUtilsCompanion = r6
            int r1 = r1 % r0
            if (r1 == 0) goto L44
            return r4
        L44:
            r6 = 0
            r6.hashCode()
            throw r6
        L49:
            java.lang.String r1 = r5.IsEnabledMessageCompanion
            java.lang.String r2 = r6.IsEnabledMessageCompanion
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L54
            return r4
        L54:
            boolean r1 = r5.IsEnabledMessage
            boolean r6 = r6.IsEnabledMessage
            if (r1 == r6) goto L64
            int r6 = br.com.xp.xpcharts.chart.bar.vertical.BarChartItem.FlutterError
            int r6 = r6 + 85
            int r1 = r6 % 128
            br.com.xp.xpcharts.chart.bar.vertical.BarChartItem.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            return r4
        L64:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.bar.vertical.BarChartItem.equals(java.lang.Object):boolean");
    }

    private static BarChartItem FlutterError(float f, String str, boolean z) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        BarChartItem barChartItem = new BarChartItem(f, str, z);
        int i2 = ColorUtilsCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return barChartItem;
    }

    public static /* synthetic */ BarChartItem copy$default(BarChartItem barChartItem, float f, String str, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 59;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            f = barChartItem.ColorUtils;
        }
        if ((i & 2) != 0) {
            str = barChartItem.IsEnabledMessageCompanion;
            int i5 = ColorUtilsCompanion + 87;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 4) != 0) {
            z = barChartItem.IsEnabledMessage;
        }
        BarChartItem barChartItemFlutterError = FlutterError(f, str, z);
        int i7 = FlutterError + 95;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return barChartItemFlutterError;
        }
        throw null;
    }
}
