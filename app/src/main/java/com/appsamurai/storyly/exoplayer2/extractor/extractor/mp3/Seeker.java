package com.appsamurai.storyly.exoplayer2.extractor.extractor.mp3;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.SeekMap;

/* JADX INFO: loaded from: classes4.dex */
interface Seeker extends SeekMap {
    long getDataEndPosition();

    long getTimeUs(long j);

    public static class UnseekableSeeker extends SeekMap.Unseekable implements Seeker {
        @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.mp3.Seeker
        public long getDataEndPosition() {
            return -1L;
        }

        @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.mp3.Seeker
        public long getTimeUs(long j) {
            return 0L;
        }

        public UnseekableSeeker() {
            super(C.TIME_UNSET);
        }
    }
}
