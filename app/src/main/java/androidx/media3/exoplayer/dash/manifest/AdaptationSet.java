package androidx.media3.exoplayer.dash.manifest;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AdaptationSet {
    public final List<Descriptor> ColorUtils;
    public final List<Representation> ColorUtilsCompanion;
    public final List<Descriptor> FlutterError;
    public final List<Descriptor> IsEnabledMessage;
    public final long IsEnabledMessageCompanion;
    public final int ToggleMessage;

    public AdaptationSet(long j, int i, List<Representation> list, List<Descriptor> list2, List<Descriptor> list3, List<Descriptor> list4) {
        this.IsEnabledMessageCompanion = j;
        this.ToggleMessage = i;
        this.ColorUtilsCompanion = Collections.unmodifiableList(list);
        this.IsEnabledMessage = Collections.unmodifiableList(list2);
        this.ColorUtils = Collections.unmodifiableList(list3);
        this.FlutterError = Collections.unmodifiableList(list4);
    }
}
