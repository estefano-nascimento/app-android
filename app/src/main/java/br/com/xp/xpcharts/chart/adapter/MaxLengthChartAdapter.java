package br.com.xp.xpcharts.chart.adapter;

import android.graphics.RectF;
import br.com.xp.xpcharts.chart.line.LineChartAdapter;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001e\u0010\f\u001a\u0004\u0018\u00010\u00078\u0007@\u0006X\u0086\f¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006@FX\u0087\f¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\b\u001a\u00020\r8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xp/xpcharts/chart/adapter/MaxLengthChartAdapter;", "Lbr/com/xp/xpcharts/chart/line/LineChartAdapter;", "<init>", "()V", "", "IsEnabledMessage", "()Z", "", "ColorUtils", "Ljava/lang/Integer;", "WakelockPlusApiCompanion", "()Ljava/lang/Integer;", "FlutterError", "", "Ljava/lang/Float;", "IsEnabledMessageCompanion", "()F", "Landroid/graphics/RectF;", "ColorUtilsCompanion", "()Landroid/graphics/RectF;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class MaxLengthChartAdapter extends LineChartAdapter {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Integer FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public Float IsEnabledMessageCompanion;

    public MaxLengthChartAdapter() {
        super(null, 1, null);
    }

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public final float FlutterError() {
        float fFlutterError;
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Float f = this.IsEnabledMessageCompanion;
        if (f != null) {
            fFlutterError = f.floatValue();
            i = ColorUtilsCompanion + 119;
            IsEnabledMessage = i % 128;
        } else {
            fFlutterError = super.FlutterError();
            i = IsEnabledMessage + 11;
            ColorUtilsCompanion = i % 128;
        }
        int i4 = i % 2;
        int i5 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return fFlutterError;
        }
        throw null;
    }

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public RectF ColorUtilsCompanion() {
        float fCoerceAtMost;
        int i = 2 % 2;
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        boolean zIsEnabledMessage = IsEnabledMessage();
        float fCoerceAtMost2 = Float.MAX_VALUE;
        if (zIsEnabledMessage) {
            int i2 = ColorUtilsCompanion + 51;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            fCoerceAtMost = FlutterError();
            int i4 = IsEnabledMessage + 115;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            fCoerceAtMost = Float.MAX_VALUE;
        }
        float fIntValue = -3.4028235E38f;
        float fCoerceAtLeast = zIsEnabledMessage ? fCoerceAtMost : -3.4028235E38f;
        int i6 = 0;
        while (i6 < iIsEnabledMessageCompanion) {
            float fIsEnabledMessageCompanion = IsEnabledMessageCompanion(i6);
            fCoerceAtMost2 = RangesKt.coerceAtMost(fCoerceAtMost2, fIsEnabledMessageCompanion);
            fIntValue = RangesKt.coerceAtLeast(fIntValue, fIsEnabledMessageCompanion);
            float fColorUtilsCompanion = ColorUtilsCompanion(i6);
            fCoerceAtMost = RangesKt.coerceAtMost(fCoerceAtMost, fColorUtilsCompanion);
            fCoerceAtLeast = RangesKt.coerceAtLeast(fCoerceAtLeast, fColorUtilsCompanion);
            i6++;
            int i7 = ColorUtilsCompanion + 119;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        Integer num = this.FlutterError;
        if (num != null) {
            int i9 = IsEnabledMessage + 53;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                num.intValue();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            fIntValue = num.intValue();
        }
        return FlutterError(fCoerceAtMost2, fCoerceAtMost, fIntValue, fCoerceAtLeast);
    }

    @Override // br.com.xp.xpcharts.chart.line.LineChartAdapter, br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this.IsEnabledMessageCompanion == null || !super.IsEnabledMessage()) {
            return false;
        }
        int i3 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    public final Integer WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
