package androidx.media3.exoplayer.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.WindowManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.video.spherical.OrientationListener;
import androidx.media3.exoplayer.video.spherical.ProjectionRenderer;
import androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import androidx.media3.exoplayer.video.spherical.TouchTracker;
import java.nio.Buffer;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes6.dex */
public final class SphericalGLSurfaceView extends GLSurfaceView {
    SurfaceTexture ColorUtils;
    public final SceneRenderer ColorUtilsCompanion;
    private boolean FlutterError;
    public final CopyOnWriteArrayList<VideoSurfaceListener> IsEnabledMessage;
    Surface IsEnabledMessageCompanion;
    private final Handler Messages_gKt;
    private final OrientationListener ToggleMessage;
    private boolean ToggleMessageCompanion;
    private final SensorManager WakelockPlusApi;
    private final Sensor WakelockPlusApiCompanion;
    private final TouchTracker WakelockPlusApiCompanionExternalSyntheticLambda0;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;

    public interface VideoSurfaceListener {
        void ColorUtils(Surface surface);

        void Messages_gKt();
    }

    static /* synthetic */ void ColorUtilsCompanion(final SphericalGLSurfaceView sphericalGLSurfaceView, final SurfaceTexture surfaceTexture) {
        sphericalGLSurfaceView.Messages_gKt.post(new Runnable() { // from class: androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView sphericalGLSurfaceView2 = this.IsEnabledMessage;
                SurfaceTexture surfaceTexture2 = surfaceTexture;
                SurfaceTexture surfaceTexture3 = sphericalGLSurfaceView2.ColorUtils;
                Surface surface = sphericalGLSurfaceView2.IsEnabledMessageCompanion;
                Surface surface2 = new Surface(surfaceTexture2);
                sphericalGLSurfaceView2.ColorUtils = surfaceTexture2;
                sphericalGLSurfaceView2.IsEnabledMessageCompanion = surface2;
                Iterator<SphericalGLSurfaceView.VideoSurfaceListener> it = sphericalGLSurfaceView2.IsEnabledMessage.iterator();
                while (it.hasNext()) {
                    it.next().ColorUtils(surface2);
                }
                SphericalGLSurfaceView.ColorUtils(surfaceTexture3, surface);
            }
        });
    }

    public SphericalGLSurfaceView(Context context) {
        this(context, null);
    }

    public SphericalGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.IsEnabledMessage = new CopyOnWriteArrayList<>();
        this.Messages_gKt = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) Assertions.FlutterError(context.getSystemService("sensor"));
        this.WakelockPlusApi = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.WakelockPlusApiCompanion = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        SceneRenderer sceneRenderer = new SceneRenderer();
        this.ColorUtilsCompanion = sceneRenderer;
        Renderer renderer = new Renderer(sceneRenderer);
        TouchTracker touchTracker = new TouchTracker(context, renderer);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = touchTracker;
        this.ToggleMessage = new OrientationListener(((WindowManager) Assertions.FlutterError((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), touchTracker, renderer);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
        setEGLContextClientVersion(2);
        setRenderer(renderer);
        setOnTouchListener(touchTracker);
    }

    public final void setUseSensorRotation(boolean z) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = z;
        ColorUtilsCompanion();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        this.ToggleMessageCompanion = true;
        ColorUtilsCompanion();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        this.ToggleMessageCompanion = false;
        ColorUtilsCompanion();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Messages_gKt.post(new Runnable() { // from class: androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView sphericalGLSurfaceView = this.FlutterError;
                Surface surface = sphericalGLSurfaceView.IsEnabledMessageCompanion;
                if (surface != null) {
                    Iterator<SphericalGLSurfaceView.VideoSurfaceListener> it = sphericalGLSurfaceView.IsEnabledMessage.iterator();
                    while (it.hasNext()) {
                        it.next().Messages_gKt();
                    }
                }
                SphericalGLSurfaceView.ColorUtils(sphericalGLSurfaceView.ColorUtils, surface);
                sphericalGLSurfaceView.ColorUtils = null;
                sphericalGLSurfaceView.IsEnabledMessageCompanion = null;
            }
        });
    }

    private void ColorUtilsCompanion() {
        boolean z = this.WakelockPlusApiCompanionExternalSyntheticLambda1 && this.ToggleMessageCompanion;
        Sensor sensor = this.WakelockPlusApiCompanion;
        if (sensor == null || z == this.FlutterError) {
            return;
        }
        if (z) {
            this.WakelockPlusApi.registerListener(this.ToggleMessage, sensor, 0);
        } else {
            this.WakelockPlusApi.unregisterListener(this.ToggleMessage);
        }
        this.FlutterError = z;
    }

    static void ColorUtils(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    final class Renderer implements GLSurfaceView.Renderer, TouchTracker.Listener, OrientationListener.Listener {
        private final SceneRenderer ColorUtils;
        private final float[] ColorUtilsCompanion;
        private float IsEnabledMessage;
        private float Messages_gKt;
        private final float[] WakelockPlusApi;
        private final float[] WakelockPlusApiCompanion;
        private final float[] IsEnabledMessageCompanion = new float[16];
        private final float[] WakelockPlusApiCompanioncodec2 = new float[16];
        private final float[] ToggleMessageCompanion = new float[16];
        private final float[] ToggleMessage = new float[16];

        public Renderer(SceneRenderer sceneRenderer) {
            float[] fArr = new float[16];
            this.ColorUtilsCompanion = fArr;
            float[] fArr2 = new float[16];
            this.WakelockPlusApiCompanion = fArr2;
            float[] fArr3 = new float[16];
            this.WakelockPlusApi = fArr3;
            this.ColorUtils = sceneRenderer;
            GlUtil.IsEnabledMessage(fArr);
            GlUtil.IsEnabledMessage(fArr2);
            GlUtil.IsEnabledMessage(fArr3);
            this.IsEnabledMessage = 3.1415927f;
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            synchronized (this) {
                SphericalGLSurfaceView.ColorUtilsCompanion(SphericalGLSurfaceView.this, this.ColorUtils.ColorUtilsCompanion());
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
            GLES20.glViewport(0, 0, i, i2);
            float f = i / i2;
            Matrix.perspectiveM(this.IsEnabledMessageCompanion, 0, f > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f))) * 2.0d) : 90.0f, f, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.ToggleMessage, 0, this.ColorUtilsCompanion, 0, this.WakelockPlusApi, 0);
                Matrix.multiplyMM(this.ToggleMessageCompanion, 0, this.WakelockPlusApiCompanion, 0, this.ToggleMessage, 0);
            }
            Matrix.multiplyMM(this.WakelockPlusApiCompanioncodec2, 0, this.IsEnabledMessageCompanion, 0, this.ToggleMessageCompanion, 0);
            SceneRenderer sceneRenderer = this.ColorUtils;
            float[] fArr = this.WakelockPlusApiCompanioncodec2;
            GLES20.glClear(16384);
            try {
                GlUtil.ColorUtilsCompanion();
            } catch (GlUtil.GlException e) {
                Log.ColorUtilsCompanion("SceneRenderer", "Failed to draw a frame", e);
            }
            if (sceneRenderer.FlutterError.compareAndSet(true, false)) {
                ((SurfaceTexture) Assertions.FlutterError(sceneRenderer.WakelockPlusApi)).updateTexImage();
                try {
                    GlUtil.ColorUtilsCompanion();
                } catch (GlUtil.GlException e2) {
                    Log.ColorUtilsCompanion("SceneRenderer", "Failed to draw a frame", e2);
                }
                if (sceneRenderer.ToggleMessage.compareAndSet(true, false)) {
                    GlUtil.IsEnabledMessage(sceneRenderer.WakelockPlusApiCompanion);
                }
                long timestamp = sceneRenderer.WakelockPlusApi.getTimestamp();
                Long lIsEnabledMessageCompanion = sceneRenderer.Messages_gKt.IsEnabledMessageCompanion(timestamp);
                if (lIsEnabledMessageCompanion != null) {
                    FrameRotationQueue frameRotationQueue = sceneRenderer.IsEnabledMessage;
                    float[] fArr2 = sceneRenderer.WakelockPlusApiCompanion;
                    float[] fArrColorUtils = frameRotationQueue.ColorUtils.ColorUtils(lIsEnabledMessageCompanion.longValue());
                    if (fArrColorUtils != null) {
                        float[] fArr3 = frameRotationQueue.IsEnabledMessage;
                        float f = fArrColorUtils[0];
                        float f2 = -fArrColorUtils[1];
                        float f3 = -fArrColorUtils[2];
                        float length = Matrix.length(f, f2, f3);
                        if (length != 0.0f) {
                            Matrix.setRotateM(fArr3, 0, (float) Math.toDegrees(length), f / length, f2 / length, f3 / length);
                        } else {
                            GlUtil.IsEnabledMessage(fArr3);
                        }
                        if (!frameRotationQueue.ColorUtilsCompanion) {
                            FrameRotationQueue.ColorUtilsCompanion(frameRotationQueue.FlutterError, frameRotationQueue.IsEnabledMessage);
                            frameRotationQueue.ColorUtilsCompanion = true;
                        }
                        Matrix.multiplyMM(fArr2, 0, frameRotationQueue.FlutterError, 0, frameRotationQueue.IsEnabledMessage, 0);
                    }
                }
                Projection projectionColorUtils = sceneRenderer.IsEnabledMessageCompanion.ColorUtils(timestamp);
                if (projectionColorUtils != null) {
                    ProjectionRenderer projectionRenderer = sceneRenderer.ColorUtilsCompanion;
                    if (ProjectionRenderer.ColorUtilsCompanion(projectionColorUtils)) {
                        projectionRenderer.WakelockPlusApiCodec = projectionColorUtils.FlutterError;
                        projectionRenderer.ToggleMessageCompanion = new ProjectionRenderer.MeshData(projectionColorUtils.IsEnabledMessage.ColorUtils[0]);
                        projectionRenderer.ToggleMessage = projectionColorUtils.IsEnabledMessageCompanion ? projectionRenderer.ToggleMessageCompanion : new ProjectionRenderer.MeshData(projectionColorUtils.ColorUtils.ColorUtils[0]);
                    }
                }
            }
            Matrix.multiplyMM(sceneRenderer.ToggleMessageCompanion, 0, fArr, 0, sceneRenderer.WakelockPlusApiCompanion, 0);
            ProjectionRenderer projectionRenderer2 = sceneRenderer.ColorUtilsCompanion;
            int i = sceneRenderer.WakelockPlusApiCompanionExternalSyntheticLambda1;
            float[] fArr4 = sceneRenderer.ToggleMessageCompanion;
            ProjectionRenderer.MeshData meshData = projectionRenderer2.ToggleMessageCompanion;
            if (meshData != null) {
                int i2 = projectionRenderer2.WakelockPlusApiCodec;
                GLES20.glUniformMatrix3fv(projectionRenderer2.ArtificialStackFrames, 1, false, i2 == 1 ? ProjectionRenderer.ColorUtilsCompanion : i2 == 2 ? ProjectionRenderer.ColorUtils : ProjectionRenderer.FlutterError, 0);
                GLES20.glUniformMatrix4fv(projectionRenderer2.Messages_gKt, 1, false, fArr4, 0);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(36197, i);
                GLES20.glUniform1i(projectionRenderer2.WakelockPlusApiCompanionExternalSyntheticLambda1, 0);
                try {
                    GlUtil.ColorUtilsCompanion();
                } catch (GlUtil.GlException unused) {
                }
                GLES20.glVertexAttribPointer(projectionRenderer2.WakelockPlusApiCompanion, 3, 5126, false, 12, (Buffer) meshData.ColorUtilsCompanion);
                try {
                    GlUtil.ColorUtilsCompanion();
                } catch (GlUtil.GlException unused2) {
                }
                GLES20.glVertexAttribPointer(projectionRenderer2.WakelockPlusApiCompanionExternalSyntheticLambda0, 2, 5126, false, 8, (Buffer) meshData.IsEnabledMessageCompanion);
                try {
                    GlUtil.ColorUtilsCompanion();
                } catch (GlUtil.GlException unused3) {
                }
                GLES20.glDrawArrays(meshData.IsEnabledMessage, 0, meshData.FlutterError);
                try {
                    GlUtil.ColorUtilsCompanion();
                } catch (GlUtil.GlException unused4) {
                }
            }
        }

        @Override // androidx.media3.exoplayer.video.spherical.OrientationListener.Listener
        public final void FlutterError(float[] fArr, float f) {
            synchronized (this) {
                float[] fArr2 = this.ColorUtilsCompanion;
                System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
                this.IsEnabledMessage = -f;
                ColorUtilsCompanion();
            }
        }

        private void ColorUtilsCompanion() {
            Matrix.setRotateM(this.WakelockPlusApiCompanion, 0, -this.Messages_gKt, (float) Math.cos(this.IsEnabledMessage), (float) Math.sin(this.IsEnabledMessage), 0.0f);
        }

        @Override // androidx.media3.exoplayer.video.spherical.TouchTracker.Listener
        public final void ColorUtils(PointF pointF) {
            synchronized (this) {
                this.Messages_gKt = pointF.y;
                ColorUtilsCompanion();
                Matrix.setRotateM(this.WakelockPlusApi, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
            }
        }

        @Override // androidx.media3.exoplayer.video.spherical.TouchTracker.Listener
        public final boolean IsEnabledMessage() {
            return SphericalGLSurfaceView.this.performClick();
        }
    }

    public final void setDefaultStereoMode(int i) {
        this.ColorUtilsCompanion.ColorUtils = i;
    }
}
