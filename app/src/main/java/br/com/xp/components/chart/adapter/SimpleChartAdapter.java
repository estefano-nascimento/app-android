package br.com.xp.components.chart.adapter;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public abstract class SimpleChartAdapter {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final DataSetObservable IsEnabledMessageCompanion = new DataSetObservable();

    public abstract int ColorUtilsCompanion();

    public abstract float IsEnabledMessage(int i);

    public RectF ColorUtils() {
        float fMin;
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtilsCompanion = ColorUtilsCompanion();
            boolean zFlutterError = FlutterError();
            float fMin2 = Float.MAX_VALUE;
            if (!(!zFlutterError)) {
                int i3 = ColorUtilsCompanion + 13;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                fMin = IsEnabledMessageCompanion();
                int i5 = FlutterError + 59;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            } else {
                fMin = Float.MAX_VALUE;
            }
            float fMax = -3.4028235E38f;
            float fMax2 = zFlutterError ^ true ? -3.4028235E38f : fMin;
            int i7 = FlutterError + 37;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            for (int i9 = 0; i9 < iColorUtilsCompanion; i9++) {
                float fColorUtils = ColorUtils(i9);
                fMin2 = Math.min(fMin2, fColorUtils);
                fMax = Math.max(fMax, fColorUtils);
                float fIsEnabledMessage = IsEnabledMessage(i9);
                fMin = Math.min(fMin, fIsEnabledMessage);
                fMax2 = Math.max(fMax2, fIsEnabledMessage);
            }
            return IsEnabledMessage(fMin2, fMin, fMax, fMax2);
        }
        ColorUtilsCompanion();
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    protected static RectF IsEnabledMessage(float f, float f2, float f3, float f4) {
        int i = 2 % 2;
        RectF rectF = new RectF(f, f2, f3, f4);
        int i2 = FlutterError + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 29 / 0;
        }
        return rectF;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.notifyChanged();
            throw null;
        }
        this.IsEnabledMessageCompanion.notifyChanged();
        int i3 = FlutterError + 55;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void FlutterError(DataSetObserver dataSetObserver) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.registerObserver(dataSetObserver);
        } else {
            this.IsEnabledMessageCompanion.registerObserver(dataSetObserver);
            int i3 = 51 / 0;
        }
    }

    public final void ColorUtils(DataSetObserver dataSetObserver) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.unregisterObserver(dataSetObserver);
        int i4 = ColorUtilsCompanion + 27;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public boolean FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 107;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public static float ColorUtils(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 9;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 == 0) {
            throw null;
        }
        float f = i;
        int i5 = i4 + 81;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return f;
        }
        throw null;
    }

    public float IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        return i2 % 2 == 0 ? 1.0f : 0.0f;
    }
}
