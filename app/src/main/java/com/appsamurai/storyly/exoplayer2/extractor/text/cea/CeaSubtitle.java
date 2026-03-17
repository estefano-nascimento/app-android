package com.appsamurai.storyly.exoplayer2.extractor.text.cea;

import com.appsamurai.storyly.exoplayer2.common.text.Cue;
import com.appsamurai.storyly.exoplayer2.common.util.Assertions;
import com.appsamurai.storyly.exoplayer2.extractor.text.Subtitle;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class CeaSubtitle implements Subtitle {
    private final List<Cue> cues;

    @Override // com.appsamurai.storyly.exoplayer2.extractor.text.Subtitle
    public final int getEventTimeCount() {
        return 1;
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.text.Subtitle
    public final int getNextEventTimeIndex(long j) {
        return j < 0 ? 0 : -1;
    }

    public CeaSubtitle(List<Cue> list) {
        this.cues = list;
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.text.Subtitle
    public final long getEventTime(int i) {
        Assertions.checkArgument(i == 0);
        return 0L;
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.text.Subtitle
    public final List<Cue> getCues(long j) {
        return j >= 0 ? this.cues : Collections.emptyList();
    }
}
