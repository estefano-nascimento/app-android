package br.com.xp.xpcharts.chart.line;

import br.com.xp.xpcharts.chart.adapter.ChartAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\f\u001a\u00020\u00028\u0004@\u0004X\u0084\f¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\n8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010"}, d2 = {"Lbr/com/xp/xpcharts/chart/line/LineChartAdapter;", "Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;", "", "p0", "<init>", "([F)V", "", "IsEnabledMessage", "()Z", "Messages_gKt", "", "", "ColorUtilsCompanion", "(I)F", "IsEnabledMessageCompanion", "[F", "()I", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class LineChartAdapter extends ChartAdapter {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    protected float[] ColorUtilsCompanion;

    private LineChartAdapter(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "");
        this.ColorUtilsCompanion = fArr;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LineChartAdapter(float[] fArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 9;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 11;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            fArr = new float[0];
        }
        this(fArr);
    }

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int length = this.ColorUtilsCompanion.length;
        int i5 = i3 + 67;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return length;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zMessages_gKt = Messages_gKt();
        int i4 = ColorUtilsCompanion + 11;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return zMessages_gKt;
    }

    private final boolean Messages_gKt() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        for (float f : this.ColorUtilsCompanion) {
            if (f < 0.0f) {
                int i4 = FlutterError + 7;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
        }
        int i6 = ColorUtilsCompanion + 117;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public float ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        float f = this.ColorUtilsCompanion[p0];
        int i5 = i3 + 37;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public LineChartAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
