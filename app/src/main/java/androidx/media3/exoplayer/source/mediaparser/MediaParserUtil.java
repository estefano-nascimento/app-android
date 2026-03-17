package androidx.media3.exoplayer.source.mediaparser;

import android.media.MediaFormat;
import android.media.MediaParser;
import android.media.metrics.LogSessionId;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.analytics.PlayerId;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaParserUtil {
    private MediaParserUtil() {
    }

    public static MediaFormat IsEnabledMessage(Format format) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", format.MediaBrowserCompatApi21Impl);
        if (format.IPostMessageServiceDefault != -1) {
            mediaFormat.setInteger("caption-service-number", format.IPostMessageServiceDefault);
        }
        return mediaFormat;
    }

    public static void nb_(MediaParser mediaParser, PlayerId playerId) {
        Api31.nc_(mediaParser, playerId);
    }

    static final class Api31 {
        private Api31() {
        }

        public static void nc_(MediaParser mediaParser, PlayerId playerId) {
            LogSessionId logSessionId = ((PlayerId.LogSessionIdApi31) Assertions.FlutterError(playerId.ColorUtilsCompanion)).ColorUtilsCompanion;
            if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            mediaParser.setLogSessionId(logSessionId);
        }
    }
}
