package com.appsamurai.storyly.exoplayer2.core;

import com.appsamurai.storyly.exoplayer2.common.Timeline;
import com.appsamurai.storyly.exoplayer2.common.util.Util;
import com.appsamurai.storyly.exoplayer2.core.source.ShuffleOrder;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class PlaylistTimeline extends AbstractConcatenatedTimeline {
    private final HashMap<Object, Integer> childIndexByUid;
    private final int[] firstPeriodInChildIndices;
    private final int[] firstWindowInChildIndices;
    private final int periodCount;
    private final Timeline[] timelines;
    private final Object[] uids;
    private final int windowCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaylistTimeline(Collection<? extends MediaSourceInfoHolder> collection, ShuffleOrder shuffleOrder) {
        super(false, shuffleOrder);
        int windowCount = 0;
        int size = collection.size();
        this.firstPeriodInChildIndices = new int[size];
        this.firstWindowInChildIndices = new int[size];
        this.timelines = new Timeline[size];
        this.uids = new Object[size];
        this.childIndexByUid = new HashMap<>();
        int periodCount = 0;
        int i = 0;
        for (MediaSourceInfoHolder mediaSourceInfoHolder : collection) {
            this.timelines[i] = mediaSourceInfoHolder.getTimeline();
            this.firstWindowInChildIndices[i] = windowCount;
            this.firstPeriodInChildIndices[i] = periodCount;
            windowCount += this.timelines[i].getWindowCount();
            periodCount += this.timelines[i].getPeriodCount();
            this.uids[i] = mediaSourceInfoHolder.getUid();
            this.childIndexByUid.put(this.uids[i], Integer.valueOf(i));
            i++;
        }
        this.windowCount = windowCount;
        this.periodCount = periodCount;
    }

    final List<Timeline> getChildTimelines() {
        return Arrays.asList(this.timelines);
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.AbstractConcatenatedTimeline
    protected final int getChildIndexByPeriodIndex(int i) {
        return Util.binarySearchFloor(this.firstPeriodInChildIndices, i + 1, false, false);
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.AbstractConcatenatedTimeline
    protected final int getChildIndexByWindowIndex(int i) {
        return Util.binarySearchFloor(this.firstWindowInChildIndices, i + 1, false, false);
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.AbstractConcatenatedTimeline
    protected final int getChildIndexByChildUid(Object obj) {
        Integer num = this.childIndexByUid.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.AbstractConcatenatedTimeline
    protected final Timeline getTimelineByChildIndex(int i) {
        return this.timelines[i];
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.AbstractConcatenatedTimeline
    protected final int getFirstPeriodIndexByChildIndex(int i) {
        return this.firstPeriodInChildIndices[i];
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.AbstractConcatenatedTimeline
    protected final int getFirstWindowIndexByChildIndex(int i) {
        return this.firstWindowInChildIndices[i];
    }

    @Override // com.appsamurai.storyly.exoplayer2.core.AbstractConcatenatedTimeline
    protected final Object getChildUidByChildIndex(int i) {
        return this.uids[i];
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Timeline
    public final int getWindowCount() {
        return this.windowCount;
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Timeline
    public final int getPeriodCount() {
        return this.periodCount;
    }
}
