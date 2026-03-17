package br.com.xp.xpcharts.chart.bar.vertical;

import android.graphics.RectF;
import br.com.xp.xpcharts.chart.adapter.ChartAdapter;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0005\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0005\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u000e\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00178WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0018"}, d2 = {"Lbr/com/xp/xpcharts/chart/bar/vertical/BarChartAdapter;", "Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;", "", "p0", "Lbr/com/xp/xpcharts/chart/bar/vertical/BarChartItem;", "IsEnabledMessage", "(I)Lbr/com/xp/xpcharts/chart/bar/vertical/BarChartItem;", "", "ColorUtilsCompanion", "(I)F", "", "ColorUtils", "(I)Ljava/lang/String;", "", "FlutterError", "(I)Z", "()Z", "ToggleMessage", "()F", "", "Ljava/util/List;", "IsEnabledMessageCompanion", "()I", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BarChartAdapter extends ChartAdapter {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<BarChartItem> IsEnabledMessageCompanion;

    public final /* synthetic */ Object getItem(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 69;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        BarChartItem barChartItemIsEnabledMessage = IsEnabledMessage(i);
        int i5 = FlutterError + 73;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return barChartItemIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int size = this.IsEnabledMessageCompanion.size();
        int i4 = FlutterError + 91;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public final RectF ColorUtilsCompanion() {
        float fMin;
        int i = 2 % 2;
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        boolean zIsEnabledMessage = IsEnabledMessage();
        float fMin2 = Float.MAX_VALUE;
        Object obj = null;
        if (zIsEnabledMessage) {
            int i2 = ColorUtilsCompanion + 57;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                FlutterError();
                obj.hashCode();
                throw null;
            }
            fMin = FlutterError();
        } else {
            fMin = Float.MAX_VALUE;
        }
        float fMax = -3.4028235E38f;
        float fMax2 = zIsEnabledMessage ? fMin : -3.4028235E38f;
        for (int i3 = 0; i3 < iIsEnabledMessageCompanion; i3++) {
            int i4 = FlutterError + 77;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                float fIsEnabledMessageCompanion = IsEnabledMessageCompanion(i3);
                Math.min(fMin2, fIsEnabledMessageCompanion);
                Math.max(fMax, fIsEnabledMessageCompanion);
                ColorUtilsCompanion(i3);
                FlutterError(i3);
                obj.hashCode();
                throw null;
            }
            float fIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(i3);
            fMin2 = Math.min(fMin2, fIsEnabledMessageCompanion2);
            fMax = Math.max(fMax, fIsEnabledMessageCompanion2);
            float fColorUtilsCompanion = ColorUtilsCompanion(i3);
            if (!(!FlutterError(i3))) {
                int i5 = FlutterError + 27;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                fMin = Math.min(fMin, fColorUtilsCompanion);
                fMax2 = Math.max(fMax2, fColorUtilsCompanion);
            }
        }
        return FlutterError(fMin2, fMin, fMax, fMax2);
    }

    public final BarChartItem IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BarChartItem barChartItem = this.IsEnabledMessageCompanion.get(p0);
        int i4 = ColorUtilsCompanion + 77;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
        return barChartItem;
    }

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public final float ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        float fColorUtils = this.IsEnabledMessageCompanion.get(p0).ColorUtils();
        int i4 = ColorUtilsCompanion + 53;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return fColorUtils;
    }

    public final String ColorUtils(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion.get(p0).FlutterError();
        }
        this.IsEnabledMessageCompanion.get(p0).FlutterError();
        throw null;
    }

    public final boolean FlutterError(int p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = this.IsEnabledMessageCompanion.get(p0).ColorUtilsCompanion();
        int i4 = FlutterError + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
        return zColorUtilsCompanion;
    }

    public final float ToggleMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.iterator();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Iterator<T> it = this.IsEnabledMessageCompanion.iterator();
        float fMax = -3.4028235E38f;
        while (it.hasNext()) {
            fMax = Math.max(((BarChartItem) it.next()).ColorUtils(), fMax);
            int i3 = ColorUtilsCompanion + 83;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        return fMax;
    }

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 25;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 70 / 0;
        }
        return true;
    }
}
