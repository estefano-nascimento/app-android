package androidx.media3.exoplayer.text;

import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.text.CuesWithTiming;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
final class ReplacingCuesResolver implements CuesResolver {
    private final ArrayList<CuesWithTiming> IsEnabledMessage = new ArrayList<>();

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public final boolean ColorUtilsCompanion(CuesWithTiming cuesWithTiming, long j) {
        Assertions.ColorUtilsCompanion(cuesWithTiming.ColorUtils != C.TIME_UNSET);
        boolean z = cuesWithTiming.ColorUtils <= j && (cuesWithTiming.FlutterError == C.TIME_UNSET || j < cuesWithTiming.FlutterError);
        for (int size = this.IsEnabledMessage.size() - 1; size >= 0; size--) {
            if (cuesWithTiming.ColorUtils >= this.IsEnabledMessage.get(size).ColorUtils) {
                this.IsEnabledMessage.add(size + 1, cuesWithTiming);
                return z;
            }
            if (this.IsEnabledMessage.get(size).ColorUtils <= j) {
                z = false;
            }
        }
        this.IsEnabledMessage.add(0, cuesWithTiming);
        return z;
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public final ImmutableList<Cue> ColorUtils(long j) {
        int iFlutterError = FlutterError(j);
        if (iFlutterError == 0) {
            return ImmutableList.of();
        }
        CuesWithTiming cuesWithTiming = this.IsEnabledMessage.get(iFlutterError - 1);
        if (cuesWithTiming.FlutterError == C.TIME_UNSET || j < cuesWithTiming.FlutterError) {
            return cuesWithTiming.IsEnabledMessage;
        }
        return ImmutableList.of();
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public final void ColorUtilsCompanion(long j) {
        int iFlutterError = FlutterError(j);
        if (iFlutterError > 0) {
            this.IsEnabledMessage.subList(0, iFlutterError).clear();
        }
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public final long IsEnabledMessageCompanion(long j) {
        if (this.IsEnabledMessage.isEmpty() || j < this.IsEnabledMessage.get(0).ColorUtils) {
            return C.TIME_UNSET;
        }
        for (int i = 1; i < this.IsEnabledMessage.size(); i++) {
            long j2 = this.IsEnabledMessage.get(i).ColorUtils;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                CuesWithTiming cuesWithTiming = this.IsEnabledMessage.get(i - 1);
                if (cuesWithTiming.FlutterError != C.TIME_UNSET && cuesWithTiming.FlutterError <= j) {
                    return cuesWithTiming.FlutterError;
                }
                return cuesWithTiming.ColorUtils;
            }
        }
        CuesWithTiming cuesWithTiming2 = (CuesWithTiming) Iterables.getLast(this.IsEnabledMessage);
        if (cuesWithTiming2.FlutterError == C.TIME_UNSET || j < cuesWithTiming2.FlutterError) {
            return cuesWithTiming2.ColorUtils;
        }
        return cuesWithTiming2.FlutterError;
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public final long IsEnabledMessage(long j) {
        if (this.IsEnabledMessage.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < this.IsEnabledMessage.get(0).ColorUtils) {
            return this.IsEnabledMessage.get(0).ColorUtils;
        }
        for (int i = 1; i < this.IsEnabledMessage.size(); i++) {
            CuesWithTiming cuesWithTiming = this.IsEnabledMessage.get(i);
            if (j < cuesWithTiming.ColorUtils) {
                CuesWithTiming cuesWithTiming2 = this.IsEnabledMessage.get(i - 1);
                if (cuesWithTiming2.FlutterError != C.TIME_UNSET && cuesWithTiming2.FlutterError > j && cuesWithTiming2.FlutterError < cuesWithTiming.ColorUtils) {
                    return cuesWithTiming2.FlutterError;
                }
                return cuesWithTiming.ColorUtils;
            }
        }
        CuesWithTiming cuesWithTiming3 = (CuesWithTiming) Iterables.getLast(this.IsEnabledMessage);
        if (cuesWithTiming3.FlutterError == C.TIME_UNSET || j >= cuesWithTiming3.FlutterError) {
            return Long.MIN_VALUE;
        }
        return cuesWithTiming3.FlutterError;
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public final void ColorUtilsCompanion() {
        this.IsEnabledMessage.clear();
    }

    private int FlutterError(long j) {
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            if (j < this.IsEnabledMessage.get(i).ColorUtils) {
                return i;
            }
        }
        return this.IsEnabledMessage.size();
    }
}
