package androidx.media3.exoplayer.upstream.experimental;

/* JADX INFO: loaded from: classes6.dex */
public class ExponentialWeightedAverageStatistic implements BandwidthStatistic {
    private final double ColorUtilsCompanion;
    private long FlutterError;

    public ExponentialWeightedAverageStatistic() {
        this((byte) 0);
    }

    private ExponentialWeightedAverageStatistic(byte b) {
        this.ColorUtilsCompanion = 0.9999d;
        this.FlutterError = Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    public final void ColorUtils(long j, long j2) {
        long j3 = (8000000 * j) / j2;
        if (this.FlutterError == Long.MIN_VALUE) {
            this.FlutterError = j3;
        } else {
            double dPow = Math.pow(this.ColorUtilsCompanion, Math.sqrt(j));
            this.FlutterError = (long) ((this.FlutterError * dPow) + ((1.0d - dPow) * j3));
        }
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    public final void IsEnabledMessageCompanion() {
        this.FlutterError = Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    public final long FlutterError() {
        return this.FlutterError;
    }
}
