package androidx.media3.common.text;

import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class CueGroup {
    public final long ColorUtils;
    public final ImmutableList<Cue> ColorUtilsCompanion;
    public static final CueGroup IsEnabledMessage = new CueGroup(ImmutableList.of(), 0);
    private static final String IsEnabledMessageCompanion = Util.WakelockPlusApi(0);
    private static final String FlutterError = Util.WakelockPlusApi(1);

    public CueGroup(List<Cue> list, long j) {
        this.ColorUtilsCompanion = ImmutableList.copyOf((Collection) list);
        this.ColorUtils = j;
    }
}
