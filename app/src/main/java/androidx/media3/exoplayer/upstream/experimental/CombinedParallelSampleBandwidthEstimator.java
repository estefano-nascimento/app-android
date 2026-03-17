package androidx.media3.exoplayer.upstream.experimental;

import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.exoplayer.upstream.BandwidthMeter;

/* JADX INFO: loaded from: classes6.dex */
public class CombinedParallelSampleBandwidthEstimator implements BandwidthEstimator {
    private final Clock ColorUtils;
    private long ColorUtilsCompanion;
    private final BandwidthMeter.EventListener.EventDispatcher FlutterError;
    private long IsEnabledMessage;
    private final BandwidthStatistic IsEnabledMessageCompanion;
    private int Messages_gKt;
    private final int ToggleMessage;
    private long ToggleMessageCompanion;
    private final long WakelockPlusApi;
    private long WakelockPlusApiCompanion;
    private long WakelockPlusApiCompanionExternalSyntheticLambda0;
    private int WakelockPlusApiCompanioncodec2;

    public static class Builder {
        private BandwidthStatistic ColorUtils = new SlidingWeightedAverageBandwidthStatistic();
        private Clock FlutterError = Clock.ColorUtilsCompanion;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    public final void IsEnabledMessageCompanion(Handler handler, BandwidthMeter.EventListener eventListener) {
        this.FlutterError.IsEnabledMessage(handler, eventListener);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    public final void IsEnabledMessage(BandwidthMeter.EventListener eventListener) {
        this.FlutterError.IsEnabledMessageCompanion(eventListener);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    public final void IsEnabledMessage() {
        if (this.Messages_gKt == 0) {
            this.ToggleMessageCompanion = this.ColorUtils.FlutterError();
        }
        this.Messages_gKt++;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    public final void IsEnabledMessageCompanion() {
        Assertions.FlutterError(this.Messages_gKt > 0);
        int i = this.Messages_gKt - 1;
        this.Messages_gKt = i;
        if (i > 0) {
            return;
        }
        long jFlutterError = (int) (this.ColorUtils.FlutterError() - this.ToggleMessageCompanion);
        if (jFlutterError > 0) {
            this.IsEnabledMessageCompanion.ColorUtils(this.WakelockPlusApiCompanion, 1000 * jFlutterError);
            int i2 = this.WakelockPlusApiCompanioncodec2 + 1;
            this.WakelockPlusApiCompanioncodec2 = i2;
            if (i2 > this.ToggleMessage && this.WakelockPlusApiCompanionExternalSyntheticLambda0 > this.WakelockPlusApi) {
                this.ColorUtilsCompanion = this.IsEnabledMessageCompanion.FlutterError();
            }
            ColorUtils((int) jFlutterError, this.WakelockPlusApiCompanion, this.ColorUtilsCompanion);
            this.WakelockPlusApiCompanion = 0L;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    public final void ColorUtils(long j) {
        long jFlutterError = this.ColorUtils.FlutterError();
        ColorUtils(this.Messages_gKt > 0 ? (int) (jFlutterError - this.ToggleMessageCompanion) : 0, this.WakelockPlusApiCompanion, j);
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        this.ColorUtilsCompanion = Long.MIN_VALUE;
        this.ToggleMessageCompanion = jFlutterError;
        this.WakelockPlusApiCompanion = 0L;
        this.WakelockPlusApiCompanioncodec2 = 0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0L;
    }

    private void ColorUtils(int i, long j, long j2) {
        if (j2 != Long.MIN_VALUE) {
            if (i == 0 && j == 0 && j2 == this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = j2;
            this.FlutterError.IsEnabledMessage(i, j, j2);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    public final void IsEnabledMessage(int i) {
        long j = i;
        this.WakelockPlusApiCompanion += j;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 += j;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    public final long ColorUtils() {
        return this.ColorUtilsCompanion;
    }
}
