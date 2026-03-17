package androidx.media3.exoplayer.upstream.experimental;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes6.dex */
public class SlidingPercentileBandwidthStatistic implements BandwidthStatistic {
    private long ColorUtils;
    private final double ColorUtilsCompanion;
    private final TreeSet<Sample> FlutterError;
    private final ArrayDeque<Sample> IsEnabledMessage;
    private final int IsEnabledMessageCompanion;
    private double Messages_gKt;

    public SlidingPercentileBandwidthStatistic() {
        this((byte) 0);
    }

    private SlidingPercentileBandwidthStatistic(byte b) {
        Assertions.ColorUtilsCompanion(true);
        this.IsEnabledMessageCompanion = 10;
        this.ColorUtilsCompanion = 0.5d;
        this.IsEnabledMessage = new ArrayDeque<>();
        this.FlutterError = new TreeSet<>();
        this.ColorUtils = Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    public final void ColorUtils(long j, long j2) {
        long j3;
        while (this.IsEnabledMessage.size() >= this.IsEnabledMessageCompanion) {
            Sample sampleRemove = this.IsEnabledMessage.remove();
            this.FlutterError.remove(sampleRemove);
            this.Messages_gKt -= sampleRemove.ColorUtils;
        }
        double dSqrt = Math.sqrt(j);
        Sample sample = new Sample((j * 8000000) / j2, dSqrt);
        this.IsEnabledMessage.add(sample);
        this.FlutterError.add(sample);
        this.Messages_gKt += dSqrt;
        if (!this.IsEnabledMessage.isEmpty()) {
            double d = this.Messages_gKt * this.ColorUtilsCompanion;
            Iterator<Sample> it = this.FlutterError.iterator();
            double d2 = 0.0d;
            double d3 = 0.0d;
            long j4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    j3 = j4;
                    break;
                }
                Sample next = it.next();
                double d4 = d2 + (next.ColorUtils / 2.0d);
                if (d4 >= d) {
                    j3 = j4 == 0 ? next.IsEnabledMessage : ((long) (((next.IsEnabledMessage - j4) * (d - d3)) / (d4 - d3))) + j4;
                } else {
                    j4 = next.IsEnabledMessage;
                    d2 = (next.ColorUtils / 2.0d) + d4;
                    d3 = d4;
                }
            }
        } else {
            j3 = Long.MIN_VALUE;
        }
        this.ColorUtils = j3;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    public final void IsEnabledMessageCompanion() {
        this.IsEnabledMessage.clear();
        this.FlutterError.clear();
        this.Messages_gKt = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.ColorUtils = Long.MIN_VALUE;
    }

    static class Sample implements Comparable<Sample> {
        private final double ColorUtils;
        private final long IsEnabledMessage;

        @Override // java.lang.Comparable
        public /* synthetic */ int compareTo(Sample sample) {
            return Util.ColorUtils(this.IsEnabledMessage, sample.IsEnabledMessage);
        }

        public Sample(long j, double d) {
            this.IsEnabledMessage = j;
            this.ColorUtils = d;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    public final long FlutterError() {
        return this.ColorUtils;
    }
}
