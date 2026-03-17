package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.datasource.DataSpec;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class LoadEventInfo {
    private static final AtomicLong WakelockPlusApi = new AtomicLong();
    public final DataSpec ColorUtils;
    public final long ColorUtilsCompanion;
    public final long FlutterError;
    public final long IsEnabledMessage;
    public final long IsEnabledMessageCompanion;
    public final Uri ToggleMessage;
    public final Map<String, List<String>> WakelockPlusApiCompanion;

    public static long IsEnabledMessage() {
        return WakelockPlusApi.getAndIncrement();
    }

    public LoadEventInfo(long j, DataSpec dataSpec, long j2) {
        this(j, dataSpec, dataSpec.WakelockPlusApi, Collections.emptyMap(), j2, 0L, 0L);
    }

    public LoadEventInfo(long j, DataSpec dataSpec, Uri uri, Map<String, List<String>> map, long j2, long j3, long j4) {
        this.ColorUtilsCompanion = j;
        this.ColorUtils = dataSpec;
        this.ToggleMessage = uri;
        this.WakelockPlusApiCompanion = map;
        this.IsEnabledMessage = j2;
        this.IsEnabledMessageCompanion = j3;
        this.FlutterError = j4;
    }
}
