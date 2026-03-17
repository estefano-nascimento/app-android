package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaCodecUtil {
    private static final Pattern ColorUtils = Pattern.compile("^\\D?(\\d+)$");
    private static final HashMap<CodecKey, List<MediaCodecInfo>> IsEnabledMessageCompanion = new HashMap<>();
    private static int IsEnabledMessage = -1;

    interface MediaCodecListCompat {
        android.media.MediaCodecInfo ColorUtils(int i);

        boolean ColorUtilsCompanion();

        boolean ColorUtilsCompanion(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        int IsEnabledMessage();

        boolean IsEnabledMessageCompanion(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);
    }

    interface ScoreProvider<T> {
        int IsEnabledMessage(T t);
    }

    public static class DecoderQueryException extends Exception {
        /* synthetic */ DecoderQueryException(Throwable th, byte b) {
            this(th);
        }

        private DecoderQueryException(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    private MediaCodecUtil() {
    }

    public static MediaCodecInfo FlutterError() throws DecoderQueryException {
        return IsEnabledMessage(MimeTypes.AUDIO_RAW);
    }

    private static MediaCodecInfo IsEnabledMessage(String str) throws DecoderQueryException {
        List<MediaCodecInfo> listFlutterError = FlutterError(str, false, false);
        if (listFlutterError.isEmpty()) {
            return null;
        }
        return listFlutterError.get(0);
    }

    public static List<MediaCodecInfo> FlutterError(String str, boolean z, boolean z2) throws DecoderQueryException {
        MediaCodecListCompat mediaCodecListCompatV16;
        synchronized (MediaCodecUtil.class) {
            CodecKey codecKey = new CodecKey(str, z, z2);
            HashMap<CodecKey, List<MediaCodecInfo>> map = IsEnabledMessageCompanion;
            List<MediaCodecInfo> list = map.get(codecKey);
            if (list != null) {
                return list;
            }
            if (Util.ToggleMessage >= 21) {
                mediaCodecListCompatV16 = new MediaCodecListCompatV21(z, z2);
            } else {
                mediaCodecListCompatV16 = new MediaCodecListCompatV16();
            }
            ArrayList<MediaCodecInfo> arrayListIsEnabledMessageCompanion = IsEnabledMessageCompanion(codecKey, mediaCodecListCompatV16);
            if (z && arrayListIsEnabledMessageCompanion.isEmpty() && 21 <= Util.ToggleMessage && Util.ToggleMessage <= 23) {
                arrayListIsEnabledMessageCompanion = IsEnabledMessageCompanion(codecKey, new MediaCodecListCompatV16());
                if (!arrayListIsEnabledMessageCompanion.isEmpty()) {
                    StringBuilder sb = new StringBuilder("MediaCodecList API didn't list secure decoder for: ");
                    sb.append(str);
                    sb.append(". Assuming: ");
                    sb.append(arrayListIsEnabledMessageCompanion.get(0).WakelockPlusApi);
                    Log.ColorUtils("MediaCodecUtil", sb.toString());
                }
            }
            if (MimeTypes.AUDIO_RAW.equals(str)) {
                if (Util.ToggleMessage < 26 && Util.IsEnabledMessage.equals("R9") && arrayListIsEnabledMessageCompanion.size() == 1 && arrayListIsEnabledMessageCompanion.get(0).WakelockPlusApi.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                    arrayListIsEnabledMessageCompanion.add(MediaCodecInfo.ColorUtils("OMX.google.raw.decoder", MimeTypes.AUDIO_RAW, MimeTypes.AUDIO_RAW, null, false, true, false, false));
                }
                Collections.sort(arrayListIsEnabledMessageCompanion, new MediaCodecUtil$$ExternalSyntheticLambda5(new ScoreProvider() { // from class: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$$ExternalSyntheticLambda6
                    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.ScoreProvider
                    public final int IsEnabledMessage(Object obj) {
                        return MediaCodecUtil.IsEnabledMessage((MediaCodecInfo) obj);
                    }
                }));
            }
            if (Util.ToggleMessage < 21 && arrayListIsEnabledMessageCompanion.size() > 1) {
                String str2 = arrayListIsEnabledMessageCompanion.get(0).WakelockPlusApi;
                if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                    Collections.sort(arrayListIsEnabledMessageCompanion, new MediaCodecUtil$$ExternalSyntheticLambda5(new ScoreProvider() { // from class: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$$ExternalSyntheticLambda7
                        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.ScoreProvider
                        public final int IsEnabledMessage(Object obj) {
                            return MediaCodecUtil.IsEnabledMessageCompanion((MediaCodecInfo) obj);
                        }
                    }));
                }
            }
            if (Util.ToggleMessage < 32 && arrayListIsEnabledMessageCompanion.size() > 1 && "OMX.qti.audio.decoder.flac".equals(arrayListIsEnabledMessageCompanion.get(0).WakelockPlusApi)) {
                arrayListIsEnabledMessageCompanion.add(arrayListIsEnabledMessageCompanion.remove(0));
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListIsEnabledMessageCompanion);
            map.put(codecKey, immutableListCopyOf);
            return immutableListCopyOf;
        }
    }

    @RequiresNonNull
    public static List<MediaCodecInfo> ColorUtilsCompanion(MediaCodecSelector mediaCodecSelector, Format format, boolean z, boolean z2) throws DecoderQueryException {
        List<MediaCodecInfo> listIsEnabledMessageCompanion;
        List<MediaCodecInfo> listIsEnabledMessageCompanion2 = mediaCodecSelector.IsEnabledMessageCompanion(format.MediaBrowserCompatApi21Impl, z, z2);
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(format);
        if (strIsEnabledMessageCompanion == null) {
            listIsEnabledMessageCompanion = ImmutableList.of();
        } else {
            listIsEnabledMessageCompanion = mediaCodecSelector.IsEnabledMessageCompanion(strIsEnabledMessageCompanion, z, z2);
        }
        return ImmutableList.builder().addAll((Iterable) listIsEnabledMessageCompanion2).addAll((Iterable) listIsEnabledMessageCompanion).build();
    }

    public static List<MediaCodecInfo> IsEnabledMessage(MediaCodecSelector mediaCodecSelector, Format format, boolean z, boolean z2) throws DecoderQueryException {
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(format);
        if (strIsEnabledMessageCompanion == null) {
            return ImmutableList.of();
        }
        return mediaCodecSelector.IsEnabledMessageCompanion(strIsEnabledMessageCompanion, z, z2);
    }

    public static List<MediaCodecInfo> ColorUtils(List<MediaCodecInfo> list, final Format format) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, new MediaCodecUtil$$ExternalSyntheticLambda5(new ScoreProvider() { // from class: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$$ExternalSyntheticLambda4
            @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.ScoreProvider
            public final int IsEnabledMessage(Object obj) {
                return MediaCodecUtil.IsEnabledMessageCompanion(format, (MediaCodecInfo) obj);
            }
        }));
        return arrayList;
    }

    public static int ColorUtils() throws DecoderQueryException {
        int i;
        if (IsEnabledMessage == -1) {
            MediaCodecInfo mediaCodecInfoIsEnabledMessage = IsEnabledMessage("video/avc");
            int iMax = 0;
            if (mediaCodecInfoIsEnabledMessage != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrColorUtils = mediaCodecInfoIsEnabledMessage.ColorUtils();
                int length = codecProfileLevelArrColorUtils.length;
                int iMax2 = 0;
                while (iMax < length) {
                    int i2 = codecProfileLevelArrColorUtils[iMax].level;
                    if (i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 16:
                            case 32:
                                i = 101376;
                                break;
                            case 64:
                                i = 202752;
                                break;
                            case 128:
                            case 256:
                                i = 414720;
                                break;
                            case 512:
                                i = 921600;
                                break;
                            case 1024:
                                i = 1310720;
                                break;
                            case 2048:
                            case 4096:
                                i = 2097152;
                                break;
                            case 8192:
                                i = 2228224;
                                break;
                            case 16384:
                                i = 5652480;
                                break;
                            case 32768:
                            case C.DEFAULT_BUFFER_SEGMENT_SIZE /* 65536 */:
                                i = 9437184;
                                break;
                            case 131072:
                            case 262144:
                            case 524288:
                                i = 35651584;
                                break;
                            default:
                                i = -1;
                                break;
                        }
                    } else {
                        i = 25344;
                    }
                    iMax2 = Math.max(i, iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, Util.ToggleMessage >= 21 ? 345600 : 172800);
            }
            IsEnabledMessage = iMax;
        }
        return IsEnabledMessage;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> ColorUtils(androidx.media3.common.Format r5) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.ColorUtils(androidx.media3.common.Format):android.util.Pair");
    }

    public static String IsEnabledMessageCompanion(Format format) {
        Pair<Integer, Integer> pairColorUtils;
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(format.MediaBrowserCompatApi21Impl)) {
            return MimeTypes.AUDIO_E_AC3;
        }
        if (!MimeTypes.VIDEO_DOLBY_VISION.equals(format.MediaBrowserCompatApi21Impl) || (pairColorUtils = ColorUtils(format)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairColorUtils.first).intValue();
        if (iIntValue == 16 || iIntValue == 256) {
            return MimeTypes.VIDEO_H265;
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        if (iIntValue == 1024) {
            return MimeTypes.VIDEO_AV1;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:221:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x02c6 A[Catch: Exception -> 0x0311, TRY_ENTER, TryCatch #5 {Exception -> 0x0311, blocks: (B:215:0x0008, B:217:0x001a, B:219:0x0024, B:222:0x0030, B:226:0x003e, B:228:0x0044, B:230:0x004a, B:232:0x0052, B:234:0x005a, B:236:0x0062, B:238:0x006a, B:240:0x0072, B:243:0x007b, B:246:0x0083, B:248:0x008b, B:250:0x0093, B:252:0x009b, B:254:0x00a5, B:256:0x00af, B:258:0x00b9, B:260:0x00c3, B:262:0x00cd, B:264:0x00d7, B:266:0x00e1, B:269:0x00ed, B:272:0x00f5, B:274:0x00fd, B:276:0x0105, B:278:0x010f, B:280:0x0119, B:282:0x0121, B:284:0x012b, B:287:0x0137, B:289:0x013b, B:291:0x0143, B:293:0x014b, B:295:0x0151, B:297:0x0159, B:299:0x0161, B:301:0x0169, B:388:0x02be, B:391:0x02c6, B:393:0x02cc, B:394:0x02e6, B:395:0x0307, B:304:0x0174, B:305:0x0179, B:307:0x0181, B:310:0x018c, B:312:0x0194, B:315:0x019f, B:317:0x01a7, B:320:0x01b2, B:322:0x01ba, B:325:0x01c5, B:327:0x01cd), top: B:411:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:414:0x02e6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.ArrayList<androidx.media3.exoplayer.mediacodec.MediaCodecInfo> IsEnabledMessageCompanion(androidx.media3.exoplayer.mediacodec.MediaCodecUtil.CodecKey r23, androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat r24) throws androidx.media3.exoplayer.mediacodec.MediaCodecUtil.DecoderQueryException {
        /*
            Method dump skipped, instruction units count: 793
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.IsEnabledMessageCompanion(androidx.media3.exoplayer.mediacodec.MediaCodecUtil$CodecKey, androidx.media3.exoplayer.mediacodec.MediaCodecUtil$MediaCodecListCompat):java.util.ArrayList");
    }

    static /* synthetic */ int IsEnabledMessage(MediaCodecInfo mediaCodecInfo) {
        String str = mediaCodecInfo.WakelockPlusApi;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Util.ToggleMessage >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    static /* synthetic */ int IsEnabledMessageCompanion(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.WakelockPlusApi.startsWith("OMX.google") ? 1 : 0;
    }

    private static boolean FlutterError(android.media.MediaCodecInfo mediaCodecInfo, String str) {
        if (Util.ToggleMessage < 29) {
            if (androidx.media3.common.MimeTypes.WakelockPlusApi(str)) {
                return true;
            }
            String lowerCase = Ascii.toLowerCase(mediaCodecInfo.getName());
            if (lowerCase.startsWith("arc.")) {
                return false;
            }
            if (lowerCase.startsWith("omx.google.") || lowerCase.startsWith("omx.ffmpeg.")) {
                return true;
            }
            if ((lowerCase.startsWith("omx.sec.") && lowerCase.contains(".sw.")) || lowerCase.equals("omx.qcom.video.decoder.hevcswvdec") || lowerCase.startsWith("c2.android.") || lowerCase.startsWith("c2.google.")) {
                return true;
            }
            return (lowerCase.startsWith("omx.") || lowerCase.startsWith("c2.")) ? false : true;
        }
        return mediaCodecInfo.isSoftwareOnly();
    }

    private static Pair<Integer, Integer> ColorUtilsCompanion(String str, String[] strArr) {
        if (strArr.length < 3) {
            StringBuilder sb = new StringBuilder("Ignoring malformed Dolby Vision codec string: ");
            sb.append(str);
            Log.ColorUtils("MediaCodecUtil", sb.toString());
            return null;
        }
        Matcher matcher = ColorUtils.matcher(strArr[1]);
        if (!matcher.matches()) {
            StringBuilder sb2 = new StringBuilder("Ignoring malformed Dolby Vision codec string: ");
            sb2.append(str);
            Log.ColorUtils("MediaCodecUtil", sb2.toString());
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numColorUtilsCompanion = ColorUtilsCompanion(strGroup);
        if (numColorUtilsCompanion == null) {
            StringBuilder sb3 = new StringBuilder("Unknown Dolby Vision profile string: ");
            sb3.append(strGroup);
            Log.ColorUtils("MediaCodecUtil", sb3.toString());
            return null;
        }
        String str2 = strArr[2];
        Integer numColorUtils = ColorUtils(str2);
        if (numColorUtils == null) {
            StringBuilder sb4 = new StringBuilder("Unknown Dolby Vision level string: ");
            sb4.append(str2);
            Log.ColorUtils("MediaCodecUtil", sb4.toString());
            return null;
        }
        return new Pair<>(numColorUtilsCompanion, numColorUtils);
    }

    private static Pair<Integer, Integer> IsEnabledMessageCompanion(String str, String[] strArr, ColorInfo colorInfo) {
        if (strArr.length < 4) {
            StringBuilder sb = new StringBuilder("Ignoring malformed HEVC codec string: ");
            sb.append(str);
            Log.ColorUtils("MediaCodecUtil", sb.toString());
            return null;
        }
        int i = 1;
        Matcher matcher = ColorUtils.matcher(strArr[1]);
        if (!matcher.matches()) {
            StringBuilder sb2 = new StringBuilder("Ignoring malformed HEVC codec string: ");
            sb2.append(str);
            Log.ColorUtils("MediaCodecUtil", sb2.toString());
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            if ("2".equals(strGroup)) {
                i = (colorInfo == null || colorInfo.WakelockPlusApiCodec != 6) ? 2 : 4096;
            } else {
                StringBuilder sb3 = new StringBuilder("Unknown HEVC profile string: ");
                sb3.append(strGroup);
                Log.ColorUtils("MediaCodecUtil", sb3.toString());
                return null;
            }
        }
        String str2 = strArr[3];
        Integer numFlutterError = FlutterError(str2);
        if (numFlutterError == null) {
            StringBuilder sb4 = new StringBuilder("Unknown HEVC level string: ");
            sb4.append(str2);
            Log.ColorUtils("MediaCodecUtil", sb4.toString());
            return null;
        }
        return new Pair<>(Integer.valueOf(i), numFlutterError);
    }

    private static Pair<Integer, Integer> IsEnabledMessageCompanion(String str, String[] strArr) {
        int i;
        int i2;
        int i3 = 2;
        if (strArr.length < 2) {
            StringBuilder sb = new StringBuilder("Ignoring malformed AVC codec string: ");
            sb.append(str);
            Log.ColorUtils("MediaCodecUtil", sb.toString());
            return null;
        }
        int i4 = 1;
        try {
            if (strArr[1].length() == 6) {
                i = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i2 = Integer.parseInt(strArr[1].substring(4), 16);
            } else if (strArr.length >= 3) {
                i = Integer.parseInt(strArr[1]);
                i2 = Integer.parseInt(strArr[2]);
            } else {
                StringBuilder sb2 = new StringBuilder("Ignoring malformed AVC codec string: ");
                sb2.append(str);
                Log.ColorUtils("MediaCodecUtil", sb2.toString());
                return null;
            }
            if (i == 66) {
                i3 = 1;
            } else if (i != 77) {
                i3 = i != 88 ? i != 100 ? i != 110 ? i != 122 ? i != 244 ? -1 : 64 : 32 : 16 : 8 : 4;
            }
            if (i3 == -1) {
                StringBuilder sb3 = new StringBuilder("Unknown AVC profile: ");
                sb3.append(i);
                Log.ColorUtils("MediaCodecUtil", sb3.toString());
                return null;
            }
            switch (i2) {
                case 10:
                    break;
                case 11:
                    i4 = 4;
                    break;
                case 12:
                    i4 = 8;
                    break;
                case 13:
                    i4 = 16;
                    break;
                default:
                    switch (i2) {
                        case 20:
                            i4 = 32;
                            break;
                        case 21:
                            i4 = 64;
                            break;
                        case 22:
                            i4 = 128;
                            break;
                        default:
                            switch (i2) {
                                case 30:
                                    i4 = 256;
                                    break;
                                case 31:
                                    i4 = 512;
                                    break;
                                case 32:
                                    i4 = 1024;
                                    break;
                                default:
                                    switch (i2) {
                                        case 40:
                                            i4 = 2048;
                                            break;
                                        case 41:
                                            i4 = 4096;
                                            break;
                                        case 42:
                                            i4 = 8192;
                                            break;
                                        default:
                                            switch (i2) {
                                                case 50:
                                                    i4 = 16384;
                                                    break;
                                                case 51:
                                                    i4 = 32768;
                                                    break;
                                                case 52:
                                                    i4 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                                                    break;
                                                default:
                                                    i4 = -1;
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
            if (i4 == -1) {
                StringBuilder sb4 = new StringBuilder("Unknown AVC level: ");
                sb4.append(i2);
                Log.ColorUtils("MediaCodecUtil", sb4.toString());
                return null;
            }
            return new Pair<>(Integer.valueOf(i3), Integer.valueOf(i4));
        } catch (NumberFormatException unused) {
            StringBuilder sb5 = new StringBuilder("Ignoring malformed AVC codec string: ");
            sb5.append(str);
            Log.ColorUtils("MediaCodecUtil", sb5.toString());
            return null;
        }
    }

    private static Pair<Integer, Integer> ColorUtils(String str, String[] strArr) {
        if (strArr.length < 3) {
            StringBuilder sb = new StringBuilder("Ignoring malformed VP9 codec string: ");
            sb.append(str);
            Log.ColorUtils("MediaCodecUtil", sb.toString());
            return null;
        }
        int i = 1;
        try {
            int i2 = Integer.parseInt(strArr[1]);
            int i3 = Integer.parseInt(strArr[2]);
            int i4 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? -1 : 8 : 4 : 2 : 1;
            if (i4 == -1) {
                StringBuilder sb2 = new StringBuilder("Unknown VP9 profile: ");
                sb2.append(i2);
                Log.ColorUtils("MediaCodecUtil", sb2.toString());
                return null;
            }
            if (i3 != 10) {
                if (i3 == 11) {
                    i = 2;
                } else if (i3 == 20) {
                    i = 4;
                } else if (i3 == 21) {
                    i = 8;
                } else if (i3 == 30) {
                    i = 16;
                } else if (i3 == 31) {
                    i = 32;
                } else if (i3 == 40) {
                    i = 64;
                } else if (i3 == 41) {
                    i = 128;
                } else if (i3 == 50) {
                    i = 256;
                } else if (i3 != 51) {
                    switch (i3) {
                        case 60:
                            i = 2048;
                            break;
                        case 61:
                            i = 4096;
                            break;
                        case 62:
                            i = 8192;
                            break;
                        default:
                            i = -1;
                            break;
                    }
                } else {
                    i = 512;
                }
            }
            if (i == -1) {
                StringBuilder sb3 = new StringBuilder("Unknown VP9 level: ");
                sb3.append(i3);
                Log.ColorUtils("MediaCodecUtil", sb3.toString());
                return null;
            }
            return new Pair<>(Integer.valueOf(i4), Integer.valueOf(i));
        } catch (NumberFormatException unused) {
            StringBuilder sb4 = new StringBuilder("Ignoring malformed VP9 codec string: ");
            sb4.append(str);
            Log.ColorUtils("MediaCodecUtil", sb4.toString());
            return null;
        }
    }

    private static Pair<Integer, Integer> FlutterError(String str, String[] strArr, ColorInfo colorInfo) {
        int i;
        int i2 = 4;
        if (strArr.length < 4) {
            StringBuilder sb = new StringBuilder("Ignoring malformed AV1 codec string: ");
            sb.append(str);
            Log.ColorUtils("MediaCodecUtil", sb.toString());
            return null;
        }
        try {
            int i3 = Integer.parseInt(strArr[1]);
            int i4 = Integer.parseInt(strArr[2].substring(0, 2));
            int i5 = Integer.parseInt(strArr[3]);
            if (i3 != 0) {
                StringBuilder sb2 = new StringBuilder("Unknown AV1 profile: ");
                sb2.append(i3);
                Log.ColorUtils("MediaCodecUtil", sb2.toString());
                return null;
            }
            if (i5 != 8 && i5 != 10) {
                StringBuilder sb3 = new StringBuilder("Unknown AV1 bit depth: ");
                sb3.append(i5);
                Log.ColorUtils("MediaCodecUtil", sb3.toString());
                return null;
            }
            if (i5 != 8) {
                i = (colorInfo == null || !(colorInfo.ArtificialStackFrames != null || colorInfo.WakelockPlusApiCodec == 7 || colorInfo.WakelockPlusApiCodec == 6)) ? 2 : 4096;
            } else {
                i = 1;
            }
            switch (i4) {
                case 0:
                    i2 = 1;
                    break;
                case 1:
                    i2 = 2;
                    break;
                case 2:
                    break;
                case 3:
                    i2 = 8;
                    break;
                case 4:
                    i2 = 16;
                    break;
                case 5:
                    i2 = 32;
                    break;
                case 6:
                    i2 = 64;
                    break;
                case 7:
                    i2 = 128;
                    break;
                case 8:
                    i2 = 256;
                    break;
                case 9:
                    i2 = 512;
                    break;
                case 10:
                    i2 = 1024;
                    break;
                case 11:
                    i2 = 2048;
                    break;
                case 12:
                    i2 = 4096;
                    break;
                case 13:
                    i2 = 8192;
                    break;
                case 14:
                    i2 = 16384;
                    break;
                case 15:
                    i2 = 32768;
                    break;
                case 16:
                    i2 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    break;
                case 17:
                    i2 = 131072;
                    break;
                case 18:
                    i2 = 262144;
                    break;
                case 19:
                    i2 = 524288;
                    break;
                case 20:
                    i2 = 1048576;
                    break;
                case 21:
                    i2 = 2097152;
                    break;
                case 22:
                    i2 = ErrorCode.YT_SDK_VERIFY_ERROR;
                    break;
                case 23:
                    i2 = 8388608;
                    break;
                default:
                    i2 = -1;
                    break;
            }
            if (i2 == -1) {
                StringBuilder sb4 = new StringBuilder("Unknown AV1 level: ");
                sb4.append(i4);
                Log.ColorUtils("MediaCodecUtil", sb4.toString());
                return null;
            }
            return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
        } catch (NumberFormatException unused) {
            StringBuilder sb5 = new StringBuilder("Ignoring malformed AV1 codec string: ");
            sb5.append(str);
            Log.ColorUtils("MediaCodecUtil", sb5.toString());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x005d A[PHI: r7
      0x005d: PHI (r7v1 int) = (r7v0 int), (r7v2 int), (r7v3 int), (r7v4 int), (r7v5 int), (r7v6 int) binds: [B:46:0x0038, B:48:0x003c, B:50:0x0040, B:52:0x0044, B:54:0x0048, B:56:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.util.Pair<java.lang.Integer, java.lang.Integer> IsEnabledMessage(java.lang.String r8, java.lang.String[] r9) {
        /*
            int r0 = r9.length
            r1 = 0
            java.lang.String r2 = "MediaCodecUtil"
            java.lang.String r3 = "Ignoring malformed MP4A codec string: "
            r4 = 3
            if (r0 == r4) goto L19
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r3)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            androidx.media3.common.util.Log.ColorUtils(r2, r8)
            return r1
        L19:
            r0 = 1
            r5 = r9[r0]     // Catch: java.lang.NumberFormatException -> L6f
            r6 = 16
            int r5 = java.lang.Integer.parseInt(r5, r6)     // Catch: java.lang.NumberFormatException -> L6f
            java.lang.String r5 = androidx.media3.common.MimeTypes.FlutterError(r5)     // Catch: java.lang.NumberFormatException -> L6f
            java.lang.String r6 = "audio/mp4a-latm"
            boolean r5 = r6.equals(r5)     // Catch: java.lang.NumberFormatException -> L6f
            if (r5 == 0) goto L7e
            r5 = 2
            r9 = r9[r5]     // Catch: java.lang.NumberFormatException -> L6f
            int r9 = java.lang.Integer.parseInt(r9)     // Catch: java.lang.NumberFormatException -> L6f
            r6 = -1
            r7 = 17
            if (r9 == r7) goto L5d
            r7 = 20
            if (r9 == r7) goto L5d
            r7 = 23
            if (r9 == r7) goto L5d
            r7 = 29
            if (r9 == r7) goto L5d
            r7 = 39
            if (r9 == r7) goto L5d
            r7 = 42
            if (r9 == r7) goto L5d
            switch(r9) {
                case 1: goto L5b;
                case 2: goto L59;
                case 3: goto L5e;
                case 4: goto L57;
                case 5: goto L55;
                case 6: goto L53;
                default: goto L51;
            }     // Catch: java.lang.NumberFormatException -> L6f
        L51:
            r4 = r6
            goto L5e
        L53:
            r4 = 6
            goto L5e
        L55:
            r4 = 5
            goto L5e
        L57:
            r4 = 4
            goto L5e
        L59:
            r4 = r5
            goto L5e
        L5b:
            r4 = r0
            goto L5e
        L5d:
            r4 = r7
        L5e:
            if (r4 == r6) goto L7e
            android.util.Pair r9 = new android.util.Pair     // Catch: java.lang.NumberFormatException -> L6f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.NumberFormatException -> L6f
            r4 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.NumberFormatException -> L6f
            r9.<init>(r0, r4)     // Catch: java.lang.NumberFormatException -> L6f
            return r9
        L6f:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r3)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            androidx.media3.common.util.Log.ColorUtils(r2, r8)
        L7e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.IsEnabledMessage(java.lang.String, java.lang.String[]):android.util.Pair");
    }

    static /* synthetic */ int ColorUtils(ScoreProvider scoreProvider, Object obj, Object obj2) {
        return scoreProvider.IsEnabledMessage(obj2) - scoreProvider.IsEnabledMessage(obj);
    }

    static final class MediaCodecListCompatV21 implements MediaCodecListCompat {
        private final int ColorUtils;
        private android.media.MediaCodecInfo[] ColorUtilsCompanion;

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public final boolean ColorUtilsCompanion() {
            return true;
        }

        public MediaCodecListCompatV21(boolean z, boolean z2) {
            this.ColorUtils = (z || z2) ? 1 : 0;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public final int IsEnabledMessage() {
            ColorUtils();
            return this.ColorUtilsCompanion.length;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public final android.media.MediaCodecInfo ColorUtils(int i) {
            ColorUtils();
            return this.ColorUtilsCompanion[i];
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public final boolean IsEnabledMessageCompanion(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public final boolean ColorUtilsCompanion(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @EnsuresNonNull
        private void ColorUtils() {
            if (this.ColorUtilsCompanion == null) {
                this.ColorUtilsCompanion = new MediaCodecList(this.ColorUtils).getCodecInfos();
            }
        }
    }

    static final class MediaCodecListCompatV16 implements MediaCodecListCompat {
        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public final boolean ColorUtilsCompanion() {
            return false;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public final boolean ColorUtilsCompanion(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        private MediaCodecListCompatV16() {
        }

        /* synthetic */ MediaCodecListCompatV16(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public final int IsEnabledMessage() {
            return MediaCodecList.getCodecCount();
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public final android.media.MediaCodecInfo ColorUtils(int i) {
            return MediaCodecList.getCodecInfoAt(i);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public final boolean IsEnabledMessageCompanion(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }
    }

    static final class CodecKey {
        public final String ColorUtilsCompanion;
        public final boolean IsEnabledMessage;
        public final boolean IsEnabledMessageCompanion;

        public CodecKey(String str, boolean z, boolean z2) {
            this.ColorUtilsCompanion = str;
            this.IsEnabledMessage = z;
            this.IsEnabledMessageCompanion = z2;
        }

        public final int hashCode() {
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            return ((((iHashCode + 31) * 31) + (this.IsEnabledMessage ? 1231 : 1237)) * 31) + (this.IsEnabledMessageCompanion ? 1231 : 1237);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != CodecKey.class) {
                return false;
            }
            CodecKey codecKey = (CodecKey) obj;
            return TextUtils.equals(this.ColorUtilsCompanion, codecKey.ColorUtilsCompanion) && this.IsEnabledMessage == codecKey.IsEnabledMessage && this.IsEnabledMessageCompanion == codecKey.IsEnabledMessageCompanion;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:227:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.Integer FlutterError(java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 656
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.FlutterError(java.lang.String):java.lang.Integer");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:109:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.Integer ColorUtilsCompanion(java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.ColorUtilsCompanion(java.lang.String):java.lang.Integer");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.Integer ColorUtils(java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.ColorUtils(java.lang.String):java.lang.Integer");
    }

    static /* synthetic */ int IsEnabledMessageCompanion(Format format, MediaCodecInfo mediaCodecInfo) {
        return (mediaCodecInfo.IsEnabledMessageCompanion(format) && mediaCodecInfo.IsEnabledMessage(format, false)) ? 1 : 0;
    }
}
