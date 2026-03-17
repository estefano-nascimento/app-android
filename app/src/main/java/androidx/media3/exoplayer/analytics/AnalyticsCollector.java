package androidx.media3.exoplayer.analytics;

import android.os.Looper;
import androidx.media3.common.Format;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface AnalyticsCollector extends Player.Listener, MediaSourceEventListener, BandwidthMeter.EventListener, DrmSessionEventListener {
    void ColorUtils();

    void ColorUtils(Format format, DecoderReuseEvaluation decoderReuseEvaluation);

    void ColorUtils(DecoderCounters decoderCounters);

    void ColorUtils(AudioSink.AudioTrackConfig audioTrackConfig);

    void ColorUtilsCompanion(AnalyticsListener analyticsListener);

    void ColorUtilsCompanion(AudioSink.AudioTrackConfig audioTrackConfig);

    void ColorUtilsCompanion(Exception exc);

    void ColorUtilsCompanion(String str);

    void FlutterError();

    void FlutterError(int i, long j, long j2);

    void FlutterError(Format format, DecoderReuseEvaluation decoderReuseEvaluation);

    void FlutterError(Player player, Looper looper);

    void FlutterError(DecoderCounters decoderCounters);

    void FlutterError(String str, long j, long j2);

    void IsEnabledMessage(long j, int i);

    void IsEnabledMessage(DecoderCounters decoderCounters);

    void IsEnabledMessage(Exception exc);

    void IsEnabledMessageCompanion(int i, long j);

    void IsEnabledMessageCompanion(long j);

    void IsEnabledMessageCompanion(DecoderCounters decoderCounters);

    void IsEnabledMessageCompanion(Exception exc);

    void IsEnabledMessageCompanion(Object obj, long j);

    void IsEnabledMessageCompanion(String str);

    void IsEnabledMessageCompanion(String str, long j, long j2);

    void IsEnabledMessageCompanion(List<MediaSource.MediaPeriodId> list, MediaSource.MediaPeriodId mediaPeriodId);
}
