package androidx.media3.exoplayer.text;

import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.text.CuesWithTiming;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class MergingCuesResolver implements CuesResolver {
    private static final Ordering<CuesWithTiming> IsEnabledMessageCompanion = Ordering.natural().onResultOf(new Function() { // from class: androidx.media3.exoplayer.text.MergingCuesResolver$$ExternalSyntheticLambda0
        @Override // com.google.common.base.Function
        public final Object apply(Object obj) {
            return Long.valueOf(((CuesWithTiming) obj).ColorUtils);
        }
    }).compound(Ordering.natural().reverse().onResultOf(new Function() { // from class: androidx.media3.exoplayer.text.MergingCuesResolver$$ExternalSyntheticLambda1
        @Override // com.google.common.base.Function
        public final Object apply(Object obj) {
            return Long.valueOf(((CuesWithTiming) obj).ColorUtilsCompanion);
        }
    }));
    private final List<CuesWithTiming> IsEnabledMessage = new ArrayList();

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public final boolean ColorUtilsCompanion(CuesWithTiming cuesWithTiming, long j) {
        Assertions.ColorUtilsCompanion(cuesWithTiming.ColorUtils != C.TIME_UNSET);
        Assertions.ColorUtilsCompanion(cuesWithTiming.ColorUtilsCompanion != C.TIME_UNSET);
        boolean z = cuesWithTiming.ColorUtils <= j && j < cuesWithTiming.FlutterError;
        for (int size = this.IsEnabledMessage.size() - 1; size >= 0; size--) {
            if (cuesWithTiming.ColorUtils >= this.IsEnabledMessage.get(size).ColorUtils) {
                this.IsEnabledMessage.add(size + 1, cuesWithTiming);
                return z;
            }
        }
        this.IsEnabledMessage.add(0, cuesWithTiming);
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.exoplayer.text.CuesResolver
    public final ImmutableList<Cue> ColorUtils(long j) {
        if (!this.IsEnabledMessage.isEmpty()) {
            if (j >= this.IsEnabledMessage.get(0).ColorUtils) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
                    CuesWithTiming cuesWithTiming = this.IsEnabledMessage.get(i);
                    if (j >= cuesWithTiming.ColorUtils && j < cuesWithTiming.FlutterError) {
                        arrayList.add(cuesWithTiming);
                    }
                    if (j < cuesWithTiming.ColorUtils) {
                        break;
                    }
                }
                ImmutableList immutableListSortedCopyOf = ImmutableList.sortedCopyOf(IsEnabledMessageCompanion, arrayList);
                ImmutableList.Builder builder = ImmutableList.builder();
                for (int i2 = 0; i2 < immutableListSortedCopyOf.size(); i2++) {
                    builder.addAll((Iterable) ((CuesWithTiming) immutableListSortedCopyOf.get(i2)).IsEnabledMessage);
                }
                return builder.build();
            }
        }
        return ImmutableList.of();
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public final void ColorUtilsCompanion(long j) {
        int i = 0;
        while (i < this.IsEnabledMessage.size()) {
            long j2 = this.IsEnabledMessage.get(i).ColorUtils;
            if (j > j2 && j > this.IsEnabledMessage.get(i).FlutterError) {
                this.IsEnabledMessage.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public final long IsEnabledMessageCompanion(long j) {
        if (this.IsEnabledMessage.isEmpty()) {
            return C.TIME_UNSET;
        }
        if (j < this.IsEnabledMessage.get(0).ColorUtils) {
            return C.TIME_UNSET;
        }
        long jMax = this.IsEnabledMessage.get(0).ColorUtils;
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            long j2 = this.IsEnabledMessage.get(i).ColorUtils;
            long j3 = this.IsEnabledMessage.get(i).FlutterError;
            if (j3 <= j) {
                jMax = Math.max(jMax, j3);
            } else {
                if (j2 > j) {
                    break;
                }
                jMax = Math.max(jMax, j2);
            }
        }
        return jMax;
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public final long IsEnabledMessage(long j) {
        int i = 0;
        long jMin = -9223372036854775807L;
        while (true) {
            if (i >= this.IsEnabledMessage.size()) {
                break;
            }
            long j2 = this.IsEnabledMessage.get(i).ColorUtils;
            long j3 = this.IsEnabledMessage.get(i).FlutterError;
            if (j < j2) {
                jMin = jMin != C.TIME_UNSET ? Math.min(jMin, j2) : j2;
            } else {
                if (j < j3) {
                    jMin = jMin == C.TIME_UNSET ? j3 : Math.min(jMin, j3);
                }
                i++;
            }
        }
        if (jMin == C.TIME_UNSET) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public final void ColorUtilsCompanion() {
        this.IsEnabledMessage.clear();
    }
}
