package androidx.core.view;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class MotionEventCompat {
    @Deprecated
    public static int IsEnabledMessage(MotionEvent motionEvent) {
        return motionEvent.getActionMasked();
    }

    @Deprecated
    public static int ColorUtilsCompanion(MotionEvent motionEvent) {
        return motionEvent.getActionIndex();
    }

    @Deprecated
    public static int ColorUtilsCompanion(MotionEvent motionEvent, int i) {
        return motionEvent.findPointerIndex(i);
    }

    @Deprecated
    public static int ColorUtils(MotionEvent motionEvent, int i) {
        return motionEvent.getPointerId(i);
    }

    @Deprecated
    public static float IsEnabledMessageCompanion(MotionEvent motionEvent, int i) {
        return motionEvent.getX(i);
    }

    @Deprecated
    public static float FlutterError(MotionEvent motionEvent, int i) {
        return motionEvent.getY(i);
    }

    public static boolean IsEnabledMessage(MotionEvent motionEvent, int i) {
        return (motionEvent.getSource() & i) == i;
    }

    private MotionEventCompat() {
    }
}
