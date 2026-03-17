package androidx.media3.exoplayer.rtsp;

import com.google.android.gms.wallet.WalletConstants;

/* JADX INFO: loaded from: classes6.dex */
final class RtspResponse {
    public final RtspHeaders ColorUtilsCompanion;
    public final String FlutterError;
    public final int IsEnabledMessage;

    public RtspResponse(int i, RtspHeaders rtspHeaders, String str) {
        this.IsEnabledMessage = i;
        this.ColorUtilsCompanion = rtspHeaders;
        this.FlutterError = str;
    }

    public RtspResponse(RtspHeaders rtspHeaders) {
        this(WalletConstants.ERROR_CODE_MERCHANT_ACCOUNT_ERROR, rtspHeaders, "");
    }
}
