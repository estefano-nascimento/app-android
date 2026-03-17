package com.appsamurai.storyly.exoplayer2.extractor.text.ttml;

import com.appsamurai.storyly.exoplayer2.common.text.Cue;
import com.appsamurai.storyly.exoplayer2.common.util.Util;
import com.appsamurai.storyly.exoplayer2.extractor.text.Subtitle;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class TtmlSubtitle implements Subtitle {
    private final long[] eventTimesUs;
    private final Map<String, TtmlStyle> globalStyles;
    private final Map<String, String> imageMap;
    private final Map<String, TtmlRegion> regionMap;
    private final TtmlNode root;

    public TtmlSubtitle(TtmlNode ttmlNode, Map<String, TtmlStyle> map, Map<String, TtmlRegion> map2, Map<String, String> map3) {
        this.root = ttmlNode;
        this.regionMap = map2;
        this.imageMap = map3;
        this.globalStyles = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.eventTimesUs = ttmlNode.getEventTimesUs();
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.text.Subtitle
    public final int getNextEventTimeIndex(long j) {
        int iBinarySearchCeil = Util.binarySearchCeil(this.eventTimesUs, j, false, false);
        if (iBinarySearchCeil >= this.eventTimesUs.length) {
            return -1;
        }
        return iBinarySearchCeil;
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.text.Subtitle
    public final int getEventTimeCount() {
        return this.eventTimesUs.length;
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.text.Subtitle
    public final long getEventTime(int i) {
        return this.eventTimesUs[i];
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.text.Subtitle
    public final List<Cue> getCues(long j) {
        return this.root.getCues(j, this.globalStyles, this.regionMap, this.imageMap);
    }

    final TtmlNode getRoot() {
        return this.root;
    }

    final Map<String, TtmlStyle> getGlobalStyles() {
        return this.globalStyles;
    }
}
