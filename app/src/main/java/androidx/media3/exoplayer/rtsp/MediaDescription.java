package androidx.media3.exoplayer.rtsp;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableMap;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class MediaDescription {
    public final String ColorUtils;
    public final int ColorUtilsCompanion;
    public final ImmutableMap<String, String> FlutterError;
    public final String IsEnabledMessage;
    public final String IsEnabledMessageCompanion;
    public final int Messages_gKt;
    public final int ToggleMessage;
    public final String ToggleMessageCompanion;
    public final String WakelockPlusApi;
    public final RtpMapAttribute WakelockPlusApiCompanion;

    /* JADX INFO: loaded from: classes2.dex */
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MediaType {
    }

    /* synthetic */ MediaDescription(Builder builder, ImmutableMap immutableMap, RtpMapAttribute rtpMapAttribute, byte b) {
        this(builder, immutableMap, rtpMapAttribute);
    }

    public static final class RtpMapAttribute {
        public final int ColorUtilsCompanion;
        public final String FlutterError;
        public final int IsEnabledMessage;
        public final int IsEnabledMessageCompanion;

        public static RtpMapAttribute ColorUtils(String str) throws ParserException {
            String[] strArrColorUtils = Util.ColorUtils(str, " ");
            Assertions.ColorUtilsCompanion(strArrColorUtils.length == 2);
            int iFlutterError = RtspMessageUtil.FlutterError(strArrColorUtils[0]);
            String[] strArrColorUtilsCompanion = Util.ColorUtilsCompanion(strArrColorUtils[1].trim(), "/");
            Assertions.ColorUtilsCompanion(strArrColorUtilsCompanion.length >= 2);
            return new RtpMapAttribute(iFlutterError, strArrColorUtilsCompanion[0], RtspMessageUtil.FlutterError(strArrColorUtilsCompanion[1]), strArrColorUtilsCompanion.length == 3 ? RtspMessageUtil.FlutterError(strArrColorUtilsCompanion[2]) : -1);
        }

        private RtpMapAttribute(int i, String str, int i2, int i3) {
            this.ColorUtilsCompanion = i;
            this.FlutterError = str;
            this.IsEnabledMessageCompanion = i2;
            this.IsEnabledMessage = i3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            RtpMapAttribute rtpMapAttribute = (RtpMapAttribute) obj;
            return this.ColorUtilsCompanion == rtpMapAttribute.ColorUtilsCompanion && this.FlutterError.equals(rtpMapAttribute.FlutterError) && this.IsEnabledMessageCompanion == rtpMapAttribute.IsEnabledMessageCompanion && this.IsEnabledMessage == rtpMapAttribute.IsEnabledMessage;
        }

        public final int hashCode() {
            return ((((((this.ColorUtilsCompanion + 217) * 31) + this.FlutterError.hashCode()) * 31) + this.IsEnabledMessageCompanion) * 31) + this.IsEnabledMessage;
        }
    }

    public static final class Builder {
        final HashMap<String, String> ColorUtils = new HashMap<>();
        int ColorUtilsCompanion = -1;
        String FlutterError;
        String IsEnabledMessage;
        String IsEnabledMessageCompanion;
        private final int Messages_gKt;
        private final String ToggleMessage;
        private final String ToggleMessageCompanion;
        private final int WakelockPlusApi;

        public Builder(String str, int i, String str2, int i2) {
            this.ToggleMessage = str;
            this.WakelockPlusApi = i;
            this.ToggleMessageCompanion = str2;
            this.Messages_gKt = i2;
        }

        public final MediaDescription FlutterError() {
            String strIsEnabledMessage;
            RtpMapAttribute rtpMapAttributeColorUtils;
            try {
                if (this.ColorUtils.containsKey("rtpmap")) {
                    rtpMapAttributeColorUtils = RtpMapAttribute.ColorUtils((String) Util.ColorUtilsCompanion(this.ColorUtils.get("rtpmap")));
                } else {
                    int i = this.Messages_gKt;
                    Assertions.ColorUtilsCompanion(i < 96);
                    if (i == 0) {
                        strIsEnabledMessage = IsEnabledMessage(0, "PCMU", 8000, 1);
                    } else if (i == 8) {
                        strIsEnabledMessage = IsEnabledMessage(8, "PCMA", 8000, 1);
                    } else if (i == 10) {
                        strIsEnabledMessage = IsEnabledMessage(10, "L16", 44100, 2);
                    } else if (i == 11) {
                        strIsEnabledMessage = IsEnabledMessage(11, "L16", 44100, 1);
                    } else {
                        StringBuilder sb = new StringBuilder("Unsupported static paylod type ");
                        sb.append(i);
                        throw new IllegalStateException(sb.toString());
                    }
                    rtpMapAttributeColorUtils = RtpMapAttribute.ColorUtils(strIsEnabledMessage);
                }
                return new MediaDescription(this, ImmutableMap.copyOf((Map) this.ColorUtils), rtpMapAttributeColorUtils, (byte) 0);
            } catch (ParserException e) {
                throw new IllegalStateException(e);
            }
        }

        private static String IsEnabledMessage(int i, String str, int i2, int i3) {
            return Util.IsEnabledMessage("%d %s/%d/%d", Integer.valueOf(i), str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
    }

    private MediaDescription(Builder builder, ImmutableMap<String, String> immutableMap, RtpMapAttribute rtpMapAttribute) {
        this.WakelockPlusApi = builder.ToggleMessage;
        this.ToggleMessage = builder.WakelockPlusApi;
        this.ToggleMessageCompanion = builder.ToggleMessageCompanion;
        this.Messages_gKt = builder.Messages_gKt;
        this.IsEnabledMessage = builder.IsEnabledMessage;
        this.ColorUtils = builder.FlutterError;
        this.ColorUtilsCompanion = builder.ColorUtilsCompanion;
        this.IsEnabledMessageCompanion = builder.IsEnabledMessageCompanion;
        this.FlutterError = immutableMap;
        this.WakelockPlusApiCompanion = rtpMapAttribute;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MediaDescription mediaDescription = (MediaDescription) obj;
        return this.WakelockPlusApi.equals(mediaDescription.WakelockPlusApi) && this.ToggleMessage == mediaDescription.ToggleMessage && this.ToggleMessageCompanion.equals(mediaDescription.ToggleMessageCompanion) && this.Messages_gKt == mediaDescription.Messages_gKt && this.ColorUtilsCompanion == mediaDescription.ColorUtilsCompanion && this.FlutterError.equals(mediaDescription.FlutterError) && this.WakelockPlusApiCompanion.equals(mediaDescription.WakelockPlusApiCompanion) && Util.IsEnabledMessageCompanion(this.IsEnabledMessage, mediaDescription.IsEnabledMessage) && Util.IsEnabledMessageCompanion(this.ColorUtils, mediaDescription.ColorUtils) && Util.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, mediaDescription.IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        int iHashCode = this.WakelockPlusApi.hashCode();
        int i = this.ToggleMessage;
        int iHashCode2 = this.ToggleMessageCompanion.hashCode();
        int i2 = this.Messages_gKt;
        int i3 = this.ColorUtilsCompanion;
        int iHashCode3 = this.FlutterError.hashCode();
        int iHashCode4 = this.WakelockPlusApiCompanion.hashCode();
        String str = this.IsEnabledMessage;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        String str2 = this.ColorUtils;
        int iHashCode6 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.IsEnabledMessageCompanion;
        return ((((((((((((((((((iHashCode + 217) * 31) + i) * 31) + iHashCode2) * 31) + i2) * 31) + i3) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + (str3 != null ? str3.hashCode() : 0);
    }
}
