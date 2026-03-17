package androidx.media3.exoplayer.upstream.experimental;

import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.exoplayer.upstream.BandwidthMeter;

/* JADX INFO: loaded from: classes6.dex */
public class SplitParallelSampleBandwidthEstimator implements BandwidthEstimator {
    private long ArtificialStackFrames;
    private final BandwidthStatistic ColorUtils;
    private final Clock ColorUtilsCompanion;
    private long FlutterError;
    private final BandwidthMeter.EventListener.EventDispatcher IsEnabledMessage;
    private long IsEnabledMessageCompanion;
    private long Messages_gKt;
    private int ToggleMessage;
    private final int ToggleMessageCompanion;
    private long WakelockPlusApi;
    private final long WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanioncodec2;

    public static class Builder {
        private BandwidthStatistic IsEnabledMessage = new SlidingWeightedAverageBandwidthStatistic();
        private Clock IsEnabledMessageCompanion = Clock.ColorUtilsCompanion;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    public final void IsEnabledMessageCompanion(Handler handler, BandwidthMeter.EventListener eventListener) {
        this.IsEnabledMessage.IsEnabledMessage(handler, eventListener);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    public final void IsEnabledMessage(BandwidthMeter.EventListener eventListener) {
        this.IsEnabledMessage.IsEnabledMessageCompanion(eventListener);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    public final void IsEnabledMessage() {
        if (this.ToggleMessage == 0) {
            this.WakelockPlusApi = this.ColorUtilsCompanion.FlutterError();
        }
        this.ToggleMessage++;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    public final void IsEnabledMessageCompanion() {
        Assertions.FlutterError(this.ToggleMessage > 0);
        long jFlutterError = this.ColorUtilsCompanion.FlutterError();
        long j = (int) (jFlutterError - this.WakelockPlusApi);
        if (j > 0) {
            this.ColorUtils.ColorUtils(this.Messages_gKt, 1000 * j);
            int i = this.WakelockPlusApiCompanioncodec2 + 1;
            this.WakelockPlusApiCompanioncodec2 = i;
            if (i > this.ToggleMessageCompanion && this.ArtificialStackFrames > this.WakelockPlusApiCompanion) {
                this.FlutterError = this.ColorUtils.FlutterError();
            }
            IsEnabledMessage((int) j, this.Messages_gKt, this.FlutterError);
            this.WakelockPlusApi = jFlutterError;
            this.Messages_gKt = 0L;
        }
        this.ToggleMessage--;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    public final void ColorUtils(long j) {
        long jFlutterError = this.ColorUtilsCompanion.FlutterError();
        IsEnabledMessage(this.ToggleMessage > 0 ? (int) (jFlutterError - this.WakelockPlusApi) : 0, this.Messages_gKt, j);
        this.ColorUtils.IsEnabledMessageCompanion();
        this.FlutterError = Long.MIN_VALUE;
        this.WakelockPlusApi = jFlutterError;
        this.Messages_gKt = 0L;
        this.WakelockPlusApiCompanioncodec2 = 0;
        this.ArtificialStackFrames = 0L;
    }

    private void IsEnabledMessage(int i, long j, long j2) {
        if (j2 != Long.MIN_VALUE) {
            if (i == 0 && j == 0 && j2 == this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = j2;
            this.IsEnabledMessage.IsEnabledMessage(i, j, j2);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    public final void IsEnabledMessage(int i) {
        long j = i;
        this.Messages_gKt += j;
        this.ArtificialStackFrames += j;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    public final long ColorUtils() {
        return this.FlutterError;
    }
}
