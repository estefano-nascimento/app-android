package androidx.media3.exoplayer.upstream.experimental;

import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSpec;
import androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class ExponentialWeightedAverageTimeToFirstByteEstimator implements TimeToFirstByteEstimator {
    private long ColorUtilsCompanion;
    private final Clock FlutterError;
    private final double IsEnabledMessage;
    private final LinkedHashMap<DataSpec, Long> IsEnabledMessageCompanion;

    public ExponentialWeightedAverageTimeToFirstByteEstimator() {
        this(Clock.ColorUtilsCompanion);
    }

    private ExponentialWeightedAverageTimeToFirstByteEstimator(Clock clock) {
        this.IsEnabledMessage = 0.85d;
        this.FlutterError = clock;
        this.IsEnabledMessageCompanion = new FixedSizeLinkedHashMap();
        this.ColorUtilsCompanion = C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator
    public final void ColorUtils(DataSpec dataSpec) {
        this.IsEnabledMessageCompanion.remove(dataSpec);
        this.IsEnabledMessageCompanion.put(dataSpec, Long.valueOf(Util.ColorUtilsCompanion(this.FlutterError.FlutterError())));
    }

    @Override // androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator
    public final void ColorUtilsCompanion(DataSpec dataSpec) {
        Long lRemove = this.IsEnabledMessageCompanion.remove(dataSpec);
        if (lRemove == null) {
            return;
        }
        long jColorUtilsCompanion = Util.ColorUtilsCompanion(this.FlutterError.FlutterError()) - lRemove.longValue();
        long j = this.ColorUtilsCompanion;
        if (j == C.TIME_UNSET) {
            this.ColorUtilsCompanion = jColorUtilsCompanion;
        } else {
            double d = this.IsEnabledMessage;
            this.ColorUtilsCompanion = (long) ((j * d) + ((1.0d - d) * jColorUtilsCompanion));
        }
    }

    static class FixedSizeLinkedHashMap<K, V> extends LinkedHashMap<K, V> {
        private final int FlutterError = 10;

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<K, V> entry) {
            return size() > this.FlutterError;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator
    public final void IsEnabledMessageCompanion() {
        this.ColorUtilsCompanion = C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator
    public final long ColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
