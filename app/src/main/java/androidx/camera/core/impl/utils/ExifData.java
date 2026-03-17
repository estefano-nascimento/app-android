package androidx.camera.core.impl.utils;

import android.os.Build;
import android.util.Pair;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.CameraCaptureMetaData;
import androidx.core.util.Preconditions;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Global;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class ExifData {
    static final String[] ColorUtils = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    static final ExifTag[] ColorUtilsCompanion;
    static final ExifTag[][] FlutterError;
    static final HashSet<String> IsEnabledMessage;
    private static final ExifTag[] Messages_gKt;
    private static final ExifTag[] ToggleMessage;
    private static final ExifTag[] WakelockPlusApi;
    private static final ExifTag[] WakelockPlusApiCompanion;
    final ByteOrder IsEnabledMessageCompanion;
    private final List<Map<String, ExifAttribute>> ToggleMessageCompanion;

    public enum WhiteBalanceMode {
        AUTO,
        MANUAL
    }

    static {
        ExifTag[] exifTagArr = {new ExifTag("ImageWidth", 256, 3, 4), new ExifTag("ImageLength", TsExtractor.TS_STREAM_TYPE_AIT, 3, 4), new ExifTag("Make", 271, 2), new ExifTag("Model", 272, 2), new ExifTag("Orientation", 274, 3), new ExifTag("XResolution", 282, 5), new ExifTag("YResolution", 283, 5), new ExifTag("ResolutionUnit", 296, 3), new ExifTag("Software", 305, 2), new ExifTag("DateTime", 306, 2), new ExifTag("YCbCrPositioning", 531, 3), new ExifTag("SubIFDPointer", 330, 4), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4)};
        WakelockPlusApi = exifTagArr;
        ExifTag[] exifTagArr2 = {new ExifTag("ExposureTime", 33434, 5), new ExifTag("FNumber", 33437, 5), new ExifTag("ExposureProgram", 34850, 3), new ExifTag("PhotographicSensitivity", 34855, 3), new ExifTag("SensitivityType", 34864, 3), new ExifTag("ExifVersion", 36864, 2), new ExifTag("DateTimeOriginal", 36867, 2), new ExifTag("DateTimeDigitized", 36868, 2), new ExifTag("ComponentsConfiguration", 37121, 7), new ExifTag("ShutterSpeedValue", 37377, 10), new ExifTag("ApertureValue", 37378, 5), new ExifTag("BrightnessValue", 37379, 10), new ExifTag("ExposureBiasValue", 37380, 10), new ExifTag("MaxApertureValue", 37381, 5), new ExifTag("MeteringMode", 37383, 3), new ExifTag("LightSource", 37384, 3), new ExifTag("Flash", 37385, 3), new ExifTag("FocalLength", 37386, 5), new ExifTag("SubSecTime", 37520, 2), new ExifTag("SubSecTimeOriginal", 37521, 2), new ExifTag("SubSecTimeDigitized", 37522, 2), new ExifTag("FlashpixVersion", 40960, 7), new ExifTag("ColorSpace", 40961, 3), new ExifTag("PixelXDimension", 40962, 3, 4), new ExifTag("PixelYDimension", 40963, 3, 4), new ExifTag("InteroperabilityIFDPointer", 40965, 4), new ExifTag("FocalPlaneResolutionUnit", 41488, 3), new ExifTag("SensingMethod", 41495, 3), new ExifTag("FileSource", 41728, 7), new ExifTag("SceneType", 41729, 7), new ExifTag("CustomRendered", 41985, 3), new ExifTag("ExposureMode", 41986, 3), new ExifTag("WhiteBalance", 41987, 3), new ExifTag("SceneCaptureType", 41990, 3), new ExifTag("Contrast", 41992, 3), new ExifTag("Saturation", 41993, 3), new ExifTag("Sharpness", 41994, 3)};
        WakelockPlusApiCompanion = exifTagArr2;
        ExifTag[] exifTagArr3 = {new ExifTag("GPSVersionID", 0, 1), new ExifTag("GPSLatitudeRef", 1, 2), new ExifTag("GPSLatitude", 2, 5, 10), new ExifTag("GPSLongitudeRef", 3, 2), new ExifTag("GPSLongitude", 4, 5, 10), new ExifTag("GPSAltitudeRef", 5, 1), new ExifTag("GPSAltitude", 6, 5), new ExifTag("GPSTimeStamp", 7, 5), new ExifTag("GPSSpeedRef", 12, 2), new ExifTag("GPSTrackRef", 14, 2), new ExifTag("GPSImgDirectionRef", 16, 2), new ExifTag("GPSDestBearingRef", 23, 2), new ExifTag("GPSDestDistanceRef", 25, 2)};
        ToggleMessage = exifTagArr3;
        ColorUtilsCompanion = new ExifTag[]{new ExifTag("SubIFDPointer", 330, 4), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("InteroperabilityIFDPointer", 40965, 4)};
        ExifTag[] exifTagArr4 = {new ExifTag("InteroperabilityIndex", 1, 2)};
        Messages_gKt = exifTagArr4;
        FlutterError = new ExifTag[][]{exifTagArr, exifTagArr2, exifTagArr3, exifTagArr4};
        IsEnabledMessage = new HashSet<>(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
    }

    ExifData(ByteOrder byteOrder, List<Map<String, ExifAttribute>> list) {
        Preconditions.IsEnabledMessage(list.size() == FlutterError.length, "Malformed attributes list. Number of IFDs mismatch.");
        this.IsEnabledMessageCompanion = byteOrder;
        this.ToggleMessageCompanion = list;
    }

    final Map<String, ExifAttribute> IsEnabledMessageCompanion(int i) {
        int length = FlutterError.length;
        StringBuilder sb = new StringBuilder("Invalid IFD index: ");
        sb.append(i);
        sb.append(". Index should be between [0, EXIF_TAGS.length] ");
        Preconditions.IsEnabledMessageCompanion(i, length, sb.toString());
        return this.ToggleMessageCompanion.get(i);
    }

    public static Builder IsEnabledMessage() {
        return new Builder(ByteOrder.BIG_ENDIAN).ColorUtils("Orientation", "1").ColorUtils("XResolution", "72/1").ColorUtils("YResolution", "72/1").ColorUtils("ResolutionUnit", "2").ColorUtils("YCbCrPositioning", "1").ColorUtils("Make", Build.MANUFACTURER).ColorUtils("Model", Build.MODEL);
    }

    public static final class Builder {
        final List<Map<String, ExifAttribute>> FlutterError = Collections.list(new Enumeration<Map<String, ExifAttribute>>() { // from class: androidx.camera.core.impl.utils.ExifData.Builder.2
            int ColorUtils = 0;

            @Override // java.util.Enumeration
            public /* synthetic */ Map<String, ExifAttribute> nextElement() {
                this.ColorUtils++;
                return new HashMap();
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.ColorUtils < ExifData.FlutterError.length;
            }
        });
        private final ByteOrder ToggleMessage;
        private static final Pattern ColorUtilsCompanion = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
        private static final Pattern IsEnabledMessageCompanion = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
        private static final Pattern ColorUtils = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
        static final List<HashMap<String, ExifTag>> IsEnabledMessage = Collections.list(new Enumeration<HashMap<String, ExifTag>>() { // from class: androidx.camera.core.impl.utils.ExifData.Builder.1
            int IsEnabledMessage = 0;

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.IsEnabledMessage < ExifData.FlutterError.length;
            }

            @Override // java.util.Enumeration
            public /* synthetic */ HashMap<String, ExifTag> nextElement() {
                HashMap<String, ExifTag> map = new HashMap<>();
                for (ExifTag exifTag : ExifData.FlutterError[this.IsEnabledMessage]) {
                    map.put(exifTag.ColorUtilsCompanion, exifTag);
                }
                this.IsEnabledMessage++;
                return map;
            }
        });

        Builder(ByteOrder byteOrder) {
            this.ToggleMessage = byteOrder;
        }

        public final Builder FlutterError(int i) {
            int i2;
            if (i == 0) {
                i2 = 1;
            } else if (i == 90) {
                i2 = 6;
            } else if (i == 180) {
                i2 = 3;
            } else if (i != 270) {
                Logger.IsEnabledMessageCompanion();
                i2 = 0;
            } else {
                i2 = 8;
            }
            return ColorUtils("Orientation", String.valueOf(i2));
        }

        public final Builder ColorUtils(String str, String str2) {
            IsEnabledMessageCompanion(str, str2, this.FlutterError);
            return this;
        }

        private void FlutterError(String str, String str2, List<Map<String, ExifAttribute>> list) {
            Iterator<Map<String, ExifAttribute>> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().containsKey(str)) {
                    return;
                }
            }
            IsEnabledMessageCompanion(str, str2, list);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private void IsEnabledMessageCompanion(String str, String str2, List<Map<String, ExifAttribute>> list) {
            int i;
            int i2;
            String str3 = str;
            String strReplaceAll = str2;
            if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strReplaceAll != null) {
                boolean zFind = IsEnabledMessageCompanion.matcher(strReplaceAll).find();
                boolean zFind2 = ColorUtils.matcher(strReplaceAll).find();
                if (str2.length() != 19 || (!zFind && !zFind2)) {
                    Logger.IsEnabledMessageCompanion();
                    return;
                } else if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll(Global.HYPHEN, Global.COLON);
                }
            }
            if ("ISOSpeedRatings".equals(str3)) {
                str3 = "PhotographicSensitivity";
            }
            int i3 = 2;
            int i4 = 1;
            if (strReplaceAll != null && ExifData.IsEnabledMessage.contains(str3)) {
                if (str3.equals("GPSTimeStamp")) {
                    Matcher matcher = ColorUtilsCompanion.matcher(strReplaceAll);
                    if (!matcher.find()) {
                        Logger.IsEnabledMessageCompanion();
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(Integer.parseInt((String) Preconditions.IsEnabledMessage(matcher.group(1))));
                    sb.append("/1,");
                    sb.append(Integer.parseInt((String) Preconditions.IsEnabledMessage(matcher.group(2))));
                    sb.append("/1,");
                    sb.append(Integer.parseInt((String) Preconditions.IsEnabledMessage(matcher.group(3))));
                    sb.append("/1");
                    strReplaceAll = sb.toString();
                } else {
                    try {
                        strReplaceAll = new LongRational(Double.parseDouble(strReplaceAll)).toString();
                    } catch (NumberFormatException unused) {
                        Logger.ColorUtilsCompanion("ExifData");
                        return;
                    }
                }
            }
            int i5 = 0;
            int i6 = 0;
            while (i6 < ExifData.FlutterError.length) {
                ExifTag exifTag = IsEnabledMessage.get(i6).get(str3);
                if (exifTag == null) {
                    i = i4;
                } else {
                    if (strReplaceAll == null) {
                        list.get(i6).remove(str3);
                    } else {
                        Pair<Integer, Integer> pairColorUtils = ColorUtils(strReplaceAll);
                        int i7 = -1;
                        if (exifTag.ColorUtils == ((Integer) pairColorUtils.first).intValue() || exifTag.ColorUtils == ((Integer) pairColorUtils.second).intValue()) {
                            i2 = exifTag.ColorUtils;
                        } else if (exifTag.FlutterError != -1 && (exifTag.FlutterError == ((Integer) pairColorUtils.first).intValue() || exifTag.FlutterError == ((Integer) pairColorUtils.second).intValue())) {
                            i2 = exifTag.FlutterError;
                        } else if (exifTag.ColorUtils == i4 || exifTag.ColorUtils == 7 || exifTag.ColorUtils == i3) {
                            i2 = exifTag.ColorUtils;
                        }
                        switch (i2) {
                            case 1:
                                i = i4;
                                list.get(i6).put(str3, ExifAttribute.FlutterError(strReplaceAll));
                                break;
                            case 2:
                            case 7:
                                i = i4;
                                list.get(i6).put(str3, ExifAttribute.IsEnabledMessage(strReplaceAll));
                                break;
                            case 3:
                                i = i4;
                                String[] strArrSplit = strReplaceAll.split(",", -1);
                                int[] iArr = new int[strArrSplit.length];
                                for (int i8 = 0; i8 < strArrSplit.length; i8++) {
                                    iArr[i8] = Integer.parseInt(strArrSplit[i8]);
                                }
                                list.get(i6).put(str3, ExifAttribute.ColorUtils(iArr, this.ToggleMessage));
                                break;
                            case 4:
                                i = i4;
                                String[] strArrSplit2 = strReplaceAll.split(",", -1);
                                long[] jArr = new long[strArrSplit2.length];
                                for (int i9 = 0; i9 < strArrSplit2.length; i9++) {
                                    jArr[i9] = Long.parseLong(strArrSplit2[i9]);
                                }
                                list.get(i6).put(str3, ExifAttribute.ColorUtilsCompanion(jArr, this.ToggleMessage));
                                break;
                            case 5:
                                String[] strArrSplit3 = strReplaceAll.split(",", -1);
                                LongRational[] longRationalArr = new LongRational[strArrSplit3.length];
                                int i10 = 0;
                                while (i10 < strArrSplit3.length) {
                                    String[] strArrSplit4 = strArrSplit3[i10].split("/", i7);
                                    longRationalArr[i10] = new LongRational((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[1]));
                                    i10++;
                                    i7 = -1;
                                }
                                i = 1;
                                list.get(i6).put(str3, ExifAttribute.ColorUtilsCompanion(longRationalArr, this.ToggleMessage));
                                break;
                            case 9:
                                String[] strArrSplit5 = strReplaceAll.split(",", -1);
                                int[] iArr2 = new int[strArrSplit5.length];
                                for (int i11 = 0; i11 < strArrSplit5.length; i11++) {
                                    iArr2[i11] = Integer.parseInt(strArrSplit5[i11]);
                                }
                                list.get(i6).put(str3, ExifAttribute.IsEnabledMessage(iArr2, this.ToggleMessage));
                                i = 1;
                                break;
                            case 10:
                                String[] strArrSplit6 = strReplaceAll.split(",", -1);
                                LongRational[] longRationalArr2 = new LongRational[strArrSplit6.length];
                                int i12 = i5;
                                while (i12 < strArrSplit6.length) {
                                    String[] strArrSplit7 = strArrSplit6[i12].split("/", -1);
                                    longRationalArr2[i12] = new LongRational((long) Double.parseDouble(strArrSplit7[i5]), (long) Double.parseDouble(strArrSplit7[i4]));
                                    i12++;
                                    i4 = 1;
                                    i5 = 0;
                                }
                                list.get(i6).put(str3, ExifAttribute.ColorUtils(longRationalArr2, this.ToggleMessage));
                                i = 1;
                                break;
                            case 12:
                                String[] strArrSplit8 = strReplaceAll.split(",", -1);
                                double[] dArr = new double[strArrSplit8.length];
                                for (int i13 = i5; i13 < strArrSplit8.length; i13++) {
                                    dArr[i13] = Double.parseDouble(strArrSplit8[i13]);
                                }
                                list.get(i6).put(str3, ExifAttribute.IsEnabledMessage(dArr, this.ToggleMessage));
                                break;
                        }
                    }
                    i = i4;
                }
                i6++;
                i4 = i;
                i3 = 2;
                i5 = 0;
            }
        }

        public final ExifData ColorUtils() {
            ArrayList list = Collections.list(new Enumeration<Map<String, ExifAttribute>>() { // from class: androidx.camera.core.impl.utils.ExifData.Builder.3
                final Enumeration<Map<String, ExifAttribute>> FlutterError;

                {
                    this.FlutterError = Collections.enumeration(Builder.this.FlutterError);
                }

                @Override // java.util.Enumeration
                public boolean hasMoreElements() {
                    return this.FlutterError.hasMoreElements();
                }

                @Override // java.util.Enumeration
                public /* synthetic */ Map<String, ExifAttribute> nextElement() {
                    return new HashMap(this.FlutterError.nextElement());
                }
            });
            if (!list.get(1).isEmpty()) {
                FlutterError("ExposureProgram", AdkSettings.PLATFORM_TYPE_MOBILE, list);
                FlutterError("ExifVersion", "0230", list);
                FlutterError("ComponentsConfiguration", "1,2,3,0", list);
                FlutterError("MeteringMode", AdkSettings.PLATFORM_TYPE_MOBILE, list);
                FlutterError("LightSource", AdkSettings.PLATFORM_TYPE_MOBILE, list);
                FlutterError("FlashpixVersion", "0100", list);
                FlutterError("FocalPlaneResolutionUnit", "2", list);
                FlutterError("FileSource", "3", list);
                FlutterError("SceneType", "1", list);
                FlutterError("CustomRendered", AdkSettings.PLATFORM_TYPE_MOBILE, list);
                FlutterError("SceneCaptureType", AdkSettings.PLATFORM_TYPE_MOBILE, list);
                FlutterError("Contrast", AdkSettings.PLATFORM_TYPE_MOBILE, list);
                FlutterError("Saturation", AdkSettings.PLATFORM_TYPE_MOBILE, list);
                FlutterError("Sharpness", AdkSettings.PLATFORM_TYPE_MOBILE, list);
            }
            if (!list.get(2).isEmpty()) {
                FlutterError("GPSVersionID", "2300", list);
                FlutterError("GPSSpeedRef", "K", list);
                FlutterError("GPSTrackRef", "T", list);
                FlutterError("GPSImgDirectionRef", "T", list);
                FlutterError("GPSDestBearingRef", "T", list);
                FlutterError("GPSDestDistanceRef", "K", list);
            }
            return new ExifData(this.ToggleMessage, list);
        }

        private static Pair<Integer, Integer> ColorUtils(String str) {
            if (str.contains(",")) {
                String[] strArrSplit = str.split(",", -1);
                Pair<Integer, Integer> pairColorUtils = ColorUtils(strArrSplit[0]);
                if (((Integer) pairColorUtils.first).intValue() == 2) {
                    return pairColorUtils;
                }
                for (int i = 1; i < strArrSplit.length; i++) {
                    Pair<Integer, Integer> pairColorUtils2 = ColorUtils(strArrSplit[i]);
                    int iIntValue = (((Integer) pairColorUtils2.first).equals(pairColorUtils.first) || ((Integer) pairColorUtils2.second).equals(pairColorUtils.first)) ? ((Integer) pairColorUtils.first).intValue() : -1;
                    int iIntValue2 = (((Integer) pairColorUtils.second).intValue() == -1 || !(((Integer) pairColorUtils2.first).equals(pairColorUtils.second) || ((Integer) pairColorUtils2.second).equals(pairColorUtils.second))) ? -1 : ((Integer) pairColorUtils.second).intValue();
                    if (iIntValue == -1 && iIntValue2 == -1) {
                        return new Pair<>(2, -1);
                    }
                    if (iIntValue == -1) {
                        pairColorUtils = new Pair<>(Integer.valueOf(iIntValue2), -1);
                    } else if (iIntValue2 == -1) {
                        pairColorUtils = new Pair<>(Integer.valueOf(iIntValue), -1);
                    }
                }
                return pairColorUtils;
            }
            if (str.contains("/")) {
                String[] strArrSplit2 = str.split("/", -1);
                if (strArrSplit2.length == 2) {
                    try {
                        long j = (long) Double.parseDouble(strArrSplit2[0]);
                        long j2 = (long) Double.parseDouble(strArrSplit2[1]);
                        if (j < 0 || j2 < 0) {
                            return new Pair<>(10, -1);
                        }
                        if (j > 2147483647L || j2 > 2147483647L) {
                            return new Pair<>(5, -1);
                        }
                        return new Pair<>(10, 5);
                    } catch (NumberFormatException unused) {
                    }
                }
                return new Pair<>(2, -1);
            }
            try {
                try {
                    long j3 = Long.parseLong(str);
                    if (j3 >= 0 && j3 <= 65535) {
                        return new Pair<>(3, 4);
                    }
                    if (j3 < 0) {
                        return new Pair<>(9, -1);
                    }
                    return new Pair<>(4, -1);
                } catch (NumberFormatException unused2) {
                    Double.parseDouble(str);
                    return new Pair<>(12, -1);
                }
            } catch (NumberFormatException unused3) {
                return new Pair<>(2, -1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.impl.utils.ExifData$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] ColorUtils;
        public static final /* synthetic */ int[] ColorUtilsCompanion;

        static {
            int[] iArr = new int[WhiteBalanceMode.values().length];
            ColorUtils = iArr;
            try {
                iArr[WhiteBalanceMode.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtils[WhiteBalanceMode.MANUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[CameraCaptureMetaData.FlashState.values().length];
            ColorUtilsCompanion = iArr2;
            try {
                iArr2[CameraCaptureMetaData.FlashState.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ColorUtilsCompanion[CameraCaptureMetaData.FlashState.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ColorUtilsCompanion[CameraCaptureMetaData.FlashState.FIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }
}
