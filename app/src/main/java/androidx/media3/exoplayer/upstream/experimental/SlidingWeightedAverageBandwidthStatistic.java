package androidx.media3.exoplayer.upstream.experimental;

import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: loaded from: classes6.dex */
public class SlidingWeightedAverageBandwidthStatistic implements BandwidthStatistic {
    private final Clock ColorUtils;
    private final SampleEvictionFunction ColorUtilsCompanion;
    private double FlutterError;
    private final ArrayDeque<Sample> IsEnabledMessage;
    private double IsEnabledMessageCompanion;

    public interface SampleEvictionFunction {
        boolean FlutterError(Deque<Sample> deque);
    }

    public static class Sample {
        public final double ColorUtilsCompanion;
        public final long FlutterError;
        public final long IsEnabledMessageCompanion;

        public Sample(long j, double d, long j2) {
            this.IsEnabledMessageCompanion = j;
            this.ColorUtilsCompanion = d;
            this.FlutterError = j2;
        }
    }

    static /* synthetic */ boolean ColorUtilsCompanion(long j, Deque deque) {
        return ((long) deque.size()) >= j;
    }

    static /* synthetic */ boolean ColorUtils(long j, Clock clock, Deque deque) {
        return !deque.isEmpty() && ((Sample) Util.ColorUtilsCompanion((Sample) deque.peek())).FlutterError + j < clock.FlutterError();
    }

    private SlidingWeightedAverageBandwidthStatistic(SampleEvictionFunction sampleEvictionFunction) {
        this(sampleEvictionFunction, Clock.ColorUtilsCompanion);
    }

    private SlidingWeightedAverageBandwidthStatistic(SampleEvictionFunction sampleEvictionFunction, Clock clock) {
        this.IsEnabledMessage = new ArrayDeque<>();
        this.ColorUtilsCompanion = sampleEvictionFunction;
        this.ColorUtils = clock;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    public final void ColorUtils(long j, long j2) {
        while (this.ColorUtilsCompanion.FlutterError(this.IsEnabledMessage)) {
            Sample sampleRemove = this.IsEnabledMessage.remove();
            this.IsEnabledMessageCompanion -= sampleRemove.IsEnabledMessageCompanion * sampleRemove.ColorUtilsCompanion;
            this.FlutterError -= sampleRemove.ColorUtilsCompanion;
        }
        Sample sample = new Sample((j * 8000000) / j2, Math.sqrt(j), this.ColorUtils.FlutterError());
        this.IsEnabledMessage.add(sample);
        this.IsEnabledMessageCompanion += sample.IsEnabledMessageCompanion * sample.ColorUtilsCompanion;
        this.FlutterError += sample.ColorUtilsCompanion;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    public final long FlutterError() {
        if (this.IsEnabledMessage.isEmpty()) {
            return Long.MIN_VALUE;
        }
        return (long) (this.IsEnabledMessageCompanion / this.FlutterError);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    public final void IsEnabledMessageCompanion() {
        this.IsEnabledMessage.clear();
        this.IsEnabledMessageCompanion = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.FlutterError = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SlidingWeightedAverageBandwidthStatistic() {
        final long j = 10;
        this(new SampleEvictionFunction(j) { // from class: androidx.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic$$ExternalSyntheticLambda0
            public final /* synthetic */ long FlutterError = 10;

            @Override // androidx.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic.SampleEvictionFunction
            public final boolean FlutterError(Deque deque) {
                return SlidingWeightedAverageBandwidthStatistic.ColorUtilsCompanion(this.FlutterError, deque);
            }
        });
    }
}
