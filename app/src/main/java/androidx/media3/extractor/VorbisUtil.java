package androidx.media3.extractor;

import android.util.Base64;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.metadata.flac.PictureFrame;
import androidx.media3.extractor.metadata.vorbis.VorbisComment;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class VorbisUtil {
    public static int IsEnabledMessage(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static final class CommentHeader {
        public final String[] FlutterError;
        public final String IsEnabledMessage;
        public final int IsEnabledMessageCompanion;

        public CommentHeader(String str, String[] strArr, int i) {
            this.IsEnabledMessage = str;
            this.FlutterError = strArr;
            this.IsEnabledMessageCompanion = i;
        }
    }

    public static final class VorbisIdHeader {
        public final int ColorUtils;
        public final int ColorUtilsCompanion;
        public final int FlutterError;
        public final int IsEnabledMessage;
        public final int IsEnabledMessageCompanion;
        public final int Messages_gKt;
        public final int ToggleMessage;
        public final boolean ToggleMessageCompanion;
        public final byte[] WakelockPlusApi;
        public final int WakelockPlusApiCompanion;

        public VorbisIdHeader(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, byte[] bArr) {
            this.Messages_gKt = i;
            this.WakelockPlusApiCompanion = i2;
            this.ToggleMessage = i3;
            this.IsEnabledMessageCompanion = i4;
            this.IsEnabledMessage = i5;
            this.ColorUtils = i6;
            this.FlutterError = i7;
            this.ColorUtilsCompanion = i8;
            this.ToggleMessageCompanion = z;
            this.WakelockPlusApi = bArr;
        }
    }

    public static final class Mode {
        public final int ColorUtilsCompanion;
        public final int FlutterError;
        public final int IsEnabledMessage;
        public final boolean IsEnabledMessageCompanion;

        public Mode(boolean z, int i, int i2, int i3) {
            this.IsEnabledMessageCompanion = z;
            this.ColorUtilsCompanion = i;
            this.IsEnabledMessage = i2;
            this.FlutterError = i3;
        }
    }

    public static ImmutableList<byte[]> ColorUtilsCompanion(byte[] bArr) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        parsableByteArray.IsEnabledMessageCompanion(1);
        int i = 0;
        while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 0 && (parsableByteArray.IsEnabledMessage[parsableByteArray.ColorUtils] & 255) == 255) {
            i += 255;
            parsableByteArray.IsEnabledMessageCompanion(1);
        }
        byte[] bArr2 = parsableByteArray.IsEnabledMessage;
        int i2 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i2 + 1;
        int i3 = i + (bArr2[i2] & 255);
        int i4 = 0;
        while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 0 && (parsableByteArray.IsEnabledMessage[parsableByteArray.ColorUtils] & 255) == 255) {
            i4 += 255;
            parsableByteArray.IsEnabledMessageCompanion(1);
        }
        byte[] bArr3 = parsableByteArray.IsEnabledMessage;
        int i5 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i5 + 1;
        int i6 = bArr3[i5] & 255;
        byte[] bArr4 = new byte[i3];
        int i7 = parsableByteArray.ColorUtils;
        System.arraycopy(bArr, i7, bArr4, 0, i3);
        int i8 = i7 + i3 + i4 + i6;
        int length = bArr.length - i8;
        byte[] bArr5 = new byte[length];
        System.arraycopy(bArr, i8, bArr5, 0, length);
        return ImmutableList.of(bArr4, bArr5);
    }

    public static VorbisIdHeader ColorUtils(ParsableByteArray parsableByteArray) throws ParserException {
        IsEnabledMessageCompanion(1, parsableByteArray, false);
        int iMessages_gKt = parsableByteArray.Messages_gKt();
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i + 1;
        int i2 = bArr[i] & 255;
        int iMessages_gKt2 = parsableByteArray.Messages_gKt();
        int iIsEnabledMessageCompanion = parsableByteArray.IsEnabledMessageCompanion();
        int i3 = iIsEnabledMessageCompanion <= 0 ? -1 : iIsEnabledMessageCompanion;
        int iIsEnabledMessageCompanion2 = parsableByteArray.IsEnabledMessageCompanion();
        int i4 = iIsEnabledMessageCompanion2 <= 0 ? -1 : iIsEnabledMessageCompanion2;
        int iIsEnabledMessageCompanion3 = parsableByteArray.IsEnabledMessageCompanion();
        int i5 = iIsEnabledMessageCompanion3 <= 0 ? -1 : iIsEnabledMessageCompanion3;
        byte[] bArr2 = parsableByteArray.IsEnabledMessage;
        int i6 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i6 + 1;
        byte b = bArr2[i6];
        int iPow = (int) Math.pow(2.0d, b & Ascii.SI);
        int iPow2 = (int) Math.pow(2.0d, (b & 240) >> 4);
        byte[] bArr3 = parsableByteArray.IsEnabledMessage;
        int i7 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i7 + 1;
        return new VorbisIdHeader(iMessages_gKt, i2, iMessages_gKt2, i3, i4, i5, iPow, iPow2, (bArr3[i7] & 1) > 0, Arrays.copyOf(parsableByteArray.IsEnabledMessage, parsableByteArray.ColorUtilsCompanion));
    }

    public static CommentHeader FlutterError(ParsableByteArray parsableByteArray) throws ParserException {
        return IsEnabledMessageCompanion(parsableByteArray, true, true);
    }

    public static CommentHeader IsEnabledMessageCompanion(ParsableByteArray parsableByteArray, boolean z, boolean z2) throws ParserException {
        if (z) {
            IsEnabledMessageCompanion(3, parsableByteArray, false);
        }
        String strFlutterError = parsableByteArray.FlutterError((int) parsableByteArray.WakelockPlusApiCompanion());
        int length = strFlutterError.length();
        long jWakelockPlusApiCompanion = parsableByteArray.WakelockPlusApiCompanion();
        String[] strArr = new String[(int) jWakelockPlusApiCompanion];
        int length2 = length + 15;
        for (int i = 0; i < jWakelockPlusApiCompanion; i++) {
            String strFlutterError2 = parsableByteArray.FlutterError((int) parsableByteArray.WakelockPlusApiCompanion());
            strArr[i] = strFlutterError2;
            length2 = length2 + 4 + strFlutterError2.length();
        }
        if (z2) {
            byte[] bArr = parsableByteArray.IsEnabledMessage;
            int i2 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i2 + 1;
            if ((bArr[i2] & 1) == 0) {
                throw ParserException.ColorUtils("framing bit expected to be set", null);
            }
        }
        return new CommentHeader(strFlutterError, strArr, length2 + 1);
    }

    public static Metadata IsEnabledMessageCompanion(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            String[] strArrColorUtils = Util.ColorUtils(str, "=");
            if (strArrColorUtils.length != 2) {
                StringBuilder sb = new StringBuilder("Failed to parse Vorbis comment: ");
                sb.append(str);
                Log.ColorUtils("VorbisUtil", sb.toString());
            } else if (strArrColorUtils[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(PictureFrame.IsEnabledMessageCompanion(new ParsableByteArray(Base64.decode(strArrColorUtils[1], 0))));
                } catch (RuntimeException e) {
                    Log.IsEnabledMessage("VorbisUtil", "Failed to parse vorbis picture", e);
                }
            } else {
                arrayList.add(new VorbisComment(strArrColorUtils[0], strArrColorUtils[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static Mode[] IsEnabledMessageCompanion(ParsableByteArray parsableByteArray, int i) throws ParserException {
        long jFloor;
        int i2 = 5;
        IsEnabledMessageCompanion(5, parsableByteArray, false);
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i3 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i3 + 1;
        int i4 = bArr[i3] & 255;
        VorbisBitArray vorbisBitArray = new VorbisBitArray(parsableByteArray.IsEnabledMessage);
        vorbisBitArray.ColorUtils(parsableByteArray.ColorUtils * 8);
        int i5 = 0;
        while (true) {
            int i6 = 16;
            if (i5 >= i4 + 1) {
                int i7 = 6;
                int iIsEnabledMessage = vorbisBitArray.IsEnabledMessage(6);
                for (int i8 = 0; i8 < iIsEnabledMessage + 1; i8++) {
                    if (vorbisBitArray.IsEnabledMessage(16) != 0) {
                        throw ParserException.ColorUtils("placeholder of time domain transforms not zeroed out", null);
                    }
                }
                int iIsEnabledMessage2 = vorbisBitArray.IsEnabledMessage(6);
                int i9 = 0;
                while (true) {
                    int i10 = 3;
                    if (i9 < iIsEnabledMessage2 + 1) {
                        int iIsEnabledMessage3 = vorbisBitArray.IsEnabledMessage(i6);
                        if (iIsEnabledMessage3 == 0) {
                            vorbisBitArray.ColorUtils(8);
                            vorbisBitArray.ColorUtils(16);
                            vorbisBitArray.ColorUtils(16);
                            vorbisBitArray.ColorUtils(6);
                            vorbisBitArray.ColorUtils(8);
                            int iIsEnabledMessage4 = vorbisBitArray.IsEnabledMessage(4);
                            for (int i11 = 0; i11 < iIsEnabledMessage4 + 1; i11++) {
                                vorbisBitArray.ColorUtils(8);
                            }
                        } else if (iIsEnabledMessage3 == 1) {
                            int iIsEnabledMessage5 = vorbisBitArray.IsEnabledMessage(i2);
                            int[] iArr = new int[iIsEnabledMessage5];
                            int i12 = -1;
                            for (int i13 = 0; i13 < iIsEnabledMessage5; i13++) {
                                int iIsEnabledMessage6 = vorbisBitArray.IsEnabledMessage(4);
                                iArr[i13] = iIsEnabledMessage6;
                                if (iIsEnabledMessage6 > i12) {
                                    i12 = iIsEnabledMessage6;
                                }
                            }
                            int i14 = i12 + 1;
                            int[] iArr2 = new int[i14];
                            int i15 = 0;
                            while (i15 < i14) {
                                iArr2[i15] = vorbisBitArray.IsEnabledMessage(i10) + 1;
                                int iIsEnabledMessage7 = vorbisBitArray.IsEnabledMessage(2);
                                if (iIsEnabledMessage7 > 0) {
                                    vorbisBitArray.ColorUtils(8);
                                }
                                for (int i16 = 0; i16 < (1 << iIsEnabledMessage7); i16++) {
                                    vorbisBitArray.ColorUtils(8);
                                }
                                i15++;
                                i10 = 3;
                            }
                            vorbisBitArray.ColorUtils(2);
                            int iIsEnabledMessage8 = vorbisBitArray.IsEnabledMessage(4);
                            int i17 = 0;
                            int i18 = 0;
                            for (int i19 = 0; i19 < iIsEnabledMessage5; i19++) {
                                i17 += iArr2[iArr[i19]];
                                while (i18 < i17) {
                                    vorbisBitArray.ColorUtils(iIsEnabledMessage8);
                                    i18++;
                                }
                            }
                        } else {
                            StringBuilder sb = new StringBuilder("floor type greater than 1 not decodable: ");
                            sb.append(iIsEnabledMessage3);
                            throw ParserException.ColorUtils(sb.toString(), null);
                        }
                        i9++;
                        i7 = 6;
                        i2 = 5;
                        i6 = 16;
                    } else {
                        int iIsEnabledMessage9 = vorbisBitArray.IsEnabledMessage(i7);
                        int i20 = 0;
                        while (i20 < iIsEnabledMessage9 + 1) {
                            if (vorbisBitArray.IsEnabledMessage(16) > 2) {
                                throw ParserException.ColorUtils("residueType greater than 2 is not decodable", null);
                            }
                            vorbisBitArray.ColorUtils(24);
                            vorbisBitArray.ColorUtils(24);
                            vorbisBitArray.ColorUtils(24);
                            int iIsEnabledMessage10 = vorbisBitArray.IsEnabledMessage(i7) + 1;
                            vorbisBitArray.ColorUtils(8);
                            int[] iArr3 = new int[iIsEnabledMessage10];
                            for (int i21 = 0; i21 < iIsEnabledMessage10; i21++) {
                                iArr3[i21] = ((vorbisBitArray.ColorUtilsCompanion() ? vorbisBitArray.IsEnabledMessage(5) : 0) * 8) + vorbisBitArray.IsEnabledMessage(3);
                            }
                            for (int i22 = 0; i22 < iIsEnabledMessage10; i22++) {
                                for (int i23 = 0; i23 < 8; i23++) {
                                    if ((iArr3[i22] & (1 << i23)) != 0) {
                                        vorbisBitArray.ColorUtils(8);
                                    }
                                }
                            }
                            i20++;
                            i7 = 6;
                        }
                        int iIsEnabledMessage11 = vorbisBitArray.IsEnabledMessage(i7);
                        for (int i24 = 0; i24 < iIsEnabledMessage11 + 1; i24++) {
                            int iIsEnabledMessage12 = vorbisBitArray.IsEnabledMessage(16);
                            if (iIsEnabledMessage12 != 0) {
                                StringBuilder sb2 = new StringBuilder("mapping type other than 0 not supported: ");
                                sb2.append(iIsEnabledMessage12);
                                Log.FlutterError("VorbisUtil", sb2.toString());
                            } else {
                                int iIsEnabledMessage13 = vorbisBitArray.ColorUtilsCompanion() ? vorbisBitArray.IsEnabledMessage(4) + 1 : 1;
                                if (vorbisBitArray.ColorUtilsCompanion()) {
                                    int iIsEnabledMessage14 = vorbisBitArray.IsEnabledMessage(8);
                                    for (int i25 = 0; i25 < iIsEnabledMessage14 + 1; i25++) {
                                        int i26 = i - 1;
                                        int i27 = 0;
                                        for (int i28 = i26; i28 > 0; i28 >>>= 1) {
                                            i27++;
                                        }
                                        vorbisBitArray.ColorUtils(i27);
                                        int i29 = 0;
                                        while (i26 > 0) {
                                            i29++;
                                            i26 >>>= 1;
                                        }
                                        vorbisBitArray.ColorUtils(i29);
                                    }
                                }
                                if (vorbisBitArray.IsEnabledMessage(2) != 0) {
                                    throw ParserException.ColorUtils("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (iIsEnabledMessage13 > 1) {
                                    for (int i30 = 0; i30 < i; i30++) {
                                        vorbisBitArray.ColorUtils(4);
                                    }
                                }
                                for (int i31 = 0; i31 < iIsEnabledMessage13; i31++) {
                                    vorbisBitArray.ColorUtils(8);
                                    vorbisBitArray.ColorUtils(8);
                                    vorbisBitArray.ColorUtils(8);
                                }
                            }
                        }
                        int iIsEnabledMessage15 = vorbisBitArray.IsEnabledMessage(6) + 1;
                        Mode[] modeArr = new Mode[iIsEnabledMessage15];
                        for (int i32 = 0; i32 < iIsEnabledMessage15; i32++) {
                            modeArr[i32] = new Mode(vorbisBitArray.ColorUtilsCompanion(), vorbisBitArray.IsEnabledMessage(16), vorbisBitArray.IsEnabledMessage(16), vorbisBitArray.IsEnabledMessage(8));
                        }
                        if (vorbisBitArray.ColorUtilsCompanion()) {
                            return modeArr;
                        }
                        throw ParserException.ColorUtils("framing bit after modes not set as expected", null);
                    }
                }
            } else {
                if (vorbisBitArray.IsEnabledMessage(24) != 5653314) {
                    StringBuilder sb3 = new StringBuilder("expected code book to start with [0x56, 0x43, 0x42] at ");
                    sb3.append((vorbisBitArray.IsEnabledMessage * 8) + vorbisBitArray.ColorUtilsCompanion);
                    throw ParserException.ColorUtils(sb3.toString(), null);
                }
                int iIsEnabledMessage16 = vorbisBitArray.IsEnabledMessage(16);
                int iIsEnabledMessage17 = vorbisBitArray.IsEnabledMessage(24);
                if (!vorbisBitArray.ColorUtilsCompanion()) {
                    boolean zColorUtilsCompanion = vorbisBitArray.ColorUtilsCompanion();
                    for (int i33 = 0; i33 < iIsEnabledMessage17; i33++) {
                        if (!zColorUtilsCompanion || vorbisBitArray.ColorUtilsCompanion()) {
                            vorbisBitArray.ColorUtils(5);
                        }
                    }
                } else {
                    vorbisBitArray.ColorUtils(5);
                    int iIsEnabledMessage18 = 0;
                    while (iIsEnabledMessage18 < iIsEnabledMessage17) {
                        int i34 = 0;
                        for (int i35 = iIsEnabledMessage17 - iIsEnabledMessage18; i35 > 0; i35 >>>= 1) {
                            i34++;
                        }
                        iIsEnabledMessage18 += vorbisBitArray.IsEnabledMessage(i34);
                    }
                }
                int iIsEnabledMessage19 = vorbisBitArray.IsEnabledMessage(4);
                if (iIsEnabledMessage19 > 2) {
                    StringBuilder sb4 = new StringBuilder("lookup type greater than 2 not decodable: ");
                    sb4.append(iIsEnabledMessage19);
                    throw ParserException.ColorUtils(sb4.toString(), null);
                }
                if (iIsEnabledMessage19 == 1 || iIsEnabledMessage19 == 2) {
                    vorbisBitArray.ColorUtils(32);
                    vorbisBitArray.ColorUtils(32);
                    int iIsEnabledMessage20 = vorbisBitArray.IsEnabledMessage(4);
                    vorbisBitArray.ColorUtils(1);
                    if (iIsEnabledMessage19 == 1) {
                        jFloor = iIsEnabledMessage16 != 0 ? (long) Math.floor(Math.pow(iIsEnabledMessage17, 1.0d / ((double) iIsEnabledMessage16))) : 0L;
                    } else {
                        jFloor = ((long) iIsEnabledMessage16) * ((long) iIsEnabledMessage17);
                    }
                    vorbisBitArray.ColorUtils((int) (jFloor * ((long) (iIsEnabledMessage20 + 1))));
                }
                i5++;
            }
        }
    }

    private VorbisUtil() {
    }

    public static boolean IsEnabledMessageCompanion(int i, ParsableByteArray parsableByteArray, boolean z) throws ParserException {
        if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils < 7) {
            if (z) {
                return false;
            }
            StringBuilder sb = new StringBuilder("too short header: ");
            sb.append(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils);
            throw ParserException.ColorUtils(sb.toString(), null);
        }
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i2 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i2 + 1;
        if ((bArr[i2] & 255) != i) {
            if (z) {
                return false;
            }
            StringBuilder sb2 = new StringBuilder("expected header type ");
            sb2.append(Integer.toHexString(i));
            throw ParserException.ColorUtils(sb2.toString(), null);
        }
        byte[] bArr2 = parsableByteArray.IsEnabledMessage;
        int i3 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i3 + 1;
        if ((bArr2[i3] & 255) == 118) {
            byte[] bArr3 = parsableByteArray.IsEnabledMessage;
            int i4 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i4 + 1;
            if ((bArr3[i4] & 255) == 111) {
                byte[] bArr4 = parsableByteArray.IsEnabledMessage;
                int i5 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i5 + 1;
                if ((bArr4[i5] & 255) == 114) {
                    byte[] bArr5 = parsableByteArray.IsEnabledMessage;
                    int i6 = parsableByteArray.ColorUtils;
                    parsableByteArray.ColorUtils = i6 + 1;
                    if ((bArr5[i6] & 255) == 98) {
                        byte[] bArr6 = parsableByteArray.IsEnabledMessage;
                        int i7 = parsableByteArray.ColorUtils;
                        parsableByteArray.ColorUtils = i7 + 1;
                        if ((bArr6[i7] & 255) == 105) {
                            byte[] bArr7 = parsableByteArray.IsEnabledMessage;
                            int i8 = parsableByteArray.ColorUtils;
                            parsableByteArray.ColorUtils = i8 + 1;
                            if ((bArr7[i8] & 255) == 115) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        if (z) {
            return false;
        }
        throw ParserException.ColorUtils("expected characters 'vorbis'", null);
    }

    public static int[] ColorUtilsCompanion(int i) {
        if (i == 3) {
            return new int[]{0, 2, 1};
        }
        if (i == 5) {
            return new int[]{0, 2, 1, 3, 4};
        }
        if (i == 6) {
            return new int[]{0, 2, 1, 5, 3, 4};
        }
        if (i == 7) {
            return new int[]{0, 2, 1, 6, 5, 3, 4};
        }
        if (i != 8) {
            return null;
        }
        return new int[]{0, 2, 1, 7, 5, 6, 3, 4};
    }
}
