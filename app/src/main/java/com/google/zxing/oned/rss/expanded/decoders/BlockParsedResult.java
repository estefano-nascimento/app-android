package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: classes10.dex */
final class BlockParsedResult {
    private final DecodedInformation decodedInformation;
    private final boolean finished;

    BlockParsedResult(boolean z) {
        this(null, z);
    }

    BlockParsedResult(DecodedInformation decodedInformation, boolean z) {
        this.finished = z;
        this.decodedInformation = decodedInformation;
    }

    final boolean isFinished() {
        return this.finished;
    }

    final DecodedInformation getDecodedInformation() {
        return this.decodedInformation;
    }
}
