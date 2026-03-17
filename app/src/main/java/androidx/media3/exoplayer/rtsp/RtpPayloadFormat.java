package androidx.media3.exoplayer.rtsp;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class RtpPayloadFormat {
    public final Format ColorUtils;
    public final String ColorUtilsCompanion;
    public final int FlutterError;
    public final int IsEnabledMessage;
    public final ImmutableMap<String, String> IsEnabledMessageCompanion;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static boolean FlutterError(androidx.media3.exoplayer.rtsp.MediaDescription r3) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.rtsp.RtpPayloadFormat.FlutterError(androidx.media3.exoplayer.rtsp.MediaDescription):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String FlutterError(java.lang.String r2) {
        /*
            Method dump skipped, instruction units count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.rtsp.RtpPayloadFormat.FlutterError(java.lang.String):java.lang.String");
    }

    public static int ColorUtilsCompanion(String str) {
        Assertions.ColorUtilsCompanion(str.equals("L8") || str.equals("L16"));
        return str.equals("L8") ? 3 : 268435456;
    }

    public RtpPayloadFormat(Format format, int i, int i2, Map<String, String> map, String str) {
        this.IsEnabledMessage = i;
        this.FlutterError = i2;
        this.ColorUtils = format;
        this.IsEnabledMessageCompanion = ImmutableMap.copyOf((Map) map);
        this.ColorUtilsCompanion = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RtpPayloadFormat rtpPayloadFormat = (RtpPayloadFormat) obj;
        return this.IsEnabledMessage == rtpPayloadFormat.IsEnabledMessage && this.FlutterError == rtpPayloadFormat.FlutterError && this.ColorUtils.equals(rtpPayloadFormat.ColorUtils) && this.IsEnabledMessageCompanion.equals(rtpPayloadFormat.IsEnabledMessageCompanion) && this.ColorUtilsCompanion.equals(rtpPayloadFormat.ColorUtilsCompanion);
    }

    public final int hashCode() {
        int i = this.IsEnabledMessage;
        int i2 = this.FlutterError;
        int iHashCode = this.ColorUtils.hashCode();
        return ((((((((i + 217) * 31) + i2) * 31) + iHashCode) * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.ColorUtilsCompanion.hashCode();
    }
}
