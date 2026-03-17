package br.com.xpinc.stock.widget.xpviewcomponents.chart.adapter;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SimpleChartAdapter {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final DataSetObservable ColorUtils = new DataSetObservable();

    public abstract float IsEnabledMessage(int i);

    public abstract int IsEnabledMessageCompanion();

    public RectF IsEnabledMessage() {
        float fMin;
        int i = 2 % 2;
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        boolean zI_ = I_();
        float fMin2 = Float.MAX_VALUE;
        if (zI_) {
            int i2 = IsEnabledMessageCompanion + 109;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            fMin = H_();
        } else {
            fMin = Float.MAX_VALUE;
        }
        float fMax = -3.4028235E38f;
        float fMax2 = zI_ ? fMin : -3.4028235E38f;
        int i4 = 0;
        while (i4 < iIsEnabledMessageCompanion) {
            int i5 = IsEnabledMessageCompanion + 25;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                float fColorUtils = ColorUtils(i4);
                fMin2 = Math.min(fMin2, fColorUtils);
                fMax = Math.max(fMax, fColorUtils);
                float fIsEnabledMessage = IsEnabledMessage(i4);
                fMin = Math.min(fMin, fIsEnabledMessage);
                fMax2 = Math.max(fMax2, fIsEnabledMessage);
                i4 += 78;
            } else {
                float fColorUtils2 = ColorUtils(i4);
                fMin2 = Math.min(fMin2, fColorUtils2);
                fMax = Math.max(fMax, fColorUtils2);
                float fIsEnabledMessage2 = IsEnabledMessage(i4);
                fMin = Math.min(fMin, fIsEnabledMessage2);
                fMax2 = Math.max(fMax2, fIsEnabledMessage2);
                i4++;
            }
        }
        return ColorUtilsCompanion(fMin2, fMin, fMax, fMax2);
    }

    protected static RectF ColorUtilsCompanion(float f, float f2, float f3, float f4) {
        int i = 2 % 2;
        RectF rectF = new RectF(f, f2, f3, f4);
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rectF;
    }

    public final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.notifyChanged();
        int i4 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtils(DataSetObserver dataSetObserver) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.registerObserver(dataSetObserver);
            return;
        }
        this.ColorUtils.registerObserver(dataSetObserver);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessageCompanion(DataSetObserver dataSetObserver) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.unregisterObserver(dataSetObserver);
        } else {
            this.ColorUtils.unregisterObserver(dataSetObserver);
            int i3 = 23 / 0;
        }
    }

    public boolean I_() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 117;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public static float ColorUtils(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 85;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        float f = i;
        int i6 = i4 + 113;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return f;
        }
        throw null;
    }

    public float H_() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return 0.0f;
    }
}
