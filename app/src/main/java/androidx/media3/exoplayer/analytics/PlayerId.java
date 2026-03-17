package androidx.media3.exoplayer.analytics;

import android.media.metrics.LogSessionId;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class PlayerId {
    public static final PlayerId IsEnabledMessage;
    private final Object ColorUtils;
    public final LogSessionIdApi31 ColorUtilsCompanion;
    public final String IsEnabledMessageCompanion;

    static {
        PlayerId playerId;
        if (Util.ToggleMessage < 31) {
            playerId = new PlayerId("");
        } else {
            playerId = new PlayerId(LogSessionIdApi31.IsEnabledMessage, "");
        }
        IsEnabledMessage = playerId;
    }

    public PlayerId(String str) {
        Assertions.FlutterError(Util.ToggleMessage < 31);
        this.IsEnabledMessageCompanion = str;
        this.ColorUtilsCompanion = null;
        this.ColorUtils = new Object();
    }

    public PlayerId(LogSessionId logSessionId, String str) {
        this(new LogSessionIdApi31(logSessionId), str);
    }

    private PlayerId(LogSessionIdApi31 logSessionIdApi31, String str) {
        this.ColorUtilsCompanion = logSessionIdApi31;
        this.IsEnabledMessageCompanion = str;
        this.ColorUtils = new Object();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayerId)) {
            return false;
        }
        PlayerId playerId = (PlayerId) obj;
        return Objects.equals(this.IsEnabledMessageCompanion, playerId.IsEnabledMessageCompanion) && Objects.equals(this.ColorUtilsCompanion, playerId.ColorUtilsCompanion) && Objects.equals(this.ColorUtils, playerId.ColorUtils);
    }

    public final int hashCode() {
        return Objects.hash(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.ColorUtils);
    }

    public static final class LogSessionIdApi31 {
        public static final LogSessionIdApi31 IsEnabledMessage = new LogSessionIdApi31(LogSessionId.LOG_SESSION_ID_NONE);
        public final LogSessionId ColorUtilsCompanion;

        public LogSessionIdApi31(LogSessionId logSessionId) {
            this.ColorUtilsCompanion = logSessionId;
        }
    }
}
