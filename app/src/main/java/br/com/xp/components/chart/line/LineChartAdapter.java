package br.com.xp.components.chart.line;

import br.com.xp.components.chart.adapter.SimpleChartAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\u0005\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\n\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0003R\u001c\u0010\u0005\u001a\u00020\u00078\u0005@\u0004X\u0084\f¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xp/components/chart/line/LineChartAdapter;", "Lbr/com/xp/components/chart/adapter/SimpleChartAdapter;", "<init>", "()V", "", "ColorUtilsCompanion", "()I", "", "p0", "", "IsEnabledMessage", "([F)V", "ColorUtils", "", "FlutterError", "()Z", "WakelockPlusApiCompanion", "", "(I)F", "Messages_gKt", "[F", "WakelockPlusApi", "()[F"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class LineChartAdapter extends SimpleChartAdapter {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private float[] ColorUtilsCompanion = new float[0];

    @Override // br.com.xp.components.chart.adapter.SimpleChartAdapter
    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int length = this.ColorUtilsCompanion.length;
        int i5 = i2 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return length;
    }

    public void IsEnabledMessage(float[] p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion = p0;
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion = p0;
        IsEnabledMessage();
        int i3 = IsEnabledMessageCompanion + 33;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public final void ColorUtilsCompanion(float[] p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        float[] fArr = this.ColorUtilsCompanion;
        int length = fArr.length;
        int i2 = IsEnabledMessageCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = 0;
        float f = -1.0f;
        int i5 = 0;
        while (i5 < length) {
            float f2 = fArr[i5];
            if (f2 < f) {
                f = f2;
            }
            i5++;
            int i6 = IsEnabledMessageCompanion + 119;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        while (true) {
            float[] fArr2 = this.ColorUtilsCompanion;
            if (i4 >= fArr2.length) {
                break;
            }
            fArr2[i4] = f;
            i4++;
        }
        IsEnabledMessage();
        int i8 = IsEnabledMessageCompanion + 3;
        FlutterError = i8 % 128;
        if (i8 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.components.chart.adapter.SimpleChartAdapter
    public boolean FlutterError() {
        boolean zWakelockPlusApiCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            zWakelockPlusApiCompanion = WakelockPlusApiCompanion();
            int i3 = 27 / 0;
        } else {
            zWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        }
        int i4 = IsEnabledMessageCompanion + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return zWakelockPlusApiCompanion;
        }
        throw null;
    }

    private final boolean WakelockPlusApiCompanion() {
        float[] fArr;
        int length;
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            fArr = this.ColorUtilsCompanion;
            length = fArr.length;
        } else {
            fArr = this.ColorUtilsCompanion;
            length = fArr.length;
        }
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = IsEnabledMessageCompanion + 81;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            if (fArr[i3] < 0.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // br.com.xp.components.chart.adapter.SimpleChartAdapter
    public final float IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        float f = this.ColorUtilsCompanion[p0];
        int i5 = i3 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(new float[1]);
        } else {
            IsEnabledMessage(new float[0]);
        }
        int i3 = FlutterError + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void ColorUtils(float[] p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion = p0;
        if (i3 != 0) {
            throw null;
        }
        int i4 = FlutterError + 49;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 61 / 0;
        }
    }

    protected final float[] WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        float[] fArr = this.ColorUtilsCompanion;
        int i5 = i2 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return fArr;
        }
        throw null;
    }
}
