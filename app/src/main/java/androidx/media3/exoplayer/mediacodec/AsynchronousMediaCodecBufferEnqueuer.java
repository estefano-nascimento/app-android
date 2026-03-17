package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.Util$$ExternalSyntheticApiModelOutline5;
import androidx.media3.decoder.CryptoInfo;
import androidx.transition.ImageViewUtils$$ExternalSyntheticApiModelOutline0;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
class AsynchronousMediaCodecBufferEnqueuer implements MediaCodecBufferEnqueuer {
    private static final ArrayDeque<MessageParams> ColorUtils = new ArrayDeque<>();
    private static final Object FlutterError = new Object();
    private Handler ColorUtilsCompanion;
    private final MediaCodec IsEnabledMessage;
    private final ConditionVariable IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private final HandlerThread ToggleMessageCompanion;
    private final AtomicReference<RuntimeException> WakelockPlusApiCompanion;

    public AsynchronousMediaCodecBufferEnqueuer(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new ConditionVariable());
    }

    private AsynchronousMediaCodecBufferEnqueuer(MediaCodec mediaCodec, HandlerThread handlerThread, ConditionVariable conditionVariable) {
        this.IsEnabledMessage = mediaCodec;
        this.ToggleMessageCompanion = handlerThread;
        this.IsEnabledMessageCompanion = conditionVariable;
        this.WakelockPlusApiCompanion = new AtomicReference<>();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecBufferEnqueuer
    public final void IsEnabledMessage() {
        if (this.Messages_gKt) {
            return;
        }
        this.ToggleMessageCompanion.start();
        this.ColorUtilsCompanion = new Handler(this.ToggleMessageCompanion.getLooper()) { // from class: androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecBufferEnqueuer.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                AsynchronousMediaCodecBufferEnqueuer.IsEnabledMessageCompanion(AsynchronousMediaCodecBufferEnqueuer.this, message);
            }
        };
        this.Messages_gKt = true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecBufferEnqueuer
    public final void IsEnabledMessageCompanion(int i, int i2, int i3, long j, int i4) {
        RuntimeException andSet = this.WakelockPlusApiCompanion.getAndSet(null);
        if (andSet == null) {
            MessageParams messageParamsToggleMessageCompanion = ToggleMessageCompanion();
            messageParamsToggleMessageCompanion.IsEnabledMessage = i;
            messageParamsToggleMessageCompanion.IsEnabledMessageCompanion = 0;
            messageParamsToggleMessageCompanion.WakelockPlusApiCompanion = i3;
            messageParamsToggleMessageCompanion.ColorUtils = j;
            messageParamsToggleMessageCompanion.FlutterError = i4;
            ((Handler) Util.ColorUtilsCompanion(this.ColorUtilsCompanion)).obtainMessage(1, messageParamsToggleMessageCompanion).sendToTarget();
            return;
        }
        throw andSet;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecBufferEnqueuer
    public final void IsEnabledMessage(int i, int i2, CryptoInfo cryptoInfo, long j, int i3) {
        RuntimeException andSet = this.WakelockPlusApiCompanion.getAndSet(null);
        if (andSet == null) {
            MessageParams messageParamsToggleMessageCompanion = ToggleMessageCompanion();
            messageParamsToggleMessageCompanion.IsEnabledMessage = i;
            messageParamsToggleMessageCompanion.IsEnabledMessageCompanion = 0;
            messageParamsToggleMessageCompanion.WakelockPlusApiCompanion = 0;
            messageParamsToggleMessageCompanion.ColorUtils = j;
            messageParamsToggleMessageCompanion.FlutterError = i3;
            MediaCodec.CryptoInfo cryptoInfo2 = messageParamsToggleMessageCompanion.ColorUtilsCompanion;
            cryptoInfo2.numSubSamples = cryptoInfo.WakelockPlusApi;
            cryptoInfo2.numBytesOfClearData = IsEnabledMessageCompanion(cryptoInfo.ToggleMessageCompanion, cryptoInfo2.numBytesOfClearData);
            cryptoInfo2.numBytesOfEncryptedData = IsEnabledMessageCompanion(cryptoInfo.Messages_gKt, cryptoInfo2.numBytesOfEncryptedData);
            cryptoInfo2.key = (byte[]) Assertions.FlutterError(IsEnabledMessageCompanion(cryptoInfo.IsEnabledMessage, cryptoInfo2.key));
            cryptoInfo2.iv = (byte[]) Assertions.FlutterError(IsEnabledMessageCompanion(cryptoInfo.ColorUtils, cryptoInfo2.iv));
            cryptoInfo2.mode = cryptoInfo.WakelockPlusApiCompanion;
            if (Util.ToggleMessage >= 24) {
                ImageViewUtils$$ExternalSyntheticApiModelOutline0.ColorUtils();
                cryptoInfo2.setPattern(Util$$ExternalSyntheticApiModelOutline5.lr_(cryptoInfo.ColorUtilsCompanion, cryptoInfo.FlutterError));
            }
            ((Handler) Util.ColorUtilsCompanion(this.ColorUtilsCompanion)).obtainMessage(2, messageParamsToggleMessageCompanion).sendToTarget();
            return;
        }
        throw andSet;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecBufferEnqueuer
    public final void ColorUtilsCompanion(Bundle bundle) {
        RuntimeException andSet = this.WakelockPlusApiCompanion.getAndSet(null);
        if (andSet == null) {
            ((Handler) Util.ColorUtilsCompanion(this.ColorUtilsCompanion)).obtainMessage(4, bundle).sendToTarget();
            return;
        }
        throw andSet;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecBufferEnqueuer
    public final void FlutterError() {
        if (this.Messages_gKt) {
            try {
                ColorUtilsCompanion();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecBufferEnqueuer
    public final void IsEnabledMessageCompanion() {
        RuntimeException andSet = this.WakelockPlusApiCompanion.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    private void ColorUtilsCompanion() throws InterruptedException {
        ((Handler) Assertions.FlutterError(this.ColorUtilsCompanion)).removeCallbacksAndMessages(null);
        this.IsEnabledMessageCompanion.IsEnabledMessage();
        ((Handler) Assertions.FlutterError(this.ColorUtilsCompanion)).obtainMessage(3).sendToTarget();
        ConditionVariable conditionVariable = this.IsEnabledMessageCompanion;
        synchronized (conditionVariable) {
            while (!conditionVariable.ColorUtilsCompanion) {
                conditionVariable.wait();
            }
        }
    }

    private static MessageParams ToggleMessageCompanion() {
        ArrayDeque<MessageParams> arrayDeque = ColorUtils;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new MessageParams();
            }
            return arrayDeque.removeFirst();
        }
    }

    static class MessageParams {
        public long ColorUtils;
        public final MediaCodec.CryptoInfo ColorUtilsCompanion = new MediaCodec.CryptoInfo();
        public int FlutterError;
        public int IsEnabledMessage;
        public int IsEnabledMessageCompanion;
        public int WakelockPlusApiCompanion;

        MessageParams() {
        }
    }

    private static int[] IsEnabledMessageCompanion(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    private static byte[] IsEnabledMessageCompanion(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0081 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static /* synthetic */ void IsEnabledMessageCompanion(androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecBufferEnqueuer r10, android.os.Message r11) {
        /*
            int r0 = r11.what
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L59
            r1 = 2
            if (r0 == r1) goto L37
            r1 = 3
            if (r0 == r1) goto L31
            r1 = 4
            if (r0 == r1) goto L20
            java.util.concurrent.atomic.AtomicReference<java.lang.RuntimeException> r10 = r10.WakelockPlusApiCompanion
            int r11 = r11.what
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r11 = java.lang.String.valueOf(r11)
            r0.<init>(r11)
            androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(r10, r2, r0)
            goto L74
        L20:
            java.lang.Object r11 = r11.obj
            android.os.Bundle r11 = (android.os.Bundle) r11
            android.media.MediaCodec r0 = r10.IsEnabledMessage     // Catch: java.lang.RuntimeException -> L2a
            r0.setParameters(r11)     // Catch: java.lang.RuntimeException -> L2a
            goto L74
        L2a:
            r11 = move-exception
            java.util.concurrent.atomic.AtomicReference<java.lang.RuntimeException> r10 = r10.WakelockPlusApiCompanion
            androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(r10, r2, r11)
            goto L74
        L31:
            androidx.media3.common.util.ConditionVariable r10 = r10.IsEnabledMessageCompanion
            r10.IsEnabledMessageCompanion()
            goto L74
        L37:
            java.lang.Object r11 = r11.obj
            androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecBufferEnqueuer$MessageParams r11 = (androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecBufferEnqueuer.MessageParams) r11
            int r4 = r11.IsEnabledMessage
            int r5 = r11.IsEnabledMessageCompanion
            android.media.MediaCodec$CryptoInfo r6 = r11.ColorUtilsCompanion
            long r7 = r11.ColorUtils
            int r9 = r11.FlutterError
            java.lang.Object r0 = androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecBufferEnqueuer.FlutterError     // Catch: java.lang.RuntimeException -> L52
            monitor-enter(r0)     // Catch: java.lang.RuntimeException -> L52
            android.media.MediaCodec r3 = r10.IsEnabledMessage     // Catch: java.lang.Throwable -> L4f
            r3.queueSecureInputBuffer(r4, r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r0)
            goto L73
        L4f:
            r1 = move-exception
            monitor-exit(r0)
            throw r1     // Catch: java.lang.RuntimeException -> L52
        L52:
            r0 = move-exception
            java.util.concurrent.atomic.AtomicReference<java.lang.RuntimeException> r10 = r10.WakelockPlusApiCompanion
            androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(r10, r2, r0)
            goto L73
        L59:
            java.lang.Object r11 = r11.obj
            androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecBufferEnqueuer$MessageParams r11 = (androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecBufferEnqueuer.MessageParams) r11
            int r4 = r11.IsEnabledMessage
            int r5 = r11.IsEnabledMessageCompanion
            int r6 = r11.WakelockPlusApiCompanion
            long r7 = r11.ColorUtils
            int r9 = r11.FlutterError
            android.media.MediaCodec r3 = r10.IsEnabledMessage     // Catch: java.lang.RuntimeException -> L6d
            r3.queueInputBuffer(r4, r5, r6, r7, r9)     // Catch: java.lang.RuntimeException -> L6d
            goto L73
        L6d:
            r0 = move-exception
            java.util.concurrent.atomic.AtomicReference<java.lang.RuntimeException> r10 = r10.WakelockPlusApiCompanion
            androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(r10, r2, r0)
        L73:
            r2 = r11
        L74:
            if (r2 == 0) goto L81
            java.util.ArrayDeque<androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecBufferEnqueuer$MessageParams> r10 = androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecBufferEnqueuer.ColorUtils
            monitor-enter(r10)
            r10.add(r2)     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r10)
            return
        L7e:
            r11 = move-exception
            monitor-exit(r10)
            throw r11
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecBufferEnqueuer.IsEnabledMessageCompanion(androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecBufferEnqueuer, android.os.Message):void");
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecBufferEnqueuer
    public final void ColorUtils() {
        boolean z = this.Messages_gKt;
        if (z) {
            if (z) {
                try {
                    ColorUtilsCompanion();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(e);
                }
            }
            this.ToggleMessageCompanion.quit();
        }
        this.Messages_gKt = false;
    }
}
