package androidx.media3.exoplayer.upstream.experimental;

import android.os.Handler;
import androidx.media3.exoplayer.upstream.BandwidthMeter;

/* JADX INFO: loaded from: classes6.dex */
public interface BandwidthEstimator {
    long ColorUtils();

    void ColorUtils(long j);

    void IsEnabledMessage();

    void IsEnabledMessage(int i);

    void IsEnabledMessage(BandwidthMeter.EventListener eventListener);

    void IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(Handler handler, BandwidthMeter.EventListener eventListener);
}
