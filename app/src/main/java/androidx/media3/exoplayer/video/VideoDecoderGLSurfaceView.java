package androidx.media3.exoplayer.video;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.GlProgram;
import androidx.media3.common.util.GlUtil;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes6.dex */
public final class VideoDecoderGLSurfaceView extends GLSurfaceView implements VideoDecoderOutputBufferRenderer {
    private final Renderer ColorUtils;

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }

    public VideoDecoderGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Renderer renderer = new Renderer(this);
        this.ColorUtils = renderer;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(renderer);
        setRenderMode(0);
    }

    public final void setOutputBuffer(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
        Renderer renderer = this.ColorUtils;
        VideoDecoderOutputBuffer andSet = renderer.IsEnabledMessage.getAndSet(videoDecoderOutputBuffer);
        if (andSet != null) {
            andSet.ToggleMessageCompanion.IsEnabledMessage(andSet);
        }
        renderer.ColorUtilsCompanion.requestRender();
    }

    static final class Renderer implements GLSurfaceView.Renderer {
        private VideoDecoderOutputBuffer ArtificialStackFrames;
        final GLSurfaceView ColorUtilsCompanion;
        private int WakelockPlusApi;
        private GlProgram WakelockPlusApiCompanionExternalSyntheticLambda0;
        private static final float[] Messages_gKt = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};
        private static final float[] WakelockPlusApiCompanion = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};
        private static final float[] IsEnabledMessageCompanion = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};
        private static final String[] FlutterError = {"y_tex", "u_tex", "v_tex"};
        private static final FloatBuffer ColorUtils = GlUtil.ColorUtilsCompanion(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});
        private final int[] WakelockPlusApiCodec = new int[3];
        private final int[] WakelockPlusApiCompanionExternalSyntheticLambda1 = new int[3];
        private final int[] ToggleMessage = new int[3];
        private final int[] ToggleMessageCompanion = new int[3];
        final AtomicReference<VideoDecoderOutputBuffer> IsEnabledMessage = new AtomicReference<>();
        private final FloatBuffer[] WakelockPlusApiCompanioncodec2 = new FloatBuffer[3];

        public Renderer(GLSurfaceView gLSurfaceView) {
            this.ColorUtilsCompanion = gLSurfaceView;
            for (int i = 0; i < 3; i++) {
                int[] iArr = this.ToggleMessage;
                this.ToggleMessageCompanion[i] = -1;
                iArr[i] = -1;
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            try {
                GlProgram glProgram = new GlProgram("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = glProgram;
                int iGlGetAttribLocation = GLES20.glGetAttribLocation(glProgram.IsEnabledMessageCompanion, "in_pos");
                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
                GlUtil.ColorUtilsCompanion();
                GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 0, (Buffer) ColorUtils);
                int[] iArr = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion, "in_tc_y");
                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
                GlUtil.ColorUtilsCompanion();
                iArr[0] = iGlGetAttribLocation2;
                int[] iArr2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                int iGlGetAttribLocation3 = GLES20.glGetAttribLocation(this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion, "in_tc_u");
                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation3);
                GlUtil.ColorUtilsCompanion();
                iArr2[1] = iGlGetAttribLocation3;
                int[] iArr3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                int iGlGetAttribLocation4 = GLES20.glGetAttribLocation(this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion, "in_tc_v");
                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation4);
                GlUtil.ColorUtilsCompanion();
                iArr3[2] = iGlGetAttribLocation4;
                this.WakelockPlusApi = GLES20.glGetUniformLocation(this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion, "mColorConversion");
                GlUtil.ColorUtilsCompanion();
                try {
                    GLES20.glGenTextures(3, this.WakelockPlusApiCodec, 0);
                    for (int i = 0; i < 3; i++) {
                        GlProgram glProgram2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        GLES20.glUniform1i(GLES20.glGetUniformLocation(glProgram2.IsEnabledMessageCompanion, FlutterError[i]), i);
                        GLES20.glActiveTexture(33984 + i);
                        GlUtil.IsEnabledMessageCompanion(3553, this.WakelockPlusApiCodec[i]);
                    }
                    GlUtil.ColorUtilsCompanion();
                } catch (GlUtil.GlException unused) {
                }
                GlUtil.ColorUtilsCompanion();
            } catch (GlUtil.GlException unused2) {
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
            GLES20.glViewport(0, 0, i, i2);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onDrawFrame(GL10 gl10) {
            VideoDecoderOutputBuffer andSet = this.IsEnabledMessage.getAndSet(null);
            if (andSet == null && this.ArtificialStackFrames == null) {
                return;
            }
            if (andSet != null) {
                VideoDecoderOutputBuffer videoDecoderOutputBuffer = this.ArtificialStackFrames;
                if (videoDecoderOutputBuffer != null) {
                    videoDecoderOutputBuffer.ToggleMessageCompanion.IsEnabledMessage(videoDecoderOutputBuffer);
                }
                this.ArtificialStackFrames = andSet;
            }
            VideoDecoderOutputBuffer videoDecoderOutputBuffer2 = (VideoDecoderOutputBuffer) Assertions.FlutterError(this.ArtificialStackFrames);
            float[] fArr = WakelockPlusApiCompanion;
            int i = videoDecoderOutputBuffer2.ColorUtilsCompanion;
            if (i == 1) {
                fArr = Messages_gKt;
            } else if (i == 3) {
                fArr = IsEnabledMessageCompanion;
            }
            GLES20.glUniformMatrix3fv(this.WakelockPlusApi, 1, false, fArr, 0);
            int[] iArr = (int[]) Assertions.FlutterError(videoDecoderOutputBuffer2.Messages_gKt);
            ByteBuffer[] byteBufferArr = (ByteBuffer[]) Assertions.FlutterError(videoDecoderOutputBuffer2.ToggleMessage);
            int i2 = 0;
            while (i2 < 3) {
                int i3 = i2 == 0 ? videoDecoderOutputBuffer2.WakelockPlusApi : (videoDecoderOutputBuffer2.WakelockPlusApi + 1) / 2;
                GLES20.glActiveTexture(33984 + i2);
                GLES20.glBindTexture(3553, this.WakelockPlusApiCodec[i2]);
                GLES20.glPixelStorei(3317, 1);
                GLES20.glTexImage2D(3553, 0, 6409, iArr[i2], i3, 0, 6409, 5121, byteBufferArr[i2]);
                i2++;
            }
            int i4 = videoDecoderOutputBuffer2.WakelockPlusApiCompanion;
            int i5 = (i4 + 1) / 2;
            int[] iArr2 = {i4, i5, i5};
            for (int i6 = 0; i6 < 3; i6++) {
                if (this.ToggleMessage[i6] != iArr2[i6] || this.ToggleMessageCompanion[i6] != iArr[i6]) {
                    Assertions.FlutterError(iArr[i6] != 0);
                    float f = iArr2[i6] / iArr[i6];
                    this.WakelockPlusApiCompanioncodec2[i6] = GlUtil.ColorUtilsCompanion(new float[]{0.0f, 0.0f, 0.0f, 1.0f, f, 0.0f, f, 1.0f});
                    GLES20.glVertexAttribPointer(this.WakelockPlusApiCompanionExternalSyntheticLambda1[i6], 2, 5126, false, 0, (Buffer) this.WakelockPlusApiCompanioncodec2[i6]);
                    this.ToggleMessage[i6] = iArr2[i6];
                    this.ToggleMessageCompanion[i6] = iArr[i6];
                }
            }
            GLES20.glClear(16384);
            GLES20.glDrawArrays(5, 0, 4);
            try {
                GlUtil.ColorUtilsCompanion();
            } catch (GlUtil.GlException unused) {
            }
        }
    }
}
