package androidx.media3.exoplayer.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.media3.exoplayer.video.spherical.OrientationListener;

/* JADX INFO: loaded from: classes6.dex */
final class TouchTracker extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, OrientationListener.Listener {
    private final Listener ColorUtilsCompanion;
    private final GestureDetector IsEnabledMessageCompanion;
    private final PointF ColorUtils = new PointF();
    private final PointF FlutterError = new PointF();
    private final float IsEnabledMessage = 25.0f;
    private volatile float WakelockPlusApiCompanion = 3.1415927f;

    public interface Listener {
        void ColorUtils(PointF pointF);

        boolean IsEnabledMessage();
    }

    public TouchTracker(Context context, Listener listener) {
        this.ColorUtilsCompanion = listener;
        this.IsEnabledMessageCompanion = new GestureDetector(context, this);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.IsEnabledMessageCompanion.onTouchEvent(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.ColorUtils.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x2 = (motionEvent2.getX() - this.ColorUtils.x) / this.IsEnabledMessage;
        float y = (motionEvent2.getY() - this.ColorUtils.y) / this.IsEnabledMessage;
        this.ColorUtils.set(motionEvent2.getX(), motionEvent2.getY());
        double d = this.WakelockPlusApiCompanion;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        this.FlutterError.x -= (fCos * x2) - (fSin * y);
        this.FlutterError.y += (fSin * x2) + (fCos * y);
        PointF pointF = this.FlutterError;
        pointF.y = Math.max(-45.0f, Math.min(45.0f, pointF.y));
        this.ColorUtilsCompanion.ColorUtils(this.FlutterError);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.ColorUtilsCompanion.IsEnabledMessage();
    }

    @Override // androidx.media3.exoplayer.video.spherical.OrientationListener.Listener
    public final void FlutterError(float[] fArr, float f) {
        this.WakelockPlusApiCompanion = -f;
    }
}
