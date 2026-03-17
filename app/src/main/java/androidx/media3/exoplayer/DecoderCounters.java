package androidx.media3.exoplayer;

import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes6.dex */
public final class DecoderCounters {
    public int ArtificialStackFrames;
    public int ColorUtils;
    public int ColorUtilsCompanion;
    public int FlutterError;
    public int IsEnabledMessage;
    public int IsEnabledMessageCompanion;
    public int Messages_gKt;
    public int ToggleMessage;
    public int ToggleMessageCompanion;
    public int WakelockPlusApi;
    public int WakelockPlusApiCompanion;
    public long WakelockPlusApiCompanionExternalSyntheticLambda0;

    public final void ColorUtilsCompanion() {
        synchronized (this) {
        }
    }

    public final String toString() {
        return Util.IsEnabledMessage("DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", Integer.valueOf(this.IsEnabledMessage), Integer.valueOf(this.ColorUtilsCompanion), Integer.valueOf(this.WakelockPlusApiCompanion), Integer.valueOf(this.WakelockPlusApi), Integer.valueOf(this.ToggleMessage), Integer.valueOf(this.ToggleMessageCompanion), Integer.valueOf(this.IsEnabledMessageCompanion), Integer.valueOf(this.ColorUtils), Integer.valueOf(this.Messages_gKt), Integer.valueOf(this.FlutterError), Long.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda0), Integer.valueOf(this.ArtificialStackFrames));
    }
}
