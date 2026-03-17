package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public final class AacUtil {
    private static final int[] ColorUtils = {96000, 88200, 64000, com.appsamurai.storyly.exoplayer2.extractor.audio.OpusUtil.SAMPLE_RATE, 44100, 32000, 24000, 22050, com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 11025, 8000, 7350};
    private static final int[] ColorUtilsCompanion = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AacAudioObjectType {
    }

    public static final class Config {
        public final String ColorUtils;
        public final int FlutterError;
        public final int IsEnabledMessageCompanion;

        /* synthetic */ Config(int i, int i2, String str, byte b) {
            this(i, i2, str);
        }

        private Config(int i, int i2, String str) {
            this.FlutterError = i;
            this.IsEnabledMessageCompanion = i2;
            this.ColorUtils = str;
        }
    }

    public static Config IsEnabledMessageCompanion(byte[] bArr) throws ParserException {
        return ColorUtilsCompanion(new ParsableBitArray(bArr), false);
    }

    public static byte[] FlutterError(int i, int i2) {
        int i3 = 0;
        int i4 = -1;
        int i5 = 0;
        while (true) {
            int[] iArr = ColorUtils;
            if (i5 >= iArr.length) {
                break;
            }
            if (i == iArr[i5]) {
                i4 = i5;
            }
            i5++;
        }
        int i6 = -1;
        while (true) {
            int[] iArr2 = ColorUtilsCompanion;
            if (i3 >= iArr2.length) {
                break;
            }
            if (i2 == iArr2[i3]) {
                i6 = i3;
            }
            i3++;
        }
        if (i == -1 || i6 == -1) {
            StringBuilder sb = new StringBuilder("Invalid sample rate or number of channels: ");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
            throw new IllegalArgumentException(sb.toString());
        }
        return IsEnabledMessage(2, i4, i6);
    }

    private static int ColorUtilsCompanion(ParsableBitArray parsableBitArray) throws ParserException {
        int iIsEnabledMessage = parsableBitArray.IsEnabledMessage(4);
        if (iIsEnabledMessage == 15) {
            if (((parsableBitArray.ColorUtilsCompanion - parsableBitArray.FlutterError) * 8) - parsableBitArray.IsEnabledMessage < 24) {
                throw ParserException.ColorUtils("AAC header insufficient data", null);
            }
            return parsableBitArray.IsEnabledMessage(24);
        }
        if (iIsEnabledMessage < 13) {
            return ColorUtils[iIsEnabledMessage];
        }
        throw ParserException.ColorUtils("AAC header wrong Sampling Frequency Index", null);
    }

    private AacUtil() {
    }

    public static Config ColorUtilsCompanion(ParsableBitArray parsableBitArray, boolean z) throws ParserException {
        int iIsEnabledMessage = parsableBitArray.IsEnabledMessage(5);
        if (iIsEnabledMessage == 31) {
            iIsEnabledMessage = parsableBitArray.IsEnabledMessage(6) + 32;
        }
        int iColorUtilsCompanion = ColorUtilsCompanion(parsableBitArray);
        int iIsEnabledMessage2 = parsableBitArray.IsEnabledMessage(4);
        StringBuilder sb = new StringBuilder("mp4a.40.");
        sb.append(iIsEnabledMessage);
        String string = sb.toString();
        if (iIsEnabledMessage == 5 || iIsEnabledMessage == 29) {
            iColorUtilsCompanion = ColorUtilsCompanion(parsableBitArray);
            int iIsEnabledMessage3 = parsableBitArray.IsEnabledMessage(5);
            if (iIsEnabledMessage3 == 31) {
                iIsEnabledMessage3 = parsableBitArray.IsEnabledMessage(6) + 32;
            }
            iIsEnabledMessage = iIsEnabledMessage3;
            if (iIsEnabledMessage == 22) {
                iIsEnabledMessage2 = parsableBitArray.IsEnabledMessage(4);
            }
        }
        if (z) {
            if (iIsEnabledMessage != 1 && iIsEnabledMessage != 2 && iIsEnabledMessage != 3 && iIsEnabledMessage != 4 && iIsEnabledMessage != 6 && iIsEnabledMessage != 7 && iIsEnabledMessage != 17) {
                switch (iIsEnabledMessage) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb2 = new StringBuilder("Unsupported audio object type: ");
                        sb2.append(iIsEnabledMessage);
                        throw ParserException.IsEnabledMessageCompanion(sb2.toString());
                }
            }
            if (parsableBitArray.ColorUtilsCompanion()) {
                Log.ColorUtils("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (parsableBitArray.ColorUtilsCompanion()) {
                parsableBitArray.ColorUtils(14);
            }
            boolean zColorUtilsCompanion = parsableBitArray.ColorUtilsCompanion();
            if (iIsEnabledMessage2 != 0) {
                if (iIsEnabledMessage == 6 || iIsEnabledMessage == 20) {
                    parsableBitArray.ColorUtils(3);
                }
                if (zColorUtilsCompanion) {
                    if (iIsEnabledMessage == 22) {
                        parsableBitArray.ColorUtils(16);
                    }
                    if (iIsEnabledMessage == 17 || iIsEnabledMessage == 19 || iIsEnabledMessage == 20 || iIsEnabledMessage == 23) {
                        parsableBitArray.ColorUtils(3);
                    }
                    parsableBitArray.ColorUtils(1);
                }
                switch (iIsEnabledMessage) {
                    case 17:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        int iIsEnabledMessage4 = parsableBitArray.IsEnabledMessage(2);
                        if (iIsEnabledMessage4 == 2 || iIsEnabledMessage4 == 3) {
                            StringBuilder sb3 = new StringBuilder("Unsupported epConfig: ");
                            sb3.append(iIsEnabledMessage4);
                            throw ParserException.IsEnabledMessageCompanion(sb3.toString());
                        }
                        break;
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }
        int i = ColorUtilsCompanion[iIsEnabledMessage2];
        if (i == -1) {
            throw ParserException.ColorUtils(null, null);
        }
        return new Config(iColorUtilsCompanion, i, string, (byte) 0);
    }

    public static byte[] IsEnabledMessage(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }
}
