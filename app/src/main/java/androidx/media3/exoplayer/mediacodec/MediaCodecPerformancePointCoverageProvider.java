package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodecInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.transition.ImageViewUtils$$ExternalSyntheticApiModelOutline0;
import io.flutter.plugin.platform.PlatformPlugin;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class MediaCodecPerformancePointCoverageProvider {
    private static Boolean FlutterError;

    private MediaCodecPerformancePointCoverageProvider() {
    }

    public static int IsEnabledMessage(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        if (Util.ToggleMessage < 29) {
            return 0;
        }
        Boolean bool = FlutterError;
        if (bool == null || !bool.booleanValue()) {
            return Api29.IsEnabledMessageCompanion(videoCapabilities, i, i2, d);
        }
        return 0;
    }

    static final class Api29 {
        private Api29() {
        }

        public static int IsEnabledMessageCompanion(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
            List supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
                return 0;
            }
            ImageViewUtils$$ExternalSyntheticApiModelOutline0.ColorUtilsCompanion();
            int iNa_ = na_(supportedPerformancePoints, ImageViewUtils$$ExternalSyntheticApiModelOutline0.no_(i, i2, (int) d));
            if (iNa_ == 1 && MediaCodecPerformancePointCoverageProvider.FlutterError == null) {
                Boolean unused = MediaCodecPerformancePointCoverageProvider.FlutterError = Boolean.valueOf(FlutterError());
                if (MediaCodecPerformancePointCoverageProvider.FlutterError.booleanValue()) {
                    return 0;
                }
            }
            return iNa_;
        }

        private static boolean FlutterError() {
            List supportedPerformancePoints;
            if (Util.ToggleMessage >= 35) {
                return false;
            }
            try {
                Format.Builder builder = new Format.Builder();
                builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames("video/avc");
                Format format = new Format(builder, (byte) 0);
                if (format.MediaBrowserCompatApi21Impl != null) {
                    List<MediaCodecInfo> listColorUtilsCompanion = MediaCodecUtil.ColorUtilsCompanion(MediaCodecSelector.IsEnabledMessage, format, false, false);
                    for (int i = 0; i < listColorUtilsCompanion.size(); i++) {
                        if (listColorUtilsCompanion.get(i).ColorUtils != null && listColorUtilsCompanion.get(i).ColorUtils.getVideoCapabilities() != null && (supportedPerformancePoints = listColorUtilsCompanion.get(i).ColorUtils.getVideoCapabilities().getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                            ImageViewUtils$$ExternalSyntheticApiModelOutline0.ColorUtilsCompanion();
                            return na_(supportedPerformancePoints, ImageViewUtils$$ExternalSyntheticApiModelOutline0.no_(PlatformPlugin.DEFAULT_SYSTEM_UI, 720, 60)) == 1;
                        }
                    }
                }
            } catch (MediaCodecUtil.DecoderQueryException unused) {
            }
            return true;
        }

        private static int na_(List<MediaCodecInfo.VideoCapabilities.PerformancePoint> list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
            for (int i = 0; i < list.size(); i++) {
                if (ImageViewUtils$$ExternalSyntheticApiModelOutline0.np_(list.get(i)).covers(performancePoint)) {
                    return 2;
                }
            }
            return 1;
        }
    }
}
