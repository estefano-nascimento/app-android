package androidx.media3.extractor;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.agent.crash.StacktraceProcessorFactory;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import io.flutter.plugin.platform.PlatformPlugin;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class DtsUtil {
    private static final int[] ColorUtilsCompanion = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final int[] IsEnabledMessage = {-1, 8000, com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 32000, -1, -1, 11025, 22050, 44100, -1, -1, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 24000, com.appsamurai.storyly.exoplayer2.extractor.audio.OpusUtil.SAMPLE_RATE, -1, -1};
    private static final int[] IsEnabledMessageCompanion = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, PlatformPlugin.DEFAULT_SYSTEM_UI, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    private static final int[] FlutterError = {8000, com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 32000, 64000, StacktraceProcessorFactory.MAX_STACKTRACE_LENGTH, 22050, 44100, 88200, 176400, 352800, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 24000, com.appsamurai.storyly.exoplayer2.extractor.audio.OpusUtil.SAMPLE_RATE, 96000, com.appsamurai.storyly.exoplayer2.extractor.audio.DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 384000};
    private static final int[] ToggleMessage = {5, 8, 10, 12};
    private static final int[] WakelockPlusApiCompanion = {6, 9, 12, 15};
    private static final int[] ColorUtils = {2, 4, 6, 8};
    private static final int[] ToggleMessageCompanion = {9, 11, 13, 16};
    private static final int[] WakelockPlusApi = {5, 8, 10, 12};

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DtsAudioMimeType {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FrameType {
    }

    public static int FlutterError(int i) {
        if (i == 2147385345 || i == -25230976 || i == 536864768 || i == -14745368) {
            return 1;
        }
        if (i == 1683496997 || i == 622876772) {
            return 2;
        }
        if (i == 1078008818 || i == -233094848) {
            return 3;
        }
        return (i == 1908687592 || i == -398277519) ? 4 : 0;
    }

    public static final class DtsHeader {
        public final String ColorUtils;
        public final long ColorUtilsCompanion;
        public final int FlutterError;
        public final int IsEnabledMessage;
        public final int IsEnabledMessageCompanion;
        public final int ToggleMessageCompanion;

        /* synthetic */ DtsHeader(String str, int i, int i2, int i3, long j) {
            this(str, i, i2, i3, j, 0);
        }

        private DtsHeader(String str, int i, int i2, int i3, long j, int i4) {
            this.ColorUtils = str;
            this.FlutterError = i;
            this.ToggleMessageCompanion = i2;
            this.IsEnabledMessageCompanion = i3;
            this.ColorUtilsCompanion = j;
            this.IsEnabledMessage = 0;
        }
    }

    public static Format IsEnabledMessageCompanion(byte[] bArr, String str, String str2, int i) {
        ParsableBitArray parsableBitArrayToggleMessageCompanion = ToggleMessageCompanion(bArr);
        parsableBitArrayToggleMessageCompanion.ColorUtils(60);
        int i2 = ColorUtilsCompanion[parsableBitArrayToggleMessageCompanion.IsEnabledMessage(6)];
        int i3 = IsEnabledMessage[parsableBitArrayToggleMessageCompanion.IsEnabledMessage(4)];
        int iIsEnabledMessage = parsableBitArrayToggleMessageCompanion.IsEnabledMessage(5);
        int[] iArr = IsEnabledMessageCompanion;
        int i4 = iIsEnabledMessage >= iArr.length ? -1 : (iArr[iIsEnabledMessage] * 1000) / 2;
        parsableBitArrayToggleMessageCompanion.ColorUtils(10);
        int i5 = parsableBitArrayToggleMessageCompanion.IsEnabledMessage(2) > 0 ? 1 : 0;
        Format.Builder builder = new Format.Builder();
        builder.WakelockPlusApiCompanioncodec2 = str;
        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_DTS);
        builder.IsEnabledMessageCompanion = i4;
        builder.FlutterError = i2 + i5;
        builder.ICustomTabsServiceStubProxy = i3;
        builder.Messages_gKt = null;
        builder._BOUNDARY = str2;
        builder.ICustomTabsService_Parcel = i;
        return new Format(builder, (byte) 0);
    }

    public static int ColorUtilsCompanion(byte[] bArr) {
        int i;
        byte b;
        int i2;
        byte b2;
        byte b3 = bArr[0];
        if (b3 != -2) {
            if (b3 == -1) {
                i = (bArr[4] & 7) << 4;
                b2 = bArr[7];
            } else if (b3 == 31) {
                i = (bArr[5] & 7) << 4;
                b2 = bArr[6];
            } else {
                i = (bArr[4] & 1) << 6;
                b = bArr[5];
            }
            i2 = b2 & 60;
            return (((i2 >> 2) | i) + 1) * 32;
        }
        i = (bArr[5] & 1) << 6;
        b = bArr[4];
        i2 = b & 252;
        return (((i2 >> 2) | i) + 1) * 32;
    }

    public static int FlutterError(ByteBuffer byteBuffer) {
        int i;
        byte b;
        int i2;
        byte b2;
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int iPosition = byteBuffer.position();
        byte b3 = byteBuffer.get(iPosition);
        if (b3 != -2) {
            if (b3 == -1) {
                i = (byteBuffer.get(iPosition + 4) & 7) << 4;
                b2 = byteBuffer.get(iPosition + 7);
            } else if (b3 == 31) {
                i = (byteBuffer.get(iPosition + 5) & 7) << 4;
                b2 = byteBuffer.get(iPosition + 6);
            } else {
                i = (byteBuffer.get(iPosition + 4) & 1) << 6;
                b = byteBuffer.get(iPosition + 5);
            }
            i2 = b2 & 60;
            return (((i2 >> 2) | i) + 1) * 32;
        }
        i = (byteBuffer.get(iPosition + 5) & 1) << 6;
        b = byteBuffer.get(iPosition + 4);
        i2 = b & 252;
        return (((i2 >> 2) | i) + 1) * 32;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int IsEnabledMessage(byte[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            r2 = -2
            r3 = 1
            r4 = 6
            r5 = 7
            r6 = 4
            if (r1 == r2) goto L4a
            r2 = -1
            if (r1 == r2) goto L32
            r2 = 31
            if (r1 == r2) goto L21
            r1 = 5
            r1 = r7[r1]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r5]
            goto L58
        L21:
            r0 = r7[r4]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r5]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 8
            r7 = r7[r1]
            goto L42
        L32:
            r0 = r7[r5]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 9
            r7 = r7[r1]
        L42:
            r7 = r7 & 60
            int r7 = r7 >> 2
            r7 = r7 | r0
            int r7 = r7 + r3
            r0 = r3
            goto L5d
        L4a:
            r1 = r7[r6]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r5]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r4]
        L58:
            r7 = r7 & 240(0xf0, float:3.36E-43)
            int r7 = r7 >> r6
            r7 = r7 | r1
            int r7 = r7 + r3
        L5d:
            if (r0 == 0) goto L63
            int r7 = r7 * 16
            int r7 = r7 / 14
        L63:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.DtsUtil.IsEnabledMessage(byte[]):int");
    }

    public static DtsHeader ColorUtils(byte[] bArr) throws ParserException {
        int i;
        int i2;
        int iIsEnabledMessage;
        int i3;
        long jColorUtils;
        int i4;
        ParsableBitArray parsableBitArrayToggleMessageCompanion = ToggleMessageCompanion(bArr);
        parsableBitArrayToggleMessageCompanion.ColorUtils(40);
        int iIsEnabledMessage2 = parsableBitArrayToggleMessageCompanion.IsEnabledMessage(2);
        if (parsableBitArrayToggleMessageCompanion.ColorUtilsCompanion()) {
            i = 20;
            i2 = 12;
        } else {
            i = 16;
            i2 = 8;
        }
        parsableBitArrayToggleMessageCompanion.ColorUtils(i2);
        int iIsEnabledMessage3 = parsableBitArrayToggleMessageCompanion.IsEnabledMessage(i);
        boolean zColorUtilsCompanion = parsableBitArrayToggleMessageCompanion.ColorUtilsCompanion();
        int iIsEnabledMessage4 = -1;
        int i5 = 0;
        if (zColorUtilsCompanion) {
            iIsEnabledMessage = parsableBitArrayToggleMessageCompanion.IsEnabledMessage(2);
            int iIsEnabledMessage5 = parsableBitArrayToggleMessageCompanion.IsEnabledMessage(3);
            if (parsableBitArrayToggleMessageCompanion.ColorUtilsCompanion()) {
                parsableBitArrayToggleMessageCompanion.ColorUtils(36);
            }
            int iIsEnabledMessage6 = parsableBitArrayToggleMessageCompanion.IsEnabledMessage(3);
            int iIsEnabledMessage7 = parsableBitArrayToggleMessageCompanion.IsEnabledMessage(3);
            if (iIsEnabledMessage6 + 1 != 1 || iIsEnabledMessage7 + 1 != 1) {
                throw ParserException.IsEnabledMessageCompanion("Multiple audio presentations or assets not supported");
            }
            int i6 = iIsEnabledMessage2 + 1;
            int iIsEnabledMessage8 = parsableBitArrayToggleMessageCompanion.IsEnabledMessage(i6);
            for (int i7 = 0; i7 < i6; i7++) {
                if (((iIsEnabledMessage8 >> i7) & 1) == 1) {
                    parsableBitArrayToggleMessageCompanion.ColorUtils(8);
                }
            }
            if (parsableBitArrayToggleMessageCompanion.ColorUtilsCompanion()) {
                parsableBitArrayToggleMessageCompanion.ColorUtils(2);
                int iIsEnabledMessage9 = parsableBitArrayToggleMessageCompanion.IsEnabledMessage(2);
                int iIsEnabledMessage10 = parsableBitArrayToggleMessageCompanion.IsEnabledMessage(2);
                while (i5 < iIsEnabledMessage10 + 1) {
                    parsableBitArrayToggleMessageCompanion.ColorUtils((iIsEnabledMessage9 + 1) << 2);
                    i5++;
                }
            }
            i5 = (iIsEnabledMessage5 + 1) * 512;
        } else {
            iIsEnabledMessage = -1;
        }
        parsableBitArrayToggleMessageCompanion.ColorUtils(i);
        parsableBitArrayToggleMessageCompanion.ColorUtils(12);
        if (zColorUtilsCompanion) {
            if (parsableBitArrayToggleMessageCompanion.ColorUtilsCompanion()) {
                parsableBitArrayToggleMessageCompanion.ColorUtils(4);
            }
            if (parsableBitArrayToggleMessageCompanion.ColorUtilsCompanion()) {
                parsableBitArrayToggleMessageCompanion.ColorUtils(24);
            }
            if (parsableBitArrayToggleMessageCompanion.ColorUtilsCompanion()) {
                parsableBitArrayToggleMessageCompanion.IsEnabledMessageCompanion(parsableBitArrayToggleMessageCompanion.IsEnabledMessage(10) + 1);
            }
            parsableBitArrayToggleMessageCompanion.ColorUtils(5);
            i3 = FlutterError[parsableBitArrayToggleMessageCompanion.IsEnabledMessage(4)];
            iIsEnabledMessage4 = parsableBitArrayToggleMessageCompanion.IsEnabledMessage(8) + 1;
        } else {
            i3 = C.RATE_UNSET_INT;
        }
        int i8 = i3;
        int i9 = iIsEnabledMessage4;
        if (zColorUtilsCompanion) {
            if (iIsEnabledMessage == 0) {
                i4 = 32000;
            } else if (iIsEnabledMessage == 1) {
                i4 = 44100;
            } else {
                if (iIsEnabledMessage != 2) {
                    StringBuilder sb = new StringBuilder("Unsupported reference clock code in DTS HD header: ");
                    sb.append(iIsEnabledMessage);
                    throw ParserException.ColorUtils(sb.toString(), null);
                }
                i4 = com.appsamurai.storyly.exoplayer2.extractor.audio.OpusUtil.SAMPLE_RATE;
            }
            jColorUtils = Util.ColorUtils(i5, 1000000L, i4);
        } else {
            jColorUtils = C.TIME_UNSET;
        }
        return new DtsHeader(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_DTS_EXPRESS, i9, i8, iIsEnabledMessage3 + 1, jColorUtils);
    }

    public static int FlutterError(byte[] bArr) {
        ParsableBitArray parsableBitArrayToggleMessageCompanion = ToggleMessageCompanion(bArr);
        parsableBitArrayToggleMessageCompanion.ColorUtils(42);
        return parsableBitArrayToggleMessageCompanion.IsEnabledMessage(parsableBitArrayToggleMessageCompanion.ColorUtilsCompanion() ? 12 : 8) + 1;
    }

    public static DtsHeader IsEnabledMessage(byte[] bArr, AtomicInteger atomicInteger) throws ParserException {
        int iIsEnabledMessage;
        long jColorUtils;
        int i;
        int i2;
        ParsableBitArray parsableBitArrayToggleMessageCompanion = ToggleMessageCompanion(bArr);
        int i3 = parsableBitArrayToggleMessageCompanion.IsEnabledMessage(32) == 1078008818 ? 1 : 0;
        int iColorUtilsCompanion = ColorUtilsCompanion(parsableBitArrayToggleMessageCompanion, ToggleMessage);
        int i4 = iColorUtilsCompanion + 1;
        if (i3 == 0) {
            iIsEnabledMessage = C.RATE_UNSET_INT;
            jColorUtils = C.TIME_UNSET;
        } else {
            if (!parsableBitArrayToggleMessageCompanion.ColorUtilsCompanion()) {
                throw ParserException.IsEnabledMessageCompanion("Only supports full channel mask-based audio presentation");
            }
            int i5 = iColorUtilsCompanion - 1;
            if (((bArr[iColorUtilsCompanion] & 255) | ((bArr[i5] << 8) & 65535)) == Util.IsEnabledMessageCompanion(bArr, 0, i5, 65535)) {
                int iIsEnabledMessage2 = parsableBitArrayToggleMessageCompanion.IsEnabledMessage(2);
                if (iIsEnabledMessage2 == 0) {
                    i = 512;
                } else if (iIsEnabledMessage2 == 1) {
                    i = 480;
                } else {
                    if (iIsEnabledMessage2 != 2) {
                        StringBuilder sb = new StringBuilder("Unsupported base duration index in DTS UHD header: ");
                        sb.append(iIsEnabledMessage2);
                        throw ParserException.ColorUtils(sb.toString(), null);
                    }
                    i = 384;
                }
                int iIsEnabledMessage3 = parsableBitArrayToggleMessageCompanion.IsEnabledMessage(3);
                int iIsEnabledMessage4 = parsableBitArrayToggleMessageCompanion.IsEnabledMessage(2);
                if (iIsEnabledMessage4 == 0) {
                    i2 = 32000;
                } else if (iIsEnabledMessage4 == 1) {
                    i2 = 44100;
                } else {
                    if (iIsEnabledMessage4 != 2) {
                        StringBuilder sb2 = new StringBuilder("Unsupported clock rate index in DTS UHD header: ");
                        sb2.append(iIsEnabledMessage4);
                        throw ParserException.ColorUtils(sb2.toString(), null);
                    }
                    i2 = com.appsamurai.storyly.exoplayer2.extractor.audio.OpusUtil.SAMPLE_RATE;
                }
                if (parsableBitArrayToggleMessageCompanion.ColorUtilsCompanion()) {
                    parsableBitArrayToggleMessageCompanion.ColorUtils(36);
                }
                iIsEnabledMessage = (1 << parsableBitArrayToggleMessageCompanion.IsEnabledMessage(2)) * i2;
                jColorUtils = Util.ColorUtils(i * (iIsEnabledMessage3 + 1), 1000000L, i2);
            } else {
                throw ParserException.ColorUtils("CRC check failed", null);
            }
        }
        int i6 = iIsEnabledMessage;
        long j = jColorUtils;
        int iColorUtilsCompanion2 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            iColorUtilsCompanion2 += ColorUtilsCompanion(parsableBitArrayToggleMessageCompanion, WakelockPlusApiCompanion);
        }
        if (i3 != 0) {
            atomicInteger.set(ColorUtilsCompanion(parsableBitArrayToggleMessageCompanion, ColorUtils));
        }
        return new DtsHeader(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_DTS_X, 2, i6, i4 + iColorUtilsCompanion2 + (atomicInteger.get() != 0 ? ColorUtilsCompanion(parsableBitArrayToggleMessageCompanion, ToggleMessageCompanion) : 0), j);
    }

    public static int IsEnabledMessageCompanion(byte[] bArr) {
        ParsableBitArray parsableBitArrayToggleMessageCompanion = ToggleMessageCompanion(bArr);
        parsableBitArrayToggleMessageCompanion.ColorUtils(32);
        return ColorUtilsCompanion(parsableBitArrayToggleMessageCompanion, WakelockPlusApi) + 1;
    }

    private static int ColorUtilsCompanion(ParsableBitArray parsableBitArray, int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 3 && parsableBitArray.ColorUtilsCompanion(); i2++) {
            i++;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            i3 += 1 << iArr[i4];
        }
        return i3 + parsableBitArray.IsEnabledMessage(iArr[i]);
    }

    private static ParsableBitArray ToggleMessageCompanion(byte[] bArr) {
        byte b = bArr[0];
        if (b == 127 || b == 100 || b == 64 || b == 113) {
            return new ParsableBitArray(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b2 = bArrCopyOf[0];
        if (b2 == -2 || b2 == -1 || b2 == 37 || b2 == -14 || b2 == -24) {
            for (int i = 0; i < bArrCopyOf.length - 1; i += 2) {
                byte b3 = bArrCopyOf[i];
                int i2 = i + 1;
                bArrCopyOf[i] = bArrCopyOf[i2];
                bArrCopyOf[i2] = b3;
            }
        }
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            ParsableBitArray parsableBitArray2 = new ParsableBitArray(bArrCopyOf);
            while (((parsableBitArray2.ColorUtilsCompanion - parsableBitArray2.FlutterError) * 8) - parsableBitArray2.IsEnabledMessage >= 16) {
                parsableBitArray2.ColorUtils(2);
                int iIsEnabledMessage = parsableBitArray2.IsEnabledMessage(14) & 16383;
                int iMin = Math.min(8 - parsableBitArray.IsEnabledMessage, 14);
                int i3 = parsableBitArray.IsEnabledMessage;
                int i4 = (8 - i3) - iMin;
                byte[] bArr2 = parsableBitArray.ColorUtils;
                int i5 = parsableBitArray.FlutterError;
                byte b4 = (byte) (((65280 >> i3) | ((1 << i4) - 1)) & bArr2[i5]);
                bArr2[i5] = b4;
                int i6 = 14 - iMin;
                bArr2[i5] = (byte) (b4 | ((iIsEnabledMessage >>> i6) << i4));
                int i7 = i5 + 1;
                while (i6 > 8) {
                    parsableBitArray.ColorUtils[i7] = (byte) (iIsEnabledMessage >>> (i6 - 8));
                    i6 -= 8;
                    i7++;
                }
                int i8 = 8 - i6;
                byte[] bArr3 = parsableBitArray.ColorUtils;
                byte b5 = (byte) (bArr3[i7] & ((1 << i8) - 1));
                bArr3[i7] = b5;
                bArr3[i7] = (byte) (((iIsEnabledMessage & ((1 << i6) - 1)) << i8) | b5);
                parsableBitArray.ColorUtils(14);
                parsableBitArray.FlutterError();
            }
        }
        int length = bArrCopyOf.length;
        parsableBitArray.ColorUtils = bArrCopyOf;
        parsableBitArray.FlutterError = 0;
        parsableBitArray.IsEnabledMessage = 0;
        parsableBitArray.ColorUtilsCompanion = length;
        return parsableBitArray;
    }

    private DtsUtil() {
    }
}
