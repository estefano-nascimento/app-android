package br.com.xpinc.stock.widget.xpviewcomponents.chart.candle;

import android.graphics.RectF;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.MaxLengthChartAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u0005\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\t\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\t\u0010\u0011R4\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0006@GX\u0086\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\"\u0004\b\u0014\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/CandleChartAdapter;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/adapter/MaxLengthChartAdapter;", "<init>", "()V", "", "IsEnabledMessageCompanion", "()I", "p0", "", "IsEnabledMessage", "(I)F", "FlutterError", "ColorUtilsCompanion", "", "WakelockPlusApiCompanion", "(I)Z", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", "", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/candle/Candle;", "ColorUtils", "Ljava/util/List;", "(Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CandleChartAdapter extends MaxLengthChartAdapter {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private List<Candle> ColorUtils;

    public final void ColorUtils(List<Candle> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils = list;
            WakelockPlusApiCompanion();
        } else {
            this.ColorUtils = list;
            WakelockPlusApiCompanion();
            int i3 = 5 / 0;
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartAdapter, br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    public final int IsEnabledMessageCompanion() {
        int size;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<Candle> list = this.ColorUtils;
        if (list != null) {
            size = list.size();
        } else {
            int i5 = i2 + 43;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            size = 0;
        }
        int i7 = IsEnabledMessageCompanion + 27;
        FlutterError = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 19 / 0;
        }
        return size;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartAdapter, br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    public final float IsEnabledMessage(int p0) {
        Candle candle;
        int i = 2 % 2;
        List<Candle> list = this.ColorUtils;
        if (list == null || (candle = list.get(p0)) == null) {
            return 0.0f;
        }
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        float fFlutterError = candle.FlutterError();
        int i4 = FlutterError + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fFlutterError;
    }

    public final float IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 83;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        List<Candle> list = this.ColorUtils;
        if (list != null) {
            int i4 = i2 + 49;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Candle candle = list.get(p0);
            if (candle != null) {
                int i6 = IsEnabledMessageCompanion + 31;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return candle.IsEnabledMessage();
            }
        }
        return 0.0f;
    }

    public final float FlutterError(int p0) {
        Candle candle;
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<Candle> list = this.ColorUtils;
        if (list == null || (candle = list.get(p0)) == null) {
            return 0.0f;
        }
        float fColorUtilsCompanion = candle.ColorUtilsCompanion();
        int i4 = FlutterError + 65;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float ColorUtilsCompanion(int r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAdapter.FlutterError
            int r2 = r1 + 43
            int r3 = r2 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAdapter.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            java.util.List<br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle> r2 = r4.ColorUtils
            if (r2 == 0) goto L37
            int r1 = r1 + 51
            int r3 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAdapter.IsEnabledMessageCompanion = r3
            int r1 = r1 % r0
            java.lang.Object r5 = r2.get(r5)
            br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle r5 = (br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.Candle) r5
            if (r5 == 0) goto L37
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAdapter.IsEnabledMessageCompanion
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAdapter.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L2f
            float r5 = r5.IsEnabledMessageCompanion()
            goto L38
        L2f:
            r5.IsEnabledMessageCompanion()
            r5 = 0
            r5.hashCode()
            throw r5
        L37:
            r5 = 0
        L38:
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAdapter.IsEnabledMessageCompanion
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAdapter.FlutterError = r2
            int r1 = r1 % r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.chart.candle.CandleChartAdapter.ColorUtilsCompanion(int):float");
    }

    public final boolean WakelockPlusApiCompanion(int p0) {
        Candle candle;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        List<Candle> list = this.ColorUtils;
        if (list != null && (candle = list.get(p0)) != null) {
            return candle.ColorUtils();
        }
        int i4 = IsEnabledMessageCompanion + 111;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.MaxLengthChartAdapter, br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter.SimpleChartAdapter
    public final RectF IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        float fIntValue = -3.4028235E38f;
        float fMin = Float.MAX_VALUE;
        float fMax = -3.4028235E38f;
        float fMin2 = Float.MAX_VALUE;
        for (int i4 = 0; i4 < iIsEnabledMessageCompanion; i4++) {
            int i5 = IsEnabledMessageCompanion + 97;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            float fColorUtils = ColorUtils(i4);
            fMin = Math.min(fMin, fColorUtils);
            fIntValue = Math.max(fIntValue, fColorUtils);
            fMin2 = Math.min(fMin2, IsEnabledMessageCompanion(i4));
            fMax = Math.max(fMax, IsEnabledMessage(i4));
        }
        Integer numColorUtilsCompanion = ColorUtilsCompanion();
        if (numColorUtilsCompanion != null) {
            fIntValue = numColorUtilsCompanion.intValue();
            int i7 = FlutterError + 29;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        RectF rectFColorUtilsCompanion = ColorUtilsCompanion(fMin, fMin2, fIntValue, fMax);
        Intrinsics.checkNotNullExpressionValue(rectFColorUtilsCompanion, "");
        return rectFColorUtilsCompanion;
    }
}
