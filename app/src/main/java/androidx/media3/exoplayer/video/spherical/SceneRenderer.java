package androidx.media3.exoplayer.video.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import androidx.media3.common.Format;
import androidx.media3.common.util.GlProgram;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.exoplayer.video.VideoFrameMetadataListener;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes6.dex */
public final class SceneRenderer implements VideoFrameMetadataListener, CameraMotionListener {
    SurfaceTexture WakelockPlusApi;
    private byte[] WakelockPlusApiCompanionExternalSyntheticLambda0;
    int WakelockPlusApiCompanionExternalSyntheticLambda1;
    final AtomicBoolean FlutterError = new AtomicBoolean();
    final AtomicBoolean ToggleMessage = new AtomicBoolean(true);
    final ProjectionRenderer ColorUtilsCompanion = new ProjectionRenderer();
    final FrameRotationQueue IsEnabledMessage = new FrameRotationQueue();
    final TimedValueQueue<Long> Messages_gKt = new TimedValueQueue<>();
    final TimedValueQueue<Projection> IsEnabledMessageCompanion = new TimedValueQueue<>();
    final float[] WakelockPlusApiCompanion = new float[16];
    final float[] ToggleMessageCompanion = new float[16];
    volatile int ColorUtils = 0;
    private int ArtificialStackFrames = -1;

    public final SurfaceTexture ColorUtilsCompanion() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            GlUtil.ColorUtilsCompanion();
            ProjectionRenderer projectionRenderer = this.ColorUtilsCompanion;
            try {
                GlProgram glProgram = new GlProgram("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
                projectionRenderer.WakelockPlusApi = glProgram;
                projectionRenderer.Messages_gKt = GLES20.glGetUniformLocation(glProgram.IsEnabledMessageCompanion, "uMvpMatrix");
                projectionRenderer.ArtificialStackFrames = GLES20.glGetUniformLocation(projectionRenderer.WakelockPlusApi.IsEnabledMessageCompanion, "uTexMatrix");
                int iGlGetAttribLocation = GLES20.glGetAttribLocation(projectionRenderer.WakelockPlusApi.IsEnabledMessageCompanion, "aPosition");
                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
                GlUtil.ColorUtilsCompanion();
                projectionRenderer.WakelockPlusApiCompanion = iGlGetAttribLocation;
                int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(projectionRenderer.WakelockPlusApi.IsEnabledMessageCompanion, "aTexCoords");
                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
                GlUtil.ColorUtilsCompanion();
                projectionRenderer.WakelockPlusApiCompanionExternalSyntheticLambda0 = iGlGetAttribLocation2;
                projectionRenderer.WakelockPlusApiCompanionExternalSyntheticLambda1 = GLES20.glGetUniformLocation(projectionRenderer.WakelockPlusApi.IsEnabledMessageCompanion, "uTexture");
            } catch (GlUtil.GlException unused) {
            }
            GlUtil.ColorUtilsCompanion();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = GlUtil.IsEnabledMessage();
        } catch (GlUtil.GlException e) {
            Log.ColorUtilsCompanion("SceneRenderer", "Failed to initialize the renderer", e);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        this.WakelockPlusApi = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: androidx.media3.exoplayer.video.spherical.SceneRenderer$$ExternalSyntheticLambda0
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.ColorUtils.FlutterError.set(true);
            }
        });
        return this.WakelockPlusApi;
    }

    @Override // androidx.media3.exoplayer.video.VideoFrameMetadataListener
    public final void ColorUtilsCompanion(long j, long j2, Format format, MediaFormat mediaFormat) {
        this.Messages_gKt.IsEnabledMessage(j2, Long.valueOf(j));
        byte[] bArr = format.AudioAttributesImplApi26Parcelizer;
        int i = format.MediaBrowserCompatConnectionCallback;
        byte[] bArr2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i2 = this.ArtificialStackFrames;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = bArr;
        if (i == -1) {
            i = this.ColorUtils;
        }
        this.ArtificialStackFrames = i;
        if (i2 == i && Arrays.equals(bArr2, this.WakelockPlusApiCompanionExternalSyntheticLambda0)) {
            return;
        }
        byte[] bArr3 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Projection projectionIsEnabledMessage = bArr3 != null ? ProjectionDecoder.IsEnabledMessage(bArr3, this.ArtificialStackFrames) : null;
        if (projectionIsEnabledMessage == null || !ProjectionRenderer.ColorUtilsCompanion(projectionIsEnabledMessage)) {
            projectionIsEnabledMessage = Projection.FlutterError(this.ArtificialStackFrames);
        }
        this.IsEnabledMessageCompanion.IsEnabledMessage(j2, projectionIsEnabledMessage);
    }

    @Override // androidx.media3.exoplayer.video.spherical.CameraMotionListener
    public final void FlutterError(long j, float[] fArr) {
        this.IsEnabledMessage.ColorUtils.IsEnabledMessage(j, fArr);
    }

    @Override // androidx.media3.exoplayer.video.spherical.CameraMotionListener
    public final void IsEnabledMessageCompanion() {
        TimedValueQueue<Long> timedValueQueue = this.Messages_gKt;
        synchronized (timedValueQueue) {
            timedValueQueue.ColorUtils = 0;
            timedValueQueue.FlutterError = 0;
            Arrays.fill(timedValueQueue.IsEnabledMessage, (Object) null);
        }
        FrameRotationQueue frameRotationQueue = this.IsEnabledMessage;
        TimedValueQueue<float[]> timedValueQueue2 = frameRotationQueue.ColorUtils;
        synchronized (timedValueQueue2) {
            timedValueQueue2.ColorUtils = 0;
            timedValueQueue2.FlutterError = 0;
            Arrays.fill(timedValueQueue2.IsEnabledMessage, (Object) null);
        }
        frameRotationQueue.ColorUtilsCompanion = false;
        this.ToggleMessage.set(true);
    }
}
