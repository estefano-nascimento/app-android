package androidx.media3.exoplayer.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;

/* JADX INFO: loaded from: classes6.dex */
final class OrientationListener implements SensorEventListener {
    private final Display ColorUtils;
    private final Listener[] IsEnabledMessageCompanion;
    private boolean WakelockPlusApi;
    private final float[] IsEnabledMessage = new float[16];
    private final float[] ToggleMessage = new float[16];
    private final float[] ColorUtilsCompanion = new float[16];
    private final float[] FlutterError = new float[3];

    public interface Listener {
        void FlutterError(float[] fArr, float f);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    public OrientationListener(Display display, Listener... listenerArr) {
        this.ColorUtils = display;
        this.IsEnabledMessageCompanion = listenerArr;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i;
        SensorManager.getRotationMatrixFromVector(this.IsEnabledMessage, sensorEvent.values);
        float[] fArr = this.IsEnabledMessage;
        int rotation = this.ColorUtils.getRotation();
        if (rotation != 0) {
            int i2 = TsExtractor.TS_STREAM_TYPE_AC3;
            if (rotation != 1) {
                i = TsExtractor.TS_STREAM_TYPE_HDMV_DTS;
                if (rotation != 2) {
                    if (rotation != 3) {
                        throw new IllegalStateException();
                    }
                    i2 = 130;
                    i = 1;
                }
            } else {
                i = 129;
                i2 = 2;
            }
            float[] fArr2 = this.ToggleMessage;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.ToggleMessage, i2, i, fArr);
        }
        SensorManager.remapCoordinateSystem(this.IsEnabledMessage, 1, 131, this.ToggleMessage);
        SensorManager.getOrientation(this.ToggleMessage, this.FlutterError);
        float f = this.FlutterError[2];
        Matrix.rotateM(this.IsEnabledMessage, 0, 90.0f, 1.0f, 0.0f, 0.0f);
        float[] fArr3 = this.IsEnabledMessage;
        if (!this.WakelockPlusApi) {
            FrameRotationQueue.ColorUtilsCompanion(this.ColorUtilsCompanion, fArr3);
            this.WakelockPlusApi = true;
        }
        float[] fArr4 = this.ToggleMessage;
        System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
        Matrix.multiplyMM(fArr3, 0, this.ToggleMessage, 0, this.ColorUtilsCompanion, 0);
        float[] fArr5 = this.IsEnabledMessage;
        for (Listener listener : this.IsEnabledMessageCompanion) {
            listener.FlutterError(fArr5, f);
        }
    }
}
