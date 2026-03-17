package androidx.media3.exoplayer.dash.manifest;

import androidx.media3.extractor.metadata.emsg.EventMessage;

/* JADX INFO: loaded from: classes6.dex */
public final class EventStream {
    public final long[] ColorUtils;
    public final long ColorUtilsCompanion;
    public final String FlutterError;
    public final String IsEnabledMessage;
    public final EventMessage[] IsEnabledMessageCompanion;

    public EventStream(String str, String str2, long j, long[] jArr, EventMessage[] eventMessageArr) {
        this.IsEnabledMessage = str;
        this.FlutterError = str2;
        this.ColorUtilsCompanion = j;
        this.ColorUtils = jArr;
        this.IsEnabledMessageCompanion = eventMessageArr;
    }

    public final String IsEnabledMessageCompanion() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.IsEnabledMessage);
        sb.append("/");
        sb.append(this.FlutterError);
        return sb.toString();
    }
}
