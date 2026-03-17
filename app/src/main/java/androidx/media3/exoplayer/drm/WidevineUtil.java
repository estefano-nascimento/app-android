package androidx.media3.exoplayer.drm;

import android.util.Pair;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class WidevineUtil {
    private WidevineUtil() {
    }

    public static Pair<Long, Long> IsEnabledMessage(DrmSession drmSession) {
        Map<String, String> mapToggleMessageCompanion = drmSession.ToggleMessageCompanion();
        if (mapToggleMessageCompanion == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(ColorUtilsCompanion(mapToggleMessageCompanion, com.appsamurai.storyly.exoplayer2.core.drm.WidevineUtil.PROPERTY_LICENSE_DURATION_REMAINING)), Long.valueOf(ColorUtilsCompanion(mapToggleMessageCompanion, com.appsamurai.storyly.exoplayer2.core.drm.WidevineUtil.PROPERTY_PLAYBACK_DURATION_REMAINING)));
    }

    private static long ColorUtilsCompanion(Map<String, String> map, String str) {
        if (map == null) {
            return C.TIME_UNSET;
        }
        try {
            String str2 = map.get(str);
            return str2 != null ? Long.parseLong(str2) : C.TIME_UNSET;
        } catch (NumberFormatException unused) {
            return C.TIME_UNSET;
        }
    }
}
