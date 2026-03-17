package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.extractor.text.SubtitleParser;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface MediaSource {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.MediaSource$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean ColorUtils() {
            return true;
        }

        public static Timeline ColorUtilsCompanion() {
            return null;
        }

        public static void IsEnabledMessageCompanion() {
        }
    }

    public interface Factory {
        public static final Factory ColorUtilsCompanion = MediaSourceFactory.IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.source.MediaSource$Factory$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static Factory FlutterError(Factory factory) {
                return factory;
            }

            @Deprecated
            public static Factory IsEnabledMessage(Factory factory) {
                return factory;
            }

            public static Factory IsEnabledMessageCompanion(Factory factory) {
                return factory;
            }
        }

        Factory ColorUtils(LoadErrorHandlingPolicy loadErrorHandlingPolicy);

        Factory ColorUtilsCompanion(DrmSessionManagerProvider drmSessionManagerProvider);

        Factory ColorUtilsCompanion(SubtitleParser.Factory factory);

        Factory IsEnabledMessageCompanion(CmcdConfiguration.Factory factory);

        @Deprecated
        Factory IsEnabledMessageCompanion(boolean z);

        MediaSource IsEnabledMessageCompanion(MediaItem mediaItem);

        int[] IsEnabledMessageCompanion();
    }

    public interface MediaSourceCaller {
        void ColorUtils(MediaSource mediaSource, Timeline timeline);
    }

    void ColorUtils(MediaItem mediaItem);

    void ColorUtils(MediaSourceCaller mediaSourceCaller);

    MediaPeriod ColorUtilsCompanion(MediaPeriodId mediaPeriodId, Allocator allocator, long j);

    void ColorUtilsCompanion(DrmSessionEventListener drmSessionEventListener);

    void FlutterError() throws IOException;

    void IsEnabledMessage(Handler handler, DrmSessionEventListener drmSessionEventListener);

    void IsEnabledMessage(Handler handler, MediaSourceEventListener mediaSourceEventListener);

    void IsEnabledMessage(MediaSourceCaller mediaSourceCaller);

    void IsEnabledMessage(MediaSourceCaller mediaSourceCaller, TransferListener transferListener, PlayerId playerId);

    MediaItem IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(MediaPeriod mediaPeriod);

    void IsEnabledMessageCompanion(MediaSourceCaller mediaSourceCaller);

    void IsEnabledMessageCompanion(MediaSourceEventListener mediaSourceEventListener);

    Timeline WakelockPlusApiCompanion();

    boolean WakelockPlusApiCompanionExternalSyntheticLambda1();

    public static final class MediaPeriodId {
        public final int ColorUtils;
        public final long ColorUtilsCompanion;
        public final int FlutterError;
        public final Object IsEnabledMessage;
        public final int IsEnabledMessageCompanion;

        public MediaPeriodId(Object obj) {
            this(obj, -1L);
        }

        public MediaPeriodId(Object obj, long j) {
            this(obj, -1, -1, j, -1);
        }

        public MediaPeriodId(Object obj, long j, int i) {
            this(obj, -1, -1, j, i);
        }

        public MediaPeriodId(Object obj, int i, int i2, long j) {
            this(obj, i, i2, j, -1);
        }

        private MediaPeriodId(Object obj, int i, int i2, long j, int i3) {
            this.IsEnabledMessage = obj;
            this.IsEnabledMessageCompanion = i;
            this.FlutterError = i2;
            this.ColorUtilsCompanion = j;
            this.ColorUtils = i3;
        }

        public final MediaPeriodId IsEnabledMessageCompanion(Object obj) {
            return this.IsEnabledMessage.equals(obj) ? this : new MediaPeriodId(obj, this.IsEnabledMessageCompanion, this.FlutterError, this.ColorUtilsCompanion, this.ColorUtils);
        }

        public final MediaPeriodId IsEnabledMessage(long j) {
            return this.ColorUtilsCompanion == j ? this : new MediaPeriodId(this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.FlutterError, j, this.ColorUtils);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaPeriodId)) {
                return false;
            }
            MediaPeriodId mediaPeriodId = (MediaPeriodId) obj;
            return this.IsEnabledMessage.equals(mediaPeriodId.IsEnabledMessage) && this.IsEnabledMessageCompanion == mediaPeriodId.IsEnabledMessageCompanion && this.FlutterError == mediaPeriodId.FlutterError && this.ColorUtilsCompanion == mediaPeriodId.ColorUtilsCompanion && this.ColorUtils == mediaPeriodId.ColorUtils;
        }

        public final int hashCode() {
            return ((((((((this.IsEnabledMessage.hashCode() + 527) * 31) + this.IsEnabledMessageCompanion) * 31) + this.FlutterError) * 31) + ((int) this.ColorUtilsCompanion)) * 31) + this.ColorUtils;
        }
    }
}
