package androidx.media3.exoplayer.rtsp;

import androidx.media3.exoplayer.rtsp.RtspMessageUtil;

/* JADX INFO: loaded from: classes6.dex */
final class RtspSetupResponse {
    public final int ColorUtils;
    public final RtspMessageUtil.RtspSessionHeader ColorUtilsCompanion;
    public final String FlutterError;

    public RtspSetupResponse(int i, RtspMessageUtil.RtspSessionHeader rtspSessionHeader, String str) {
        this.ColorUtils = i;
        this.ColorUtilsCompanion = rtspSessionHeader;
        this.FlutterError = str;
    }
}
