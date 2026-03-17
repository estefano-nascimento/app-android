package androidx.camera.core;

import android.graphics.PointF;
import android.view.Display;
import androidx.camera.core.impl.CameraInfoInternal;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;

/* JADX INFO: loaded from: classes6.dex */
public final class DisplayOrientedMeteringPointFactory extends MeteringPointFactory {
    private final float ColorUtils;
    private final CameraInfo ColorUtilsCompanion;
    private final Display FlutterError;
    private final float IsEnabledMessageCompanion;

    @Override // androidx.camera.core.MeteringPointFactory
    protected final PointF IsEnabledMessage(float f, float f2) {
        float f3 = this.IsEnabledMessageCompanion;
        float f4 = this.ColorUtils;
        CameraInfo cameraInfo = this.ColorUtilsCompanion;
        Integer numColorUtilsCompanion = cameraInfo instanceof CameraInfoInternal ? ((CameraInfoInternal) cameraInfo).ColorUtilsCompanion() : null;
        boolean z = numColorUtilsCompanion != null && numColorUtilsCompanion.intValue() == 0;
        int iFlutterError = FlutterError(z);
        if (iFlutterError == 90 || iFlutterError == 270) {
            f2 = f;
            f = f2;
            f4 = f3;
            f3 = f4;
        }
        if (iFlutterError == 90) {
            f2 = f4 - f2;
        } else if (iFlutterError == 180) {
            f = f3 - f;
            f2 = f4 - f2;
        } else if (iFlutterError == 270) {
            f = f3 - f;
        }
        if (z) {
            f = f3 - f;
        }
        return new PointF(f / f3, f2 / f4);
    }

    private int FlutterError(boolean z) {
        try {
            int iFlutterError = this.ColorUtilsCompanion.FlutterError(this.FlutterError.getRotation());
            return z ? (360 - iFlutterError) % SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS : iFlutterError;
        } catch (Exception unused) {
            return 0;
        }
    }
}
