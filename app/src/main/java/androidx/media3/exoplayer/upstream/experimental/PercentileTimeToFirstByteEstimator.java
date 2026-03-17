package androidx.media3.exoplayer.upstream.experimental;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSpec;
import androidx.media3.exoplayer.upstream.SlidingPercentile;
import androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class PercentileTimeToFirstByteEstimator implements TimeToFirstByteEstimator {
    private final LinkedHashMap<DataSpec, Long> ColorUtils;
    private final float ColorUtilsCompanion;
    private boolean FlutterError;
    private final SlidingPercentile IsEnabledMessage;
    private final Clock IsEnabledMessageCompanion;

    public PercentileTimeToFirstByteEstimator() {
        this((byte) 0);
    }

    private PercentileTimeToFirstByteEstimator(byte b) {
        this(10, 0.5f, Clock.ColorUtilsCompanion);
    }

    private PercentileTimeToFirstByteEstimator(int i, float f, Clock clock) {
        Assertions.ColorUtilsCompanion(true);
        this.ColorUtilsCompanion = 0.5f;
        this.IsEnabledMessageCompanion = clock;
        this.ColorUtils = new FixedSizeLinkedHashMap();
        this.IsEnabledMessage = new SlidingPercentile(10);
        this.FlutterError = true;
    }

    @Override // androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator
    public final long ColorUtilsCompanion() {
        return !this.FlutterError ? (long) this.IsEnabledMessage.IsEnabledMessage(this.ColorUtilsCompanion) : C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator
    public final void IsEnabledMessageCompanion() {
        SlidingPercentile slidingPercentile = this.IsEnabledMessage;
        slidingPercentile.IsEnabledMessageCompanion.clear();
        slidingPercentile.FlutterError = -1;
        slidingPercentile.ColorUtilsCompanion = 0;
        slidingPercentile.IsEnabledMessage = 0;
        this.FlutterError = true;
    }

    @Override // androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator
    public final void ColorUtils(DataSpec dataSpec) {
        this.ColorUtils.remove(dataSpec);
        this.ColorUtils.put(dataSpec, Long.valueOf(Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion.FlutterError())));
    }

    @Override // androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator
    public final void ColorUtilsCompanion(DataSpec dataSpec) {
        if (this.ColorUtils.remove(dataSpec) == null) {
            return;
        }
        this.IsEnabledMessage.FlutterError(1, Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion.FlutterError()) - r6.longValue());
        this.FlutterError = false;
    }

    static class FixedSizeLinkedHashMap<K, V> extends LinkedHashMap<K, V> {
        private final int IsEnabledMessageCompanion = 10;

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<K, V> entry) {
            return size() > this.IsEnabledMessageCompanion;
        }
    }
}
