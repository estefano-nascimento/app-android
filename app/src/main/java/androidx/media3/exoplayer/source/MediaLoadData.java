package androidx.media3.exoplayer.source;

import androidx.media3.common.Format;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaLoadData {
    public final long ColorUtils;
    public final Format ColorUtilsCompanion;
    public final Object FlutterError;
    public final long IsEnabledMessage;
    public final int IsEnabledMessageCompanion;
    public final int ToggleMessageCompanion;
    public final int WakelockPlusApi;

    public MediaLoadData(int i) {
        this(i, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
    }

    public MediaLoadData(int i, int i2, Format format, int i3, Object obj, long j, long j2) {
        this.IsEnabledMessageCompanion = i;
        this.WakelockPlusApi = i2;
        this.ColorUtilsCompanion = format;
        this.ToggleMessageCompanion = i3;
        this.FlutterError = obj;
        this.ColorUtils = j;
        this.IsEnabledMessage = j2;
    }
}
