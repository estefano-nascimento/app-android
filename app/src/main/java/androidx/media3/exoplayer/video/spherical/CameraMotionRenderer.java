package androidx.media3.exoplayer.video.spherical;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.source.MediaSource;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class CameraMotionRenderer extends BaseRenderer {
    private long ColorUtils;
    private final DecoderInputBuffer FlutterError;
    private CameraMotionListener IsEnabledMessage;
    private long IsEnabledMessageCompanion;
    private final ParsableByteArray ToggleMessageCompanion;

    @Override // androidx.media3.exoplayer.Renderer
    public final boolean IEngagementSignalsCallback_Parcel() {
        return true;
    }

    public CameraMotionRenderer() {
        super(6);
        this.FlutterError = new DecoderInputBuffer(1);
        this.ToggleMessageCompanion = new ParsableByteArray();
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    public final int IsEnabledMessage(Format format) {
        if (MimeTypes.APPLICATION_CAMERA_MOTION.equals(format.MediaBrowserCompatApi21Impl)) {
            return RendererCapabilities.CC.ColorUtilsCompanion(4);
        }
        return RendererCapabilities.CC.ColorUtilsCompanion(0);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    public final void FlutterError(int i, Object obj) throws ExoPlaybackException {
        if (i == 8) {
            this.IsEnabledMessage = (CameraMotionListener) obj;
        } else {
            super.FlutterError(i, obj);
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void ColorUtils(long j, boolean z) {
        this.IsEnabledMessageCompanion = Long.MIN_VALUE;
        CameraMotionListener cameraMotionListener = this.IsEnabledMessage;
        if (cameraMotionListener != null) {
            cameraMotionListener.IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void CoroutineDebuggingKt() {
        CameraMotionListener cameraMotionListener = this.IsEnabledMessage;
        if (cameraMotionListener != null) {
            cameraMotionListener.IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final void ColorUtilsCompanion(long j, long j2) {
        float[] fArr;
        while (!ICustomTabsCallbackDefault() && this.IsEnabledMessageCompanion < 100000 + j) {
            this.FlutterError.FlutterError();
            if (ColorUtils(ToggleMessage(), this.FlutterError, 0) != -4 || (this.FlutterError.IsEnabledMessage & 4) == 4) {
                return;
            }
            long j3 = this.FlutterError.ToggleMessage;
            this.IsEnabledMessageCompanion = j3;
            boolean z = j3 < WakelockPlusApiCompanion();
            if (this.IsEnabledMessage != null && !z) {
                DecoderInputBuffer decoderInputBuffer = this.FlutterError;
                ByteBuffer byteBuffer = decoderInputBuffer.IsEnabledMessageCompanion;
                if (byteBuffer != null) {
                    byteBuffer.flip();
                }
                ByteBuffer byteBuffer2 = decoderInputBuffer.FlutterError;
                if (byteBuffer2 != null) {
                    byteBuffer2.flip();
                }
                ByteBuffer byteBuffer3 = (ByteBuffer) Util.ColorUtilsCompanion(this.FlutterError.IsEnabledMessageCompanion);
                if (byteBuffer3.remaining() != 16) {
                    fArr = null;
                } else {
                    ParsableByteArray parsableByteArray = this.ToggleMessageCompanion;
                    byte[] bArrArray = byteBuffer3.array();
                    int iLimit = byteBuffer3.limit();
                    parsableByteArray.IsEnabledMessage = bArrArray;
                    parsableByteArray.ColorUtilsCompanion = iLimit;
                    parsableByteArray.ColorUtils = 0;
                    ParsableByteArray parsableByteArray2 = this.ToggleMessageCompanion;
                    int iArrayOffset = byteBuffer3.arrayOffset() + 4;
                    Assertions.ColorUtilsCompanion(iArrayOffset >= 0 && iArrayOffset <= parsableByteArray2.ColorUtilsCompanion);
                    parsableByteArray2.ColorUtils = iArrayOffset;
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(this.ToggleMessageCompanion.IsEnabledMessageCompanion());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    ((CameraMotionListener) Util.ColorUtilsCompanion(this.IsEnabledMessage)).FlutterError(this.IsEnabledMessageCompanion - this.ColorUtils, fArr);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final boolean IPostMessageServiceDefault() {
        return ICustomTabsCallbackDefault();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void ColorUtilsCompanion(Format[] formatArr, long j, long j2, MediaSource.MediaPeriodId mediaPeriodId) {
        this.ColorUtils = j2;
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public final String IPostMessageService() {
        return "CameraMotionRenderer";
    }
}
