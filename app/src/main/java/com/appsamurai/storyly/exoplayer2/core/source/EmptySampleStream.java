package com.appsamurai.storyly.exoplayer2.core.source;

import com.appsamurai.storyly.exoplayer2.core.FormatHolder;
import com.appsamurai.storyly.exoplayer2.decoder.DecoderInputBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class EmptySampleStream implements SampleStream {
    @Override // com.appsamurai.storyly.exoplayer2.core.source.SampleStream
    public final boolean isReady() {
        return true;
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.source.SampleStream
    public final void maybeThrowError() {
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.source.SampleStream
    public final int skipData(long j) {
        return 0;
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.source.SampleStream
    public final int readData(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
        decoderInputBuffer.setFlags(4);
        return -4;
    }
}
