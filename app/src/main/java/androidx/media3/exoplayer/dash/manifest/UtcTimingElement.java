package androidx.media3.exoplayer.dash.manifest;

/* JADX INFO: loaded from: classes6.dex */
public final class UtcTimingElement {
    public final String ColorUtils;
    public final String IsEnabledMessage;

    public UtcTimingElement(String str, String str2) {
        this.ColorUtils = str;
        this.IsEnabledMessage = str2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.ColorUtils);
        sb.append(", ");
        sb.append(this.IsEnabledMessage);
        return sb.toString();
    }
}
