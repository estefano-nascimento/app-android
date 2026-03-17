package com.appsamurai.storyly.exoplayer2.extractor.extractor.avi;

import com.appsamurai.storyly.exoplayer2.common.util.ParsableByteArray;

/* JADX INFO: loaded from: classes4.dex */
final class StreamNameChunk implements AviChunk {
    public final String name;

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.avi.AviChunk
    public final int getType() {
        return AviExtractor.FOURCC_strn;
    }

    public static StreamNameChunk parseFrom(ParsableByteArray parsableByteArray) {
        return new StreamNameChunk(parsableByteArray.readString(parsableByteArray.bytesLeft()));
    }

    private StreamNameChunk(String str) {
        this.name = str;
    }
}
