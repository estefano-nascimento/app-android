package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ShowableListMenu;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ForwardingListener implements View.OnTouchListener, View.OnAttachStateChangeListener {
    private boolean ColorUtils;
    private final int ColorUtilsCompanion;
    private int FlutterError;
    private final float IsEnabledMessage;
    private Runnable IsEnabledMessageCompanion;
    private final int Messages_gKt;
    private Runnable ToggleMessageCompanion;
    final View WakelockPlusApi;
    private final int[] WakelockPlusApiCompanion = new int[2];

    public abstract ShowableListMenu IsEnabledMessageCompanion();

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    public ForwardingListener(View view) {
        this.WakelockPlusApi = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.IsEnabledMessage = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.Messages_gKt = tapTimeout;
        this.ColorUtilsCompanion = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2 = this.ColorUtils;
        if (z2) {
            z = IsEnabledMessageCompanion(motionEvent) || !IsEnabledMessage();
        } else {
            z = IsEnabledMessage(motionEvent) && FlutterError();
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.WakelockPlusApi.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.ColorUtils = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.ColorUtils = false;
        this.FlutterError = -1;
        Runnable runnable = this.IsEnabledMessageCompanion;
        if (runnable != null) {
            this.WakelockPlusApi.removeCallbacks(runnable);
        }
    }

    protected boolean FlutterError() {
        ShowableListMenu showableListMenuIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (showableListMenuIsEnabledMessageCompanion == null || showableListMenuIsEnabledMessageCompanion.FlutterError()) {
            return true;
        }
        showableListMenuIsEnabledMessageCompanion.g_();
        return true;
    }

    protected boolean IsEnabledMessage() {
        ShowableListMenu showableListMenuIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (showableListMenuIsEnabledMessageCompanion == null || !showableListMenuIsEnabledMessageCompanion.FlutterError()) {
            return true;
        }
        showableListMenuIsEnabledMessageCompanion.ColorUtils();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean IsEnabledMessage(android.view.MotionEvent r6) {
        /*
            r5 = this;
            android.view.View r0 = r5.WakelockPlusApi
            boolean r1 = r0.isEnabled()
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r6.getActionMasked()
            if (r1 == 0) goto L41
            r3 = 1
            if (r1 == r3) goto L3d
            r4 = 2
            if (r1 == r4) goto L1a
            r6 = 3
            if (r1 == r6) goto L3d
            goto L6d
        L1a:
            int r1 = r5.FlutterError
            int r1 = r6.findPointerIndex(r1)
            if (r1 < 0) goto L6d
            float r4 = r6.getX(r1)
            float r6 = r6.getY(r1)
            float r1 = r5.IsEnabledMessage
            boolean r6 = IsEnabledMessageCompanion(r0, r4, r6, r1)
            if (r6 != 0) goto L6d
            r5.ColorUtilsCompanion()
            android.view.ViewParent r6 = r0.getParent()
            r6.requestDisallowInterceptTouchEvent(r3)
            return r3
        L3d:
            r5.ColorUtilsCompanion()
            goto L6d
        L41:
            int r6 = r6.getPointerId(r2)
            r5.FlutterError = r6
            java.lang.Runnable r6 = r5.IsEnabledMessageCompanion
            if (r6 != 0) goto L52
            androidx.appcompat.widget.ForwardingListener$DisallowIntercept r6 = new androidx.appcompat.widget.ForwardingListener$DisallowIntercept
            r6.<init>()
            r5.IsEnabledMessageCompanion = r6
        L52:
            java.lang.Runnable r6 = r5.IsEnabledMessageCompanion
            int r1 = r5.Messages_gKt
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
            java.lang.Runnable r6 = r5.ToggleMessageCompanion
            if (r6 != 0) goto L65
            androidx.appcompat.widget.ForwardingListener$TriggerLongPress r6 = new androidx.appcompat.widget.ForwardingListener$TriggerLongPress
            r6.<init>()
            r5.ToggleMessageCompanion = r6
        L65:
            java.lang.Runnable r6 = r5.ToggleMessageCompanion
            int r1 = r5.ColorUtilsCompanion
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ForwardingListener.IsEnabledMessage(android.view.MotionEvent):boolean");
    }

    private void ColorUtilsCompanion() {
        Runnable runnable = this.ToggleMessageCompanion;
        if (runnable != null) {
            this.WakelockPlusApi.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.IsEnabledMessageCompanion;
        if (runnable2 != null) {
            this.WakelockPlusApi.removeCallbacks(runnable2);
        }
    }

    void ColorUtils() {
        ColorUtilsCompanion();
        View view = this.WakelockPlusApi;
        if (view.isEnabled() && !view.isLongClickable() && FlutterError()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.ColorUtils = true;
        }
    }

    private boolean IsEnabledMessageCompanion(MotionEvent motionEvent) {
        DropDownListView dropDownListView;
        View view = this.WakelockPlusApi;
        ShowableListMenu showableListMenuIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (showableListMenuIsEnabledMessageCompanion == null || !showableListMenuIsEnabledMessageCompanion.FlutterError() || (dropDownListView = (DropDownListView) showableListMenuIsEnabledMessageCompanion.f_()) == null || !dropDownListView.isShown()) {
            return false;
        }
        MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        ColorUtils(view, motionEventObtainNoHistory);
        IsEnabledMessageCompanion(dropDownListView, motionEventObtainNoHistory);
        boolean zColorUtilsCompanion = dropDownListView.ColorUtilsCompanion(motionEventObtainNoHistory, this.FlutterError);
        motionEventObtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return zColorUtilsCompanion && (actionMasked != 1 && actionMasked != 3);
    }

    private static boolean IsEnabledMessageCompanion(View view, float f, float f2, float f3) {
        float f4 = -f3;
        return f >= f4 && f2 >= f4 && f < ((float) (view.getRight() - view.getLeft())) + f3 && f2 < ((float) (view.getBottom() - view.getTop())) + f3;
    }

    private boolean IsEnabledMessageCompanion(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.WakelockPlusApiCompanion);
        motionEvent.offsetLocation(-r0[0], -r0[1]);
        return true;
    }

    private boolean ColorUtils(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.WakelockPlusApiCompanion);
        motionEvent.offsetLocation(r0[0], r0[1]);
        return true;
    }

    class DisallowIntercept implements Runnable {
        DisallowIntercept() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = ForwardingListener.this.WakelockPlusApi.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    class TriggerLongPress implements Runnable {
        TriggerLongPress() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ForwardingListener.this.ColorUtils();
        }
    }
}
