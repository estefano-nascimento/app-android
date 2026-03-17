package androidx.media3.exoplayer.rtsp;

import androidx.media3.common.util.Util;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.net.HttpHeaders;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class RtspHeaders {
    public static final RtspHeaders FlutterError = new RtspHeaders(new Builder(), 0);
    final ImmutableListMultimap<String, String> ColorUtils;

    /* synthetic */ RtspHeaders(Builder builder, byte b) {
        this(builder);
    }

    public static final class Builder {
        final ImmutableListMultimap.Builder<String, String> IsEnabledMessage;

        public Builder() {
            this.IsEnabledMessage = new ImmutableListMultimap.Builder<>();
        }

        public Builder(String str, String str2, int i) {
            this();
            this.IsEnabledMessage.put(RtspHeaders.ColorUtils(HttpHeaders.USER_AGENT), str.trim());
            this.IsEnabledMessage.put(RtspHeaders.ColorUtils("CSeq"), String.valueOf(i).trim());
            if (str2 != null) {
                this.IsEnabledMessage.put(RtspHeaders.ColorUtils("Session"), str2.trim());
            }
        }

        public final Builder IsEnabledMessageCompanion(List<String> list) {
            for (int i = 0; i < list.size(); i++) {
                String[] strArrColorUtils = Util.ColorUtils(list.get(i), ":\\s?");
                if (strArrColorUtils.length == 2) {
                    this.IsEnabledMessage.put(RtspHeaders.ColorUtils(strArrColorUtils[0].trim()), strArrColorUtils[1].trim());
                }
            }
            return this;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RtspHeaders) {
            return this.ColorUtils.equals(((RtspHeaders) obj).ColorUtils);
        }
        return false;
    }

    public final int hashCode() {
        return this.ColorUtils.hashCode();
    }

    private RtspHeaders(Builder builder) {
        this.ColorUtils = builder.IsEnabledMessage.build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String ColorUtils(String str) {
        if (Ascii.equalsIgnoreCase(str, "Accept")) {
            return "Accept";
        }
        if (Ascii.equalsIgnoreCase(str, HttpHeaders.ALLOW)) {
            return HttpHeaders.ALLOW;
        }
        if (Ascii.equalsIgnoreCase(str, HttpHeaders.AUTHORIZATION)) {
            return HttpHeaders.AUTHORIZATION;
        }
        if (Ascii.equalsIgnoreCase(str, "Bandwidth")) {
            return "Bandwidth";
        }
        if (Ascii.equalsIgnoreCase(str, "Blocksize")) {
            return "Blocksize";
        }
        if (Ascii.equalsIgnoreCase(str, HttpHeaders.CACHE_CONTROL)) {
            return HttpHeaders.CACHE_CONTROL;
        }
        if (Ascii.equalsIgnoreCase(str, HttpHeaders.CONNECTION)) {
            return HttpHeaders.CONNECTION;
        }
        if (Ascii.equalsIgnoreCase(str, "Content-Base")) {
            return "Content-Base";
        }
        if (Ascii.equalsIgnoreCase(str, HttpHeaders.CONTENT_ENCODING)) {
            return HttpHeaders.CONTENT_ENCODING;
        }
        if (Ascii.equalsIgnoreCase(str, HttpHeaders.CONTENT_LANGUAGE)) {
            return HttpHeaders.CONTENT_LANGUAGE;
        }
        if (Ascii.equalsIgnoreCase(str, HttpHeaders.CONTENT_LENGTH)) {
            return HttpHeaders.CONTENT_LENGTH;
        }
        if (Ascii.equalsIgnoreCase(str, HttpHeaders.CONTENT_LOCATION)) {
            return HttpHeaders.CONTENT_LOCATION;
        }
        if (Ascii.equalsIgnoreCase(str, "Content-Type")) {
            return "Content-Type";
        }
        if (Ascii.equalsIgnoreCase(str, "CSeq")) {
            return "CSeq";
        }
        if (Ascii.equalsIgnoreCase(str, HttpHeaders.DATE)) {
            return HttpHeaders.DATE;
        }
        if (Ascii.equalsIgnoreCase(str, HttpHeaders.EXPIRES)) {
            return HttpHeaders.EXPIRES;
        }
        if (Ascii.equalsIgnoreCase(str, HttpHeaders.LOCATION)) {
            return HttpHeaders.LOCATION;
        }
        if (Ascii.equalsIgnoreCase(str, HttpHeaders.PROXY_AUTHENTICATE)) {
            return HttpHeaders.PROXY_AUTHENTICATE;
        }
        if (Ascii.equalsIgnoreCase(str, "Proxy-Require")) {
            return "Proxy-Require";
        }
        if (Ascii.equalsIgnoreCase(str, "Public")) {
            return "Public";
        }
        if (Ascii.equalsIgnoreCase(str, HttpHeaders.RANGE)) {
            return HttpHeaders.RANGE;
        }
        if (Ascii.equalsIgnoreCase(str, "RTP-Info")) {
            return "RTP-Info";
        }
        return Ascii.equalsIgnoreCase(str, "RTCP-Interval") ? "RTCP-Interval" : Ascii.equalsIgnoreCase(str, "Scale") ? "Scale" : Ascii.equalsIgnoreCase(str, "Session") ? "Session" : Ascii.equalsIgnoreCase(str, "Speed") ? "Speed" : Ascii.equalsIgnoreCase(str, "Supported") ? "Supported" : Ascii.equalsIgnoreCase(str, "Timestamp") ? "Timestamp" : Ascii.equalsIgnoreCase(str, "Transport") ? "Transport" : Ascii.equalsIgnoreCase(str, HttpHeaders.USER_AGENT) ? HttpHeaders.USER_AGENT : Ascii.equalsIgnoreCase(str, HttpHeaders.VIA) ? HttpHeaders.VIA : Ascii.equalsIgnoreCase(str, HttpHeaders.WWW_AUTHENTICATE) ? HttpHeaders.WWW_AUTHENTICATE : str;
    }
}
