package androidx.media3.exoplayer.source;

import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;

/* JADX INFO: loaded from: classes6.dex */
public final class EmptySampleStream implements SampleStream {
    @Override // androidx.media3.exoplayer.source.SampleStream
    public final boolean C_() {
        return true;
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public final void D_() {
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public final int FlutterError(long j) {
        return 0;
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public final int ColorUtilsCompanion(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
        decoderInputBuffer.IsEnabledMessage = 4;
        return -4;
    }
}
