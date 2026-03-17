package androidx.media3.exoplayer.rtsp;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class RtspPlayResponse {
    public final int ColorUtils;
    public final RtspSessionTiming FlutterError;
    public final ImmutableList<RtspTrackTiming> IsEnabledMessageCompanion;

    public RtspPlayResponse(int i, RtspSessionTiming rtspSessionTiming, List<RtspTrackTiming> list) {
        this.ColorUtils = i;
        this.FlutterError = rtspSessionTiming;
        this.IsEnabledMessageCompanion = ImmutableList.copyOf((Collection) list);
    }
}
