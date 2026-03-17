package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.collection.CircularIntArray;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes6.dex */
final class AsynchronousMediaCodecCallback extends MediaCodec.Callback {
    Handler ColorUtils;
    long ColorUtilsCompanion;
    MediaCodecAdapter.OnBufferAvailableListener IsEnabledMessage;
    final HandlerThread IsEnabledMessageCompanion;
    private MediaFormat ToggleMessage;
    boolean ToggleMessageCompanion;
    private MediaCodec.CodecException WakelockPlusApiCodec;
    private MediaFormat WakelockPlusApiCompanionExternalSyntheticLambda0;
    private MediaCodec.CryptoException WakelockPlusApiCompanionExternalSyntheticLambda1;
    private IllegalStateException WakelockPlusApiCompanioncodec2;
    final Object FlutterError = new Object();
    private final CircularIntArray WakelockPlusApi = new CircularIntArray();
    private final CircularIntArray Messages_gKt = new CircularIntArray();
    private final ArrayDeque<MediaCodec.BufferInfo> WakelockPlusApiCompanion = new ArrayDeque<>();
    private final ArrayDeque<MediaFormat> ArtificialStackFrames = new ArrayDeque<>();

    AsynchronousMediaCodecCallback(HandlerThread handlerThread) {
        this.IsEnabledMessageCompanion = handlerThread;
    }

    public final int ColorUtilsCompanion() {
        synchronized (this.FlutterError) {
            IsEnabledMessage();
            int iFlutterError = -1;
            if (this.ColorUtilsCompanion > 0 || this.ToggleMessageCompanion) {
                return -1;
            }
            CircularIntArray circularIntArray = this.WakelockPlusApi;
            if (circularIntArray.IsEnabledMessageCompanion != circularIntArray.FlutterError) {
                iFlutterError = this.WakelockPlusApi.FlutterError();
            }
            return iFlutterError;
        }
    }

    public final int IsEnabledMessage(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.FlutterError) {
            IsEnabledMessage();
            if (this.ColorUtilsCompanion > 0 || this.ToggleMessageCompanion) {
                return -1;
            }
            CircularIntArray circularIntArray = this.Messages_gKt;
            if (circularIntArray.IsEnabledMessageCompanion == circularIntArray.FlutterError) {
                return -1;
            }
            int iFlutterError = this.Messages_gKt.FlutterError();
            if (iFlutterError >= 0) {
                Assertions.IsEnabledMessageCompanion(this.ToggleMessage);
                MediaCodec.BufferInfo bufferInfoRemove = this.WakelockPlusApiCompanion.remove();
                bufferInfo.set(bufferInfoRemove.offset, bufferInfoRemove.size, bufferInfoRemove.presentationTimeUs, bufferInfoRemove.flags);
            } else if (iFlutterError == -2) {
                this.ToggleMessage = this.ArtificialStackFrames.remove();
            }
            return iFlutterError;
        }
    }

    public final MediaFormat IsEnabledMessageCompanion() {
        MediaFormat mediaFormat;
        synchronized (this.FlutterError) {
            mediaFormat = this.ToggleMessage;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        synchronized (this.FlutterError) {
            this.WakelockPlusApi.IsEnabledMessageCompanion(i);
            MediaCodecAdapter.OnBufferAvailableListener onBufferAvailableListener = this.IsEnabledMessage;
            if (onBufferAvailableListener != null) {
                onBufferAvailableListener.FlutterError();
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.FlutterError) {
            MediaFormat mediaFormat = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (mediaFormat != null) {
                this.Messages_gKt.IsEnabledMessageCompanion(-2);
                this.ArtificialStackFrames.add(mediaFormat);
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
            }
            this.Messages_gKt.IsEnabledMessageCompanion(i);
            this.WakelockPlusApiCompanion.add(bufferInfo);
            MediaCodecAdapter.OnBufferAvailableListener onBufferAvailableListener = this.IsEnabledMessage;
            if (onBufferAvailableListener != null) {
                onBufferAvailableListener.IsEnabledMessage();
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.FlutterError) {
            this.WakelockPlusApiCodec = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.FlutterError) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.FlutterError) {
            this.Messages_gKt.IsEnabledMessageCompanion(-2);
            this.ArtificialStackFrames.add(mediaFormat);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        }
    }

    final void ColorUtils() {
        if (!this.ArtificialStackFrames.isEmpty()) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = this.ArtificialStackFrames.getLast();
        }
        CircularIntArray circularIntArray = this.WakelockPlusApi;
        circularIntArray.FlutterError = circularIntArray.IsEnabledMessageCompanion;
        CircularIntArray circularIntArray2 = this.Messages_gKt;
        circularIntArray2.FlutterError = circularIntArray2.IsEnabledMessageCompanion;
        this.WakelockPlusApiCompanion.clear();
        this.ArtificialStackFrames.clear();
    }

    private void IsEnabledMessage() {
        IllegalStateException illegalStateException = this.WakelockPlusApiCompanioncodec2;
        if (illegalStateException != null) {
            this.WakelockPlusApiCompanioncodec2 = null;
            throw illegalStateException;
        }
        MediaCodec.CodecException codecException = this.WakelockPlusApiCodec;
        if (codecException != null) {
            this.WakelockPlusApiCodec = null;
            throw codecException;
        }
        MediaCodec.CryptoException cryptoException = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (cryptoException == null) {
            return;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
        throw cryptoException;
    }

    public static /* synthetic */ void FlutterError(AsynchronousMediaCodecCallback asynchronousMediaCodecCallback) {
        synchronized (asynchronousMediaCodecCallback.FlutterError) {
            if (asynchronousMediaCodecCallback.ToggleMessageCompanion) {
                return;
            }
            long j = asynchronousMediaCodecCallback.ColorUtilsCompanion - 1;
            asynchronousMediaCodecCallback.ColorUtilsCompanion = j;
            if (j > 0) {
                return;
            }
            if (j >= 0) {
                asynchronousMediaCodecCallback.ColorUtils();
                return;
            }
            IllegalStateException illegalStateException = new IllegalStateException();
            synchronized (asynchronousMediaCodecCallback.FlutterError) {
                asynchronousMediaCodecCallback.WakelockPlusApiCompanioncodec2 = illegalStateException;
            }
        }
    }
}
