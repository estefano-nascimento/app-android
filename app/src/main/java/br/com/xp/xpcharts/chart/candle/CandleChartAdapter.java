package br.com.xp.xpcharts.chart.candle;

import android.graphics.RectF;
import br.com.xp.xpcharts.chart.adapter.MaxLengthChartAdapter;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eR4\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006@GX\u0086\u000e¢\u0006\f\n\u0004\b\u0007\u0010\u0011\"\u0004\b\t\u0010\u0012R\u0014\u0010\n\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0013\u001a\u00020\u00158WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0016"}, d2 = {"Lbr/com/xp/xpcharts/chart/candle/CandleChartAdapter;", "Lbr/com/xp/xpcharts/chart/adapter/MaxLengthChartAdapter;", "<init>", "()V", "", "p0", "", "ColorUtilsCompanion", "(I)F", "IsEnabledMessage", "ColorUtils", "FlutterError", "", "Messages_gKt", "(I)Z", "", "Lbr/com/xp/xpcharts/chart/candle/Candle;", "Ljava/util/List;", "(Ljava/util/List;)V", "IsEnabledMessageCompanion", "()I", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CandleChartAdapter extends MaxLengthChartAdapter {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private List<Candle> FlutterError;

    public final void IsEnabledMessage(List<Candle> list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError = list;
            ColorUtils();
        } else {
            this.FlutterError = list;
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // br.com.xp.xpcharts.chart.line.LineChartAdapter, br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        List<Candle> list = this.FlutterError;
        if (list == null) {
            return 0;
        }
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int size = list.size();
        int i4 = IsEnabledMessage + 3;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return size;
        }
        int i5 = 2 % 4;
        return size;
    }

    @Override // br.com.xp.xpcharts.chart.adapter.MaxLengthChartAdapter, br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public final RectF ColorUtilsCompanion() {
        int iIsEnabledMessageCompanion;
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 7;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            iIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            i = 1;
        } else {
            iIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            i = 0;
        }
        int i4 = IsEnabledMessage + 5;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 2;
        }
        float fIntValue = -3.4028235E38f;
        float fMin = Float.MAX_VALUE;
        float fMin2 = Float.MAX_VALUE;
        float fMax = -3.4028235E38f;
        while (i < iIsEnabledMessageCompanion) {
            float fIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            fMin = Math.min(fMin, fIsEnabledMessageCompanion);
            fIntValue = Math.max(fIntValue, fIsEnabledMessageCompanion);
            fMin2 = Math.min(fMin2, IsEnabledMessage(i));
            fMax = Math.max(fMax, ColorUtilsCompanion(i));
            i++;
        }
        Integer numWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        if (numWakelockPlusApiCompanion != null) {
            int i6 = IsEnabledMessage + 107;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                numWakelockPlusApiCompanion.intValue();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            fIntValue = numWakelockPlusApiCompanion.intValue();
        }
        RectF rectFFlutterError = FlutterError(fMin, fMin2, fIntValue, fMax);
        int i7 = ColorUtils + 73;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return rectFFlutterError;
    }

    @Override // br.com.xp.xpcharts.chart.line.LineChartAdapter, br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public final float ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<Candle> list = this.FlutterError;
        if (list != null) {
            int i5 = i3 + 11;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            Candle candle = list.get(p0);
            if (candle != null) {
                float fIsEnabledMessageCompanion = candle.IsEnabledMessageCompanion();
                int i7 = ColorUtils + 55;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                return fIsEnabledMessageCompanion;
            }
        }
        return 0.0f;
    }

    public final float IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<Candle> list = this.FlutterError;
        if (list != null) {
            int i4 = i3 + 11;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            Candle candle = list.get(p0);
            if (candle != null) {
                int i6 = ColorUtils + 11;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                float fColorUtilsCompanion = candle.ColorUtilsCompanion();
                if (i7 != 0) {
                    return fColorUtilsCompanion;
                }
                int i8 = 67 / 0;
                return fColorUtilsCompanion;
            }
        }
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[PHI: r1
      0x001b: PHI (r1v5 java.util.List<br.com.xp.xpcharts.chart.candle.Candle>) = 
      (r1v4 java.util.List<br.com.xp.xpcharts.chart.candle.Candle>)
      (r1v9 java.util.List<br.com.xp.xpcharts.chart.candle.Candle>)
     binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float ColorUtils(int r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.xpcharts.chart.candle.CandleChartAdapter.IsEnabledMessage
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xp.xpcharts.chart.candle.CandleChartAdapter.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            java.util.List<br.com.xp.xpcharts.chart.candle.Candle> r1 = r4.FlutterError
            r3 = 98
            int r3 = r3 / 0
            if (r1 == 0) goto L3f
            goto L1b
        L17:
            java.util.List<br.com.xp.xpcharts.chart.candle.Candle> r1 = r4.FlutterError
            if (r1 == 0) goto L3f
        L1b:
            int r2 = r2 + 11
            int r3 = r2 % 128
            br.com.xp.xpcharts.chart.candle.CandleChartAdapter.IsEnabledMessage = r3
            int r2 = r2 % r0
            java.lang.Object r5 = r1.get(r5)
            br.com.xp.xpcharts.chart.candle.Candle r5 = (br.com.xp.xpcharts.chart.candle.Candle) r5
            if (r2 == 0) goto L3a
            if (r5 == 0) goto L3f
            float r5 = r5.ColorUtils()
            int r1 = br.com.xp.xpcharts.chart.candle.CandleChartAdapter.ColorUtils
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xp.xpcharts.chart.candle.CandleChartAdapter.IsEnabledMessage = r2
            int r1 = r1 % r0
            goto L40
        L3a:
            r5 = 0
            r5.hashCode()
            throw r5
        L3f:
            r5 = 0
        L40:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.candle.CandleChartAdapter.ColorUtils(int):float");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float FlutterError(int r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.xpcharts.chart.candle.CandleChartAdapter.IsEnabledMessage
            int r1 = r1 + 81
            int r2 = r1 % 128
            br.com.xp.xpcharts.chart.candle.CandleChartAdapter.ColorUtils = r2
            int r1 = r1 % r0
            java.util.List<br.com.xp.xpcharts.chart.candle.Candle> r1 = r4.FlutterError
            if (r1 == 0) goto L24
            int r2 = r2 + 47
            int r3 = r2 % 128
            br.com.xp.xpcharts.chart.candle.CandleChartAdapter.IsEnabledMessage = r3
            int r2 = r2 % r0
            java.lang.Object r5 = r1.get(r5)
            br.com.xp.xpcharts.chart.candle.Candle r5 = (br.com.xp.xpcharts.chart.candle.Candle) r5
            if (r5 == 0) goto L24
            float r5 = r5.IsEnabledMessage()
            goto L25
        L24:
            r5 = 0
        L25:
            int r1 = br.com.xp.xpcharts.chart.candle.CandleChartAdapter.ColorUtils
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xp.xpcharts.chart.candle.CandleChartAdapter.IsEnabledMessage = r2
            int r1 = r1 % r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.xpcharts.chart.candle.CandleChartAdapter.FlutterError(int):float");
    }

    public final boolean Messages_gKt(int p0) {
        int i = 2 % 2;
        List<Candle> list = this.FlutterError;
        if (list != null) {
            int i2 = ColorUtils + 47;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Candle candle = list.get(p0);
            if (i3 == 0) {
                throw null;
            }
            if (candle != null) {
                boolean zFlutterError = candle.FlutterError();
                int i4 = IsEnabledMessage + 107;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return zFlutterError;
            }
        }
        int i6 = IsEnabledMessage + 71;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }
}
