package br.com.oiti.certiface.data.util;

import android.hardware.camera2.CameraCharacteristics;
import android.view.OrientationEventListener;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/oiti/certiface/data/util/OrientationLiveData$listener$1;", "Landroid/view/OrientationEventListener;", "", "p0", "", "onOrientationChanged", "(I)V"}, k = 1, mv = {1, 4, 2})
public final class OrientationLiveData$listener$1 extends OrientationEventListener {
    final /* synthetic */ CameraCharacteristics FlutterError;
    final /* synthetic */ OrientationLiveData IsEnabledMessage;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    @Override // android.view.OrientationEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onOrientationChanged(int r2) {
        /*
            r1 = this;
            r0 = 45
            if (r2 <= r0) goto L16
            r0 = 135(0x87, float:1.89E-43)
            if (r2 > r0) goto La
            r2 = 1
            goto L17
        La:
            r0 = 225(0xe1, float:3.15E-43)
            if (r2 > r0) goto L10
            r2 = 2
            goto L17
        L10:
            r0 = 315(0x13b, float:4.41E-43)
            if (r2 > r0) goto L16
            r2 = 3
            goto L17
        L16:
            r2 = 0
        L17:
            br.com.oiti.certiface.data.util.OrientationLiveData$Companion r0 = br.com.oiti.certiface.data.util.OrientationLiveData.INSTANCE
            android.hardware.camera2.CameraCharacteristics r0 = r1.FlutterError
            int r2 = br.com.oiti.certiface.data.util.OrientationLiveData.Companion.ColorUtils(r0, r2)
            br.com.oiti.certiface.data.util.OrientationLiveData r0 = r1.IsEnabledMessage
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L2f
            int r0 = r0.intValue()
            if (r2 == r0) goto L38
        L2f:
            br.com.oiti.certiface.data.util.OrientationLiveData r0 = r1.IsEnabledMessage
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            br.com.oiti.certiface.data.util.OrientationLiveData.IsEnabledMessage(r0, r2)
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.oiti.certiface.data.util.OrientationLiveData$listener$1.onOrientationChanged(int):void");
    }
}
