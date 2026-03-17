package com.appsamurai.storyly.exoplayer2.core.source.chunk;

/* JADX INFO: loaded from: classes9.dex */
public final class ChunkHolder {
    public Chunk chunk;
    public boolean endOfStream;

    public final void clear() {
        this.chunk = null;
        this.endOfStream = false;
    }
}
