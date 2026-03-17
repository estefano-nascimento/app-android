package androidx.media3.exoplayer.rtsp;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class RtspOptionsResponse {
    public final ImmutableList<Integer> IsEnabledMessage;
    public final int IsEnabledMessageCompanion;

    public RtspOptionsResponse(int i, List<Integer> list) {
        this.IsEnabledMessageCompanion = i;
        this.IsEnabledMessage = ImmutableList.copyOf((Collection) list);
    }
}
