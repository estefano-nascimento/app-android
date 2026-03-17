package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
final class RtspRequest {
    public final String ColorUtils;
    public final RtspHeaders ColorUtilsCompanion;
    public final int FlutterError;
    public final Uri IsEnabledMessage;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Method {
    }

    public RtspRequest(Uri uri, int i, RtspHeaders rtspHeaders, String str) {
        this.IsEnabledMessage = uri;
        this.FlutterError = i;
        this.ColorUtilsCompanion = rtspHeaders;
        this.ColorUtils = str;
    }
}
