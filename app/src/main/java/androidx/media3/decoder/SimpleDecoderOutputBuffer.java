package androidx.media3.decoder;

import androidx.media3.decoder.DecoderOutputBuffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleDecoderOutputBuffer extends DecoderOutputBuffer {
    public ByteBuffer ColorUtilsCompanion;
    private final DecoderOutputBuffer.Owner<SimpleDecoderOutputBuffer> ToggleMessage;

    @Override // androidx.media3.decoder.DecoderOutputBuffer, androidx.media3.decoder.Buffer
    public final void FlutterError() {
        super.FlutterError();
        ByteBuffer byteBuffer = this.ColorUtilsCompanion;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // androidx.media3.decoder.DecoderOutputBuffer
    public final void ColorUtilsCompanion() {
        this.ToggleMessage.IsEnabledMessage(this);
    }
}
