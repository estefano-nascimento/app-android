package androidx.media3.extractor.ts;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil;
import com.appsamurai.storyly.exoplayer2.extractor.audio.MpegAudioUtil;
import com.appsamurai.storyly.exoplayer2.extractor.audio.OpusUtil;
import com.google.android.flexbox.FlexItem;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import com.google.common.math.IntMath;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
final class MpeghUtil {

    public static class MhasPacketHeader {
        public int ColorUtils;
        public long FlutterError;
        public int IsEnabledMessageCompanion;

        /* JADX INFO: loaded from: classes2.dex */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Type {
        }
    }

    public static boolean IsEnabledMessage(int i) {
        return (i & FlexItem.MAX_SIZE) == 12583333;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean ColorUtilsCompanion(androidx.media3.common.util.ParsableBitArray r15, androidx.media3.extractor.ts.MpeghUtil.MhasPacketHeader r16) throws androidx.media3.common.ParserException {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.ts.MpeghUtil.ColorUtilsCompanion(androidx.media3.common.util.ParsableBitArray, androidx.media3.extractor.ts.MpeghUtil$MhasPacketHeader):boolean");
    }

    public static Mpegh3daConfig IsEnabledMessage(ParsableBitArray parsableBitArray) throws ParserException {
        int iIsEnabledMessage;
        int i;
        char c;
        int iIsEnabledMessage2;
        int i2 = 8;
        int iIsEnabledMessage3 = parsableBitArray.IsEnabledMessage(8);
        int iIsEnabledMessage4 = parsableBitArray.IsEnabledMessage(5);
        if (iIsEnabledMessage4 == 31) {
            iIsEnabledMessage = parsableBitArray.IsEnabledMessage(24);
        } else {
            switch (iIsEnabledMessage4) {
                case 0:
                    iIsEnabledMessage = 96000;
                    break;
                case 1:
                    iIsEnabledMessage = 88200;
                    break;
                case 2:
                    iIsEnabledMessage = 64000;
                    break;
                case 3:
                    iIsEnabledMessage = OpusUtil.SAMPLE_RATE;
                    break;
                case 4:
                    iIsEnabledMessage = 44100;
                    break;
                case 5:
                    iIsEnabledMessage = 32000;
                    break;
                case 6:
                    iIsEnabledMessage = 24000;
                    break;
                case 7:
                    iIsEnabledMessage = 22050;
                    break;
                case 8:
                    iIsEnabledMessage = AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
                    break;
                case 9:
                    iIsEnabledMessage = SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES;
                    break;
                case 10:
                    iIsEnabledMessage = 11025;
                    break;
                case 11:
                    iIsEnabledMessage = 8000;
                    break;
                case 12:
                    iIsEnabledMessage = 7350;
                    break;
                case 13:
                case 14:
                default:
                    StringBuilder sb = new StringBuilder("Unsupported sampling rate index ");
                    sb.append(iIsEnabledMessage4);
                    throw ParserException.IsEnabledMessageCompanion(sb.toString());
                case 15:
                    iIsEnabledMessage = 57600;
                    break;
                case 16:
                    iIsEnabledMessage = 51200;
                    break;
                case 17:
                    iIsEnabledMessage = MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND;
                    break;
                case 18:
                    iIsEnabledMessage = 38400;
                    break;
                case 19:
                    iIsEnabledMessage = 34150;
                    break;
                case 20:
                    iIsEnabledMessage = 28800;
                    break;
                case 21:
                    iIsEnabledMessage = 25600;
                    break;
                case 22:
                    iIsEnabledMessage = 20000;
                    break;
                case 23:
                    iIsEnabledMessage = 19200;
                    break;
                case 24:
                    iIsEnabledMessage = 17075;
                    break;
                case 25:
                    iIsEnabledMessage = 14400;
                    break;
                case 26:
                    iIsEnabledMessage = 12800;
                    break;
                case 27:
                    iIsEnabledMessage = 9600;
                    break;
            }
        }
        int iIsEnabledMessage5 = parsableBitArray.IsEnabledMessage(3);
        if (iIsEnabledMessage5 == 0) {
            i = 768;
        } else if (iIsEnabledMessage5 == 1) {
            i = 1024;
        } else if (iIsEnabledMessage5 == 2 || iIsEnabledMessage5 == 3) {
            i = 2048;
        } else {
            if (iIsEnabledMessage5 != 4) {
                StringBuilder sb2 = new StringBuilder("Unsupported coreSbrFrameLengthIndex ");
                sb2.append(iIsEnabledMessage5);
                throw ParserException.IsEnabledMessageCompanion(sb2.toString());
            }
            i = 4096;
        }
        if (iIsEnabledMessage5 == 0 || iIsEnabledMessage5 == 1) {
            c = 0;
        } else if (iIsEnabledMessage5 == 2) {
            c = 2;
        } else if (iIsEnabledMessage5 == 3) {
            c = 3;
        } else {
            if (iIsEnabledMessage5 != 4) {
                StringBuilder sb3 = new StringBuilder("Unsupported coreSbrFrameLengthIndex ");
                sb3.append(iIsEnabledMessage5);
                throw ParserException.IsEnabledMessageCompanion(sb3.toString());
            }
            c = 1;
        }
        parsableBitArray.ColorUtils(2);
        FlutterError(parsableBitArray);
        int iIsEnabledMessage6 = parsableBitArray.IsEnabledMessage(5);
        int i3 = 0;
        int iFlutterError = 0;
        while (true) {
            int i4 = 16;
            if (i3 < iIsEnabledMessage6 + 1) {
                int iIsEnabledMessage7 = parsableBitArray.IsEnabledMessage(3);
                iFlutterError += FlutterError(parsableBitArray, 5, 8, 16) + 1;
                if ((iIsEnabledMessage7 == 0 || iIsEnabledMessage7 == 2) && parsableBitArray.ColorUtilsCompanion()) {
                    FlutterError(parsableBitArray);
                }
                i3++;
            } else {
                int iFlutterError2 = FlutterError(parsableBitArray, 4, 8, 16);
                parsableBitArray.IsEnabledMessageCompanion();
                int i5 = 0;
                while (true) {
                    double d = 2.0d;
                    if (i5 >= iFlutterError2 + 1) {
                        byte[] bArr = null;
                        if (parsableBitArray.ColorUtilsCompanion()) {
                            int iFlutterError3 = FlutterError(parsableBitArray, 2, 4, 8);
                            for (int i6 = 0; i6 < iFlutterError3 + 1; i6++) {
                                int iFlutterError4 = FlutterError(parsableBitArray, 4, 8, 16);
                                int iFlutterError5 = FlutterError(parsableBitArray, 4, 8, 16);
                                if (iFlutterError4 == 7) {
                                    int iIsEnabledMessage8 = parsableBitArray.IsEnabledMessage(4) + 1;
                                    parsableBitArray.ColorUtils(4);
                                    byte[] bArr2 = new byte[iIsEnabledMessage8];
                                    for (int i7 = 0; i7 < iIsEnabledMessage8; i7++) {
                                        bArr2[i7] = (byte) parsableBitArray.IsEnabledMessage(8);
                                    }
                                    bArr = bArr2;
                                } else {
                                    parsableBitArray.ColorUtils(iFlutterError5 * 8);
                                }
                            }
                        }
                        byte[] bArr3 = bArr;
                        switch (iIsEnabledMessage) {
                            case 14700:
                            case AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND /* 16000 */:
                                d = 3.0d;
                                break;
                            case 22050:
                            case 24000:
                                break;
                            case 29400:
                            case 32000:
                            case 58800:
                            case 64000:
                                d = 1.5d;
                                break;
                            case 44100:
                            case OpusUtil.SAMPLE_RATE /* 48000 */:
                            case 88200:
                            case 96000:
                                d = 1.0d;
                                break;
                            default:
                                StringBuilder sb4 = new StringBuilder("Unsupported sampling rate ");
                                sb4.append(iIsEnabledMessage);
                                throw ParserException.IsEnabledMessageCompanion(sb4.toString());
                        }
                        return new Mpegh3daConfig(iIsEnabledMessage3, (int) (((double) iIsEnabledMessage) * d), (int) (((double) i) * d), bArr3, (byte) 0);
                    }
                    int iIsEnabledMessage9 = parsableBitArray.IsEnabledMessage(2);
                    if (iIsEnabledMessage9 == 0) {
                        parsableBitArray.ColorUtils(3);
                        if (parsableBitArray.ColorUtilsCompanion()) {
                            parsableBitArray.ColorUtils(13);
                        }
                        if (c > 0) {
                            IsEnabledMessageCompanion(parsableBitArray);
                        }
                    } else if (iIsEnabledMessage9 == 1) {
                        parsableBitArray.ColorUtils(3);
                        boolean zColorUtilsCompanion = parsableBitArray.ColorUtilsCompanion();
                        if (zColorUtilsCompanion) {
                            parsableBitArray.ColorUtils(13);
                        }
                        if (zColorUtilsCompanion) {
                            parsableBitArray.IsEnabledMessageCompanion();
                        }
                        if (c > 0) {
                            IsEnabledMessageCompanion(parsableBitArray);
                            iIsEnabledMessage2 = parsableBitArray.IsEnabledMessage(2);
                        } else {
                            iIsEnabledMessage2 = 0;
                        }
                        if (iIsEnabledMessage2 > 0) {
                            parsableBitArray.ColorUtils(6);
                            int iIsEnabledMessage10 = parsableBitArray.IsEnabledMessage(2);
                            parsableBitArray.ColorUtils(4);
                            if (parsableBitArray.ColorUtilsCompanion()) {
                                parsableBitArray.ColorUtils(5);
                            }
                            if (iIsEnabledMessage2 == 2 || iIsEnabledMessage2 == 3) {
                                parsableBitArray.ColorUtils(6);
                            }
                            if (iIsEnabledMessage10 == 2) {
                                parsableBitArray.IsEnabledMessageCompanion();
                            }
                        }
                        int iFloor = ((int) Math.floor(Math.log(iFlutterError - 1) / Math.log(2.0d))) + 1;
                        int iIsEnabledMessage11 = parsableBitArray.IsEnabledMessage(2);
                        if (iIsEnabledMessage11 > 0 && parsableBitArray.ColorUtilsCompanion()) {
                            parsableBitArray.ColorUtils(iFloor);
                        }
                        if (parsableBitArray.ColorUtilsCompanion()) {
                            parsableBitArray.ColorUtils(iFloor);
                        }
                        if (c == 0 && iIsEnabledMessage11 == 0) {
                            parsableBitArray.IsEnabledMessageCompanion();
                        }
                    } else if (iIsEnabledMessage9 == 3) {
                        FlutterError(parsableBitArray, 4, i2, i4);
                        int iFlutterError6 = FlutterError(parsableBitArray, 4, i2, i4);
                        if (parsableBitArray.ColorUtilsCompanion()) {
                            FlutterError(parsableBitArray, i2, i4, 0);
                        }
                        parsableBitArray.IsEnabledMessageCompanion();
                        if (iFlutterError6 > 0) {
                            parsableBitArray.ColorUtils(iFlutterError6 * 8);
                        }
                    }
                    i5++;
                    i2 = 8;
                    i4 = 16;
                }
            }
        }
    }

    public static int ColorUtils(ParsableBitArray parsableBitArray) {
        if (!parsableBitArray.ColorUtilsCompanion()) {
            return 0;
        }
        parsableBitArray.ColorUtils(2);
        return parsableBitArray.IsEnabledMessage(13);
    }

    private static void FlutterError(ParsableBitArray parsableBitArray) {
        int iIsEnabledMessage = parsableBitArray.IsEnabledMessage(2);
        if (iIsEnabledMessage == 0) {
            parsableBitArray.ColorUtils(6);
            return;
        }
        int iFlutterError = FlutterError(parsableBitArray, 5, 8, 16) + 1;
        if (iIsEnabledMessage == 1) {
            parsableBitArray.ColorUtils(iFlutterError * 7);
        } else if (iIsEnabledMessage == 2) {
            FlutterError(parsableBitArray, iFlutterError);
        }
    }

    private static void FlutterError(ParsableBitArray parsableBitArray, int i) {
        int iIsEnabledMessage;
        boolean zColorUtilsCompanion = parsableBitArray.ColorUtilsCompanion();
        int i2 = zColorUtilsCompanion ? 1 : 5;
        int i3 = zColorUtilsCompanion ? 7 : 5;
        int i4 = zColorUtilsCompanion ? 8 : 6;
        int i5 = 0;
        while (i5 < i) {
            if (parsableBitArray.ColorUtilsCompanion()) {
                parsableBitArray.ColorUtils(7);
                iIsEnabledMessage = 0;
            } else {
                if (parsableBitArray.IsEnabledMessage(2) == 3 && parsableBitArray.IsEnabledMessage(i3) * i2 != 0) {
                    parsableBitArray.IsEnabledMessageCompanion();
                }
                iIsEnabledMessage = parsableBitArray.IsEnabledMessage(i4) * i2;
                if (iIsEnabledMessage != 0 && iIsEnabledMessage != 180) {
                    parsableBitArray.IsEnabledMessageCompanion();
                }
                parsableBitArray.IsEnabledMessageCompanion();
            }
            if (iIsEnabledMessage != 0 && iIsEnabledMessage != 180 && parsableBitArray.ColorUtilsCompanion()) {
                i5++;
            }
            i5++;
        }
    }

    private static void IsEnabledMessageCompanion(ParsableBitArray parsableBitArray) {
        parsableBitArray.ColorUtils(3);
        parsableBitArray.ColorUtils(8);
        boolean zColorUtilsCompanion = parsableBitArray.ColorUtilsCompanion();
        boolean zColorUtilsCompanion2 = parsableBitArray.ColorUtilsCompanion();
        if (zColorUtilsCompanion) {
            parsableBitArray.ColorUtils(5);
        }
        if (zColorUtilsCompanion2) {
            parsableBitArray.ColorUtils(6);
        }
    }

    private static int FlutterError(ParsableBitArray parsableBitArray, int i, int i2, int i3) {
        Assertions.ColorUtilsCompanion(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        IntMath.checkedAdd(IntMath.checkedAdd(i4, i5), 1 << i3);
        if (((parsableBitArray.ColorUtilsCompanion - parsableBitArray.FlutterError) * 8) - parsableBitArray.IsEnabledMessage < i) {
            return -1;
        }
        int iIsEnabledMessage = parsableBitArray.IsEnabledMessage(i);
        if (iIsEnabledMessage != i4) {
            return iIsEnabledMessage;
        }
        if (((parsableBitArray.ColorUtilsCompanion - parsableBitArray.FlutterError) * 8) - parsableBitArray.IsEnabledMessage < i2) {
            return -1;
        }
        int iIsEnabledMessage2 = parsableBitArray.IsEnabledMessage(i2);
        int i6 = iIsEnabledMessage + iIsEnabledMessage2;
        if (iIsEnabledMessage2 != i5) {
            return i6;
        }
        if (((parsableBitArray.ColorUtilsCompanion - parsableBitArray.FlutterError) * 8) - parsableBitArray.IsEnabledMessage < i3) {
            return -1;
        }
        return i6 + parsableBitArray.IsEnabledMessage(i3);
    }

    private MpeghUtil() {
    }

    public static class Mpegh3daConfig {
        public final int ColorUtils;
        public final int FlutterError;
        public final int IsEnabledMessage;
        public final byte[] IsEnabledMessageCompanion;

        /* synthetic */ Mpegh3daConfig(int i, int i2, int i3, byte[] bArr, byte b) {
            this(i, i2, i3, bArr);
        }

        private Mpegh3daConfig(int i, int i2, int i3, byte[] bArr) {
            this.IsEnabledMessage = i;
            this.FlutterError = i2;
            this.ColorUtils = i3;
            this.IsEnabledMessageCompanion = bArr;
        }
    }
}
