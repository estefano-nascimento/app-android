package androidx.media3.exoplayer.mediacodec;

import androidx.media3.common.util.Assertions;
import androidx.media3.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
final class BatchBuffer extends DecoderInputBuffer {
    long Messages_gKt;
    int WakelockPlusApi;
    int WakelockPlusApiCompanion;

    public BatchBuffer() {
        super(2);
        this.WakelockPlusApi = 32;
    }

    @Override // androidx.media3.decoder.DecoderInputBuffer, androidx.media3.decoder.Buffer
    public final void FlutterError() {
        super.FlutterError();
        this.WakelockPlusApiCompanion = 0;
    }

    public final boolean FlutterError(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        Assertions.ColorUtilsCompanion(!decoderInputBuffer.IsEnabledMessageCompanion());
        Assertions.ColorUtilsCompanion(!((decoderInputBuffer.IsEnabledMessage & 268435456) == 268435456));
        Assertions.ColorUtilsCompanion(!((decoderInputBuffer.IsEnabledMessage & 4) == 4));
        int i = this.WakelockPlusApiCompanion;
        if (i > 0 && (i >= this.WakelockPlusApi || ((byteBuffer = decoderInputBuffer.IsEnabledMessageCompanion) != null && this.IsEnabledMessageCompanion != null && this.IsEnabledMessageCompanion.position() + byteBuffer.remaining() > 3072000))) {
            return false;
        }
        int i2 = this.WakelockPlusApiCompanion;
        this.WakelockPlusApiCompanion = i2 + 1;
        if (i2 == 0) {
            this.ToggleMessage = decoderInputBuffer.ToggleMessage;
            if ((decoderInputBuffer.IsEnabledMessage & 1) == 1) {
                this.IsEnabledMessage = 1;
            }
        }
        ByteBuffer byteBuffer2 = decoderInputBuffer.IsEnabledMessageCompanion;
        if (byteBuffer2 != null) {
            ColorUtilsCompanion(byteBuffer2.remaining());
            this.IsEnabledMessageCompanion.put(byteBuffer2);
        }
        this.Messages_gKt = decoderInputBuffer.ToggleMessage;
        return true;
    }
}
