package androidx.media3.decoder;

import androidx.media3.decoder.DecoderOutputBuffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class VideoDecoderOutputBuffer extends DecoderOutputBuffer {
    public int ColorUtilsCompanion;
    public int[] Messages_gKt;
    public ByteBuffer[] ToggleMessage;
    public final DecoderOutputBuffer.Owner<VideoDecoderOutputBuffer> ToggleMessageCompanion;
    public int WakelockPlusApi;
    public int WakelockPlusApiCompanion;

    @Override // androidx.media3.decoder.DecoderOutputBuffer
    public final void ColorUtilsCompanion() {
        this.ToggleMessageCompanion.IsEnabledMessage(this);
    }
}
