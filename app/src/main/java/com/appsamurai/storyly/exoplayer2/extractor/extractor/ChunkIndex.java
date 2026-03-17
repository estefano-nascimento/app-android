package com.appsamurai.storyly.exoplayer2.extractor.extractor;

import com.appsamurai.storyly.exoplayer2.common.util.Util;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.SeekMap;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ChunkIndex implements SeekMap {
    private final long durationUs;
    public final long[] durationsUs;
    public final int length;
    public final long[] offsets;
    public final int[] sizes;
    public final long[] timesUs;

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.SeekMap
    public final boolean isSeekable() {
        return true;
    }

    public ChunkIndex(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.sizes = iArr;
        this.offsets = jArr;
        this.durationsUs = jArr2;
        this.timesUs = jArr3;
        int length = iArr.length;
        this.length = length;
        if (length <= 0) {
            this.durationUs = 0L;
        } else {
            int i = length - 1;
            this.durationUs = jArr2[i] + jArr3[i];
        }
    }

    public final int getChunkIndex(long j) {
        return Util.binarySearchFloor(this.timesUs, j, true, true);
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.SeekMap
    public final SeekMap.SeekPoints getSeekPoints(long j) {
        int chunkIndex = getChunkIndex(j);
        SeekPoint seekPoint = new SeekPoint(this.timesUs[chunkIndex], this.offsets[chunkIndex]);
        if (seekPoint.timeUs >= j || chunkIndex == this.length - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i = chunkIndex + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.timesUs[i], this.offsets[i]));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChunkIndex(length=");
        sb.append(this.length);
        sb.append(", sizes=");
        sb.append(Arrays.toString(this.sizes));
        sb.append(", offsets=");
        sb.append(Arrays.toString(this.offsets));
        sb.append(", timeUs=");
        sb.append(Arrays.toString(this.timesUs));
        sb.append(", durationsUs=");
        sb.append(Arrays.toString(this.durationsUs));
        sb.append(")");
        return sb.toString();
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.SeekMap
    public final long getDurationUs() {
        return this.durationUs;
    }
}
