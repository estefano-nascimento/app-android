package androidx.exifinterface.media;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import androidx.exifinterface.media.ExifInterfaceUtils;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.core.DefaultLoadControl;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.dynatrace.android.agent.Global;
import com.fasterxml.jackson.core.JsonPointer;
import com.google.android.recaptcha.RecaptchaDefinitions;
import com.google.common.base.Ascii;
import com.google.logging.type.LogSeverity;
import io.flutter.embedding.android.KeyboardMap;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes2.dex */
public class ExifInterface {
    public static SimpleDateFormat ArtificialStackFrames;
    private static final ExifTag[] ICustomTabsCallbackStub;
    private static final byte[] ICustomTabsCallbackStubProxy;
    private static final ExifTag[] ICustomTabsCallback_Parcel;
    private static final ExifTag[] ICustomTabsService;
    private static final ExifTag[] ICustomTabsServiceDefault;
    private static final ExifTag[] ICustomTabsServiceStub;
    private static final ExifTag[] ICustomTabsServiceStubProxy;
    private static final Pattern ICustomTabsService_Parcel;
    private static final ExifTag[] IEngagementSignalsCallback;
    private static final ExifTag[] IEngagementSignalsCallback_Parcel;
    private static final HashMap<Integer, Integer> INotificationSideChannelDefault;
    private static final HashMap<String, ExifTag>[] INotificationSideChannelStub;
    private static final HashSet<String> INotificationSideChannel_Parcel;
    private static final ExifTag[] IPostMessageService;
    private static final ExifTag IPostMessageService_Parcel;
    private static final HashMap<Integer, ExifTag>[] ITrustedWebActivityServiceStubProxy;
    static final Charset IsEnabledMessageCompanion;
    static final byte[] ToggleMessage;
    static final ExifTag[][] ToggleMessageCompanion;
    private static final Pattern WakelockPlusApiCodec;
    private static final Pattern WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static final ExifTag[] WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static final Pattern _BOUNDARY;
    private static SimpleDateFormat read;
    private Set<Integer> AudioAttributesCompatParcelizer;
    private ByteOrder AudioAttributesImplApi21Parcelizer;
    private final HashMap<String, ExifAttribute>[] AudioAttributesImplApi26Parcelizer;
    private int AudioAttributesImplBaseParcelizer;
    private AssetManager.AssetInputStream INotificationSideChannelStubProxy;
    private boolean IconCompatParcelizer;
    private boolean MediaBrowserCompat;
    private int MediaBrowserCompatApi21Impl;
    private boolean MediaBrowserCompatCallbackHandler;
    private boolean MediaBrowserCompatConnectionCallback;
    private int MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
    private byte[] MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
    private int MediaBrowserCompatCustomActionCallback;
    private FileDescriptor MediaBrowserCompatCustomActionResultReceiver;
    private int MediaBrowserCompatItemCallback;
    private int MediaBrowserCompatItemReceiver;
    private int MediaBrowserCompatMediaBrowserImpl;
    private boolean MediaBrowserCompatMediaBrowserImplApi21;
    private int MediaBrowserCompatMediaBrowserImplApi211;
    private boolean RemoteActionCompatParcelizer;
    private String write;
    private static final boolean WakelockPlusApiCompanioncodec2 = Log.isLoggable("ExifInterface", 3);
    private static final List<Integer> IPostMessageServiceStubProxy = Arrays.asList(1, 6, 3, 8);
    private static final List<Integer> ICustomTabsCallbackDefault = Arrays.asList(2, 7, 4, 5);
    public static final int[] IsEnabledMessage = {8, 8, 8};
    public static final int[] ColorUtils = {4};
    public static final int[] FlutterError = {8};
    static final byte[] WakelockPlusApiCompanion = {-1, -40, -1};
    private static final byte[] ICustomTabsCallback = {102, 116, 121, 112};
    private static final byte[] CoroutineDebuggingKt = {109, 105, 102, 49};
    private static final byte[] _CREATION = {104, 101, 105, 99};
    private static final byte[] IEngagementSignalsCallbackDefault = {79, 76, 89, 77, 80, 0};
    private static final byte[] IEngagementSignalsCallbackStubProxy = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    private static final byte[] ITrustedWebActivityCallback = {-119, 80, 78, 71, Ascii.CR, 10, Ascii.SUB, 10};
    private static final byte[] IPostMessageServiceDefault = {101, 88, 73, 102};
    private static final byte[] IPostMessageServiceStub = {73, 72, 68, 82};
    private static final byte[] IEngagementSignalsCallbackStub = {73, 69, 78, 68};
    private static final byte[] ITrustedWebActivityService_Parcel = {82, 73, 70, 70};
    private static final byte[] INotificationSideChannel = {87, 69, 66, 80};
    private static final byte[] ITrustedWebActivityServiceDefault = {69, 88, 73, 70};
    private static final byte[] ITrustedWebActivityServiceStub = {-99, 1, 42};
    private static final byte[] ITrustedWebActivityCallbackStub = "VP8X".getBytes(Charset.defaultCharset());
    private static final byte[] ITrustedWebActivityCallback_Parcel = "VP8L".getBytes(Charset.defaultCharset());
    private static final byte[] ITrustedWebActivityService = "VP8 ".getBytes(Charset.defaultCharset());
    private static final byte[] ITrustedWebActivityCallbackDefault = "ANIM".getBytes(Charset.defaultCharset());
    private static final byte[] ITrustedWebActivityCallbackStubProxy = "ANMF".getBytes(Charset.defaultCharset());
    static final String[] Messages_gKt = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    static final int[] WakelockPlusApi = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    static final byte[] ColorUtilsCompanion = {65, 83, 67, 73, 73, 0, 0, 0};

    @Retention(RetentionPolicy.SOURCE)
    public @interface ExifStreamType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface IfdType {
    }

    static {
        ExifTag[] exifTagArr = {new ExifTag("NewSubfileType", 254, 4), new ExifTag("SubfileType", 255, 4), new ExifTag("ImageWidth", 256, 3, 4), new ExifTag("ImageLength", TsExtractor.TS_STREAM_TYPE_AIT, 3, 4), new ExifTag("BitsPerSample", 258, 3), new ExifTag("Compression", 259, 3), new ExifTag("PhotometricInterpretation", 262, 3), new ExifTag("ImageDescription", 270, 2), new ExifTag("Make", 271, 2), new ExifTag("Model", 272, 2), new ExifTag("StripOffsets", 273, 3, 4), new ExifTag("Orientation", 274, 3), new ExifTag("SamplesPerPixel", 277, 3), new ExifTag("RowsPerStrip", 278, 3, 4), new ExifTag("StripByteCounts", 279, 3, 4), new ExifTag("XResolution", 282, 5), new ExifTag("YResolution", 283, 5), new ExifTag("PlanarConfiguration", 284, 3), new ExifTag("ResolutionUnit", 296, 3), new ExifTag("TransferFunction", 301, 3), new ExifTag("Software", 305, 2), new ExifTag("DateTime", 306, 2), new ExifTag("Artist", 315, 2), new ExifTag("WhitePoint", 318, 5), new ExifTag("PrimaryChromaticities", 319, 5), new ExifTag("SubIFDPointer", 330, 4), new ExifTag("JPEGInterchangeFormat", 513, 4), new ExifTag("JPEGInterchangeFormatLength", 514, 4), new ExifTag("YCbCrCoefficients", 529, 5), new ExifTag("YCbCrSubSampling", 530, 3), new ExifTag("YCbCrPositioning", 531, 3), new ExifTag("ReferenceBlackWhite", 532, 5), new ExifTag("Copyright", 33432, 2), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("SensorTopBorder", 4, 4), new ExifTag("SensorLeftBorder", 5, 4), new ExifTag("SensorBottomBorder", 6, 4), new ExifTag("SensorRightBorder", 7, 4), new ExifTag("ISO", 23, 3), new ExifTag("JpgFromRaw", 46, 7), new ExifTag("Xmp", LogSeverity.ALERT_VALUE, 1)};
        ICustomTabsServiceStubProxy = exifTagArr;
        ExifTag[] exifTagArr2 = {new ExifTag("ExposureTime", 33434, 5), new ExifTag("FNumber", 33437, 5), new ExifTag("ExposureProgram", 34850, 3), new ExifTag("SpectralSensitivity", 34852, 2), new ExifTag("PhotographicSensitivity", 34855, 3), new ExifTag("OECF", 34856, 7), new ExifTag("SensitivityType", 34864, 3), new ExifTag("StandardOutputSensitivity", 34865, 4), new ExifTag("RecommendedExposureIndex", 34866, 4), new ExifTag("ISOSpeed", 34867, 4), new ExifTag("ISOSpeedLatitudeyyy", 34868, 4), new ExifTag("ISOSpeedLatitudezzz", 34869, 4), new ExifTag("ExifVersion", 36864, 2), new ExifTag("DateTimeOriginal", 36867, 2), new ExifTag("DateTimeDigitized", 36868, 2), new ExifTag("OffsetTime", 36880, 2), new ExifTag("OffsetTimeOriginal", 36881, 2), new ExifTag("OffsetTimeDigitized", 36882, 2), new ExifTag("ComponentsConfiguration", 37121, 7), new ExifTag("CompressedBitsPerPixel", 37122, 5), new ExifTag("ShutterSpeedValue", 37377, 10), new ExifTag("ApertureValue", 37378, 5), new ExifTag("BrightnessValue", 37379, 10), new ExifTag("ExposureBiasValue", 37380, 10), new ExifTag("MaxApertureValue", 37381, 5), new ExifTag("SubjectDistance", 37382, 5), new ExifTag("MeteringMode", 37383, 3), new ExifTag("LightSource", 37384, 3), new ExifTag("Flash", 37385, 3), new ExifTag("FocalLength", 37386, 5), new ExifTag("SubjectArea", 37396, 3), new ExifTag("MakerNote", 37500, 7), new ExifTag("UserComment", 37510, 7), new ExifTag("SubSecTime", 37520, 2), new ExifTag("SubSecTimeOriginal", 37521, 2), new ExifTag("SubSecTimeDigitized", 37522, 2), new ExifTag("FlashpixVersion", 40960, 7), new ExifTag("ColorSpace", 40961, 3), new ExifTag("PixelXDimension", 40962, 3, 4), new ExifTag("PixelYDimension", 40963, 3, 4), new ExifTag("RelatedSoundFile", 40964, 2), new ExifTag("InteroperabilityIFDPointer", 40965, 4), new ExifTag("FlashEnergy", 41483, 5), new ExifTag("SpatialFrequencyResponse", 41484, 7), new ExifTag("FocalPlaneXResolution", 41486, 5), new ExifTag("FocalPlaneYResolution", 41487, 5), new ExifTag("FocalPlaneResolutionUnit", 41488, 3), new ExifTag("SubjectLocation", 41492, 3), new ExifTag("ExposureIndex", 41493, 5), new ExifTag("SensingMethod", 41495, 3), new ExifTag("FileSource", 41728, 7), new ExifTag("SceneType", 41729, 7), new ExifTag("CFAPattern", 41730, 7), new ExifTag("CustomRendered", 41985, 3), new ExifTag("ExposureMode", 41986, 3), new ExifTag("WhiteBalance", 41987, 3), new ExifTag("DigitalZoomRatio", 41988, 5), new ExifTag("FocalLengthIn35mmFilm", 41989, 3), new ExifTag("SceneCaptureType", 41990, 3), new ExifTag("GainControl", 41991, 3), new ExifTag("Contrast", 41992, 3), new ExifTag("Saturation", 41993, 3), new ExifTag("Sharpness", 41994, 3), new ExifTag("DeviceSettingDescription", 41995, 7), new ExifTag("SubjectDistanceRange", 41996, 3), new ExifTag("ImageUniqueID", 42016, 2), new ExifTag("CameraOwnerName", 42032, 2), new ExifTag("BodySerialNumber", 42033, 2), new ExifTag("LensSpecification", 42034, 5), new ExifTag("LensMake", 42035, 2), new ExifTag("LensModel", 42036, 2), new ExifTag("Gamma", 42240, 5), new ExifTag("DNGVersion", 50706, 1), new ExifTag("DefaultCropSize", 50720, 3, 4)};
        ICustomTabsService = exifTagArr2;
        ExifTag[] exifTagArr3 = {new ExifTag("GPSVersionID", 0, 1), new ExifTag("GPSLatitudeRef", 1, 2), new ExifTag("GPSLatitude", 2, 5, 10), new ExifTag("GPSLongitudeRef", 3, 2), new ExifTag("GPSLongitude", 4, 5, 10), new ExifTag("GPSAltitudeRef", 5, 1), new ExifTag("GPSAltitude", 6, 5), new ExifTag("GPSTimeStamp", 7, 5), new ExifTag("GPSSatellites", 8, 2), new ExifTag("GPSStatus", 9, 2), new ExifTag("GPSMeasureMode", 10, 2), new ExifTag("GPSDOP", 11, 5), new ExifTag("GPSSpeedRef", 12, 2), new ExifTag("GPSSpeed", 13, 5), new ExifTag("GPSTrackRef", 14, 2), new ExifTag("GPSTrack", 15, 5), new ExifTag("GPSImgDirectionRef", 16, 2), new ExifTag("GPSImgDirection", 17, 5), new ExifTag("GPSMapDatum", 18, 2), new ExifTag("GPSDestLatitudeRef", 19, 2), new ExifTag("GPSDestLatitude", 20, 5), new ExifTag("GPSDestLongitudeRef", 21, 2), new ExifTag("GPSDestLongitude", 22, 5), new ExifTag("GPSDestBearingRef", 23, 2), new ExifTag("GPSDestBearing", 24, 5), new ExifTag("GPSDestDistanceRef", 25, 2), new ExifTag("GPSDestDistance", 26, 5), new ExifTag("GPSProcessingMethod", 27, 7), new ExifTag("GPSAreaInformation", 28, 7), new ExifTag("GPSDateStamp", 29, 2), new ExifTag("GPSDifferential", 30, 3), new ExifTag("GPSHPositioningError", 31, 5)};
        ICustomTabsCallback_Parcel = exifTagArr3;
        ExifTag[] exifTagArr4 = {new ExifTag("InteroperabilityIndex", 1, 2)};
        ICustomTabsServiceDefault = exifTagArr4;
        ExifTag[] exifTagArr5 = {new ExifTag("NewSubfileType", 254, 4), new ExifTag("SubfileType", 255, 4), new ExifTag("ThumbnailImageWidth", 256, 3, 4), new ExifTag("ThumbnailImageLength", TsExtractor.TS_STREAM_TYPE_AIT, 3, 4), new ExifTag("BitsPerSample", 258, 3), new ExifTag("Compression", 259, 3), new ExifTag("PhotometricInterpretation", 262, 3), new ExifTag("ImageDescription", 270, 2), new ExifTag("Make", 271, 2), new ExifTag("Model", 272, 2), new ExifTag("StripOffsets", 273, 3, 4), new ExifTag("ThumbnailOrientation", 274, 3), new ExifTag("SamplesPerPixel", 277, 3), new ExifTag("RowsPerStrip", 278, 3, 4), new ExifTag("StripByteCounts", 279, 3, 4), new ExifTag("XResolution", 282, 5), new ExifTag("YResolution", 283, 5), new ExifTag("PlanarConfiguration", 284, 3), new ExifTag("ResolutionUnit", 296, 3), new ExifTag("TransferFunction", 301, 3), new ExifTag("Software", 305, 2), new ExifTag("DateTime", 306, 2), new ExifTag("Artist", 315, 2), new ExifTag("WhitePoint", 318, 5), new ExifTag("PrimaryChromaticities", 319, 5), new ExifTag("SubIFDPointer", 330, 4), new ExifTag("JPEGInterchangeFormat", 513, 4), new ExifTag("JPEGInterchangeFormatLength", 514, 4), new ExifTag("YCbCrCoefficients", 529, 5), new ExifTag("YCbCrSubSampling", 530, 3), new ExifTag("YCbCrPositioning", 531, 3), new ExifTag("ReferenceBlackWhite", 532, 5), new ExifTag("Copyright", 33432, 2), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("DNGVersion", 50706, 1), new ExifTag("DefaultCropSize", 50720, 3, 4)};
        ICustomTabsCallbackStub = exifTagArr5;
        IPostMessageService_Parcel = new ExifTag("StripOffsets", 273, 3);
        ExifTag[] exifTagArr6 = {new ExifTag("ThumbnailImage", 256, 7), new ExifTag("CameraSettingsIFDPointer", 8224, 4), new ExifTag("ImageProcessingIFDPointer", 8256, 4)};
        IEngagementSignalsCallback_Parcel = exifTagArr6;
        ExifTag[] exifTagArr7 = {new ExifTag("PreviewImageStart", TsExtractor.TS_STREAM_TYPE_AIT, 4), new ExifTag("PreviewImageLength", 258, 4)};
        ICustomTabsServiceStub = exifTagArr7;
        ExifTag[] exifTagArr8 = {new ExifTag("AspectFrame", 4371, 3)};
        IEngagementSignalsCallback = exifTagArr8;
        ExifTag[] exifTagArr9 = {new ExifTag("ColorSpace", 55, 3)};
        IPostMessageService = exifTagArr9;
        ToggleMessageCompanion = new ExifTag[][]{exifTagArr, exifTagArr2, exifTagArr3, exifTagArr4, exifTagArr5, exifTagArr, exifTagArr6, exifTagArr7, exifTagArr8, exifTagArr9};
        WakelockPlusApiCompanionExternalSyntheticLambda1 = new ExifTag[]{new ExifTag("SubIFDPointer", 330, 4), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("InteroperabilityIFDPointer", 40965, 4), new ExifTag("CameraSettingsIFDPointer", 8224, 1), new ExifTag("ImageProcessingIFDPointer", 8256, 1)};
        ITrustedWebActivityServiceStubProxy = new HashMap[10];
        INotificationSideChannelStub = new HashMap[10];
        INotificationSideChannel_Parcel = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        INotificationSideChannelDefault = new HashMap<>();
        Charset charsetForName = Charset.forName(C.ASCII_NAME);
        IsEnabledMessageCompanion = charsetForName;
        ToggleMessage = "Exif\u0000\u0000".getBytes(charsetForName);
        ICustomTabsCallbackStubProxy = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        ArtificialStackFrames = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
        read = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            ExifTag[][] exifTagArr10 = ToggleMessageCompanion;
            if (i >= exifTagArr10.length) {
                HashMap<Integer, Integer> map = INotificationSideChannelDefault;
                ExifTag[] exifTagArr11 = WakelockPlusApiCompanionExternalSyntheticLambda1;
                map.put(Integer.valueOf(exifTagArr11[0].FlutterError), 5);
                map.put(Integer.valueOf(exifTagArr11[1].FlutterError), 1);
                map.put(Integer.valueOf(exifTagArr11[2].FlutterError), 2);
                map.put(Integer.valueOf(exifTagArr11[3].FlutterError), 3);
                map.put(Integer.valueOf(exifTagArr11[4].FlutterError), 7);
                map.put(Integer.valueOf(exifTagArr11[5].FlutterError), 8);
                ICustomTabsService_Parcel = Pattern.compile(".*[1-9].*");
                _BOUNDARY = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                WakelockPlusApiCompanionExternalSyntheticLambda0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                WakelockPlusApiCodec = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            ITrustedWebActivityServiceStubProxy[i] = new HashMap<>();
            INotificationSideChannelStub[i] = new HashMap<>();
            for (ExifTag exifTag : exifTagArr10[i]) {
                ITrustedWebActivityServiceStubProxy[i].put(Integer.valueOf(exifTag.FlutterError), exifTag);
                INotificationSideChannelStub[i].put(exifTag.ColorUtilsCompanion, exifTag);
            }
            i++;
        }
    }

    public static class Rational {
        public final long ColorUtilsCompanion;
        public final long FlutterError;

        public Rational(double d) {
            this((long) (d * 10000.0d), RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT);
        }

        Rational(long j, long j2) {
            if (j2 == 0) {
                this.FlutterError = 0L;
                this.ColorUtilsCompanion = 1L;
            } else {
                this.FlutterError = j;
                this.ColorUtilsCompanion = j2;
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.FlutterError);
            sb.append("/");
            sb.append(this.ColorUtilsCompanion);
            return sb.toString();
        }
    }

    static class ExifAttribute {
        public final int ColorUtils;
        public final byte[] ColorUtilsCompanion;
        public final long IsEnabledMessage;
        public final int IsEnabledMessageCompanion;

        private ExifAttribute(int i, int i2, byte[] bArr) {
            this(i, i2, -1L, bArr);
        }

        ExifAttribute(int i, int i2, long j, byte[] bArr) {
            this.IsEnabledMessageCompanion = i;
            this.ColorUtils = i2;
            this.IsEnabledMessage = j;
            this.ColorUtilsCompanion = bArr;
        }

        public static ExifAttribute FlutterError(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.WakelockPlusApi[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i : iArr) {
                byteBufferWrap.putShort((short) i);
            }
            return new ExifAttribute(3, iArr.length, byteBufferWrap.array());
        }

        public static ExifAttribute IsEnabledMessageCompanion(int i, ByteOrder byteOrder) {
            return FlutterError(new int[]{i}, byteOrder);
        }

        public static ExifAttribute ColorUtils(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.WakelockPlusApi[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j : jArr) {
                byteBufferWrap.putInt((int) j);
            }
            return new ExifAttribute(4, jArr.length, byteBufferWrap.array());
        }

        public static ExifAttribute IsEnabledMessage(long j, ByteOrder byteOrder) {
            return ColorUtils(new long[]{j}, byteOrder);
        }

        public static ExifAttribute IsEnabledMessage(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.WakelockPlusApi[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i : iArr) {
                byteBufferWrap.putInt(i);
            }
            return new ExifAttribute(9, iArr.length, byteBufferWrap.array());
        }

        public static ExifAttribute FlutterError(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new ExifAttribute(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(ExifInterface.IsEnabledMessageCompanion);
            return new ExifAttribute(1, bytes.length, bytes);
        }

        public static ExifAttribute ColorUtilsCompanion(String str) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append((char) 0);
            byte[] bytes = sb.toString().getBytes(ExifInterface.IsEnabledMessageCompanion);
            return new ExifAttribute(2, bytes.length, bytes);
        }

        public static ExifAttribute ColorUtils(Rational[] rationalArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.WakelockPlusApi[5] * rationalArr.length]);
            byteBufferWrap.order(byteOrder);
            for (Rational rational : rationalArr) {
                byteBufferWrap.putInt((int) rational.FlutterError);
                byteBufferWrap.putInt((int) rational.ColorUtilsCompanion);
            }
            return new ExifAttribute(5, rationalArr.length, byteBufferWrap.array());
        }

        public static ExifAttribute ColorUtilsCompanion(Rational rational, ByteOrder byteOrder) {
            return ColorUtils(new Rational[]{rational}, byteOrder);
        }

        public static ExifAttribute ColorUtilsCompanion(Rational[] rationalArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.WakelockPlusApi[10] * rationalArr.length]);
            byteBufferWrap.order(byteOrder);
            for (Rational rational : rationalArr) {
                byteBufferWrap.putInt((int) rational.FlutterError);
                byteBufferWrap.putInt((int) rational.ColorUtilsCompanion);
            }
            return new ExifAttribute(10, rationalArr.length, byteBufferWrap.array());
        }

        public static ExifAttribute ColorUtilsCompanion(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.WakelockPlusApi[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d : dArr) {
                byteBufferWrap.putDouble(d);
            }
            return new ExifAttribute(12, dArr.length, byteBufferWrap.array());
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("(");
            sb.append(ExifInterface.Messages_gKt[this.IsEnabledMessageCompanion]);
            sb.append(", data length:");
            sb.append(this.ColorUtilsCompanion.length);
            sb.append(")");
            return sb.toString();
        }

        final Object ColorUtils(ByteOrder byteOrder) throws Throwable {
            ByteOrderedDataInputStream byteOrderedDataInputStream;
            byte b;
            byte b2;
            ByteOrderedDataInputStream byteOrderedDataInputStream2 = null;
            try {
                byteOrderedDataInputStream = new ByteOrderedDataInputStream(this.ColorUtilsCompanion);
                try {
                    byteOrderedDataInputStream.IsEnabledMessageCompanion = byteOrder;
                    int length = 0;
                    switch (this.IsEnabledMessageCompanion) {
                        case 1:
                        case 6:
                            byte[] bArr = this.ColorUtilsCompanion;
                            if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                                String str = new String(bArr, ExifInterface.IsEnabledMessageCompanion);
                                try {
                                    byteOrderedDataInputStream.close();
                                    break;
                                } catch (IOException unused) {
                                }
                                return str;
                            }
                            String str2 = new String(new char[]{(char) (b + 48)});
                            try {
                                byteOrderedDataInputStream.close();
                                break;
                            } catch (IOException unused2) {
                            }
                            return str2;
                        case 2:
                        case 7:
                            if (this.ColorUtils >= ExifInterface.ColorUtilsCompanion.length) {
                                int i = 0;
                                while (true) {
                                    if (i >= ExifInterface.ColorUtilsCompanion.length) {
                                        length = ExifInterface.ColorUtilsCompanion.length;
                                    } else if (this.ColorUtilsCompanion[i] == ExifInterface.ColorUtilsCompanion[i]) {
                                        i++;
                                    }
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            while (length < this.ColorUtils && (b2 = this.ColorUtilsCompanion[length]) != 0) {
                                if (b2 >= 32) {
                                    sb.append((char) b2);
                                } else {
                                    sb.append('?');
                                }
                                length++;
                            }
                            String string = sb.toString();
                            try {
                                byteOrderedDataInputStream.close();
                                break;
                            } catch (IOException unused3) {
                            }
                            return string;
                        case 3:
                            int[] iArr = new int[this.ColorUtils];
                            while (length < this.ColorUtils) {
                                iArr[length] = byteOrderedDataInputStream.readUnsignedShort();
                                length++;
                            }
                            try {
                                byteOrderedDataInputStream.close();
                                break;
                            } catch (IOException unused4) {
                            }
                            return iArr;
                        case 4:
                            long[] jArr = new long[this.ColorUtils];
                            while (length < this.ColorUtils) {
                                jArr[length] = ((long) byteOrderedDataInputStream.readInt()) & KeyboardMap.kValueMask;
                                length++;
                            }
                            try {
                                byteOrderedDataInputStream.close();
                                break;
                            } catch (IOException unused5) {
                            }
                            return jArr;
                        case 5:
                            Rational[] rationalArr = new Rational[this.ColorUtils];
                            while (length < this.ColorUtils) {
                                rationalArr[length] = new Rational(((long) byteOrderedDataInputStream.readInt()) & KeyboardMap.kValueMask, ((long) byteOrderedDataInputStream.readInt()) & KeyboardMap.kValueMask);
                                length++;
                            }
                            try {
                                byteOrderedDataInputStream.close();
                                break;
                            } catch (IOException unused6) {
                            }
                            return rationalArr;
                        case 8:
                            int[] iArr2 = new int[this.ColorUtils];
                            while (length < this.ColorUtils) {
                                iArr2[length] = byteOrderedDataInputStream.readShort();
                                length++;
                            }
                            try {
                                byteOrderedDataInputStream.close();
                                break;
                            } catch (IOException unused7) {
                            }
                            return iArr2;
                        case 9:
                            int[] iArr3 = new int[this.ColorUtils];
                            while (length < this.ColorUtils) {
                                iArr3[length] = byteOrderedDataInputStream.readInt();
                                length++;
                            }
                            try {
                                byteOrderedDataInputStream.close();
                                break;
                            } catch (IOException unused8) {
                            }
                            return iArr3;
                        case 10:
                            Rational[] rationalArr2 = new Rational[this.ColorUtils];
                            while (length < this.ColorUtils) {
                                rationalArr2[length] = new Rational(byteOrderedDataInputStream.readInt(), byteOrderedDataInputStream.readInt());
                                length++;
                            }
                            try {
                                byteOrderedDataInputStream.close();
                                break;
                            } catch (IOException unused9) {
                            }
                            return rationalArr2;
                        case 11:
                            double[] dArr = new double[this.ColorUtils];
                            while (length < this.ColorUtils) {
                                dArr[length] = byteOrderedDataInputStream.readFloat();
                                length++;
                            }
                            try {
                                byteOrderedDataInputStream.close();
                                break;
                            } catch (IOException unused10) {
                            }
                            return dArr;
                        case 12:
                            double[] dArr2 = new double[this.ColorUtils];
                            while (length < this.ColorUtils) {
                                dArr2[length] = byteOrderedDataInputStream.readDouble();
                                length++;
                            }
                            try {
                                byteOrderedDataInputStream.close();
                                break;
                            } catch (IOException unused11) {
                            }
                            return dArr2;
                        default:
                            try {
                                byteOrderedDataInputStream.close();
                                break;
                            } catch (IOException unused12) {
                            }
                            return null;
                    }
                } catch (IOException unused13) {
                    if (byteOrderedDataInputStream != null) {
                        try {
                            byteOrderedDataInputStream.close();
                        } catch (IOException unused14) {
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    byteOrderedDataInputStream2 = byteOrderedDataInputStream;
                    if (byteOrderedDataInputStream2 != null) {
                        try {
                            byteOrderedDataInputStream2.close();
                        } catch (IOException unused15) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused16) {
                byteOrderedDataInputStream = null;
            } catch (Throwable th2) {
                th = th2;
            }
        }

        public final double IsEnabledMessage(ByteOrder byteOrder) throws Throwable {
            Object objColorUtils = ColorUtils(byteOrder);
            if (objColorUtils == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objColorUtils instanceof String) {
                return Double.parseDouble((String) objColorUtils);
            }
            if (objColorUtils instanceof long[]) {
                if (((long[]) objColorUtils).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objColorUtils instanceof int[]) {
                if (((int[]) objColorUtils).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objColorUtils instanceof double[]) {
                double[] dArr = (double[]) objColorUtils;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objColorUtils instanceof Rational[]) {
                Rational[] rationalArr = (Rational[]) objColorUtils;
                if (rationalArr.length == 1) {
                    Rational rational = rationalArr[0];
                    return rational.FlutterError / rational.ColorUtilsCompanion;
                }
                throw new NumberFormatException("There are more than one component");
            }
            throw new NumberFormatException("Couldn't find a double value");
        }

        public final int IsEnabledMessageCompanion(ByteOrder byteOrder) throws Throwable {
            Object objColorUtils = ColorUtils(byteOrder);
            if (objColorUtils == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objColorUtils instanceof String) {
                return Integer.parseInt((String) objColorUtils);
            }
            if (objColorUtils instanceof long[]) {
                long[] jArr = (long[]) objColorUtils;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objColorUtils instanceof int[]) {
                int[] iArr = (int[]) objColorUtils;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            throw new NumberFormatException("Couldn't find a integer value");
        }

        public final String ColorUtilsCompanion(ByteOrder byteOrder) throws Throwable {
            Object objColorUtils = ColorUtils(byteOrder);
            if (objColorUtils == null) {
                return null;
            }
            if (objColorUtils instanceof String) {
                return (String) objColorUtils;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (objColorUtils instanceof long[]) {
                long[] jArr = (long[]) objColorUtils;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objColorUtils instanceof int[]) {
                int[] iArr = (int[]) objColorUtils;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objColorUtils instanceof double[]) {
                double[] dArr = (double[]) objColorUtils;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(objColorUtils instanceof Rational[])) {
                return null;
            }
            Rational[] rationalArr = (Rational[]) objColorUtils;
            while (i < rationalArr.length) {
                sb.append(rationalArr[i].FlutterError);
                sb.append(JsonPointer.SEPARATOR);
                sb.append(rationalArr[i].ColorUtilsCompanion);
                i++;
                if (i != rationalArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
    }

    static class ExifTag {
        public final int ColorUtils;
        public final String ColorUtilsCompanion;
        public final int FlutterError;
        public final int IsEnabledMessage;

        ExifTag(String str, int i, int i2) {
            this.ColorUtilsCompanion = str;
            this.FlutterError = i;
            this.ColorUtils = i2;
            this.IsEnabledMessage = -1;
        }

        ExifTag(String str, int i, int i2, int i3) {
            this.ColorUtilsCompanion = str;
            this.FlutterError = i;
            this.ColorUtils = i2;
            this.IsEnabledMessage = i3;
        }

        final boolean IsEnabledMessageCompanion(int i) {
            int i2;
            int i3 = this.ColorUtils;
            if (i3 == 7 || i == 7 || i3 == i || (i2 = this.IsEnabledMessage) == i) {
                return true;
            }
            if ((i3 == 4 || i2 == 4) && i == 3) {
                return true;
            }
            if ((i3 == 9 || i2 == 9) && i == 8) {
                return true;
            }
            return (i3 == 12 || i2 == 12) && i == 11;
        }
    }

    public ExifInterface(String str) throws Throwable {
        FileInputStream fileInputStream;
        ExifTag[][] exifTagArr = ToggleMessageCompanion;
        this.AudioAttributesImplApi26Parcelizer = new HashMap[exifTagArr.length];
        this.AudioAttributesCompatParcelizer = new HashSet(exifTagArr.length);
        this.AudioAttributesImplApi21Parcelizer = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        if (str != null) {
            FileInputStream fileInputStream2 = null;
            this.INotificationSideChannelStubProxy = null;
            this.write = str;
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Throwable th) {
                th = th;
            }
            try {
                if (IsEnabledMessageCompanion(fileInputStream.getFD())) {
                    this.MediaBrowserCompatCustomActionResultReceiver = fileInputStream.getFD();
                } else {
                    this.MediaBrowserCompatCustomActionResultReceiver = null;
                }
                FlutterError(fileInputStream);
                ExifInterfaceUtils.ColorUtils(fileInputStream);
                return;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                ExifInterfaceUtils.ColorUtils(fileInputStream2);
                throw th;
            }
        }
        throw new NullPointerException("filename cannot be null");
    }

    public ExifInterface(InputStream inputStream) throws IOException {
        this(inputStream, (byte) 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private ExifInterface(java.io.InputStream r3, byte r4) throws java.lang.Throwable {
        /*
            r2 = this;
            r2.<init>()
            androidx.exifinterface.media.ExifInterface$ExifTag[][] r4 = androidx.exifinterface.media.ExifInterface.ToggleMessageCompanion
            int r0 = r4.length
            java.util.HashMap[] r0 = new java.util.HashMap[r0]
            r2.AudioAttributesImplApi26Parcelizer = r0
            java.util.HashSet r0 = new java.util.HashSet
            int r4 = r4.length
            r0.<init>(r4)
            r2.AudioAttributesCompatParcelizer = r0
            java.nio.ByteOrder r4 = java.nio.ByteOrder.BIG_ENDIAN
            r2.AudioAttributesImplApi21Parcelizer = r4
            if (r3 == 0) goto L47
            r4 = 0
            r2.write = r4
            boolean r0 = r3 instanceof android.content.res.AssetManager.AssetInputStream
            if (r0 == 0) goto L27
            r0 = r3
            android.content.res.AssetManager$AssetInputStream r0 = (android.content.res.AssetManager.AssetInputStream) r0
            r2.INotificationSideChannelStubProxy = r0
            r2.MediaBrowserCompatCustomActionResultReceiver = r4
            goto L43
        L27:
            boolean r0 = r3 instanceof java.io.FileInputStream
            if (r0 == 0) goto L3f
            r0 = r3
            java.io.FileInputStream r0 = (java.io.FileInputStream) r0
            java.io.FileDescriptor r1 = r0.getFD()
            boolean r1 = IsEnabledMessageCompanion(r1)
            if (r1 == 0) goto L3f
            r2.INotificationSideChannelStubProxy = r4
            java.io.FileDescriptor r4 = r0.getFD()
            goto L41
        L3f:
            r2.INotificationSideChannelStubProxy = r4
        L41:
            r2.MediaBrowserCompatCustomActionResultReceiver = r4
        L43:
            r2.FlutterError(r3)
            return
        L47:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "inputStream cannot be null"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.<init>(java.io.InputStream, byte):void");
    }

    private ExifAttribute ColorUtils(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < ToggleMessageCompanion.length; i++) {
            ExifAttribute exifAttribute = this.AudioAttributesImplApi26Parcelizer[i].get(str);
            if (exifAttribute != null) {
                return exifAttribute;
            }
        }
        return null;
    }

    public final String FlutterError(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        ExifAttribute exifAttributeColorUtils = ColorUtils(str);
        if (exifAttributeColorUtils != null) {
            if (!INotificationSideChannel_Parcel.contains(str)) {
                return exifAttributeColorUtils.ColorUtilsCompanion(this.AudioAttributesImplApi21Parcelizer);
            }
            if (str.equals("GPSTimeStamp")) {
                if (exifAttributeColorUtils.IsEnabledMessageCompanion != 5 && exifAttributeColorUtils.IsEnabledMessageCompanion != 10) {
                    int i = exifAttributeColorUtils.IsEnabledMessageCompanion;
                    return null;
                }
                Rational[] rationalArr = (Rational[]) exifAttributeColorUtils.ColorUtils(this.AudioAttributesImplApi21Parcelizer);
                if (rationalArr == null || rationalArr.length != 3) {
                    Arrays.toString(rationalArr);
                    return null;
                }
                return String.format("%02d:%02d:%02d", Integer.valueOf((int) (rationalArr[0].FlutterError / rationalArr[0].ColorUtilsCompanion)), Integer.valueOf((int) (rationalArr[1].FlutterError / rationalArr[1].ColorUtilsCompanion)), Integer.valueOf((int) (rationalArr[2].FlutterError / rationalArr[2].ColorUtilsCompanion)));
            }
            try {
                return Double.toString(exifAttributeColorUtils.IsEnabledMessage(this.AudioAttributesImplApi21Parcelizer));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int IsEnabledMessage(String str, int i) {
        ExifAttribute exifAttributeColorUtils = ColorUtils(str);
        if (exifAttributeColorUtils == null) {
            return i;
        }
        try {
            return exifAttributeColorUtils.IsEnabledMessageCompanion(this.AudioAttributesImplApi21Parcelizer);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public final double FlutterError(String str, double d) {
        ExifAttribute exifAttributeColorUtils = ColorUtils(str);
        if (exifAttributeColorUtils == null) {
            return d;
        }
        try {
            return exifAttributeColorUtils.IsEnabledMessage(this.AudioAttributesImplApi21Parcelizer);
        } catch (NumberFormatException unused) {
            return d;
        }
    }

    public final void ColorUtilsCompanion(String str, String str2) {
        ExifTag exifTag;
        int i;
        String str3 = str;
        String strReplaceAll = str2;
        if (str3 == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strReplaceAll != null) {
            boolean zFind = WakelockPlusApiCompanionExternalSyntheticLambda0.matcher(strReplaceAll).find();
            boolean zFind2 = WakelockPlusApiCodec.matcher(strReplaceAll).find();
            if (str2.length() != 19) {
                return;
            }
            if (!zFind && !zFind2) {
                return;
            }
            if (zFind2) {
                strReplaceAll = strReplaceAll.replaceAll(Global.HYPHEN, Global.COLON);
            }
        }
        if ("ISOSpeedRatings".equals(str3)) {
            str3 = "PhotographicSensitivity";
        }
        int i2 = 2;
        int i3 = 1;
        if (strReplaceAll != null && INotificationSideChannel_Parcel.contains(str3)) {
            if (str3.equals("GPSTimeStamp")) {
                Matcher matcher = _BOUNDARY.matcher(strReplaceAll);
                if (!matcher.find()) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(Integer.parseInt(matcher.group(1)));
                sb.append("/1,");
                sb.append(Integer.parseInt(matcher.group(2)));
                sb.append("/1,");
                sb.append(Integer.parseInt(matcher.group(3)));
                sb.append("/1");
                strReplaceAll = sb.toString();
            } else {
                try {
                    strReplaceAll = new Rational(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException unused) {
                    return;
                }
            }
        }
        int i4 = 0;
        while (i4 < ToggleMessageCompanion.length) {
            if ((i4 != 4 || this.IconCompatParcelizer) && (exifTag = INotificationSideChannelStub[i4].get(str3)) != null) {
                if (strReplaceAll == null) {
                    this.AudioAttributesImplApi26Parcelizer[i4].remove(str3);
                } else {
                    Pair<Integer, Integer> pairIsEnabledMessage = IsEnabledMessage(strReplaceAll);
                    int i5 = -1;
                    if (exifTag.ColorUtils == ((Integer) pairIsEnabledMessage.first).intValue() || exifTag.ColorUtils == ((Integer) pairIsEnabledMessage.second).intValue()) {
                        i = exifTag.ColorUtils;
                    } else if (exifTag.IsEnabledMessage != -1 && (exifTag.IsEnabledMessage == ((Integer) pairIsEnabledMessage.first).intValue() || exifTag.IsEnabledMessage == ((Integer) pairIsEnabledMessage.second).intValue())) {
                        i = exifTag.IsEnabledMessage;
                    } else if (exifTag.ColorUtils == i3 || exifTag.ColorUtils == 7 || exifTag.ColorUtils == i2) {
                        i = exifTag.ColorUtils;
                    } else if (WakelockPlusApiCompanioncodec2) {
                        String[] strArr = Messages_gKt;
                        String str4 = strArr[exifTag.ColorUtils];
                        if (exifTag.IsEnabledMessage != -1) {
                            String str5 = strArr[exifTag.IsEnabledMessage];
                        }
                        String str6 = strArr[((Integer) pairIsEnabledMessage.first).intValue()];
                        if (((Integer) pairIsEnabledMessage.second).intValue() != -1) {
                            String str7 = strArr[((Integer) pairIsEnabledMessage.second).intValue()];
                        }
                    }
                    switch (i) {
                        case 1:
                            this.AudioAttributesImplApi26Parcelizer[i4].put(str3, ExifAttribute.FlutterError(strReplaceAll));
                            break;
                        case 2:
                        case 7:
                            this.AudioAttributesImplApi26Parcelizer[i4].put(str3, ExifAttribute.ColorUtilsCompanion(strReplaceAll));
                            break;
                        case 3:
                            String[] strArrSplit = strReplaceAll.split(",", -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i6 = 0; i6 < strArrSplit.length; i6++) {
                                iArr[i6] = Integer.parseInt(strArrSplit[i6]);
                            }
                            this.AudioAttributesImplApi26Parcelizer[i4].put(str3, ExifAttribute.FlutterError(iArr, this.AudioAttributesImplApi21Parcelizer));
                            break;
                        case 4:
                            String[] strArrSplit2 = strReplaceAll.split(",", -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i7 = 0; i7 < strArrSplit2.length; i7++) {
                                jArr[i7] = Long.parseLong(strArrSplit2[i7]);
                            }
                            this.AudioAttributesImplApi26Parcelizer[i4].put(str3, ExifAttribute.ColorUtils(jArr, this.AudioAttributesImplApi21Parcelizer));
                            break;
                        case 5:
                            String[] strArrSplit3 = strReplaceAll.split(",", -1);
                            Rational[] rationalArr = new Rational[strArrSplit3.length];
                            int i8 = 0;
                            while (i8 < strArrSplit3.length) {
                                String[] strArrSplit4 = strArrSplit3[i8].split("/", i5);
                                rationalArr[i8] = new Rational((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[1]));
                                i8++;
                                i5 = -1;
                            }
                            this.AudioAttributesImplApi26Parcelizer[i4].put(str3, ExifAttribute.ColorUtils(rationalArr, this.AudioAttributesImplApi21Parcelizer));
                            break;
                        case 9:
                            String[] strArrSplit5 = strReplaceAll.split(",", -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i9 = 0; i9 < strArrSplit5.length; i9++) {
                                iArr2[i9] = Integer.parseInt(strArrSplit5[i9]);
                            }
                            this.AudioAttributesImplApi26Parcelizer[i4].put(str3, ExifAttribute.IsEnabledMessage(iArr2, this.AudioAttributesImplApi21Parcelizer));
                            break;
                        case 10:
                            String[] strArrSplit6 = strReplaceAll.split(",", -1);
                            Rational[] rationalArr2 = new Rational[strArrSplit6.length];
                            int i10 = 0;
                            while (i10 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i10].split("/", -1);
                                rationalArr2[i10] = new Rational((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[i3]));
                                i10++;
                                i3 = 1;
                            }
                            this.AudioAttributesImplApi26Parcelizer[i4].put(str3, ExifAttribute.ColorUtilsCompanion(rationalArr2, this.AudioAttributesImplApi21Parcelizer));
                            break;
                        case 12:
                            String[] strArrSplit8 = strReplaceAll.split(",", -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i11 = 0; i11 < strArrSplit8.length; i11++) {
                                dArr[i11] = Double.parseDouble(strArrSplit8[i11]);
                            }
                            this.AudioAttributesImplApi26Parcelizer[i4].put(str3, ExifAttribute.ColorUtilsCompanion(dArr, this.AudioAttributesImplApi21Parcelizer));
                            break;
                    }
                }
            }
            i4++;
            i2 = 2;
            i3 = 1;
        }
    }

    private void FlutterError(InputStream inputStream) throws Throwable {
        if (inputStream == null) {
            throw new NullPointerException("inputstream shouldn't be null");
        }
        for (int i = 0; i < ToggleMessageCompanion.length; i++) {
            try {
                try {
                    this.AudioAttributesImplApi26Parcelizer[i] = new HashMap<>();
                } catch (IOException | UnsupportedOperationException unused) {
                    boolean z = WakelockPlusApiCompanioncodec2;
                    FlutterError();
                    if (!z) {
                        return;
                    }
                }
            } finally {
                FlutterError();
                if (WakelockPlusApiCompanioncodec2) {
                    IsEnabledMessage();
                }
            }
        }
        if (!this.MediaBrowserCompatConnectionCallback) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
            this.MediaBrowserCompatApi21Impl = ColorUtilsCompanion(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        int i2 = this.MediaBrowserCompatApi21Impl;
        if (i2 != 4 && i2 != 9 && i2 != 13 && i2 != 14) {
            SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream = new SeekableByteOrderedDataInputStream(inputStream);
            if (this.MediaBrowserCompatConnectionCallback) {
                ColorUtilsCompanion(seekableByteOrderedDataInputStream);
            } else {
                int i3 = this.MediaBrowserCompatApi21Impl;
                if (i3 == 12) {
                    FlutterError(seekableByteOrderedDataInputStream);
                } else if (i3 == 7) {
                    ColorUtils(seekableByteOrderedDataInputStream);
                } else if (i3 == 10) {
                    IsEnabledMessage(seekableByteOrderedDataInputStream);
                } else {
                    IsEnabledMessageCompanion(seekableByteOrderedDataInputStream);
                }
            }
            seekableByteOrderedDataInputStream.IsEnabledMessage(this.AudioAttributesImplBaseParcelizer);
            Messages_gKt(seekableByteOrderedDataInputStream);
        } else {
            ByteOrderedDataInputStream byteOrderedDataInputStream = new ByteOrderedDataInputStream(inputStream);
            int i4 = this.MediaBrowserCompatApi21Impl;
            if (i4 == 4) {
                IsEnabledMessage(byteOrderedDataInputStream, 0, 0);
            } else if (i4 == 13) {
                FlutterError(byteOrderedDataInputStream);
            } else if (i4 == 9) {
                IsEnabledMessage(byteOrderedDataInputStream);
            } else if (i4 == 14) {
                ColorUtilsCompanion(byteOrderedDataInputStream);
            }
        }
    }

    private static boolean IsEnabledMessageCompanion(FileDescriptor fileDescriptor) {
        try {
            ExifInterfaceUtils.Api21Impl.IsEnabledMessage(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private void IsEnabledMessage() throws Throwable {
        int i = 0;
        while (true) {
            HashMap<String, ExifAttribute>[] mapArr = this.AudioAttributesImplApi26Parcelizer;
            if (i >= mapArr.length) {
                return;
            }
            mapArr[i].size();
            for (Map.Entry<String, ExifAttribute> entry : this.AudioAttributesImplApi26Parcelizer[i].entrySet()) {
                ExifAttribute value = entry.getValue();
                entry.getKey();
                value.ColorUtilsCompanion(this.AudioAttributesImplApi21Parcelizer);
            }
            i++;
        }
    }

    /* JADX WARN: Not initialized variable reg: 12, insn: 0x013f: MOVE (r6 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:93:0x013f */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00eb A[Catch: all -> 0x0113, Exception -> 0x0116, TryCatch #18 {Exception -> 0x0116, all -> 0x0113, blocks: (B:72:0x00e7, B:74:0x00eb, B:76:0x0101, B:75:0x00fa), top: B:132:0x00e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00fa A[Catch: all -> 0x0113, Exception -> 0x0116, TryCatch #18 {Exception -> 0x0116, all -> 0x0113, blocks: (B:72:0x00e7, B:74:0x00eb, B:76:0x0101, B:75:0x00fa), top: B:132:0x00e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.ColorUtilsCompanion():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private byte[] Messages_gKt() throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r7.IconCompatParcelizer
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            byte[] r0 = r7.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal
            if (r0 == 0) goto Lb
            return r0
        Lb:
            android.content.res.AssetManager$AssetInputStream r0 = r7.INotificationSideChannelStubProxy     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L85
            if (r0 == 0) goto L26
            boolean r2 = r0.markSupported()     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L23
            if (r2 == 0) goto L19
            r0.reset()     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L23
            goto L31
        L19:
            androidx.exifinterface.media.ExifInterfaceUtils.ColorUtils(r0)
            return r1
        L1d:
            r2 = move-exception
        L1e:
            r6 = r1
            r1 = r0
            r0 = r6
            goto L7c
        L23:
            r2 = r1
            goto L87
        L26:
            java.lang.String r0 = r7.write     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L85
            if (r0 == 0) goto L33
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L85
            java.lang.String r2 = r7.write     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L85
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L85
        L31:
            r2 = r1
            goto L48
        L33:
            java.io.FileDescriptor r0 = r7.MediaBrowserCompatCustomActionResultReceiver     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L85
            java.io.FileDescriptor r0 = androidx.exifinterface.media.ExifInterfaceUtils.Api21Impl.ColorUtils(r0)     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L85
            int r2 = android.system.OsConstants.SEEK_SET     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            r3 = 0
            androidx.exifinterface.media.ExifInterfaceUtils.Api21Impl.IsEnabledMessage(r0, r3, r2)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L76
            r6 = r2
            r2 = r0
            r0 = r6
        L48:
            if (r0 == 0) goto L6e
            androidx.exifinterface.media.ExifInterface$ByteOrderedDataInputStream r3 = new androidx.exifinterface.media.ExifInterface$ByteOrderedDataInputStream     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L87
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L87
            int r4 = r7.MediaBrowserCompatItemReceiver     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L87
            int r5 = r7.AudioAttributesImplBaseParcelizer     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L87
            int r4 = r4 + r5
            r3.FlutterError(r4)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L87
            int r4 = r7.MediaBrowserCompatMediaBrowserImpl     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L87
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L87
            r3.readFully(r4)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L87
            r7.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal = r4     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L87
            androidx.exifinterface.media.ExifInterfaceUtils.ColorUtils(r0)
            if (r2 == 0) goto L68
            androidx.exifinterface.media.ExifInterfaceUtils.ColorUtils(r2)
        L68:
            return r4
        L69:
            r1 = move-exception
            r6 = r2
            r2 = r1
            r1 = r6
            goto L1e
        L6e:
            java.io.FileNotFoundException r3 = new java.io.FileNotFoundException     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L87
            r3.<init>()     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L87
            throw r3     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L87
        L74:
            r2 = move-exception
            goto L7c
        L76:
            r2 = r0
            r0 = r1
            goto L87
        L79:
            r0 = move-exception
            r2 = r0
            r0 = r1
        L7c:
            androidx.exifinterface.media.ExifInterfaceUtils.ColorUtils(r1)
            if (r0 == 0) goto L84
            androidx.exifinterface.media.ExifInterfaceUtils.ColorUtils(r0)
        L84:
            throw r2
        L85:
            r0 = r1
            r2 = r0
        L87:
            androidx.exifinterface.media.ExifInterfaceUtils.ColorUtils(r0)
            if (r2 == 0) goto L8f
            androidx.exifinterface.media.ExifInterfaceUtils.ColorUtils(r2)
        L8f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.Messages_gKt():byte[]");
    }

    public final double[] ColorUtils() {
        String strFlutterError = FlutterError("GPSLatitude");
        String strFlutterError2 = FlutterError("GPSLatitudeRef");
        String strFlutterError3 = FlutterError("GPSLongitude");
        String strFlutterError4 = FlutterError("GPSLongitudeRef");
        if (strFlutterError == null || strFlutterError2 == null || strFlutterError3 == null || strFlutterError4 == null) {
            return null;
        }
        try {
            return new double[]{ColorUtils(strFlutterError, strFlutterError2), ColorUtils(strFlutterError3, strFlutterError4)};
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    private static double ColorUtils(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d2 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d3 = d + (d2 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals(CoreConstants.Wrapper.Type.NONE) && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d3;
            }
            return -d3;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    public static String IsEnabledMessageCompanion(double d) {
        long j = (long) d;
        double d2 = d - j;
        long j2 = (long) (d2 * 60.0d);
        long jRound = Math.round((d2 - (j2 / 60.0d)) * 3600.0d * 1.0E7d);
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        sb.append("/1,");
        sb.append(j2);
        sb.append("/1,");
        sb.append(jRound);
        sb.append("/10000000");
        return sb.toString();
    }

    private int ColorUtilsCompanion(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
        byte[] bArr = new byte[DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i = 0;
        while (true) {
            byte[] bArr2 = WakelockPlusApiCompanion;
            if (i >= bArr2.length) {
                return 4;
            }
            if (bArr[i] != bArr2[i]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i2 = 0; i2 < bytes.length; i2++) {
                    if (bArr[i2] != bytes[i2]) {
                        if (IsEnabledMessageCompanion(bArr)) {
                            return 12;
                        }
                        if (ColorUtilsCompanion(bArr)) {
                            return 7;
                        }
                        if (FlutterError(bArr)) {
                            return 10;
                        }
                        int i3 = 0;
                        while (true) {
                            byte[] bArr3 = ITrustedWebActivityCallback;
                            if (i3 >= bArr3.length) {
                                return 13;
                            }
                            if (bArr[i3] != bArr3[i3]) {
                                int i4 = 0;
                                while (true) {
                                    byte[] bArr4 = ITrustedWebActivityService_Parcel;
                                    if (i4 >= bArr4.length) {
                                        int i5 = 0;
                                        while (true) {
                                            byte[] bArr5 = INotificationSideChannel;
                                            if (i5 >= bArr5.length) {
                                                return 14;
                                            }
                                            if (bArr[ITrustedWebActivityService_Parcel.length + i5 + 4] != bArr5[i5]) {
                                                break;
                                            }
                                            i5++;
                                        }
                                    } else {
                                        if (bArr[i4] != bArr4[i4]) {
                                            break;
                                        }
                                        i4++;
                                    }
                                }
                                return 0;
                            }
                            i3++;
                        }
                    }
                }
                return 9;
            }
            i++;
        }
    }

    private static boolean IsEnabledMessageCompanion(byte[] bArr) throws Throwable {
        long j;
        ByteOrderedDataInputStream byteOrderedDataInputStream = null;
        try {
            ByteOrderedDataInputStream byteOrderedDataInputStream2 = new ByteOrderedDataInputStream(bArr);
            try {
                long j2 = byteOrderedDataInputStream2.readInt();
                byte[] bArr2 = new byte[4];
                byteOrderedDataInputStream2.readFully(bArr2);
                if (!Arrays.equals(bArr2, ICustomTabsCallback)) {
                    byteOrderedDataInputStream2.close();
                    return false;
                }
                if (j2 == 1) {
                    j2 = byteOrderedDataInputStream2.readLong();
                    j = 16;
                    if (j2 < 16) {
                        byteOrderedDataInputStream2.close();
                        return false;
                    }
                } else {
                    j = 8;
                }
                int length = bArr.length;
                if (j2 > 5000) {
                    int length2 = bArr.length;
                    j2 = 5000;
                }
                long j3 = j2 - j;
                if (j3 < 8) {
                    byteOrderedDataInputStream2.close();
                    return false;
                }
                byte[] bArr3 = new byte[4];
                boolean z = false;
                boolean z2 = false;
                for (long j4 = 0; j4 < j3 / 4; j4++) {
                    try {
                        byteOrderedDataInputStream2.readFully(bArr3);
                        if (j4 != 1) {
                            if (Arrays.equals(bArr3, CoroutineDebuggingKt)) {
                                z2 = true;
                            } else if (Arrays.equals(bArr3, _CREATION)) {
                                z = true;
                            }
                            if (z2 && z) {
                                byteOrderedDataInputStream2.close();
                                return true;
                            }
                        }
                    } catch (EOFException unused) {
                        byteOrderedDataInputStream2.close();
                        return false;
                    }
                }
                byteOrderedDataInputStream2.close();
            } catch (Exception unused2) {
                byteOrderedDataInputStream = byteOrderedDataInputStream2;
                if (byteOrderedDataInputStream != null) {
                    byteOrderedDataInputStream.close();
                }
            } catch (Throwable th) {
                th = th;
                byteOrderedDataInputStream = byteOrderedDataInputStream2;
                if (byteOrderedDataInputStream != null) {
                    byteOrderedDataInputStream.close();
                }
                throw th;
            }
        } catch (Exception unused3) {
        } catch (Throwable th2) {
            th = th2;
        }
        return false;
    }

    private boolean ColorUtilsCompanion(byte[] bArr) throws Throwable {
        ByteOrderedDataInputStream byteOrderedDataInputStream;
        ByteOrderedDataInputStream byteOrderedDataInputStream2 = null;
        try {
            byteOrderedDataInputStream = new ByteOrderedDataInputStream(bArr);
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            ByteOrder byteOrderColorUtils = ColorUtils(byteOrderedDataInputStream);
            this.AudioAttributesImplApi21Parcelizer = byteOrderColorUtils;
            byteOrderedDataInputStream.IsEnabledMessageCompanion = byteOrderColorUtils;
            short s = byteOrderedDataInputStream.readShort();
            boolean z = s == 20306 || s == 21330;
            byteOrderedDataInputStream.close();
            return z;
        } catch (Exception unused2) {
            byteOrderedDataInputStream2 = byteOrderedDataInputStream;
            if (byteOrderedDataInputStream2 != null) {
                byteOrderedDataInputStream2.close();
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            byteOrderedDataInputStream2 = byteOrderedDataInputStream;
            if (byteOrderedDataInputStream2 != null) {
                byteOrderedDataInputStream2.close();
            }
            throw th;
        }
    }

    private boolean FlutterError(byte[] bArr) throws Throwable {
        ByteOrderedDataInputStream byteOrderedDataInputStream;
        ByteOrderedDataInputStream byteOrderedDataInputStream2 = null;
        try {
            byteOrderedDataInputStream = new ByteOrderedDataInputStream(bArr);
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            ByteOrder byteOrderColorUtils = ColorUtils(byteOrderedDataInputStream);
            this.AudioAttributesImplApi21Parcelizer = byteOrderColorUtils;
            byteOrderedDataInputStream.IsEnabledMessageCompanion = byteOrderColorUtils;
            boolean z = byteOrderedDataInputStream.readShort() == 85;
            byteOrderedDataInputStream.close();
            return z;
        } catch (Exception unused2) {
            byteOrderedDataInputStream2 = byteOrderedDataInputStream;
            if (byteOrderedDataInputStream2 != null) {
                byteOrderedDataInputStream2.close();
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            byteOrderedDataInputStream2 = byteOrderedDataInputStream;
            if (byteOrderedDataInputStream2 != null) {
                byteOrderedDataInputStream2.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x011e, code lost:
    
        r20.IsEnabledMessageCompanion = r19.AudioAttributesImplApi21Parcelizer;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0122, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010b A[LOOP:0: B:7:0x001c->B:47:0x010b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0112 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void IsEnabledMessage(androidx.exifinterface.media.ExifInterface.ByteOrderedDataInputStream r20, int r21, int r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.IsEnabledMessage(androidx.exifinterface.media.ExifInterface$ByteOrderedDataInputStream, int, int):void");
    }

    private void IsEnabledMessageCompanion(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws Throwable {
        ExifAttribute exifAttribute;
        IsEnabledMessageCompanion((ByteOrderedDataInputStream) seekableByteOrderedDataInputStream);
        ColorUtils(seekableByteOrderedDataInputStream, 0);
        ColorUtilsCompanion(seekableByteOrderedDataInputStream, 0);
        ColorUtilsCompanion(seekableByteOrderedDataInputStream, 5);
        ColorUtilsCompanion(seekableByteOrderedDataInputStream, 4);
        IsEnabledMessageCompanion();
        if (this.MediaBrowserCompatApi21Impl != 8 || (exifAttribute = this.AudioAttributesImplApi26Parcelizer[1].get("MakerNote")) == null) {
            return;
        }
        SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream2 = new SeekableByteOrderedDataInputStream(exifAttribute.ColorUtilsCompanion);
        seekableByteOrderedDataInputStream2.IsEnabledMessageCompanion = this.AudioAttributesImplApi21Parcelizer;
        seekableByteOrderedDataInputStream2.FlutterError(6);
        ColorUtils(seekableByteOrderedDataInputStream2, 9);
        ExifAttribute exifAttribute2 = this.AudioAttributesImplApi26Parcelizer[9].get("ColorSpace");
        if (exifAttribute2 != null) {
            this.AudioAttributesImplApi26Parcelizer[1].put("ColorSpace", exifAttribute2);
        }
    }

    private void IsEnabledMessage(ByteOrderedDataInputStream byteOrderedDataInputStream) throws Throwable {
        byteOrderedDataInputStream.FlutterError(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        byteOrderedDataInputStream.readFully(bArr);
        byteOrderedDataInputStream.readFully(bArr2);
        byteOrderedDataInputStream.readFully(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        byteOrderedDataInputStream.FlutterError(i - byteOrderedDataInputStream.IsEnabledMessage());
        byteOrderedDataInputStream.readFully(bArr4);
        IsEnabledMessage(new ByteOrderedDataInputStream(bArr4), i, 5);
        byteOrderedDataInputStream.FlutterError(i3 - byteOrderedDataInputStream.IsEnabledMessage());
        byteOrderedDataInputStream.IsEnabledMessageCompanion = ByteOrder.BIG_ENDIAN;
        int i4 = byteOrderedDataInputStream.readInt();
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = byteOrderedDataInputStream.readUnsignedShort();
            int unsignedShort2 = byteOrderedDataInputStream.readUnsignedShort();
            if (unsignedShort == IPostMessageService_Parcel.FlutterError) {
                short s = byteOrderedDataInputStream.readShort();
                short s2 = byteOrderedDataInputStream.readShort();
                ExifAttribute exifAttributeIsEnabledMessageCompanion = ExifAttribute.IsEnabledMessageCompanion(s, this.AudioAttributesImplApi21Parcelizer);
                ExifAttribute exifAttributeIsEnabledMessageCompanion2 = ExifAttribute.IsEnabledMessageCompanion(s2, this.AudioAttributesImplApi21Parcelizer);
                this.AudioAttributesImplApi26Parcelizer[0].put("ImageLength", exifAttributeIsEnabledMessageCompanion);
                this.AudioAttributesImplApi26Parcelizer[0].put("ImageWidth", exifAttributeIsEnabledMessageCompanion2);
                return;
            }
            byteOrderedDataInputStream.FlutterError(unsignedShort2);
        }
    }

    private void FlutterError(final SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        if (Build.VERSION.SDK_INT >= 28) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    ExifInterfaceUtils.Api23Impl.IsEnabledMessage(mediaMetadataRetriever, new MediaDataSource() { // from class: androidx.exifinterface.media.ExifInterface.1
                        long FlutterError;

                        @Override // java.io.Closeable, java.lang.AutoCloseable
                        public void close() throws IOException {
                        }

                        @Override // android.media.MediaDataSource
                        public long getSize() throws IOException {
                            return -1L;
                        }

                        @Override // android.media.MediaDataSource
                        public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
                            if (i2 == 0) {
                                return 0;
                            }
                            if (j < 0) {
                                return -1;
                            }
                            try {
                                long j2 = this.FlutterError;
                                if (j2 != j) {
                                    if (j2 >= 0 && j >= j2 + ((long) seekableByteOrderedDataInputStream.available())) {
                                        return -1;
                                    }
                                    seekableByteOrderedDataInputStream.IsEnabledMessage(j);
                                    this.FlutterError = j;
                                }
                                if (i2 > seekableByteOrderedDataInputStream.available()) {
                                    i2 = seekableByteOrderedDataInputStream.available();
                                }
                                int i3 = seekableByteOrderedDataInputStream.read(bArr, i, i2);
                                if (i3 >= 0) {
                                    this.FlutterError += (long) i3;
                                    return i3;
                                }
                            } catch (IOException unused) {
                            }
                            this.FlutterError = -1L;
                            return -1;
                        }
                    });
                    String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                    String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                    String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                    String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                    if ("yes".equals(strExtractMetadata6)) {
                        strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                        strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                        strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                    } else if ("yes".equals(strExtractMetadata7)) {
                        strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                        strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                        strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                    } else {
                        strExtractMetadata = null;
                        strExtractMetadata2 = null;
                        strExtractMetadata3 = null;
                    }
                    if (strExtractMetadata != null) {
                        this.AudioAttributesImplApi26Parcelizer[0].put("ImageWidth", ExifAttribute.IsEnabledMessageCompanion(Integer.parseInt(strExtractMetadata), this.AudioAttributesImplApi21Parcelizer));
                    }
                    if (strExtractMetadata2 != null) {
                        this.AudioAttributesImplApi26Parcelizer[0].put("ImageLength", ExifAttribute.IsEnabledMessageCompanion(Integer.parseInt(strExtractMetadata2), this.AudioAttributesImplApi21Parcelizer));
                    }
                    if (strExtractMetadata3 != null) {
                        int i = Integer.parseInt(strExtractMetadata3);
                        this.AudioAttributesImplApi26Parcelizer[0].put("Orientation", ExifAttribute.IsEnabledMessageCompanion(i != 90 ? i != 180 ? i != 270 ? 1 : 8 : 3 : 6, this.AudioAttributesImplApi21Parcelizer));
                    }
                    if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                        int i2 = Integer.parseInt(strExtractMetadata4);
                        int i3 = Integer.parseInt(strExtractMetadata5);
                        if (i3 <= 6) {
                            throw new IOException("Invalid exif length");
                        }
                        seekableByteOrderedDataInputStream.IsEnabledMessage(i2);
                        byte[] bArr = new byte[6];
                        seekableByteOrderedDataInputStream.readFully(bArr);
                        if (!Arrays.equals(bArr, ToggleMessage)) {
                            throw new IOException("Invalid identifier");
                        }
                        byte[] bArr2 = new byte[i3 - 6];
                        seekableByteOrderedDataInputStream.readFully(bArr2);
                        this.AudioAttributesImplBaseParcelizer = i2 + 6;
                        SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream2 = new SeekableByteOrderedDataInputStream(bArr2);
                        IsEnabledMessageCompanion((ByteOrderedDataInputStream) seekableByteOrderedDataInputStream2);
                        ColorUtils(seekableByteOrderedDataInputStream2, 0);
                    }
                    return;
                } catch (RuntimeException unused) {
                    throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
                }
            } finally {
                mediaMetadataRetriever.release();
            }
        }
        throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
    }

    private void ColorUtilsCompanion(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws IOException {
        byte[] bArr = ToggleMessage;
        seekableByteOrderedDataInputStream.FlutterError(bArr.length);
        byte[] bArr2 = new byte[seekableByteOrderedDataInputStream.available()];
        seekableByteOrderedDataInputStream.readFully(bArr2);
        this.AudioAttributesImplBaseParcelizer = bArr.length;
        SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream2 = new SeekableByteOrderedDataInputStream(bArr2);
        IsEnabledMessageCompanion((ByteOrderedDataInputStream) seekableByteOrderedDataInputStream2);
        ColorUtils(seekableByteOrderedDataInputStream2, 0);
    }

    private void ColorUtils(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws Throwable {
        int i;
        int i2;
        IsEnabledMessageCompanion(seekableByteOrderedDataInputStream);
        ExifAttribute exifAttribute = this.AudioAttributesImplApi26Parcelizer[1].get("MakerNote");
        if (exifAttribute != null) {
            SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream2 = new SeekableByteOrderedDataInputStream(exifAttribute.ColorUtilsCompanion);
            seekableByteOrderedDataInputStream2.IsEnabledMessageCompanion = this.AudioAttributesImplApi21Parcelizer;
            byte[] bArr = IEngagementSignalsCallbackDefault;
            byte[] bArr2 = new byte[bArr.length];
            seekableByteOrderedDataInputStream2.readFully(bArr2);
            seekableByteOrderedDataInputStream2.IsEnabledMessage(0L);
            byte[] bArr3 = IEngagementSignalsCallbackStubProxy;
            byte[] bArr4 = new byte[bArr3.length];
            seekableByteOrderedDataInputStream2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                seekableByteOrderedDataInputStream2.IsEnabledMessage(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                seekableByteOrderedDataInputStream2.IsEnabledMessage(12L);
            }
            ColorUtils(seekableByteOrderedDataInputStream2, 6);
            ExifAttribute exifAttribute2 = this.AudioAttributesImplApi26Parcelizer[7].get("PreviewImageStart");
            ExifAttribute exifAttribute3 = this.AudioAttributesImplApi26Parcelizer[7].get("PreviewImageLength");
            if (exifAttribute2 != null && exifAttribute3 != null) {
                this.AudioAttributesImplApi26Parcelizer[5].put("JPEGInterchangeFormat", exifAttribute2);
                this.AudioAttributesImplApi26Parcelizer[5].put("JPEGInterchangeFormatLength", exifAttribute3);
            }
            ExifAttribute exifAttribute4 = this.AudioAttributesImplApi26Parcelizer[8].get("AspectFrame");
            if (exifAttribute4 != null) {
                int[] iArr = (int[]) exifAttribute4.ColorUtils(this.AudioAttributesImplApi21Parcelizer);
                if (iArr == null || iArr.length != 4) {
                    Arrays.toString(iArr);
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                ExifAttribute exifAttributeIsEnabledMessageCompanion = ExifAttribute.IsEnabledMessageCompanion(i5, this.AudioAttributesImplApi21Parcelizer);
                ExifAttribute exifAttributeIsEnabledMessageCompanion2 = ExifAttribute.IsEnabledMessageCompanion(i6, this.AudioAttributesImplApi21Parcelizer);
                this.AudioAttributesImplApi26Parcelizer[0].put("ImageWidth", exifAttributeIsEnabledMessageCompanion);
                this.AudioAttributesImplApi26Parcelizer[0].put("ImageLength", exifAttributeIsEnabledMessageCompanion2);
            }
        }
    }

    private void IsEnabledMessage(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws Throwable {
        IsEnabledMessageCompanion(seekableByteOrderedDataInputStream);
        ExifAttribute exifAttribute = this.AudioAttributesImplApi26Parcelizer[0].get("JpgFromRaw");
        if (exifAttribute != null) {
            IsEnabledMessage(new ByteOrderedDataInputStream(exifAttribute.ColorUtilsCompanion), (int) exifAttribute.IsEnabledMessage, 5);
        }
        ExifAttribute exifAttribute2 = this.AudioAttributesImplApi26Parcelizer[0].get("ISO");
        ExifAttribute exifAttribute3 = this.AudioAttributesImplApi26Parcelizer[1].get("PhotographicSensitivity");
        if (exifAttribute2 == null || exifAttribute3 != null) {
            return;
        }
        this.AudioAttributesImplApi26Parcelizer[1].put("PhotographicSensitivity", exifAttribute2);
    }

    private void FlutterError(ByteOrderedDataInputStream byteOrderedDataInputStream) throws Throwable {
        byteOrderedDataInputStream.IsEnabledMessageCompanion = ByteOrder.BIG_ENDIAN;
        byte[] bArr = ITrustedWebActivityCallback;
        byteOrderedDataInputStream.FlutterError(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i = byteOrderedDataInputStream.readInt();
                byte[] bArr2 = new byte[4];
                byteOrderedDataInputStream.readFully(bArr2);
                int i2 = length + 8;
                if (i2 == 16 && !Arrays.equals(bArr2, IPostMessageServiceStub)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, IEngagementSignalsCallbackStub)) {
                    return;
                }
                if (Arrays.equals(bArr2, IPostMessageServiceDefault)) {
                    byte[] bArr3 = new byte[i];
                    byteOrderedDataInputStream.readFully(bArr3);
                    int i3 = byteOrderedDataInputStream.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) != i3) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: ");
                        sb.append(i3);
                        sb.append(", calculated CRC value: ");
                        sb.append(crc32.getValue());
                        throw new IOException(sb.toString());
                    }
                    this.AudioAttributesImplBaseParcelizer = i2;
                    SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream = new SeekableByteOrderedDataInputStream(bArr3);
                    IsEnabledMessageCompanion((ByteOrderedDataInputStream) seekableByteOrderedDataInputStream);
                    ColorUtils(seekableByteOrderedDataInputStream, 0);
                    IsEnabledMessageCompanion();
                    Messages_gKt(new ByteOrderedDataInputStream(bArr3));
                    return;
                }
                int i4 = i + 4;
                byteOrderedDataInputStream.FlutterError(i4);
                length = i2 + i4;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    private void ColorUtilsCompanion(ByteOrderedDataInputStream byteOrderedDataInputStream) throws Throwable {
        byteOrderedDataInputStream.IsEnabledMessageCompanion = ByteOrder.LITTLE_ENDIAN;
        byteOrderedDataInputStream.FlutterError(ITrustedWebActivityService_Parcel.length);
        int i = byteOrderedDataInputStream.readInt() + 8;
        byte[] bArr = INotificationSideChannel;
        byteOrderedDataInputStream.FlutterError(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                byteOrderedDataInputStream.readFully(bArr2);
                int i2 = byteOrderedDataInputStream.readInt();
                int i3 = length + 8;
                if (Arrays.equals(ITrustedWebActivityServiceDefault, bArr2)) {
                    byte[] bArr3 = new byte[i2];
                    byteOrderedDataInputStream.readFully(bArr3);
                    this.AudioAttributesImplBaseParcelizer = i3;
                    SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream = new SeekableByteOrderedDataInputStream(bArr3);
                    IsEnabledMessageCompanion((ByteOrderedDataInputStream) seekableByteOrderedDataInputStream);
                    ColorUtils(seekableByteOrderedDataInputStream, 0);
                    Messages_gKt(new ByteOrderedDataInputStream(bArr3));
                    return;
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                byteOrderedDataInputStream.FlutterError(i2);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void FlutterError(java.io.InputStream r17, java.io.OutputStream r18) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.FlutterError(java.io.InputStream, java.io.OutputStream):void");
    }

    private void IsEnabledMessageCompanion(InputStream inputStream, OutputStream outputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteOrderedDataInputStream byteOrderedDataInputStream = new ByteOrderedDataInputStream(inputStream);
        ByteOrderedDataOutputStream byteOrderedDataOutputStream = new ByteOrderedDataOutputStream(outputStream, ByteOrder.BIG_ENDIAN);
        ExifInterfaceUtils.ColorUtilsCompanion(byteOrderedDataInputStream, byteOrderedDataOutputStream, ITrustedWebActivityCallback.length);
        if (this.AudioAttributesImplBaseParcelizer == 0) {
            int i = byteOrderedDataInputStream.readInt();
            byteOrderedDataOutputStream.FlutterError(i);
            ExifInterfaceUtils.ColorUtilsCompanion(byteOrderedDataInputStream, byteOrderedDataOutputStream, i + 8);
        } else {
            ExifInterfaceUtils.ColorUtilsCompanion(byteOrderedDataInputStream, byteOrderedDataOutputStream, (r1 - r7.length) - 8);
            byteOrderedDataInputStream.FlutterError(byteOrderedDataInputStream.readInt() + 8);
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Throwable th) {
            th = th;
            byteArrayOutputStream = null;
        }
        try {
            ByteOrderedDataOutputStream byteOrderedDataOutputStream2 = new ByteOrderedDataOutputStream(byteArrayOutputStream, ByteOrder.BIG_ENDIAN);
            ColorUtilsCompanion(byteOrderedDataOutputStream2);
            byte[] byteArray = ((ByteArrayOutputStream) byteOrderedDataOutputStream2.IsEnabledMessageCompanion).toByteArray();
            byteOrderedDataOutputStream.write(byteArray);
            CRC32 crc32 = new CRC32();
            crc32.update(byteArray, 4, byteArray.length - 4);
            byteOrderedDataOutputStream.FlutterError((int) crc32.getValue());
            ExifInterfaceUtils.ColorUtils(byteArrayOutputStream);
            ExifInterfaceUtils.IsEnabledMessage(byteOrderedDataInputStream, byteOrderedDataOutputStream);
        } catch (Throwable th2) {
            th = th2;
            ExifInterfaceUtils.ColorUtils(byteArrayOutputStream);
            throw th;
        }
    }

    private void ColorUtils(InputStream inputStream, OutputStream outputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        int i;
        int i2;
        int i3;
        boolean z;
        ByteOrderedDataInputStream byteOrderedDataInputStream = new ByteOrderedDataInputStream(inputStream, ByteOrder.LITTLE_ENDIAN);
        ByteOrderedDataOutputStream byteOrderedDataOutputStream = new ByteOrderedDataOutputStream(outputStream, ByteOrder.LITTLE_ENDIAN);
        byte[] bArr = ITrustedWebActivityService_Parcel;
        ExifInterfaceUtils.ColorUtilsCompanion(byteOrderedDataInputStream, byteOrderedDataOutputStream, bArr.length);
        byte[] bArr2 = INotificationSideChannel;
        byteOrderedDataInputStream.FlutterError(bArr2.length + 4);
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    ByteOrderedDataOutputStream byteOrderedDataOutputStream2 = new ByteOrderedDataOutputStream(byteArrayOutputStream, ByteOrder.LITTLE_ENDIAN);
                    int i4 = this.AudioAttributesImplBaseParcelizer;
                    if (i4 != 0) {
                        ExifInterfaceUtils.ColorUtilsCompanion(byteOrderedDataInputStream, byteOrderedDataOutputStream2, (i4 - ((bArr.length + 4) + bArr2.length)) - 8);
                        byteOrderedDataInputStream.FlutterError(4);
                        int i5 = byteOrderedDataInputStream.readInt();
                        if (i5 % 2 != 0) {
                            i5++;
                        }
                        byteOrderedDataInputStream.FlutterError(i5);
                        ColorUtilsCompanion(byteOrderedDataOutputStream2);
                    } else {
                        byte[] bArr3 = new byte[4];
                        byteOrderedDataInputStream.readFully(bArr3);
                        byte[] bArr4 = ITrustedWebActivityCallbackStub;
                        if (Arrays.equals(bArr3, bArr4)) {
                            int i6 = byteOrderedDataInputStream.readInt();
                            byte[] bArr5 = new byte[i6 % 2 == 1 ? i6 + 1 : i6];
                            byteOrderedDataInputStream.readFully(bArr5);
                            byte b = (byte) (8 | bArr5[0]);
                            bArr5[0] = b;
                            boolean z2 = ((b >> 1) & 1) == 1;
                            byteOrderedDataOutputStream2.write(bArr4);
                            byteOrderedDataOutputStream2.FlutterError(i6);
                            byteOrderedDataOutputStream2.write(bArr5);
                            if (z2) {
                                ColorUtils(byteOrderedDataInputStream, byteOrderedDataOutputStream2, ITrustedWebActivityCallbackDefault, null);
                                while (true) {
                                    byte[] bArr6 = new byte[4];
                                    try {
                                        byteOrderedDataInputStream.readFully(bArr6);
                                        if (!Arrays.equals(bArr6, ITrustedWebActivityCallbackStubProxy)) {
                                            break;
                                        } else {
                                            IsEnabledMessageCompanion(byteOrderedDataInputStream, byteOrderedDataOutputStream2, bArr6);
                                        }
                                    } catch (EOFException unused) {
                                    }
                                }
                                ColorUtilsCompanion(byteOrderedDataOutputStream2);
                            } else {
                                ColorUtils(byteOrderedDataInputStream, byteOrderedDataOutputStream2, ITrustedWebActivityService, ITrustedWebActivityCallback_Parcel);
                                ColorUtilsCompanion(byteOrderedDataOutputStream2);
                            }
                        } else {
                            byte[] bArr7 = ITrustedWebActivityService;
                            if (Arrays.equals(bArr3, bArr7) || Arrays.equals(bArr3, ITrustedWebActivityCallback_Parcel)) {
                                int i7 = byteOrderedDataInputStream.readInt();
                                int i8 = i7 % 2 == 1 ? i7 + 1 : i7;
                                byte[] bArr8 = new byte[3];
                                if (Arrays.equals(bArr3, bArr7)) {
                                    byteOrderedDataInputStream.readFully(bArr8);
                                    byte[] bArr9 = new byte[3];
                                    byteOrderedDataInputStream.readFully(bArr9);
                                    if (!Arrays.equals(ITrustedWebActivityServiceStub, bArr9)) {
                                        throw new IOException("Error checking VP8 signature");
                                    }
                                    i = byteOrderedDataInputStream.readInt();
                                    i2 = (i << 2) >> 18;
                                    i8 -= 10;
                                    i3 = (i << 18) >> 18;
                                    z = false;
                                } else if (!Arrays.equals(bArr3, ITrustedWebActivityCallback_Parcel)) {
                                    i = 0;
                                    i2 = 0;
                                    i3 = 0;
                                    z = false;
                                } else {
                                    if (byteOrderedDataInputStream.readByte() != 47) {
                                        throw new IOException("Error checking VP8L signature");
                                    }
                                    i = byteOrderedDataInputStream.readInt();
                                    i3 = (i & 16383) + 1;
                                    i2 = ((268419072 & i) >>> 14) + 1;
                                    z = (i & 268435456) != 0;
                                    i8 -= 5;
                                }
                                byteOrderedDataOutputStream2.write(bArr4);
                                byteOrderedDataOutputStream2.FlutterError(10);
                                byte[] bArr10 = new byte[10];
                                if (z) {
                                    bArr10[0] = (byte) (bArr10[0] | 16);
                                }
                                bArr10[0] = (byte) (bArr10[0] | 8);
                                int i9 = i3 - 1;
                                int i10 = i2 - 1;
                                bArr10[4] = (byte) i9;
                                bArr10[5] = (byte) (i9 >> 8);
                                bArr10[6] = (byte) (i9 >> 16);
                                bArr10[7] = (byte) i10;
                                bArr10[8] = (byte) (i10 >> 8);
                                bArr10[9] = (byte) (i10 >> 16);
                                byteOrderedDataOutputStream2.write(bArr10);
                                byteOrderedDataOutputStream2.write(bArr3);
                                byteOrderedDataOutputStream2.FlutterError(i7);
                                if (Arrays.equals(bArr3, bArr7)) {
                                    byteOrderedDataOutputStream2.write(bArr8);
                                    byteOrderedDataOutputStream2.write(ITrustedWebActivityServiceStub);
                                    byteOrderedDataOutputStream2.FlutterError(i);
                                } else if (Arrays.equals(bArr3, ITrustedWebActivityCallback_Parcel)) {
                                    byteOrderedDataOutputStream2.write(47);
                                    byteOrderedDataOutputStream2.FlutterError(i);
                                }
                                ExifInterfaceUtils.ColorUtilsCompanion(byteOrderedDataInputStream, byteOrderedDataOutputStream2, i8);
                                ColorUtilsCompanion(byteOrderedDataOutputStream2);
                            }
                        }
                    }
                    ExifInterfaceUtils.IsEnabledMessage(byteOrderedDataInputStream, byteOrderedDataOutputStream2);
                    int size = byteArrayOutputStream.size();
                    byte[] bArr11 = INotificationSideChannel;
                    byteOrderedDataOutputStream.FlutterError(size + bArr11.length);
                    byteOrderedDataOutputStream.write(bArr11);
                    byteArrayOutputStream.writeTo(byteOrderedDataOutputStream);
                    ExifInterfaceUtils.ColorUtils(byteArrayOutputStream);
                } catch (Exception e) {
                    e = e;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    throw new IOException("Failed to save WebP file", e);
                } catch (Throwable th) {
                    th = th;
                    ExifInterfaceUtils.ColorUtils(byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = byteArrayOutputStream2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private static void ColorUtils(ByteOrderedDataInputStream byteOrderedDataInputStream, ByteOrderedDataOutputStream byteOrderedDataOutputStream, byte[] bArr, byte[] bArr2) throws IOException {
        while (true) {
            byte[] bArr3 = new byte[4];
            byteOrderedDataInputStream.readFully(bArr3);
            IsEnabledMessageCompanion(byteOrderedDataInputStream, byteOrderedDataOutputStream, bArr3);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    private static void IsEnabledMessageCompanion(ByteOrderedDataInputStream byteOrderedDataInputStream, ByteOrderedDataOutputStream byteOrderedDataOutputStream, byte[] bArr) throws IOException {
        int i = byteOrderedDataInputStream.readInt();
        byteOrderedDataOutputStream.write(bArr);
        byteOrderedDataOutputStream.FlutterError(i);
        if (i % 2 == 1) {
            i++;
        }
        ExifInterfaceUtils.ColorUtilsCompanion(byteOrderedDataInputStream, byteOrderedDataOutputStream, i);
    }

    private void FlutterError() {
        String strFlutterError = FlutterError("DateTimeOriginal");
        if (strFlutterError != null && FlutterError("DateTime") == null) {
            this.AudioAttributesImplApi26Parcelizer[0].put("DateTime", ExifAttribute.ColorUtilsCompanion(strFlutterError));
        }
        if (FlutterError("ImageWidth") == null) {
            this.AudioAttributesImplApi26Parcelizer[0].put("ImageWidth", ExifAttribute.IsEnabledMessage(0L, this.AudioAttributesImplApi21Parcelizer));
        }
        if (FlutterError("ImageLength") == null) {
            this.AudioAttributesImplApi26Parcelizer[0].put("ImageLength", ExifAttribute.IsEnabledMessage(0L, this.AudioAttributesImplApi21Parcelizer));
        }
        if (FlutterError("Orientation") == null) {
            this.AudioAttributesImplApi26Parcelizer[0].put("Orientation", ExifAttribute.IsEnabledMessage(0L, this.AudioAttributesImplApi21Parcelizer));
        }
        if (FlutterError("LightSource") == null) {
            this.AudioAttributesImplApi26Parcelizer[1].put("LightSource", ExifAttribute.IsEnabledMessage(0L, this.AudioAttributesImplApi21Parcelizer));
        }
    }

    private static ByteOrder ColorUtils(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
        short s = byteOrderedDataInputStream.readShort();
        if (s == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        StringBuilder sb = new StringBuilder("Invalid byte order: ");
        sb.append(Integer.toHexString(s));
        throw new IOException(sb.toString());
    }

    private void IsEnabledMessageCompanion(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
        ByteOrder byteOrderColorUtils = ColorUtils(byteOrderedDataInputStream);
        this.AudioAttributesImplApi21Parcelizer = byteOrderColorUtils;
        byteOrderedDataInputStream.IsEnabledMessageCompanion = byteOrderColorUtils;
        int unsignedShort = byteOrderedDataInputStream.readUnsignedShort();
        int i = this.MediaBrowserCompatApi21Impl;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            StringBuilder sb = new StringBuilder("Invalid start code: ");
            sb.append(Integer.toHexString(unsignedShort));
            throw new IOException(sb.toString());
        }
        int i2 = byteOrderedDataInputStream.readInt();
        if (i2 < 8) {
            StringBuilder sb2 = new StringBuilder("Invalid first Ifd offset: ");
            sb2.append(i2);
            throw new IOException(sb2.toString());
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            byteOrderedDataInputStream.FlutterError(i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtils(androidx.exifinterface.media.ExifInterface.SeekableByteOrderedDataInputStream r25, int r26) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.ColorUtils(androidx.exifinterface.media.ExifInterface$SeekableByteOrderedDataInputStream, int):void");
    }

    private void FlutterError(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream, int i) throws Throwable {
        ExifAttribute exifAttribute = this.AudioAttributesImplApi26Parcelizer[i].get("ImageLength");
        ExifAttribute exifAttribute2 = this.AudioAttributesImplApi26Parcelizer[i].get("ImageWidth");
        if (exifAttribute == null || exifAttribute2 == null) {
            ExifAttribute exifAttribute3 = this.AudioAttributesImplApi26Parcelizer[i].get("JPEGInterchangeFormat");
            ExifAttribute exifAttribute4 = this.AudioAttributesImplApi26Parcelizer[i].get("JPEGInterchangeFormatLength");
            if (exifAttribute3 == null || exifAttribute4 == null) {
                return;
            }
            int iIsEnabledMessageCompanion = exifAttribute3.IsEnabledMessageCompanion(this.AudioAttributesImplApi21Parcelizer);
            int iIsEnabledMessageCompanion2 = exifAttribute3.IsEnabledMessageCompanion(this.AudioAttributesImplApi21Parcelizer);
            seekableByteOrderedDataInputStream.IsEnabledMessage(iIsEnabledMessageCompanion);
            byte[] bArr = new byte[iIsEnabledMessageCompanion2];
            seekableByteOrderedDataInputStream.readFully(bArr);
            IsEnabledMessage(new ByteOrderedDataInputStream(bArr), iIsEnabledMessageCompanion, i);
        }
    }

    private void Messages_gKt(ByteOrderedDataInputStream byteOrderedDataInputStream) throws Throwable {
        HashMap<String, ExifAttribute> map = this.AudioAttributesImplApi26Parcelizer[4];
        ExifAttribute exifAttribute = map.get("Compression");
        if (exifAttribute != null) {
            int iIsEnabledMessageCompanion = exifAttribute.IsEnabledMessageCompanion(this.AudioAttributesImplApi21Parcelizer);
            this.MediaBrowserCompatMediaBrowserImplApi211 = iIsEnabledMessageCompanion;
            if (iIsEnabledMessageCompanion != 1) {
                if (iIsEnabledMessageCompanion == 6) {
                    ColorUtilsCompanion(byteOrderedDataInputStream, map);
                    return;
                } else if (iIsEnabledMessageCompanion != 7) {
                    return;
                }
            }
            if (FlutterError(map)) {
                IsEnabledMessageCompanion(byteOrderedDataInputStream, map);
                return;
            }
            return;
        }
        this.MediaBrowserCompatMediaBrowserImplApi211 = 6;
        ColorUtilsCompanion(byteOrderedDataInputStream, map);
    }

    private void ColorUtilsCompanion(ByteOrderedDataInputStream byteOrderedDataInputStream, HashMap map) throws Throwable {
        ExifAttribute exifAttribute = (ExifAttribute) map.get("JPEGInterchangeFormat");
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get("JPEGInterchangeFormatLength");
        if (exifAttribute == null || exifAttribute2 == null) {
            return;
        }
        int iIsEnabledMessageCompanion = exifAttribute.IsEnabledMessageCompanion(this.AudioAttributesImplApi21Parcelizer);
        int iIsEnabledMessageCompanion2 = exifAttribute2.IsEnabledMessageCompanion(this.AudioAttributesImplApi21Parcelizer);
        if (this.MediaBrowserCompatApi21Impl == 7) {
            iIsEnabledMessageCompanion += this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
        }
        if (iIsEnabledMessageCompanion <= 0 || iIsEnabledMessageCompanion2 <= 0) {
            return;
        }
        this.IconCompatParcelizer = true;
        if (this.write == null && this.INotificationSideChannelStubProxy == null && this.MediaBrowserCompatCustomActionResultReceiver == null) {
            byte[] bArr = new byte[iIsEnabledMessageCompanion2];
            byteOrderedDataInputStream.FlutterError(iIsEnabledMessageCompanion);
            byteOrderedDataInputStream.readFully(bArr);
            this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal = bArr;
        }
        this.MediaBrowserCompatItemReceiver = iIsEnabledMessageCompanion;
        this.MediaBrowserCompatMediaBrowserImpl = iIsEnabledMessageCompanion2;
    }

    private void IsEnabledMessageCompanion(ByteOrderedDataInputStream byteOrderedDataInputStream, HashMap map) throws IOException {
        ExifAttribute exifAttribute = (ExifAttribute) map.get("StripOffsets");
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get("StripByteCounts");
        if (exifAttribute == null || exifAttribute2 == null) {
            return;
        }
        long[] jArrIsEnabledMessageCompanion = ExifInterfaceUtils.IsEnabledMessageCompanion(exifAttribute.ColorUtils(this.AudioAttributesImplApi21Parcelizer));
        long[] jArrIsEnabledMessageCompanion2 = ExifInterfaceUtils.IsEnabledMessageCompanion(exifAttribute2.ColorUtils(this.AudioAttributesImplApi21Parcelizer));
        if (jArrIsEnabledMessageCompanion == null || jArrIsEnabledMessageCompanion.length == 0 || jArrIsEnabledMessageCompanion2 == null || jArrIsEnabledMessageCompanion2.length == 0 || jArrIsEnabledMessageCompanion.length != jArrIsEnabledMessageCompanion2.length) {
            return;
        }
        long j = 0;
        for (long j2 : jArrIsEnabledMessageCompanion2) {
            j += j2;
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        this.RemoteActionCompatParcelizer = true;
        this.MediaBrowserCompatCallbackHandler = true;
        this.IconCompatParcelizer = true;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < jArrIsEnabledMessageCompanion.length; i4++) {
            int i5 = (int) jArrIsEnabledMessageCompanion[i4];
            int i6 = (int) jArrIsEnabledMessageCompanion2[i4];
            if (i4 < jArrIsEnabledMessageCompanion.length - 1 && i5 + i6 != jArrIsEnabledMessageCompanion[i4 + 1]) {
                this.RemoteActionCompatParcelizer = false;
            }
            int i7 = i5 - i2;
            if (i7 < 0) {
                return;
            }
            try {
                byteOrderedDataInputStream.FlutterError(i7);
                byte[] bArr2 = new byte[i6];
                byteOrderedDataInputStream.readFully(bArr2);
                i2 = i2 + i7 + i6;
                System.arraycopy(bArr2, 0, bArr, i3, i6);
                i3 += i6;
            } catch (EOFException unused) {
                return;
            }
        }
        this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal = bArr;
        if (this.RemoteActionCompatParcelizer) {
            this.MediaBrowserCompatItemReceiver = (int) jArrIsEnabledMessageCompanion[0];
            this.MediaBrowserCompatMediaBrowserImpl = i;
        }
    }

    private boolean FlutterError(HashMap map) throws Throwable {
        ExifAttribute exifAttribute;
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get("BitsPerSample");
        if (exifAttribute2 == null) {
            return false;
        }
        int[] iArr = (int[]) exifAttribute2.ColorUtils(this.AudioAttributesImplApi21Parcelizer);
        int[] iArr2 = IsEnabledMessage;
        if (Arrays.equals(iArr2, iArr)) {
            return true;
        }
        if (this.MediaBrowserCompatApi21Impl != 3 || (exifAttribute = (ExifAttribute) map.get("PhotometricInterpretation")) == null) {
            return false;
        }
        int iIsEnabledMessageCompanion = exifAttribute.IsEnabledMessageCompanion(this.AudioAttributesImplApi21Parcelizer);
        return (iIsEnabledMessageCompanion == 1 && Arrays.equals(iArr, FlutterError)) || (iIsEnabledMessageCompanion == 6 && Arrays.equals(iArr, iArr2));
    }

    private boolean IsEnabledMessageCompanion(HashMap map) throws IOException {
        ExifAttribute exifAttribute = (ExifAttribute) map.get("ImageLength");
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get("ImageWidth");
        if (exifAttribute == null || exifAttribute2 == null) {
            return false;
        }
        return exifAttribute.IsEnabledMessageCompanion(this.AudioAttributesImplApi21Parcelizer) <= 512 && exifAttribute2.IsEnabledMessageCompanion(this.AudioAttributesImplApi21Parcelizer) <= 512;
    }

    private void IsEnabledMessageCompanion() throws Throwable {
        IsEnabledMessage(0, 5);
        IsEnabledMessage(0, 4);
        IsEnabledMessage(5, 4);
        ExifAttribute exifAttribute = this.AudioAttributesImplApi26Parcelizer[1].get("PixelXDimension");
        ExifAttribute exifAttribute2 = this.AudioAttributesImplApi26Parcelizer[1].get("PixelYDimension");
        if (exifAttribute != null && exifAttribute2 != null) {
            this.AudioAttributesImplApi26Parcelizer[0].put("ImageWidth", exifAttribute);
            this.AudioAttributesImplApi26Parcelizer[0].put("ImageLength", exifAttribute2);
        }
        if (this.AudioAttributesImplApi26Parcelizer[4].isEmpty() && IsEnabledMessageCompanion(this.AudioAttributesImplApi26Parcelizer[5])) {
            HashMap<String, ExifAttribute>[] mapArr = this.AudioAttributesImplApi26Parcelizer;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        IsEnabledMessageCompanion(this.AudioAttributesImplApi26Parcelizer[4]);
        IsEnabledMessageCompanion(0, "ThumbnailOrientation", "Orientation");
        IsEnabledMessageCompanion(0, "ThumbnailImageLength", "ImageLength");
        IsEnabledMessageCompanion(0, "ThumbnailImageWidth", "ImageWidth");
        IsEnabledMessageCompanion(5, "ThumbnailOrientation", "Orientation");
        IsEnabledMessageCompanion(5, "ThumbnailImageLength", "ImageLength");
        IsEnabledMessageCompanion(5, "ThumbnailImageWidth", "ImageWidth");
        IsEnabledMessageCompanion(4, "Orientation", "ThumbnailOrientation");
        IsEnabledMessageCompanion(4, "ImageLength", "ThumbnailImageLength");
        IsEnabledMessageCompanion(4, "ImageWidth", "ThumbnailImageWidth");
    }

    private void ColorUtilsCompanion(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream, int i) throws Throwable {
        ExifAttribute exifAttributeIsEnabledMessageCompanion;
        ExifAttribute exifAttributeIsEnabledMessageCompanion2;
        ExifAttribute exifAttribute = this.AudioAttributesImplApi26Parcelizer[i].get("DefaultCropSize");
        ExifAttribute exifAttribute2 = this.AudioAttributesImplApi26Parcelizer[i].get("SensorTopBorder");
        ExifAttribute exifAttribute3 = this.AudioAttributesImplApi26Parcelizer[i].get("SensorLeftBorder");
        ExifAttribute exifAttribute4 = this.AudioAttributesImplApi26Parcelizer[i].get("SensorBottomBorder");
        ExifAttribute exifAttribute5 = this.AudioAttributesImplApi26Parcelizer[i].get("SensorRightBorder");
        if (exifAttribute != null) {
            if (exifAttribute.IsEnabledMessageCompanion == 5) {
                Rational[] rationalArr = (Rational[]) exifAttribute.ColorUtils(this.AudioAttributesImplApi21Parcelizer);
                if (rationalArr == null || rationalArr.length != 2) {
                    Arrays.toString(rationalArr);
                    return;
                } else {
                    exifAttributeIsEnabledMessageCompanion = ExifAttribute.ColorUtilsCompanion(rationalArr[0], this.AudioAttributesImplApi21Parcelizer);
                    exifAttributeIsEnabledMessageCompanion2 = ExifAttribute.ColorUtilsCompanion(rationalArr[1], this.AudioAttributesImplApi21Parcelizer);
                }
            } else {
                int[] iArr = (int[]) exifAttribute.ColorUtils(this.AudioAttributesImplApi21Parcelizer);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    exifAttributeIsEnabledMessageCompanion = ExifAttribute.IsEnabledMessageCompanion(iArr[0], this.AudioAttributesImplApi21Parcelizer);
                    exifAttributeIsEnabledMessageCompanion2 = ExifAttribute.IsEnabledMessageCompanion(iArr[1], this.AudioAttributesImplApi21Parcelizer);
                }
            }
            this.AudioAttributesImplApi26Parcelizer[i].put("ImageWidth", exifAttributeIsEnabledMessageCompanion);
            this.AudioAttributesImplApi26Parcelizer[i].put("ImageLength", exifAttributeIsEnabledMessageCompanion2);
            return;
        }
        if (exifAttribute2 != null && exifAttribute3 != null && exifAttribute4 != null && exifAttribute5 != null) {
            int iIsEnabledMessageCompanion = exifAttribute2.IsEnabledMessageCompanion(this.AudioAttributesImplApi21Parcelizer);
            int iIsEnabledMessageCompanion2 = exifAttribute4.IsEnabledMessageCompanion(this.AudioAttributesImplApi21Parcelizer);
            int iIsEnabledMessageCompanion3 = exifAttribute5.IsEnabledMessageCompanion(this.AudioAttributesImplApi21Parcelizer);
            int iIsEnabledMessageCompanion4 = exifAttribute3.IsEnabledMessageCompanion(this.AudioAttributesImplApi21Parcelizer);
            if (iIsEnabledMessageCompanion2 <= iIsEnabledMessageCompanion || iIsEnabledMessageCompanion3 <= iIsEnabledMessageCompanion4) {
                return;
            }
            ExifAttribute exifAttributeIsEnabledMessageCompanion3 = ExifAttribute.IsEnabledMessageCompanion(iIsEnabledMessageCompanion2 - iIsEnabledMessageCompanion, this.AudioAttributesImplApi21Parcelizer);
            ExifAttribute exifAttributeIsEnabledMessageCompanion4 = ExifAttribute.IsEnabledMessageCompanion(iIsEnabledMessageCompanion3 - iIsEnabledMessageCompanion4, this.AudioAttributesImplApi21Parcelizer);
            this.AudioAttributesImplApi26Parcelizer[i].put("ImageLength", exifAttributeIsEnabledMessageCompanion3);
            this.AudioAttributesImplApi26Parcelizer[i].put("ImageWidth", exifAttributeIsEnabledMessageCompanion4);
            return;
        }
        FlutterError(seekableByteOrderedDataInputStream, i);
    }

    private int ColorUtilsCompanion(ByteOrderedDataOutputStream byteOrderedDataOutputStream) throws IOException {
        ExifTag[][] exifTagArr = ToggleMessageCompanion;
        int[] iArr = new int[exifTagArr.length];
        int[] iArr2 = new int[exifTagArr.length];
        for (ExifTag exifTag : WakelockPlusApiCompanionExternalSyntheticLambda1) {
            String str = exifTag.ColorUtilsCompanion;
            for (int i = 0; i < ToggleMessageCompanion.length; i++) {
                this.AudioAttributesImplApi26Parcelizer[i].remove(str);
            }
        }
        if (this.IconCompatParcelizer) {
            if (this.MediaBrowserCompatCallbackHandler) {
                for (int i2 = 0; i2 < ToggleMessageCompanion.length; i2++) {
                    this.AudioAttributesImplApi26Parcelizer[i2].remove("StripOffsets");
                }
                for (int i3 = 0; i3 < ToggleMessageCompanion.length; i3++) {
                    this.AudioAttributesImplApi26Parcelizer[i3].remove("StripByteCounts");
                }
            } else {
                for (int i4 = 0; i4 < ToggleMessageCompanion.length; i4++) {
                    this.AudioAttributesImplApi26Parcelizer[i4].remove("JPEGInterchangeFormat");
                }
                for (int i5 = 0; i5 < ToggleMessageCompanion.length; i5++) {
                    this.AudioAttributesImplApi26Parcelizer[i5].remove("JPEGInterchangeFormatLength");
                }
            }
        }
        for (int i6 = 0; i6 < ToggleMessageCompanion.length; i6++) {
            for (Object obj : this.AudioAttributesImplApi26Parcelizer[i6].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    this.AudioAttributesImplApi26Parcelizer[i6].remove(entry.getKey());
                }
            }
        }
        if (!this.AudioAttributesImplApi26Parcelizer[1].isEmpty()) {
            this.AudioAttributesImplApi26Parcelizer[0].put(WakelockPlusApiCompanionExternalSyntheticLambda1[1].ColorUtilsCompanion, ExifAttribute.IsEnabledMessage(0L, this.AudioAttributesImplApi21Parcelizer));
        }
        int i7 = 2;
        if (!this.AudioAttributesImplApi26Parcelizer[2].isEmpty()) {
            this.AudioAttributesImplApi26Parcelizer[0].put(WakelockPlusApiCompanionExternalSyntheticLambda1[2].ColorUtilsCompanion, ExifAttribute.IsEnabledMessage(0L, this.AudioAttributesImplApi21Parcelizer));
        }
        if (!this.AudioAttributesImplApi26Parcelizer[3].isEmpty()) {
            this.AudioAttributesImplApi26Parcelizer[1].put(WakelockPlusApiCompanionExternalSyntheticLambda1[3].ColorUtilsCompanion, ExifAttribute.IsEnabledMessage(0L, this.AudioAttributesImplApi21Parcelizer));
        }
        if (this.IconCompatParcelizer) {
            if (this.MediaBrowserCompatCallbackHandler) {
                this.AudioAttributesImplApi26Parcelizer[4].put("StripOffsets", ExifAttribute.IsEnabledMessageCompanion(0, this.AudioAttributesImplApi21Parcelizer));
                this.AudioAttributesImplApi26Parcelizer[4].put("StripByteCounts", ExifAttribute.IsEnabledMessageCompanion(this.MediaBrowserCompatMediaBrowserImpl, this.AudioAttributesImplApi21Parcelizer));
            } else {
                this.AudioAttributesImplApi26Parcelizer[4].put("JPEGInterchangeFormat", ExifAttribute.IsEnabledMessage(0L, this.AudioAttributesImplApi21Parcelizer));
                this.AudioAttributesImplApi26Parcelizer[4].put("JPEGInterchangeFormatLength", ExifAttribute.IsEnabledMessage(this.MediaBrowserCompatMediaBrowserImpl, this.AudioAttributesImplApi21Parcelizer));
            }
        }
        for (int i8 = 0; i8 < ToggleMessageCompanion.length; i8++) {
            Iterator<Map.Entry<String, ExifAttribute>> it = this.AudioAttributesImplApi26Parcelizer[i8].entrySet().iterator();
            int i9 = 0;
            while (it.hasNext()) {
                ExifAttribute value = it.next().getValue();
                int i10 = WakelockPlusApi[value.IsEnabledMessageCompanion] * value.ColorUtils;
                if (i10 > 4) {
                    i9 += i10;
                }
            }
            iArr2[i8] = iArr2[i8] + i9;
        }
        int size = 8;
        for (int i11 = 0; i11 < ToggleMessageCompanion.length; i11++) {
            if (!this.AudioAttributesImplApi26Parcelizer[i11].isEmpty()) {
                iArr[i11] = size;
                size += (this.AudioAttributesImplApi26Parcelizer[i11].size() * 12) + 6 + iArr2[i11];
            }
        }
        if (this.IconCompatParcelizer) {
            if (this.MediaBrowserCompatCallbackHandler) {
                this.AudioAttributesImplApi26Parcelizer[4].put("StripOffsets", ExifAttribute.IsEnabledMessageCompanion(size, this.AudioAttributesImplApi21Parcelizer));
            } else {
                this.AudioAttributesImplApi26Parcelizer[4].put("JPEGInterchangeFormat", ExifAttribute.IsEnabledMessage(size, this.AudioAttributesImplApi21Parcelizer));
            }
            this.MediaBrowserCompatItemReceiver = size;
            size += this.MediaBrowserCompatMediaBrowserImpl;
        }
        if (this.MediaBrowserCompatApi21Impl == 4) {
            size += 8;
        }
        if (WakelockPlusApiCompanioncodec2) {
            for (int i12 = 0; i12 < ToggleMessageCompanion.length; i12++) {
                Integer.valueOf(i12);
                Integer.valueOf(iArr[i12]);
                Integer.valueOf(this.AudioAttributesImplApi26Parcelizer[i12].size());
                Integer.valueOf(iArr2[i12]);
                Integer.valueOf(size);
            }
        }
        if (!this.AudioAttributesImplApi26Parcelizer[1].isEmpty()) {
            this.AudioAttributesImplApi26Parcelizer[0].put(WakelockPlusApiCompanionExternalSyntheticLambda1[1].ColorUtilsCompanion, ExifAttribute.IsEnabledMessage(iArr[1], this.AudioAttributesImplApi21Parcelizer));
        }
        if (!this.AudioAttributesImplApi26Parcelizer[2].isEmpty()) {
            this.AudioAttributesImplApi26Parcelizer[0].put(WakelockPlusApiCompanionExternalSyntheticLambda1[2].ColorUtilsCompanion, ExifAttribute.IsEnabledMessage(iArr[2], this.AudioAttributesImplApi21Parcelizer));
        }
        if (!this.AudioAttributesImplApi26Parcelizer[3].isEmpty()) {
            this.AudioAttributesImplApi26Parcelizer[1].put(WakelockPlusApiCompanionExternalSyntheticLambda1[3].ColorUtilsCompanion, ExifAttribute.IsEnabledMessage(iArr[3], this.AudioAttributesImplApi21Parcelizer));
        }
        int i13 = this.MediaBrowserCompatApi21Impl;
        if (i13 == 4) {
            if (size > 65535) {
                StringBuilder sb = new StringBuilder("Size of exif data (");
                sb.append(size);
                sb.append(" bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)");
                throw new IllegalStateException(sb.toString());
            }
            if (size > 65535) {
                throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
            }
            byteOrderedDataOutputStream.ColorUtilsCompanion((short) size);
            byteOrderedDataOutputStream.write(ToggleMessage);
        } else if (i13 == 13) {
            byteOrderedDataOutputStream.FlutterError(size);
            byteOrderedDataOutputStream.write(IPostMessageServiceDefault);
        } else if (i13 == 14) {
            byteOrderedDataOutputStream.write(ITrustedWebActivityServiceDefault);
            byteOrderedDataOutputStream.FlutterError(size);
        }
        byteOrderedDataOutputStream.ColorUtilsCompanion(this.AudioAttributesImplApi21Parcelizer == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        byteOrderedDataOutputStream.ColorUtilsCompanion = this.AudioAttributesImplApi21Parcelizer;
        byteOrderedDataOutputStream.ColorUtilsCompanion((short) 42);
        byteOrderedDataOutputStream.FlutterError(8);
        int i14 = 0;
        while (i14 < ToggleMessageCompanion.length) {
            if (!this.AudioAttributesImplApi26Parcelizer[i14].isEmpty()) {
                int size2 = this.AudioAttributesImplApi26Parcelizer[i14].size();
                if (size2 > 65535) {
                    throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
                }
                byteOrderedDataOutputStream.ColorUtilsCompanion((short) size2);
                int size3 = iArr[i14] + i7 + (this.AudioAttributesImplApi26Parcelizer[i14].size() * 12) + 4;
                for (Map.Entry<String, ExifAttribute> entry2 : this.AudioAttributesImplApi26Parcelizer[i14].entrySet()) {
                    int i15 = INotificationSideChannelStub[i14].get(entry2.getKey()).FlutterError;
                    ExifAttribute value2 = entry2.getValue();
                    int i16 = WakelockPlusApi[value2.IsEnabledMessageCompanion] * value2.ColorUtils;
                    if (i15 > 65535) {
                        throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
                    }
                    byteOrderedDataOutputStream.ColorUtilsCompanion((short) i15);
                    int i17 = value2.IsEnabledMessageCompanion;
                    if (i17 > 65535) {
                        throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
                    }
                    byteOrderedDataOutputStream.ColorUtilsCompanion((short) i17);
                    byteOrderedDataOutputStream.FlutterError(value2.ColorUtils);
                    if (i16 <= 4) {
                        byteOrderedDataOutputStream.write(value2.ColorUtilsCompanion);
                        if (i16 < 4) {
                            while (i16 < 4) {
                                byteOrderedDataOutputStream.IsEnabledMessageCompanion.write(0);
                                i16++;
                            }
                        }
                    } else {
                        long j = size3;
                        if (j > KeyboardMap.kValueMask) {
                            throw new IllegalArgumentException("val is larger than the maximum value of a 32-bit unsigned integer");
                        }
                        byteOrderedDataOutputStream.FlutterError((int) j);
                        size3 += i16;
                    }
                }
                if (i14 == 0 && !this.AudioAttributesImplApi26Parcelizer[4].isEmpty()) {
                    long j2 = iArr[4];
                    if (j2 > KeyboardMap.kValueMask) {
                        throw new IllegalArgumentException("val is larger than the maximum value of a 32-bit unsigned integer");
                    }
                    byteOrderedDataOutputStream.FlutterError((int) j2);
                } else {
                    byteOrderedDataOutputStream.FlutterError(0);
                }
                Iterator<Map.Entry<String, ExifAttribute>> it2 = this.AudioAttributesImplApi26Parcelizer[i14].entrySet().iterator();
                while (it2.hasNext()) {
                    ExifAttribute value3 = it2.next().getValue();
                    if (value3.ColorUtilsCompanion.length > 4) {
                        byteOrderedDataOutputStream.write(value3.ColorUtilsCompanion, 0, value3.ColorUtilsCompanion.length);
                    }
                }
            }
            i14++;
            i7 = 2;
        }
        if (this.IconCompatParcelizer) {
            byteOrderedDataOutputStream.write(Messages_gKt());
        }
        if (this.MediaBrowserCompatApi21Impl == 14 && size % 2 == 1) {
            byteOrderedDataOutputStream.IsEnabledMessageCompanion.write(0);
        }
        byteOrderedDataOutputStream.ColorUtilsCompanion = ByteOrder.BIG_ENDIAN;
        return size;
    }

    private static Pair<Integer, Integer> IsEnabledMessage(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair<Integer, Integer> pairIsEnabledMessage = IsEnabledMessage(strArrSplit[0]);
            if (((Integer) pairIsEnabledMessage.first).intValue() == 2) {
                return pairIsEnabledMessage;
            }
            for (int i = 1; i < strArrSplit.length; i++) {
                Pair<Integer, Integer> pairIsEnabledMessage2 = IsEnabledMessage(strArrSplit[i]);
                int iIntValue = (((Integer) pairIsEnabledMessage2.first).equals(pairIsEnabledMessage.first) || ((Integer) pairIsEnabledMessage2.second).equals(pairIsEnabledMessage.first)) ? ((Integer) pairIsEnabledMessage.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairIsEnabledMessage.second).intValue() == -1 || !(((Integer) pairIsEnabledMessage2.first).equals(pairIsEnabledMessage.second) || ((Integer) pairIsEnabledMessage2.second).equals(pairIsEnabledMessage.second))) ? -1 : ((Integer) pairIsEnabledMessage.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairIsEnabledMessage = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairIsEnabledMessage = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairIsEnabledMessage;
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
                Long lValueOf = Long.valueOf(Long.parseLong(str));
                if (lValueOf.longValue() >= 0 && lValueOf.longValue() <= 65535) {
                    return new Pair<>(3, 4);
                }
                if (lValueOf.longValue() < 0) {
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

    static class SeekableByteOrderedDataInputStream extends ByteOrderedDataInputStream {
        SeekableByteOrderedDataInputStream(byte[] bArr) throws IOException {
            super(bArr);
            this.FlutterError.mark(Integer.MAX_VALUE);
        }

        SeekableByteOrderedDataInputStream(InputStream inputStream) throws IOException {
            super(inputStream);
            if (!inputStream.markSupported()) {
                throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            }
            this.FlutterError.mark(Integer.MAX_VALUE);
        }

        public final void IsEnabledMessage(long j) throws IOException {
            if (this.ColorUtils > j) {
                this.ColorUtils = 0;
                this.FlutterError.reset();
            } else {
                j -= (long) this.ColorUtils;
            }
            FlutterError((int) j);
        }
    }

    static class ByteOrderedDataInputStream extends InputStream implements DataInput {
        protected int ColorUtils;
        int ColorUtilsCompanion;
        protected final DataInputStream FlutterError;
        private byte[] IsEnabledMessage;
        ByteOrder IsEnabledMessageCompanion;

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            return null;
        }

        ByteOrderedDataInputStream(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
            this.ColorUtilsCompanion = bArr.length;
        }

        ByteOrderedDataInputStream(InputStream inputStream) throws IOException {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        ByteOrderedDataInputStream(InputStream inputStream, ByteOrder byteOrder) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.FlutterError = dataInputStream;
            dataInputStream.mark(0);
            this.ColorUtils = 0;
            this.IsEnabledMessageCompanion = byteOrder;
            this.ColorUtilsCompanion = inputStream instanceof ByteOrderedDataInputStream ? ((ByteOrderedDataInputStream) inputStream).ColorUtilsCompanion : -1;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.FlutterError.available();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.ColorUtils++;
            return this.FlutterError.read();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.FlutterError.read(bArr, i, i2);
            this.ColorUtils += i3;
            return i3;
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.ColorUtils++;
            return this.FlutterError.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.ColorUtils++;
            return this.FlutterError.readBoolean();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.ColorUtils += 2;
            return this.FlutterError.readChar();
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.ColorUtils += 2;
            return this.FlutterError.readUTF();
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i, int i2) throws IOException {
            this.ColorUtils += i2;
            this.FlutterError.readFully(bArr, i, i2);
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.ColorUtils += bArr.length;
            this.FlutterError.readFully(bArr);
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.ColorUtils++;
            int i = this.FlutterError.read();
            if (i >= 0) {
                return (byte) i;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.ColorUtils += 2;
            int i = this.FlutterError.read();
            int i2 = this.FlutterError.read();
            if ((i | i2) < 0) {
                throw new EOFException();
            }
            if (this.IsEnabledMessageCompanion == ByteOrder.LITTLE_ENDIAN) {
                return (short) ((i2 << 8) + i);
            }
            if (this.IsEnabledMessageCompanion == ByteOrder.BIG_ENDIAN) {
                return (short) ((i << 8) + i2);
            }
            StringBuilder sb = new StringBuilder("Invalid byte order: ");
            sb.append(this.IsEnabledMessageCompanion);
            throw new IOException(sb.toString());
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.ColorUtils += 4;
            int i = this.FlutterError.read();
            int i2 = this.FlutterError.read();
            int i3 = this.FlutterError.read();
            int i4 = this.FlutterError.read();
            if ((i | i2 | i3 | i4) < 0) {
                throw new EOFException();
            }
            if (this.IsEnabledMessageCompanion == ByteOrder.LITTLE_ENDIAN) {
                return (i4 << 24) + (i3 << 16) + (i2 << 8) + i;
            }
            if (this.IsEnabledMessageCompanion == ByteOrder.BIG_ENDIAN) {
                return (i << 24) + (i2 << 16) + (i3 << 8) + i4;
            }
            StringBuilder sb = new StringBuilder("Invalid byte order: ");
            sb.append(this.IsEnabledMessageCompanion);
            throw new IOException(sb.toString());
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) throws IOException {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        public final void FlutterError(int i) throws IOException {
            int i2 = 0;
            while (i2 < i) {
                int i3 = i - i2;
                int iSkip = (int) this.FlutterError.skip(i3);
                if (iSkip <= 0) {
                    if (this.IsEnabledMessage == null) {
                        this.IsEnabledMessage = new byte[8192];
                    }
                    iSkip = this.FlutterError.read(this.IsEnabledMessage, 0, Math.min(8192, i3));
                    if (iSkip == -1) {
                        StringBuilder sb = new StringBuilder("Reached EOF while skipping ");
                        sb.append(i);
                        sb.append(" bytes.");
                        throw new EOFException(sb.toString());
                    }
                }
                i2 += iSkip;
            }
            this.ColorUtils += i2;
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.ColorUtils += 2;
            int i = this.FlutterError.read();
            int i2 = this.FlutterError.read();
            if ((i | i2) < 0) {
                throw new EOFException();
            }
            if (this.IsEnabledMessageCompanion == ByteOrder.LITTLE_ENDIAN) {
                return (i2 << 8) + i;
            }
            if (this.IsEnabledMessageCompanion == ByteOrder.BIG_ENDIAN) {
                return (i << 8) + i2;
            }
            StringBuilder sb = new StringBuilder("Invalid byte order: ");
            sb.append(this.IsEnabledMessageCompanion);
            throw new IOException(sb.toString());
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.ColorUtils += 8;
            int i = this.FlutterError.read();
            int i2 = this.FlutterError.read();
            int i3 = this.FlutterError.read();
            int i4 = this.FlutterError.read();
            int i5 = this.FlutterError.read();
            int i6 = this.FlutterError.read();
            int i7 = this.FlutterError.read();
            int i8 = this.FlutterError.read();
            if ((i | i2 | i3 | i4 | i5 | i6 | i7 | i8) < 0) {
                throw new EOFException();
            }
            if (this.IsEnabledMessageCompanion == ByteOrder.LITTLE_ENDIAN) {
                return (((long) i8) << 56) + (((long) i7) << 48) + (((long) i6) << 40) + (((long) i5) << 32) + (((long) i4) << 24) + (((long) i3) << 16) + (((long) i2) << 8) + ((long) i);
            }
            if (this.IsEnabledMessageCompanion == ByteOrder.BIG_ENDIAN) {
                return (((long) i) << 56) + (((long) i2) << 48) + (((long) i3) << 40) + (((long) i4) << 32) + (((long) i5) << 24) + (((long) i6) << 16) + (((long) i7) << 8) + ((long) i8);
            }
            StringBuilder sb = new StringBuilder("Invalid byte order: ");
            sb.append(this.IsEnabledMessageCompanion);
            throw new IOException(sb.toString());
        }

        @Override // java.io.DataInput
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.InputStream
        public void mark(int i) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        public final int IsEnabledMessage() {
            return this.ColorUtils;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class ByteOrderedDataOutputStream extends FilterOutputStream {
        ByteOrder ColorUtilsCompanion;
        final OutputStream IsEnabledMessageCompanion;

        public ByteOrderedDataOutputStream(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.IsEnabledMessageCompanion = outputStream;
            this.ColorUtilsCompanion = byteOrder;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.IsEnabledMessageCompanion.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.IsEnabledMessageCompanion.write(bArr, i, i2);
        }

        public final void ColorUtilsCompanion(short s) throws IOException {
            if (this.ColorUtilsCompanion == ByteOrder.LITTLE_ENDIAN) {
                this.IsEnabledMessageCompanion.write(s & 255);
                this.IsEnabledMessageCompanion.write((s >>> 8) & 255);
            } else if (this.ColorUtilsCompanion == ByteOrder.BIG_ENDIAN) {
                this.IsEnabledMessageCompanion.write((s >>> 8) & 255);
                this.IsEnabledMessageCompanion.write(s & 255);
            }
        }

        public final void FlutterError(int i) throws IOException {
            if (this.ColorUtilsCompanion == ByteOrder.LITTLE_ENDIAN) {
                this.IsEnabledMessageCompanion.write(i & 255);
                this.IsEnabledMessageCompanion.write((i >>> 8) & 255);
                this.IsEnabledMessageCompanion.write((i >>> 16) & 255);
                this.IsEnabledMessageCompanion.write((i >>> 24) & 255);
                return;
            }
            if (this.ColorUtilsCompanion == ByteOrder.BIG_ENDIAN) {
                this.IsEnabledMessageCompanion.write((i >>> 24) & 255);
                this.IsEnabledMessageCompanion.write((i >>> 16) & 255);
                this.IsEnabledMessageCompanion.write((i >>> 8) & 255);
                this.IsEnabledMessageCompanion.write(i & 255);
            }
        }
    }

    private void IsEnabledMessage(int i, int i2) throws Throwable {
        if (this.AudioAttributesImplApi26Parcelizer[i].isEmpty() || this.AudioAttributesImplApi26Parcelizer[i2].isEmpty()) {
            return;
        }
        ExifAttribute exifAttribute = this.AudioAttributesImplApi26Parcelizer[i].get("ImageLength");
        ExifAttribute exifAttribute2 = this.AudioAttributesImplApi26Parcelizer[i].get("ImageWidth");
        ExifAttribute exifAttribute3 = this.AudioAttributesImplApi26Parcelizer[i2].get("ImageLength");
        ExifAttribute exifAttribute4 = this.AudioAttributesImplApi26Parcelizer[i2].get("ImageWidth");
        if (exifAttribute == null || exifAttribute2 == null || exifAttribute3 == null || exifAttribute4 == null) {
            return;
        }
        int iIsEnabledMessageCompanion = exifAttribute.IsEnabledMessageCompanion(this.AudioAttributesImplApi21Parcelizer);
        int iIsEnabledMessageCompanion2 = exifAttribute2.IsEnabledMessageCompanion(this.AudioAttributesImplApi21Parcelizer);
        int iIsEnabledMessageCompanion3 = exifAttribute3.IsEnabledMessageCompanion(this.AudioAttributesImplApi21Parcelizer);
        int iIsEnabledMessageCompanion4 = exifAttribute4.IsEnabledMessageCompanion(this.AudioAttributesImplApi21Parcelizer);
        if (iIsEnabledMessageCompanion >= iIsEnabledMessageCompanion3 || iIsEnabledMessageCompanion2 >= iIsEnabledMessageCompanion4) {
            return;
        }
        HashMap<String, ExifAttribute>[] mapArr = this.AudioAttributesImplApi26Parcelizer;
        HashMap<String, ExifAttribute> map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    private void IsEnabledMessageCompanion(int i, String str, String str2) {
        if (this.AudioAttributesImplApi26Parcelizer[i].isEmpty() || this.AudioAttributesImplApi26Parcelizer[i].get(str) == null) {
            return;
        }
        HashMap<String, ExifAttribute> map = this.AudioAttributesImplApi26Parcelizer[i];
        map.put(str2, map.get(str));
        this.AudioAttributesImplApi26Parcelizer[i].remove(str);
    }
}
