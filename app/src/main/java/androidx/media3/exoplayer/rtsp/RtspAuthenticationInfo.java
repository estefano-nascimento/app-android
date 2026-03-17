package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.rtsp.RtspMessageUtil;
import com.dynatrace.android.agent.Global;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes6.dex */
final class RtspAuthenticationInfo {
    public final String ColorUtils;
    public final String FlutterError;
    public final String IsEnabledMessage;
    public final int IsEnabledMessageCompanion;

    public RtspAuthenticationInfo(int i, String str, String str2, String str3) {
        this.IsEnabledMessageCompanion = i;
        this.IsEnabledMessage = str;
        this.FlutterError = str2;
        this.ColorUtils = str3;
    }

    final String IsEnabledMessageCompanion(RtspMessageUtil.RtspAuthUserInfo rtspAuthUserInfo, Uri uri, int i) throws ParserException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            String strIsEnabledMessage = RtspMessageUtil.IsEnabledMessage(i);
            StringBuilder sb = new StringBuilder();
            sb.append(rtspAuthUserInfo.FlutterError);
            sb.append(Global.COLON);
            sb.append(this.IsEnabledMessage);
            sb.append(Global.COLON);
            sb.append(rtspAuthUserInfo.IsEnabledMessageCompanion);
            String strColorUtilsCompanion = Util.ColorUtilsCompanion(messageDigest.digest(RtspMessageUtil.IsEnabledMessage(sb.toString())));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strIsEnabledMessage);
            sb2.append(Global.COLON);
            sb2.append(uri);
            String strColorUtilsCompanion2 = Util.ColorUtilsCompanion(messageDigest.digest(RtspMessageUtil.IsEnabledMessage(sb2.toString())));
            StringBuilder sb3 = new StringBuilder();
            sb3.append(strColorUtilsCompanion);
            sb3.append(Global.COLON);
            sb3.append(this.FlutterError);
            sb3.append(Global.COLON);
            sb3.append(strColorUtilsCompanion2);
            String strColorUtilsCompanion3 = Util.ColorUtilsCompanion(messageDigest.digest(RtspMessageUtil.IsEnabledMessage(sb3.toString())));
            return this.ColorUtils.isEmpty() ? Util.IsEnabledMessage("Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\"", rtspAuthUserInfo.FlutterError, this.IsEnabledMessage, this.FlutterError, uri, strColorUtilsCompanion3) : Util.IsEnabledMessage("Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\", opaque=\"%s\"", rtspAuthUserInfo.FlutterError, this.IsEnabledMessage, this.FlutterError, uri, strColorUtilsCompanion3, this.ColorUtils);
        } catch (NoSuchAlgorithmException e) {
            throw ParserException.ColorUtils(e);
        }
    }
}
