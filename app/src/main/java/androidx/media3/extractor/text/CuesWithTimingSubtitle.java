package androidx.media3.extractor.text;

import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class CuesWithTimingSubtitle implements Subtitle {
    private static final Ordering<CuesWithTiming> ColorUtilsCompanion = Ordering.natural().onResultOf(new Function() { // from class: androidx.media3.extractor.text.CuesWithTimingSubtitle$$ExternalSyntheticLambda0
        @Override // com.google.common.base.Function
        public final Object apply(Object obj) {
            return CuesWithTimingSubtitle.ColorUtilsCompanion((CuesWithTiming) obj);
        }
    });
    private final ImmutableList<ImmutableList<Cue>> ColorUtils;
    private final long[] FlutterError;

    @Override // androidx.media3.extractor.text.Subtitle
    public final /* synthetic */ List FlutterError(long j) {
        int iColorUtilsCompanion = Util.ColorUtilsCompanion(this.FlutterError, j, false);
        return iColorUtilsCompanion == -1 ? ImmutableList.of() : this.ColorUtils.get(iColorUtilsCompanion);
    }

    static /* synthetic */ Comparable ColorUtilsCompanion(CuesWithTiming cuesWithTiming) {
        long j = cuesWithTiming.ColorUtils;
        if (j == C.TIME_UNSET) {
            j = 0;
        }
        return Long.valueOf(j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public CuesWithTimingSubtitle(java.util.List<androidx.media3.extractor.text.CuesWithTiming> r19) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.CuesWithTimingSubtitle.<init>(java.util.List):void");
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final int IsEnabledMessageCompanion(long j) {
        int iColorUtils = Util.ColorUtils(this.FlutterError, j, false);
        if (iColorUtils >= this.ColorUtils.size()) {
            return -1;
        }
        return iColorUtils;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final int IsEnabledMessage() {
        return this.ColorUtils.size();
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final long IsEnabledMessage(int i) {
        Assertions.ColorUtilsCompanion(i < this.ColorUtils.size());
        return this.FlutterError[i];
    }
}
