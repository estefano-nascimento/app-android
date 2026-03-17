package androidx.media3.common;

/* JADX INFO: loaded from: classes6.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final Timeline ColorUtils;
    public final int IsEnabledMessage = -1;
    public final long IsEnabledMessageCompanion = com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET;

    public IllegalSeekPositionException(Timeline timeline, int i, long j) {
        this.ColorUtils = timeline;
    }
}
