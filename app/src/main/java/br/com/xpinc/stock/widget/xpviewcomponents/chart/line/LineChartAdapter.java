package br.com.xpinc.stock.widget.xpviewcomponents.chart.line;

import br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0003R\u001c\u0010\u0017\u001a\u00020\u00078\u0005@\u0004X\u0084\f¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/line/LineChartAdapter;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/adapter/SimpleChartAdapter;", "<init>", "()V", "", "IsEnabledMessageCompanion", "()I", "", "p0", "", "ColorUtils", "([F)V", "", "I_", "()Z", "ColorUtilsCompanion", "", "IsEnabledMessage", "(I)F", "WakelockPlusApi", "[F", "Messages_gKt", "()[F", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class LineChartAdapter extends SimpleChartAdapter {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private float[] FlutterError = new float[0];

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    public int IsEnabledMessageCompanion() {
        int length;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            length = this.FlutterError.length;
            int i4 = 53 / 0;
        } else {
            length = this.FlutterError.length;
        }
        int i5 = i2 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return length;
    }

    public void ColorUtils(float[] p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError = p0;
            WakelockPlusApiCompanion();
            int i3 = 98 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError = p0;
            WakelockPlusApiCompanion();
        }
        int i4 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    public boolean I_() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return zColorUtilsCompanion;
        }
        throw null;
    }

    private final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        float[] fArr = this.FlutterError;
        int i5 = i3 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        for (float f : fArr) {
            int i7 = IsEnabledMessageCompanion + 47;
            int i8 = i7 % 128;
            ColorUtilsCompanion = i8;
            int i9 = i7 % 2;
            if (f < 0.0f) {
                int i10 = i8 + 15;
                IsEnabledMessageCompanion = i10 % 128;
                if (i10 % 2 != 0) {
                    return true;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        return false;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    public float IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        float f = this.FlutterError[p0];
        int i5 = i3 + 89;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(new float[1]);
        } else {
            ColorUtils(new float[0]);
        }
    }

    protected final float[] Messages_gKt() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        float[] fArr = this.FlutterError;
        int i5 = i2 + 17;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return fArr;
    }
}
