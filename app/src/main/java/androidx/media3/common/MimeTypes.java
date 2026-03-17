package androidx.media3.common;

import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes6.dex */
public final class MimeTypes {
    private static final ArrayList<CustomMimeType> IsEnabledMessage = new ArrayList<>();
    private static final Pattern ColorUtils = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    static final class CustomMimeType {
        public final String ColorUtils;
        public final String FlutterError;
        public final int IsEnabledMessageCompanion;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean IsEnabledMessageCompanion(java.lang.String r3, java.lang.String r4) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.common.MimeTypes.IsEnabledMessageCompanion(java.lang.String, java.lang.String):boolean");
    }

    public static String ColorUtilsCompanion(String str) {
        int iIndexOf;
        if (str == null) {
            return null;
        }
        for (String str2 : Util.ToggleMessage(str)) {
            String strFlutterError = FlutterError(str2);
            if (strFlutterError != null) {
                if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.BASE_TYPE_VIDEO.equals((strFlutterError == null || (iIndexOf = strFlutterError.indexOf(47)) == -1) ? null : strFlutterError.substring(0, iIndexOf))) {
                    return strFlutterError;
                }
            }
        }
        return null;
    }

    public static boolean ColorUtilsCompanion(String str, String str2) {
        return ColorUtils(str, str2) != null;
    }

    public static String ColorUtils(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        String[] strArrToggleMessage = Util.ToggleMessage(str);
        StringBuilder sb = new StringBuilder();
        for (String str3 : strArrToggleMessage) {
            if (str2.equals(FlutterError(str3))) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str3);
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    public static String ColorUtils(String str) {
        int iIndexOf;
        if (str == null) {
            return null;
        }
        for (String str2 : Util.ToggleMessage(str)) {
            String strFlutterError = FlutterError(str2);
            if (strFlutterError != null) {
                if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.BASE_TYPE_AUDIO.equals((strFlutterError == null || (iIndexOf = strFlutterError.indexOf(47)) == -1) ? null : strFlutterError.substring(0, iIndexOf))) {
                    return strFlutterError;
                }
            }
        }
        return null;
    }

    public static String FlutterError(String str) {
        Mp4aObjectType mp4aObjectTypeWakelockPlusApiCompanionExternalSyntheticLambda0;
        String strFlutterError = null;
        if (str == null) {
            return null;
        }
        String lowerCase = Ascii.toLowerCase(str.trim());
        if (lowerCase.startsWith("avc1") || lowerCase.startsWith("avc3")) {
            return "video/avc";
        }
        if (lowerCase.startsWith("hev1") || lowerCase.startsWith("hvc1")) {
            return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_H265;
        }
        if (lowerCase.startsWith("dvav") || lowerCase.startsWith("dva1") || lowerCase.startsWith("dvhe") || lowerCase.startsWith("dvh1")) {
            return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_DOLBY_VISION;
        }
        if (lowerCase.startsWith("av01")) {
            return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_AV1;
        }
        if (lowerCase.startsWith("vp9") || lowerCase.startsWith("vp09")) {
            return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_VP9;
        }
        if (lowerCase.startsWith("vp8") || lowerCase.startsWith("vp08")) {
            return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_VP8;
        }
        if (!lowerCase.startsWith("mp4a")) {
            return lowerCase.startsWith("mha1") ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_MPEGH_MHA1 : lowerCase.startsWith("mhm1") ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_MPEGH_MHM1 : (lowerCase.startsWith("ac-3") || lowerCase.startsWith("dac3")) ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AC3 : (lowerCase.startsWith("ec-3") || lowerCase.startsWith("dec3")) ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_E_AC3 : lowerCase.startsWith(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.CODEC_E_AC3_JOC) ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_E_AC3_JOC : (lowerCase.startsWith("ac-4") || lowerCase.startsWith("dac4")) ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AC4 : lowerCase.startsWith("dtsc") ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_DTS : lowerCase.startsWith("dtse") ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_DTS_EXPRESS : (lowerCase.startsWith("dtsh") || lowerCase.startsWith("dtsl")) ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_DTS_HD : lowerCase.startsWith("dtsx") ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_DTS_X : lowerCase.startsWith("opus") ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_OPUS : lowerCase.startsWith("vorbis") ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_VORBIS : lowerCase.startsWith("flac") ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_FLAC : lowerCase.startsWith("stpp") ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_TTML : lowerCase.startsWith("wvtt") ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.TEXT_VTT : lowerCase.contains("cea708") ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_CEA708 : (lowerCase.contains("eia608") || lowerCase.contains("cea608")) ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_CEA608 : WakelockPlusApiCompanionExternalSyntheticLambda1(lowerCase);
        }
        if (lowerCase.startsWith("mp4a.") && (mp4aObjectTypeWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(lowerCase)) != null) {
            strFlutterError = FlutterError(mp4aObjectTypeWakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion);
        }
        return strFlutterError == null ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AAC : strFlutterError;
    }

    public static int IsEnabledMessageCompanion(String str) {
        int iIndexOf;
        int iIndexOf2;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        String strSubstring = null;
        if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.BASE_TYPE_AUDIO.equals((str == null || (iIndexOf = str.indexOf(47)) == -1) ? null : str.substring(0, iIndexOf))) {
            return 1;
        }
        if (str != null && (iIndexOf2 = str.indexOf(47)) != -1) {
            strSubstring = str.substring(0, iIndexOf2);
        }
        if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.BASE_TYPE_VIDEO.equals(strSubstring)) {
            return 2;
        }
        if (ToggleMessage(str)) {
            return 3;
        }
        if (Messages_gKt(str)) {
            return 4;
        }
        if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_ID3.equals(str) || com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_EMSG.equals(str) || com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_SCTE35.equals(str)) {
            return 5;
        }
        if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_CAMERA_MOTION.equals(str)) {
            return 6;
        }
        int size = IsEnabledMessage.size();
        for (int i = 0; i < size; i++) {
            CustomMimeType customMimeType = IsEnabledMessage.get(i);
            if (str.equals(customMimeType.FlutterError)) {
                return customMimeType.IsEnabledMessageCompanion;
            }
        }
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int FlutterError(java.lang.String r7, java.lang.String r8) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.common.MimeTypes.FlutterError(java.lang.String, java.lang.String):int");
    }

    public static int IsEnabledMessage(String str) {
        return IsEnabledMessageCompanion(FlutterError(str));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String ArtificialStackFrames(java.lang.String r6) {
        /*
            if (r6 != 0) goto L4
            r6 = 0
            return r6
        L4:
            java.lang.String r6 = com.google.common.base.Ascii.toLowerCase(r6)
            r6.hashCode()
            int r0 = r6.hashCode()
            r1 = 5
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r0) {
                case -1007807498: goto L4a;
                case -979095690: goto L40;
                case -586683234: goto L36;
                case -432836268: goto L2c;
                case -432836267: goto L22;
                case 187090231: goto L18;
                default: goto L17;
            }
        L17:
            goto L54
        L18:
            java.lang.String r0 = "audio/mp3"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L54
            r0 = r1
            goto L55
        L22:
            java.lang.String r0 = "audio/mpeg-l2"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L54
            r0 = r2
            goto L55
        L2c:
            java.lang.String r0 = "audio/mpeg-l1"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L54
            r0 = r3
            goto L55
        L36:
            java.lang.String r0 = "audio/x-wav"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L54
            r0 = r4
            goto L55
        L40:
            java.lang.String r0 = "application/x-mpegurl"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L54
            r0 = r5
            goto L55
        L4a:
            java.lang.String r0 = "audio/x-flac"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L54
            r0 = 0
            goto L55
        L54:
            r0 = -1
        L55:
            if (r0 == 0) goto L71
            if (r0 == r5) goto L6e
            if (r0 == r4) goto L6b
            if (r0 == r3) goto L68
            if (r0 == r2) goto L65
            if (r0 == r1) goto L62
            return r6
        L62:
            java.lang.String r6 = "audio/mpeg"
            return r6
        L65:
            java.lang.String r6 = "audio/mpeg-L2"
            return r6
        L68:
            java.lang.String r6 = "audio/mpeg-L1"
            return r6
        L6b:
            java.lang.String r6 = "audio/wav"
            return r6
        L6e:
            java.lang.String r6 = "application/x-mpegURL"
            return r6
        L71:
            java.lang.String r6 = "audio/flac"
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.common.MimeTypes.ArtificialStackFrames(java.lang.String):java.lang.String");
    }

    public static boolean ToggleMessageCompanion(String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_WEBM) || str.startsWith(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_WEBM) || str.startsWith(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_WEBM) || str.startsWith(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_MATROSKA) || str.startsWith(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_MATROSKA) || str.startsWith(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_MATROSKA);
    }

    private static String WakelockPlusApiCompanionExternalSyntheticLambda1(String str) {
        int size = IsEnabledMessage.size();
        for (int i = 0; i < size; i++) {
            CustomMimeType customMimeType = IsEnabledMessage.get(i);
            if (str.startsWith(customMimeType.ColorUtils)) {
                return customMimeType.FlutterError;
            }
        }
        return null;
    }

    private MimeTypes() {
    }

    private static Mp4aObjectType WakelockPlusApiCompanionExternalSyntheticLambda0(String str) {
        Matcher matcher = ColorUtils.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String str2 = (String) Assertions.FlutterError(matcher.group(1));
        String strGroup = matcher.group(2);
        try {
            return new Mp4aObjectType(Integer.parseInt(str2, 16), strGroup != null ? Integer.parseInt(strGroup) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static final class Mp4aObjectType {
        public final int IsEnabledMessage;
        public final int IsEnabledMessageCompanion;

        public Mp4aObjectType(int i, int i2) {
            this.IsEnabledMessageCompanion = i;
            this.IsEnabledMessage = i2;
        }

        public final int IsEnabledMessage() {
            int i = this.IsEnabledMessage;
            if (i == 2) {
                return 10;
            }
            if (i == 5) {
                return 11;
            }
            if (i == 29) {
                return 12;
            }
            if (i == 42) {
                return 16;
            }
            if (i != 22) {
                return i != 23 ? 0 : 15;
            }
            return 1073741824;
        }
    }

    public static boolean WakelockPlusApi(String str) {
        int iIndexOf;
        String strSubstring = null;
        if (str != null && (iIndexOf = str.indexOf(47)) != -1) {
            strSubstring = str.substring(0, iIndexOf);
        }
        return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.BASE_TYPE_AUDIO.equals(strSubstring);
    }

    public static boolean Messages_gKt(String str) {
        int iIndexOf;
        String strSubstring = null;
        if (str != null && (iIndexOf = str.indexOf(47)) != -1) {
            strSubstring = str.substring(0, iIndexOf);
        }
        return "image".equals(strSubstring) || "application/x-image-uri".equals(str);
    }

    @Pure
    public static boolean ToggleMessage(String str) {
        int iIndexOf;
        String strSubstring = null;
        if (str != null && (iIndexOf = str.indexOf(47)) != -1) {
            strSubstring = str.substring(0, iIndexOf);
        }
        return "text".equals(strSubstring) || "application/x-media3-cues".equals(str) || com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_CEA608.equals(str) || com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_CEA708.equals(str) || com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_MP4CEA608.equals(str) || com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_SUBRIP.equals(str) || com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_TTML.equals(str) || com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_TX3G.equals(str) || com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_MP4VTT.equals(str) || com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_RAWCC.equals(str) || com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_VOBSUB.equals(str) || com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_PGS.equals(str) || com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_DVBSUBS.equals(str);
    }

    public static boolean WakelockPlusApiCompanion(String str) {
        int iIndexOf;
        String strSubstring = null;
        if (str != null && (iIndexOf = str.indexOf(47)) != -1) {
            strSubstring = str.substring(0, iIndexOf);
        }
        return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.BASE_TYPE_VIDEO.equals(strSubstring);
    }

    public static String FlutterError(int i) {
        if (i == 32) {
            return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_MP4V;
        }
        if (i == 33) {
            return "video/avc";
        }
        if (i == 35) {
            return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_H265;
        }
        if (i == 64) {
            return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AAC;
        }
        if (i == 163) {
            return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_VC1;
        }
        if (i == 177) {
            return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_VP9;
        }
        if (i == 221) {
            return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_VORBIS;
        }
        if (i == 165) {
            return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AC3;
        }
        if (i == 166) {
            return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_E_AC3;
        }
        switch (i) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_MPEG2;
            case 102:
            case 103:
            case 104:
                return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AAC;
            case 105:
            case 107:
                return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_MPEG;
            case 106:
                return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_MPEG;
            case 108:
                return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.IMAGE_JPEG;
            default:
                switch (i) {
                    case 169:
                    case TsExtractor.TS_STREAM_TYPE_AC4 /* 172 */:
                        return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_DTS;
                    case 170:
                    case 171:
                        return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_DTS_HD;
                    case 173:
                        return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_OPUS;
                    case 174:
                        return com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AC4;
                    default:
                        return null;
                }
        }
    }
}
