package androidx.media3.exoplayer.analytics;

import androidx.media3.common.Timeline;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes6.dex */
public interface PlaybackSessionManager {

    public interface Listener {
        void IsEnabledMessage(AnalyticsListener.EventTime eventTime, String str);

        void IsEnabledMessage(AnalyticsListener.EventTime eventTime, String str, boolean z);

        void IsEnabledMessageCompanion(String str);

        void WakelockPlusApiCompanion(AnalyticsListener.EventTime eventTime, String str);
    }

    String ColorUtils();

    void ColorUtils(AnalyticsListener.EventTime eventTime);

    String ColorUtilsCompanion(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId);

    void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime);

    void ColorUtilsCompanion(Listener listener);

    boolean FlutterError(AnalyticsListener.EventTime eventTime, String str);

    void IsEnabledMessage(AnalyticsListener.EventTime eventTime);

    void IsEnabledMessage(AnalyticsListener.EventTime eventTime, int i);
}
