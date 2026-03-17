package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoInfo;
import androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import com.google.common.base.Supplier;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
final class AsynchronousMediaCodecAdapter implements MediaCodecAdapter {
    private boolean ColorUtils;
    private final MediaCodec ColorUtilsCompanion;
    private final AsynchronousMediaCodecCallback FlutterError;
    private final MediaCodecBufferEnqueuer IsEnabledMessage;
    private int IsEnabledMessageCompanion;

    /* synthetic */ AsynchronousMediaCodecAdapter(MediaCodec mediaCodec, HandlerThread handlerThread, MediaCodecBufferEnqueuer mediaCodecBufferEnqueuer, byte b) {
        this(mediaCodec, handlerThread, mediaCodecBufferEnqueuer);
    }

    static /* synthetic */ void IsEnabledMessage(AsynchronousMediaCodecAdapter asynchronousMediaCodecAdapter, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        AsynchronousMediaCodecCallback asynchronousMediaCodecCallback = asynchronousMediaCodecAdapter.FlutterError;
        MediaCodec mediaCodec = asynchronousMediaCodecAdapter.ColorUtilsCompanion;
        Assertions.FlutterError(asynchronousMediaCodecCallback.ColorUtils == null);
        asynchronousMediaCodecCallback.IsEnabledMessageCompanion.start();
        Handler handler = new Handler(asynchronousMediaCodecCallback.IsEnabledMessageCompanion.getLooper());
        mediaCodec.setCallback(asynchronousMediaCodecCallback, handler);
        asynchronousMediaCodecCallback.ColorUtils = handler;
        TraceUtil.IsEnabledMessageCompanion("configureCodec");
        asynchronousMediaCodecAdapter.ColorUtilsCompanion.configure(mediaFormat, surface, mediaCrypto, i);
        TraceUtil.IsEnabledMessage();
        asynchronousMediaCodecAdapter.IsEnabledMessage.IsEnabledMessage();
        TraceUtil.IsEnabledMessageCompanion("startCodec");
        asynchronousMediaCodecAdapter.ColorUtilsCompanion.start();
        TraceUtil.IsEnabledMessage();
        asynchronousMediaCodecAdapter.IsEnabledMessageCompanion = 1;
    }

    public static final class Factory implements MediaCodecAdapter.Factory {
        private final Supplier<HandlerThread> ColorUtils;
        private final Supplier<HandlerThread> ColorUtilsCompanion;
        boolean IsEnabledMessage;

        public Factory(final int i) {
            this(new Supplier() { // from class: androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter$Factory$$ExternalSyntheticLambda0
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return AsynchronousMediaCodecAdapter.Factory.IsEnabledMessageCompanion(i);
                }
            }, new Supplier() { // from class: androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter$Factory$$ExternalSyntheticLambda1
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return AsynchronousMediaCodecAdapter.Factory.FlutterError(i);
                }
            });
        }

        static /* synthetic */ HandlerThread IsEnabledMessageCompanion(int i) {
            return new HandlerThread(AsynchronousMediaCodecAdapter.ColorUtilsCompanion(i));
        }

        static /* synthetic */ HandlerThread FlutterError(int i) {
            return new HandlerThread(AsynchronousMediaCodecAdapter.IsEnabledMessageCompanion(i));
        }

        private Factory(Supplier<HandlerThread> supplier, Supplier<HandlerThread> supplier2) {
            this.ColorUtils = supplier;
            this.ColorUtilsCompanion = supplier2;
            this.IsEnabledMessage = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x003f A[Catch: Exception -> 0x006b, TryCatch #1 {Exception -> 0x006b, blocks: (B:4:0x001a, B:6:0x0020, B:9:0x0029, B:11:0x002f, B:13:0x0037, B:15:0x004d, B:14:0x003f), top: B:31:0x001a }] */
        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.Factory
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter IsEnabledMessageCompanion(androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.Configuration r8) throws java.lang.Exception {
            /*
                r7 = this;
                androidx.media3.exoplayer.mediacodec.MediaCodecInfo r0 = r8.FlutterError
                java.lang.String r0 = r0.WakelockPlusApi
                r1 = 0
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6d
                java.lang.String r3 = "createCodec:"
                r2.<init>(r3)     // Catch: java.lang.Exception -> L6d
                r2.append(r0)     // Catch: java.lang.Exception -> L6d
                java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L6d
                androidx.media3.common.util.TraceUtil.IsEnabledMessageCompanion(r2)     // Catch: java.lang.Exception -> L6d
                android.media.MediaCodec r0 = android.media.MediaCodec.createByCodecName(r0)     // Catch: java.lang.Exception -> L6d
                int r2 = r8.ColorUtils     // Catch: java.lang.Exception -> L6b
                boolean r3 = r7.IsEnabledMessage     // Catch: java.lang.Exception -> L6b
                if (r3 == 0) goto L3f
                androidx.media3.common.Format r3 = r8.IsEnabledMessageCompanion     // Catch: java.lang.Exception -> L6b
                int r4 = androidx.media3.common.util.Util.ToggleMessage     // Catch: java.lang.Exception -> L6b
                r5 = 34
                if (r4 >= r5) goto L29
                goto L3f
            L29:
                int r4 = androidx.media3.common.util.Util.ToggleMessage     // Catch: java.lang.Exception -> L6b
                r5 = 35
                if (r4 >= r5) goto L37
                java.lang.String r3 = r3.MediaBrowserCompatApi21Impl     // Catch: java.lang.Exception -> L6b
                boolean r3 = androidx.media3.common.MimeTypes.WakelockPlusApiCompanion(r3)     // Catch: java.lang.Exception -> L6b
                if (r3 == 0) goto L3f
            L37:
                androidx.media3.exoplayer.mediacodec.SynchronousMediaCodecBufferEnqueuer r3 = new androidx.media3.exoplayer.mediacodec.SynchronousMediaCodecBufferEnqueuer     // Catch: java.lang.Exception -> L6b
                r3.<init>(r0)     // Catch: java.lang.Exception -> L6b
                r2 = r2 | 4
                goto L4d
            L3f:
                com.google.common.base.Supplier<android.os.HandlerThread> r3 = r7.ColorUtilsCompanion     // Catch: java.lang.Exception -> L6b
                androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecBufferEnqueuer r4 = new androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecBufferEnqueuer     // Catch: java.lang.Exception -> L6b
                java.lang.Object r3 = r3.get()     // Catch: java.lang.Exception -> L6b
                android.os.HandlerThread r3 = (android.os.HandlerThread) r3     // Catch: java.lang.Exception -> L6b
                r4.<init>(r0, r3)     // Catch: java.lang.Exception -> L6b
                r3 = r4
            L4d:
                androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter r4 = new androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter     // Catch: java.lang.Exception -> L6b
                com.google.common.base.Supplier<android.os.HandlerThread> r5 = r7.ColorUtils     // Catch: java.lang.Exception -> L6b
                java.lang.Object r5 = r5.get()     // Catch: java.lang.Exception -> L6b
                android.os.HandlerThread r5 = (android.os.HandlerThread) r5     // Catch: java.lang.Exception -> L6b
                r6 = 0
                r4.<init>(r0, r5, r3, r6)     // Catch: java.lang.Exception -> L6b
                androidx.media3.common.util.TraceUtil.IsEnabledMessage()     // Catch: java.lang.Exception -> L68
                android.media.MediaFormat r1 = r8.IsEnabledMessage     // Catch: java.lang.Exception -> L68
                android.view.Surface r3 = r8.Messages_gKt     // Catch: java.lang.Exception -> L68
                android.media.MediaCrypto r8 = r8.ColorUtilsCompanion     // Catch: java.lang.Exception -> L68
                androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter.IsEnabledMessage(r4, r1, r3, r8, r2)     // Catch: java.lang.Exception -> L68
                return r4
            L68:
                r8 = move-exception
                r1 = r4
                goto L6f
            L6b:
                r8 = move-exception
                goto L6f
            L6d:
                r8 = move-exception
                r0 = r1
            L6f:
                if (r1 != 0) goto L77
                if (r0 == 0) goto L7a
                r0.release()
                goto L7a
            L77:
                r1.IsEnabledMessageCompanion()
            L7a:
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter.Factory.IsEnabledMessageCompanion(androidx.media3.exoplayer.mediacodec.MediaCodecAdapter$Configuration):androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter");
        }
    }

    private AsynchronousMediaCodecAdapter(MediaCodec mediaCodec, HandlerThread handlerThread, MediaCodecBufferEnqueuer mediaCodecBufferEnqueuer) {
        this.ColorUtilsCompanion = mediaCodec;
        this.FlutterError = new AsynchronousMediaCodecCallback(handlerThread);
        this.IsEnabledMessage = mediaCodecBufferEnqueuer;
        this.IsEnabledMessageCompanion = 0;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void FlutterError(int i, int i2, long j, int i3) {
        this.IsEnabledMessage.IsEnabledMessageCompanion(i, 0, i2, j, i3);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void FlutterError(int i, CryptoInfo cryptoInfo, long j, int i2) {
        this.IsEnabledMessage.IsEnabledMessage(i, 0, cryptoInfo, j, i2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void ColorUtils(int i, boolean z) {
        this.ColorUtilsCompanion.releaseOutputBuffer(i, z);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void FlutterError(int i, long j) {
        this.ColorUtilsCompanion.releaseOutputBuffer(i, j);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final int ColorUtilsCompanion() {
        this.IsEnabledMessage.IsEnabledMessageCompanion();
        return this.FlutterError.ColorUtilsCompanion();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final int ColorUtilsCompanion(MediaCodec.BufferInfo bufferInfo) {
        this.IsEnabledMessage.IsEnabledMessageCompanion();
        return this.FlutterError.IsEnabledMessage(bufferInfo);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final MediaFormat IsEnabledMessage() {
        return this.FlutterError.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final ByteBuffer IsEnabledMessage(int i) {
        return this.ColorUtilsCompanion.getInputBuffer(i);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final ByteBuffer ColorUtils(int i) {
        return this.ColorUtilsCompanion.getOutputBuffer(i);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void ColorUtils() {
        this.IsEnabledMessage.FlutterError();
        this.ColorUtilsCompanion.flush();
        final AsynchronousMediaCodecCallback asynchronousMediaCodecCallback = this.FlutterError;
        synchronized (asynchronousMediaCodecCallback.FlutterError) {
            asynchronousMediaCodecCallback.ColorUtilsCompanion++;
            ((Handler) Util.ColorUtilsCompanion(asynchronousMediaCodecCallback.ColorUtils)).post(new Runnable() { // from class: androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecCallback$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AsynchronousMediaCodecCallback.FlutterError(asynchronousMediaCodecCallback);
                }
            });
        }
        this.ColorUtilsCompanion.start();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void IsEnabledMessageCompanion() {
        try {
            if (this.IsEnabledMessageCompanion == 1) {
                this.IsEnabledMessage.ColorUtils();
                AsynchronousMediaCodecCallback asynchronousMediaCodecCallback = this.FlutterError;
                synchronized (asynchronousMediaCodecCallback.FlutterError) {
                    asynchronousMediaCodecCallback.ToggleMessageCompanion = true;
                    asynchronousMediaCodecCallback.IsEnabledMessageCompanion.quit();
                    asynchronousMediaCodecCallback.ColorUtils();
                }
            }
            this.IsEnabledMessageCompanion = 2;
            if (this.ColorUtils) {
                return;
            }
            try {
                if (Util.ToggleMessage >= 30 && Util.ToggleMessage < 33) {
                    this.ColorUtilsCompanion.stop();
                }
            } finally {
            }
        } catch (Throwable th) {
            if (!this.ColorUtils) {
                try {
                    if (Util.ToggleMessage >= 30 && Util.ToggleMessage < 33) {
                        this.ColorUtilsCompanion.stop();
                    }
                } finally {
                }
            }
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void FlutterError(final MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, Handler handler) {
        this.ColorUtilsCompanion.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter$$ExternalSyntheticLambda1
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                onFrameRenderedListener.ColorUtils(this.ColorUtils, j, j2);
            }
        }, handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final boolean IsEnabledMessage(MediaCodecAdapter.OnBufferAvailableListener onBufferAvailableListener) {
        AsynchronousMediaCodecCallback asynchronousMediaCodecCallback = this.FlutterError;
        synchronized (asynchronousMediaCodecCallback.FlutterError) {
            asynchronousMediaCodecCallback.IsEnabledMessage = onBufferAvailableListener;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void ColorUtilsCompanion(Surface surface) {
        this.ColorUtilsCompanion.setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void ColorUtils(Bundle bundle) {
        this.IsEnabledMessage.ColorUtilsCompanion(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public final void FlutterError(int i) {
        this.ColorUtilsCompanion.setVideoScalingMode(i);
    }

    private static String FlutterError(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    static /* synthetic */ String IsEnabledMessageCompanion(int i) {
        return FlutterError(i, "ExoPlayer:MediaCodecQueueingThread:");
    }

    static /* synthetic */ String ColorUtilsCompanion(int i) {
        return FlutterError(i, "ExoPlayer:MediaCodecAsyncAdapter:");
    }
}
