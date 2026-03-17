package com.appsamurai.storyly.exoplayer2.extractor.text.ssa;

import com.appsamurai.storyly.exoplayer2.common.text.Cue;
import com.appsamurai.storyly.exoplayer2.common.util.Assertions;
import com.appsamurai.storyly.exoplayer2.common.util.Util;
import com.appsamurai.storyly.exoplayer2.extractor.text.Subtitle;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class SsaSubtitle implements Subtitle {
    private final List<Long> cueTimesUs;
    private final List<List<Cue>> cues;

    public SsaSubtitle(List<List<Cue>> list, List<Long> list2) {
        this.cues = list;
        this.cueTimesUs = list2;
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.text.Subtitle
    public final int getNextEventTimeIndex(long j) {
        int iBinarySearchCeil = Util.binarySearchCeil((List<? extends Comparable<? super Long>>) this.cueTimesUs, Long.valueOf(j), false, false);
        if (iBinarySearchCeil >= this.cueTimesUs.size()) {
            return -1;
        }
        return iBinarySearchCeil;
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.text.Subtitle
    public final int getEventTimeCount() {
        return this.cueTimesUs.size();
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.text.Subtitle
    public final long getEventTime(int i) {
        Assertions.checkArgument(i >= 0);
        Assertions.checkArgument(i < this.cueTimesUs.size());
        return this.cueTimesUs.get(i).longValue();
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.text.Subtitle
    public final List<Cue> getCues(long j) {
        int iBinarySearchFloor = Util.binarySearchFloor((List<? extends Comparable<? super Long>>) this.cueTimesUs, Long.valueOf(j), true, false);
        if (iBinarySearchFloor == -1) {
            return Collections.emptyList();
        }
        return this.cues.get(iBinarySearchFloor);
    }
}
