package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoInfo;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class SynchronousMediaCodecAdapter implements MediaCodecAdapter {
    private ByteBuffer[] ColorUtilsCompanion;
    private final MediaCodec FlutterError;
    private ByteBuffer[] IsEnabledMessage;

    /* synthetic */ SynchronousMediaCodecAdapter(MediaCodec mediaCodec, byte b) {
        this(mediaCodec);
    }

    private SynchronousMediaCodecAdapter(MediaCodec mediaCodec) {
        this.FlutterError = mediaCodec;
        if (Util.ToggleMessage < 21) {
            this.ColorUtilsCompanion = mediaCodec.getInputBuffers();
            this.IsEnabledMessage = mediaCodec.getOutputBuffers();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final int ColorUtilsCompanion() {
        return this.FlutterError.dequeueInputBuffer(0L);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final int ColorUtilsCompanion(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.FlutterError.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && Util.ToggleMessage < 21) {
                this.IsEnabledMessage = this.FlutterError.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final MediaFormat IsEnabledMessage() {
        return this.FlutterError.getOutputFormat();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final ByteBuffer IsEnabledMessage(int i) {
        if (Util.ToggleMessage >= 21) {
            return this.FlutterError.getInputBuffer(i);
        }
        return ((ByteBuffer[]) Util.ColorUtilsCompanion(this.ColorUtilsCompanion))[i];
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final ByteBuffer ColorUtils(int i) {
        if (Util.ToggleMessage >= 21) {
            return this.FlutterError.getOutputBuffer(i);
        }
        return ((ByteBuffer[]) Util.ColorUtilsCompanion(this.IsEnabledMessage))[i];
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void FlutterError(int i, int i2, long j, int i3) {
        this.FlutterError.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void ColorUtils(int i, boolean z) {
        this.FlutterError.releaseOutputBuffer(i, z);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void FlutterError(int i, long j) {
        this.FlutterError.releaseOutputBuffer(i, j);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void ColorUtils() {
        this.FlutterError.flush();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void IsEnabledMessageCompanion() {
        this.ColorUtilsCompanion = null;
        this.IsEnabledMessage = null;
        try {
            if (Util.ToggleMessage >= 30 && Util.ToggleMessage < 33) {
                this.FlutterError.stop();
            }
        } finally {
            this.FlutterError.release();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void FlutterError(final MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, Handler handler) {
        this.FlutterError.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: androidx.media3.exoplayer.mediacodec.SynchronousMediaCodecAdapter$$ExternalSyntheticLambda0
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                onFrameRenderedListener.ColorUtils(this.ColorUtils, j, j2);
            }
        }, handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void ColorUtilsCompanion(Surface surface) {
        this.FlutterError.setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void ColorUtils(Bundle bundle) {
        this.FlutterError.setParameters(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void FlutterError(int i) {
        this.FlutterError.setVideoScalingMode(i);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void FlutterError(int i, CryptoInfo cryptoInfo, long j, int i2) {
        this.FlutterError.queueSecureInputBuffer(i, 0, cryptoInfo.IsEnabledMessageCompanion, j, i2);
    }

    public static class Factory implements MediaCodecAdapter.Factory {
        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.Factory
        public final MediaCodecAdapter IsEnabledMessageCompanion(MediaCodecAdapter.Configuration configuration) throws Throwable {
            MediaCodec mediaCodecCreateByCodecName;
            MediaCodec mediaCodec = null;
            try {
                Assertions.FlutterError(configuration.FlutterError);
                String str = configuration.FlutterError.WakelockPlusApi;
                StringBuilder sb = new StringBuilder("createCodec:");
                sb.append(str);
                TraceUtil.IsEnabledMessageCompanion(sb.toString());
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                TraceUtil.IsEnabledMessage();
            } catch (IOException e) {
                e = e;
            } catch (RuntimeException e2) {
                e = e2;
            }
            try {
                TraceUtil.IsEnabledMessageCompanion("configureCodec");
                mediaCodecCreateByCodecName.configure(configuration.IsEnabledMessage, configuration.Messages_gKt, configuration.ColorUtilsCompanion, configuration.ColorUtils);
                TraceUtil.IsEnabledMessage();
                TraceUtil.IsEnabledMessageCompanion("startCodec");
                mediaCodecCreateByCodecName.start();
                TraceUtil.IsEnabledMessage();
                return new SynchronousMediaCodecAdapter(mediaCodecCreateByCodecName, (byte) 0);
            } catch (IOException | RuntimeException e3) {
                e = e3;
                mediaCodec = mediaCodecCreateByCodecName;
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
                throw e;
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final /* synthetic */ boolean IsEnabledMessage(MediaCodecAdapter.OnBufferAvailableListener onBufferAvailableListener) {
        return MediaCodecAdapter.CC.ColorUtilsCompanion();
    }
}
