package androidx.media3.extractor.text;

import androidx.media3.common.text.Cue;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class CuesWithTiming {
    public final long ColorUtils;
    public final long ColorUtilsCompanion;
    public final long FlutterError;
    public final ImmutableList<Cue> IsEnabledMessage;

    public CuesWithTiming(List<Cue> list, long j, long j2) {
        this.IsEnabledMessage = ImmutableList.copyOf((Collection) list);
        this.ColorUtils = j;
        this.ColorUtilsCompanion = j2;
        long j3 = C.TIME_UNSET;
        if (j != C.TIME_UNSET && j2 != C.TIME_UNSET) {
            j3 = j + j2;
        }
        this.FlutterError = j3;
    }
}
