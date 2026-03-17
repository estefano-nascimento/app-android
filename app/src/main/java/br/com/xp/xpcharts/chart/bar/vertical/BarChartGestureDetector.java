package br.com.xp.xpcharts.chart.bar.vertical;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class BarChartGestureDetector implements View.OnTouchListener {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    private final Runnable ColorUtils = new Runnable() { // from class: br.com.xp.xpcharts.chart.bar.vertical.BarChartGestureDetector.1
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // java.lang.Runnable
        public void run() {
            int i = 2 % 2;
            int i2 = FlutterError + 69;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            ScrubListener scrubListenerFlutterError = BarChartGestureDetector.FlutterError(BarChartGestureDetector.this);
            float fIsEnabledMessage = BarChartGestureDetector.IsEnabledMessage(BarChartGestureDetector.this);
            BarChartGestureDetector.ColorUtils(BarChartGestureDetector.this);
            scrubListenerFlutterError.IsEnabledMessage(fIsEnabledMessage);
            int i4 = ColorUtilsCompanion + 83;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    };
    private final Handler ColorUtilsCompanion;
    private boolean FlutterError;
    private float IsEnabledMessage;
    private float IsEnabledMessageCompanion;
    private final ScrubListener ToggleMessageCompanion;
    private final float WakelockPlusApi;

    interface ScrubListener {
        void FlutterError(float f);

        void IsEnabledMessage(float f);
    }

    BarChartGestureDetector(ScrubListener scrubListener, Handler handler, float f) {
        this.ToggleMessageCompanion = scrubListener;
        this.ColorUtilsCompanion = handler;
        this.WakelockPlusApi = f;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 39;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        if (!this.FlutterError) {
            int i5 = i2 + 115;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        float x2 = motionEvent.getX();
        float y = motionEvent.getY();
        float eventTime = motionEvent.getEventTime() - motionEvent.getDownTime();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.IsEnabledMessageCompanion = x2;
            this.IsEnabledMessage = y;
            this.ColorUtilsCompanion.postDelayed(this.ColorUtils, 300L);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (eventTime < 300.0f) {
                    float f = this.IsEnabledMessageCompanion;
                    float f2 = this.IsEnabledMessage;
                    float f3 = this.WakelockPlusApi;
                    if (x2 - f < f3) {
                        int i7 = Messages_gKt + 69;
                        ToggleMessage = i7 % 128;
                        if (i7 % 2 == 0) {
                        }
                    }
                    this.ColorUtilsCompanion.removeCallbacks(this.ColorUtils);
                    int i8 = ToggleMessage + 33;
                    Messages_gKt = i8 % 128;
                    if (i8 % 2 != 0) {
                        return false;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                this.ColorUtilsCompanion.removeCallbacks(this.ColorUtils);
                this.ToggleMessageCompanion.IsEnabledMessage(x2);
                return true;
            }
            if (actionMasked != 3) {
                return false;
            }
        } else if (eventTime <= 300.0f) {
            int i9 = Messages_gKt + 87;
            ToggleMessage = i9 % 128;
            int i10 = i9 % 2;
            this.ColorUtilsCompanion.removeCallbacks(this.ColorUtils);
            this.ToggleMessageCompanion.FlutterError(x2);
        }
        this.ColorUtilsCompanion.removeCallbacks(this.ColorUtils);
        return true;
    }

    public final void ColorUtilsCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 1;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        this.FlutterError = z;
        int i5 = i2 + 117;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    static /* synthetic */ ScrubListener FlutterError(BarChartGestureDetector barChartGestureDetector) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        ScrubListener scrubListener = barChartGestureDetector.ToggleMessageCompanion;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 35;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return scrubListener;
    }

    static /* bridge */ /* synthetic */ float ColorUtils(BarChartGestureDetector barChartGestureDetector) {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 55;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        float f = barChartGestureDetector.IsEnabledMessage;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 103;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 96 / 0;
        }
        return f;
    }

    static /* bridge */ /* synthetic */ float IsEnabledMessage(BarChartGestureDetector barChartGestureDetector) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        float f = barChartGestureDetector.IsEnabledMessageCompanion;
        if (i3 == 0) {
            return f;
        }
        throw null;
    }
}
