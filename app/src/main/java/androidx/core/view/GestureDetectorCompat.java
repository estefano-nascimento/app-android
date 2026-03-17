package androidx.core.view;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class GestureDetectorCompat {
    private final GestureDetector ColorUtilsCompanion;

    public GestureDetectorCompat(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    public GestureDetectorCompat(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        this.ColorUtilsCompanion = new GestureDetector(context, onGestureListener, handler);
    }

    public final boolean FlutterError(MotionEvent motionEvent) {
        return this.ColorUtilsCompanion.onTouchEvent(motionEvent);
    }
}
