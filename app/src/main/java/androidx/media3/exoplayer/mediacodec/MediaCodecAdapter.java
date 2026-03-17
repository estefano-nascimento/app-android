package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.media3.common.Format;
import androidx.media3.decoder.CryptoInfo;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public interface MediaCodecAdapter {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.mediacodec.MediaCodecAdapter$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean ColorUtilsCompanion() {
            return false;
        }
    }

    public interface OnBufferAvailableListener {
        void FlutterError();

        void IsEnabledMessage();
    }

    public interface OnFrameRenderedListener {
        void ColorUtils(MediaCodecAdapter mediaCodecAdapter, long j, long j2);
    }

    ByteBuffer ColorUtils(int i);

    void ColorUtils();

    void ColorUtils(int i, boolean z);

    void ColorUtils(Bundle bundle);

    int ColorUtilsCompanion();

    int ColorUtilsCompanion(MediaCodec.BufferInfo bufferInfo);

    void ColorUtilsCompanion(Surface surface);

    void FlutterError(int i);

    void FlutterError(int i, int i2, long j, int i3);

    void FlutterError(int i, long j);

    void FlutterError(int i, CryptoInfo cryptoInfo, long j, int i2);

    void FlutterError(OnFrameRenderedListener onFrameRenderedListener, Handler handler);

    MediaFormat IsEnabledMessage();

    ByteBuffer IsEnabledMessage(int i);

    boolean IsEnabledMessage(OnBufferAvailableListener onBufferAvailableListener);

    void IsEnabledMessageCompanion();

    public static final class Configuration {
        public final int ColorUtils = 0;
        public final MediaCrypto ColorUtilsCompanion;
        public final MediaCodecInfo FlutterError;
        public final MediaFormat IsEnabledMessage;
        public final Format IsEnabledMessageCompanion;
        public final Surface Messages_gKt;

        public static Configuration IsEnabledMessageCompanion(MediaCodecInfo mediaCodecInfo, MediaFormat mediaFormat, Format format, MediaCrypto mediaCrypto) {
            return new Configuration(mediaCodecInfo, mediaFormat, format, null, mediaCrypto);
        }

        public static Configuration IsEnabledMessage(MediaCodecInfo mediaCodecInfo, MediaFormat mediaFormat, Format format, Surface surface, MediaCrypto mediaCrypto) {
            return new Configuration(mediaCodecInfo, mediaFormat, format, surface, mediaCrypto);
        }

        private Configuration(MediaCodecInfo mediaCodecInfo, MediaFormat mediaFormat, Format format, Surface surface, MediaCrypto mediaCrypto) {
            this.FlutterError = mediaCodecInfo;
            this.IsEnabledMessage = mediaFormat;
            this.IsEnabledMessageCompanion = format;
            this.Messages_gKt = surface;
            this.ColorUtilsCompanion = mediaCrypto;
        }
    }

    public interface Factory {

        @Deprecated
        public static final Factory FlutterError = new DefaultMediaCodecAdapterFactory();

        MediaCodecAdapter IsEnabledMessageCompanion(Configuration configuration) throws IOException;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.mediacodec.MediaCodecAdapter$Factory$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            static {
                Factory factory = Factory.FlutterError;
            }
        }
    }
}
