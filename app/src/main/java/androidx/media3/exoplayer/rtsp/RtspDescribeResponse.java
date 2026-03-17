package androidx.media3.exoplayer.rtsp;

/* JADX INFO: loaded from: classes6.dex */
final class RtspDescribeResponse {
    public final SessionDescription ColorUtilsCompanion;
    public final int FlutterError;
    public final RtspHeaders IsEnabledMessageCompanion;

    public RtspDescribeResponse(RtspHeaders rtspHeaders, int i, SessionDescription sessionDescription) {
        this.IsEnabledMessageCompanion = rtspHeaders;
        this.FlutterError = i;
        this.ColorUtilsCompanion = sessionDescription;
    }
}
