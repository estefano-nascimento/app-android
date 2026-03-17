package com.appsamurai.storyly.exoplayer2.extractor.extractor.mp3;

import com.appsamurai.storyly.exoplayer2.extractor.audio.MpegAudioUtil;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ConstantBitrateSeekMap;

/* JADX INFO: loaded from: classes4.dex */
final class ConstantBitrateSeeker extends ConstantBitrateSeekMap implements Seeker {
    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.mp3.Seeker
    public final long getDataEndPosition() {
        return -1L;
    }

    public ConstantBitrateSeeker(long j, long j2, MpegAudioUtil.Header header, boolean z) {
        super(j, j2, header.bitrate, header.frameSize, z);
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.mp3.Seeker
    public final long getTimeUs(long j) {
        return getTimeUsAtPosition(j);
    }
}
