package androidx.media3.exoplayer.dash.manifest;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class Period {
    public final long ColorUtils;
    public final String ColorUtilsCompanion;
    public final List<EventStream> FlutterError;
    public final List<AdaptationSet> IsEnabledMessage;
    public final Descriptor IsEnabledMessageCompanion;

    public Period(String str, long j, List<AdaptationSet> list, List<EventStream> list2) {
        this(str, j, list, list2, null);
    }

    public Period(String str, long j, List<AdaptationSet> list, List<EventStream> list2, Descriptor descriptor) {
        this.ColorUtilsCompanion = str;
        this.ColorUtils = j;
        this.IsEnabledMessage = Collections.unmodifiableList(list);
        this.FlutterError = Collections.unmodifiableList(list2);
        this.IsEnabledMessageCompanion = descriptor;
    }
}
