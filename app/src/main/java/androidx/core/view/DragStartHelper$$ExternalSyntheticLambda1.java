package androidx.core.view;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class DragStartHelper$$ExternalSyntheticLambda1 implements View.OnTouchListener {
    public final /* synthetic */ DragStartHelper IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
        /*
            r6 = this;
            androidx.core.view.DragStartHelper r7 = r6.IsEnabledMessageCompanion
            float r0 = r8.getX()
            int r0 = (int) r0
            float r1 = r8.getY()
            int r1 = (int) r1
            int r2 = r8.getAction()
            r3 = 0
            if (r2 == 0) goto L48
            r4 = 1
            if (r2 == r4) goto L45
            r5 = 2
            if (r2 == r5) goto L1d
            r8 = 3
            if (r2 == r8) goto L45
            goto L4c
        L1d:
            r2 = 8194(0x2002, float:1.1482E-41)
            boolean r2 = androidx.core.view.MotionEventCompat.IsEnabledMessage(r8, r2)
            if (r2 == 0) goto L4c
            int r8 = r8.getButtonState()
            r8 = r8 & r4
            if (r8 == 0) goto L4c
            boolean r8 = r7.FlutterError
            if (r8 != 0) goto L4c
            int r8 = r7.ColorUtilsCompanion
            if (r8 != r0) goto L38
            int r8 = r7.IsEnabledMessage
            if (r8 == r1) goto L4c
        L38:
            r7.ColorUtilsCompanion = r0
            r7.IsEnabledMessage = r1
            androidx.core.view.DragStartHelper$OnDragStartListener r8 = r7.ColorUtils
            boolean r8 = r8.IsEnabledMessageCompanion()
            r7.FlutterError = r8
            return r8
        L45:
            r7.FlutterError = r3
            goto L4c
        L48:
            r7.ColorUtilsCompanion = r0
            r7.IsEnabledMessage = r1
        L4c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.DragStartHelper$$ExternalSyntheticLambda1.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
