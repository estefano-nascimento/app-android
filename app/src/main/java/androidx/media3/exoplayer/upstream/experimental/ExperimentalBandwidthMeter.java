package androidx.media3.exoplayer.upstream.experimental;

import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* JADX INFO: loaded from: classes6.dex */
public final class ExperimentalBandwidthMeter implements BandwidthMeter, TransferListener {
    private boolean ArtificialStackFrames;
    private final BandwidthEstimator Messages_gKt;
    private int ToggleMessage;
    private final ImmutableMap<Integer, Long> ToggleMessageCompanion;
    private final TimeToFirstByteEstimator WakelockPlusApiCodec;
    private long WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final boolean WakelockPlusApiCompanioncodec2;
    public static final ImmutableList<Long> WakelockPlusApi = ImmutableList.of(4300000L, 3200000L, 2400000L, 1700000L, 860000L);
    public static final ImmutableList<Long> IsEnabledMessageCompanion = ImmutableList.of(1500000L, 980000L, 750000L, 520000L, 290000L);
    public static final ImmutableList<Long> ColorUtils = ImmutableList.of(2000000L, 1300000L, 1000000L, 860000L, 610000L);
    public static final ImmutableList<Long> FlutterError = ImmutableList.of(2500000L, 1700000L, 1200000L, 970000L, 680000L);
    public static final ImmutableList<Long> ColorUtilsCompanion = ImmutableList.of(4700000L, 2800000L, 2100000L, 1700000L, 980000L);
    public static final ImmutableList<Long> IsEnabledMessage = ImmutableList.of(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);

    public static final class Builder {
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    public final TransferListener ColorUtilsCompanion() {
        return this;
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    public final long FlutterError() {
        long jColorUtils;
        synchronized (this) {
            jColorUtils = this.Messages_gKt.ColorUtils();
            if (jColorUtils == Long.MIN_VALUE) {
                jColorUtils = this.WakelockPlusApiCompanion;
            }
        }
        return jColorUtils;
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    public final long IsEnabledMessageCompanion() {
        long jColorUtilsCompanion;
        synchronized (this) {
            jColorUtilsCompanion = this.WakelockPlusApiCodec.ColorUtilsCompanion();
        }
        return jColorUtilsCompanion;
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    public final void ColorUtils(Handler handler, BandwidthMeter.EventListener eventListener) {
        synchronized (this) {
            Assertions.FlutterError(handler);
            Assertions.FlutterError(eventListener);
            this.Messages_gKt.IsEnabledMessageCompanion(handler, eventListener);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter
    public final void FlutterError(BandwidthMeter.EventListener eventListener) {
        synchronized (this) {
            this.Messages_gKt.IsEnabledMessage(eventListener);
        }
    }

    @Override // androidx.media3.datasource.TransferListener
    public final void ColorUtilsCompanion(DataSpec dataSpec, boolean z) {
        synchronized (this) {
            if (IsEnabledMessage(dataSpec, z)) {
                this.WakelockPlusApiCodec.ColorUtils(dataSpec);
            }
        }
    }

    @Override // androidx.media3.datasource.TransferListener
    public final void ColorUtils(DataSpec dataSpec, boolean z) {
        synchronized (this) {
            if (IsEnabledMessage(dataSpec, z)) {
                this.WakelockPlusApiCodec.ColorUtilsCompanion(dataSpec);
                this.Messages_gKt.IsEnabledMessage();
            }
        }
    }

    @Override // androidx.media3.datasource.TransferListener
    public final void ColorUtilsCompanion(DataSpec dataSpec, boolean z, int i) {
        synchronized (this) {
            if (IsEnabledMessage(dataSpec, z)) {
                this.Messages_gKt.IsEnabledMessage(i);
            }
        }
    }

    @Override // androidx.media3.datasource.TransferListener
    public final void FlutterError(DataSpec dataSpec, boolean z) {
        synchronized (this) {
            if (IsEnabledMessage(dataSpec, z)) {
                this.Messages_gKt.IsEnabledMessageCompanion();
            }
        }
    }

    public static /* synthetic */ void IsEnabledMessage(ExperimentalBandwidthMeter experimentalBandwidthMeter, int i) {
        synchronized (experimentalBandwidthMeter) {
            int i2 = experimentalBandwidthMeter.ToggleMessage;
            if (i2 == 0 || experimentalBandwidthMeter.WakelockPlusApiCompanioncodec2) {
                if (experimentalBandwidthMeter.ArtificialStackFrames) {
                    i = experimentalBandwidthMeter.WakelockPlusApiCompanionExternalSyntheticLambda0;
                }
                if (i2 == i) {
                    return;
                }
                experimentalBandwidthMeter.ToggleMessage = i;
                if (i == 1 || i == 0 || i == 8) {
                    return;
                }
                Long l = experimentalBandwidthMeter.ToggleMessageCompanion.get(Integer.valueOf(i));
                if (l == null) {
                    l = experimentalBandwidthMeter.ToggleMessageCompanion.get(0);
                }
                if (l == null) {
                    l = 1000000L;
                }
                long jLongValue = l.longValue();
                experimentalBandwidthMeter.WakelockPlusApiCompanion = jLongValue;
                experimentalBandwidthMeter.Messages_gKt.ColorUtils(jLongValue);
                experimentalBandwidthMeter.WakelockPlusApiCodec.IsEnabledMessageCompanion();
            }
        }
    }

    private static boolean IsEnabledMessage(DataSpec dataSpec, boolean z) {
        return z && (dataSpec.IsEnabledMessage & 8) != 8;
    }
}
