package br.com.xp.components.chart.bar;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class GestureDetector implements View.OnTouchListener {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private float ColorUtils;
    private final Handler ColorUtilsCompanion;
    private boolean FlutterError;
    private float IsEnabledMessage;
    private final Runnable IsEnabledMessageCompanion = new Runnable() { // from class: br.com.xp.components.chart.bar.GestureDetector.1
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        @Override // java.lang.Runnable
        public void run() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 117;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ScrubListener scrubListenerColorUtils = GestureDetector.ColorUtils(GestureDetector.this);
            float fIsEnabledMessage = GestureDetector.IsEnabledMessage(GestureDetector.this);
            GestureDetector.ColorUtilsCompanion(GestureDetector.this);
            scrubListenerColorUtils.IsEnabledMessageCompanion(fIsEnabledMessage);
            int i4 = IsEnabledMessage + 15;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    };
    private final ScrubListener WakelockPlusApi;
    private final float WakelockPlusApiCompanion;

    /* JADX INFO: loaded from: classes2.dex */
    interface ScrubListener {
        void IsEnabledMessage(float f);

        void IsEnabledMessageCompanion();

        void IsEnabledMessageCompanion(float f);
    }

    GestureDetector(ScrubListener scrubListener, Handler handler, float f) {
        this.WakelockPlusApi = scrubListener;
        this.ColorUtilsCompanion = handler;
        this.WakelockPlusApiCompanion = f;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i = 2 % 2;
        if (!this.FlutterError) {
            return false;
        }
        float x2 = motionEvent.getX();
        float y = motionEvent.getY();
        float eventTime = motionEvent.getEventTime() - motionEvent.getDownTime();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.ColorUtils = x2;
            this.IsEnabledMessage = y;
            this.ColorUtilsCompanion.postDelayed(this.IsEnabledMessageCompanion, 300L);
            return true;
        }
        if (actionMasked != 1) {
            int i2 = ToggleMessage + 69;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0 ? actionMasked == 2 : actionMasked == 3) {
                if (eventTime >= 300.0f) {
                    this.ColorUtilsCompanion.removeCallbacks(this.IsEnabledMessageCompanion);
                    this.WakelockPlusApi.IsEnabledMessageCompanion(x2);
                } else {
                    float f = this.ColorUtils;
                    float f2 = this.IsEnabledMessage;
                    float f3 = this.WakelockPlusApiCompanion;
                    if (x2 - f >= f3 || y - f2 >= f3) {
                        this.ColorUtilsCompanion.removeCallbacks(this.IsEnabledMessageCompanion);
                        return false;
                    }
                }
                return true;
            }
            if (actionMasked != 3) {
                return false;
            }
        } else {
            if (eventTime <= 300.0f) {
                this.ColorUtilsCompanion.removeCallbacks(this.IsEnabledMessageCompanion);
                this.WakelockPlusApi.IsEnabledMessage(x2);
            }
            this.WakelockPlusApi.IsEnabledMessageCompanion();
            int i3 = ToggleMessageCompanion + 121;
            ToggleMessage = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 3 % 5;
            }
        }
        this.ColorUtilsCompanion.removeCallbacks(this.IsEnabledMessageCompanion);
        return true;
    }

    public final void IsEnabledMessageCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = z;
        if (i3 != 0) {
            int i4 = 95 / 0;
        }
    }

    static /* bridge */ /* synthetic */ ScrubListener ColorUtils(GestureDetector gestureDetector) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        ScrubListener scrubListener = gestureDetector.WakelockPlusApi;
        int i5 = i3 + 19;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return scrubListener;
    }

    static /* bridge */ /* synthetic */ float ColorUtilsCompanion(GestureDetector gestureDetector) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        float f = gestureDetector.IsEnabledMessage;
        int i5 = i3 + 43;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    static /* synthetic */ float IsEnabledMessage(GestureDetector gestureDetector) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 17;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        float f = gestureDetector.ColorUtils;
        int i5 = i2 + 17;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
