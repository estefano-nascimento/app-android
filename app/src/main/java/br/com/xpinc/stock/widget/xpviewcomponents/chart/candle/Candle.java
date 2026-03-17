package br.com.xpinc.stock.widget.xpviewcomponents.chart.candle;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0019\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u001a\u0010\u0018\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0018\u0010\u001b"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/Candle;", "", "", "p0", "p1", "p2", "p3", "", "p4", "<init>", "(FFFFZ)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "()F", "IsEnabledMessageCompanion", "ColorUtils", "ColorUtilsCompanion", "Z", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Candle {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils;
    private final float FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    public Candle(float f, float f2, float f3, float f4, boolean z) {
        this.FlutterError = f;
        this.IsEnabledMessageCompanion = f2;
        this.IsEnabledMessage = f3;
        this.ColorUtilsCompanion = f4;
        this.ColorUtils = z;
    }

    public final String toString() {
        int i = 2 % 2;
        float f = this.FlutterError;
        float f2 = this.IsEnabledMessageCompanion;
        float f3 = this.IsEnabledMessage;
        float f4 = this.ColorUtilsCompanion;
        boolean z = this.ColorUtils;
        StringBuilder sb = new StringBuilder("Candle(FlutterError=");
        sb.append(f);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(f2);
        sb.append(", IsEnabledMessage=");
        sb.append(f3);
        sb.append(", ColorUtilsCompanion=");
        sb.append(f4);
        sb.append(", ColorUtils=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ToggleMessage + 81;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean ColorUtils() {
        boolean z;
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 89;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.ColorUtils;
            int i4 = 27 / 0;
        } else {
            z = this.ColorUtils;
        }
        int i5 = i2 + 49;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iFloatToIntBits = (((((((Float.floatToIntBits(this.FlutterError) * 31) + Float.floatToIntBits(this.IsEnabledMessageCompanion)) * 31) + Float.floatToIntBits(this.IsEnabledMessage)) * 31) + Float.floatToIntBits(this.ColorUtilsCompanion)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
        int i4 = ToggleMessage + 123;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return iFloatToIntBits;
    }

    public final float ColorUtilsCompanion() {
        float f;
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 103;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            f = this.ColorUtilsCompanion;
            int i4 = 4 / 0;
        } else {
            f = this.ColorUtilsCompanion;
        }
        int i5 = i2 + 81;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final float IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 63;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        float f = this.FlutterError;
        int i4 = i2 + 53;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return f;
    }

    public final float FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        float f = this.IsEnabledMessageCompanion;
        int i5 = i3 + 1;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final float IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 109;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        float f = this.IsEnabledMessage;
        int i5 = i2 + 115;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if ((!(r6 instanceof br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle)) == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r2 = r2 + 15;
        br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle.ToggleMessage = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        r6 = (br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        if (java.lang.Float.compare(r5.FlutterError, r6.FlutterError) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        if (java.lang.Float.compare(r5.IsEnabledMessageCompanion, r6.IsEnabledMessageCompanion) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        r6 = br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle.WakelockPlusApi + 89;
        br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle.ToggleMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (java.lang.Float.compare(r5.IsEnabledMessage, r6.IsEnabledMessage) == 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        if (java.lang.Float.compare(r5.ColorUtilsCompanion, r6.ColorUtilsCompanion) == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        r6 = br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle.WakelockPlusApi + 37;
        br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle.ToggleMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        if (r5.ColorUtils == r6.ColorUtils) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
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
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle.ToggleMessage
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle.WakelockPlusApi = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L16
            r1 = 63
            int r1 = r1 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle
            r1 = r1 ^ r3
            if (r1 == 0) goto L26
            int r2 = r2 + 15
            int r6 = r2 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle.ToggleMessage = r6
            int r2 = r2 % r0
            return r4
        L26:
            br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle r6 = (br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle) r6
            float r1 = r5.FlutterError
            float r2 = r6.FlutterError
            int r1 = java.lang.Float.compare(r1, r2)
            if (r1 == 0) goto L33
            return r4
        L33:
            float r1 = r5.IsEnabledMessageCompanion
            float r2 = r6.IsEnabledMessageCompanion
            int r1 = java.lang.Float.compare(r1, r2)
            if (r1 == 0) goto L47
            int r6 = br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle.WakelockPlusApi
            int r6 = r6 + 89
            int r1 = r6 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle.ToggleMessage = r1
            int r6 = r6 % r0
            return r4
        L47:
            float r1 = r5.IsEnabledMessage
            float r2 = r6.IsEnabledMessage
            int r1 = java.lang.Float.compare(r1, r2)
            if (r1 == 0) goto L52
            return r4
        L52:
            float r1 = r5.ColorUtilsCompanion
            float r2 = r6.ColorUtilsCompanion
            int r1 = java.lang.Float.compare(r1, r2)
            if (r1 == 0) goto L66
            int r6 = br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle.WakelockPlusApi
            int r6 = r6 + 37
            int r1 = r6 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle.ToggleMessage = r1
            int r6 = r6 % r0
            return r4
        L66:
            boolean r0 = r5.ColorUtils
            boolean r6 = r6.ColorUtils
            if (r0 == r6) goto L6d
            return r4
        L6d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle.equals(java.lang.Object):boolean");
    }
}
