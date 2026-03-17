package androidx.media3.extractor.mp4;

import androidx.media3.extractor.SniffFailure;

/* JADX INFO: loaded from: classes6.dex */
public final class AtomSizeTooSmallSniffFailure implements SniffFailure {
    public final long ColorUtils;
    public final int ColorUtilsCompanion;
    public final int IsEnabledMessageCompanion;

    public AtomSizeTooSmallSniffFailure(int i, long j, int i2) {
        this.ColorUtilsCompanion = i;
        this.ColorUtils = j;
        this.IsEnabledMessageCompanion = i2;
    }
}
