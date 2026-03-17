package com.appsamurai.storyly.exoplayer2.core.source.chunk;

import com.appsamurai.storyly.exoplayer2.datasource.upstream.DataSpec;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public interface MediaChunkIterator {
    public static final MediaChunkIterator EMPTY = new MediaChunkIterator() { // from class: com.appsamurai.storyly.exoplayer2.core.source.chunk.MediaChunkIterator.1
        @Override // com.appsamurai.storyly.exoplayer2.core.source.chunk.MediaChunkIterator
        public boolean isEnded() {
            return true;
        }

        @Override // com.appsamurai.storyly.exoplayer2.core.source.chunk.MediaChunkIterator
        public boolean next() {
            return false;
        }

        @Override // com.appsamurai.storyly.exoplayer2.core.source.chunk.MediaChunkIterator
        public void reset() {
        }

        @Override // com.appsamurai.storyly.exoplayer2.core.source.chunk.MediaChunkIterator
        public DataSpec getDataSpec() {
            throw new NoSuchElementException();
        }

        @Override // com.appsamurai.storyly.exoplayer2.core.source.chunk.MediaChunkIterator
        public long getChunkStartTimeUs() {
            throw new NoSuchElementException();
        }

        @Override // com.appsamurai.storyly.exoplayer2.core.source.chunk.MediaChunkIterator
        public long getChunkEndTimeUs() {
            throw new NoSuchElementException();
        }
    };

    long getChunkEndTimeUs();

    long getChunkStartTimeUs();

    DataSpec getDataSpec();

    boolean isEnded();

    boolean next();

    void reset();
}
