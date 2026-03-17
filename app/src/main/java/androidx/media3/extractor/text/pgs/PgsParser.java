package androidx.media3.extractor.text.pgs;

import android.graphics.Bitmap;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.primitives.SignedBytes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes6.dex */
public final class PgsParser implements SubtitleParser {
    private Inflater ColorUtilsCompanion;
    private final ParsableByteArray IsEnabledMessageCompanion = new ParsableByteArray();
    private final ParsableByteArray FlutterError = new ParsableByteArray();
    private final CueBuilder ColorUtils = new CueBuilder();

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final int IsEnabledMessageCompanion() {
        return 2;
    }

    static final class CueBuilder {
        int ColorUtilsCompanion;
        int FlutterError;
        int IsEnabledMessage;
        int IsEnabledMessageCompanion;
        int ToggleMessageCompanion;
        boolean WakelockPlusApi;
        int WakelockPlusApiCompanion;
        final ParsableByteArray ColorUtils = new ParsableByteArray();
        final int[] ToggleMessage = new int[256];

        public final void ColorUtilsCompanion() {
            this.ToggleMessageCompanion = 0;
            this.WakelockPlusApiCompanion = 0;
            this.IsEnabledMessage = 0;
            this.IsEnabledMessageCompanion = 0;
            this.FlutterError = 0;
            this.ColorUtilsCompanion = 0;
            this.ColorUtils.ColorUtilsCompanion(0);
            this.WakelockPlusApi = false;
        }

        static /* synthetic */ void ColorUtils(CueBuilder cueBuilder, ParsableByteArray parsableByteArray, int i) {
            if (i % 5 == 2) {
                parsableByteArray.IsEnabledMessageCompanion(2);
                Arrays.fill(cueBuilder.ToggleMessage, 0);
                int i2 = i / 5;
                for (int i3 = 0; i3 < i2; i3++) {
                    byte[] bArr = parsableByteArray.IsEnabledMessage;
                    int i4 = parsableByteArray.ColorUtils;
                    parsableByteArray.ColorUtils = i4 + 1;
                    int i5 = bArr[i4] & 255;
                    byte[] bArr2 = parsableByteArray.IsEnabledMessage;
                    int i6 = parsableByteArray.ColorUtils;
                    parsableByteArray.ColorUtils = i6 + 1;
                    int i7 = bArr2[i6] & 255;
                    byte[] bArr3 = parsableByteArray.IsEnabledMessage;
                    int i8 = parsableByteArray.ColorUtils;
                    parsableByteArray.ColorUtils = i8 + 1;
                    int i9 = bArr3[i8] & 255;
                    byte[] bArr4 = parsableByteArray.IsEnabledMessage;
                    int i10 = parsableByteArray.ColorUtils;
                    parsableByteArray.ColorUtils = i10 + 1;
                    int i11 = bArr4[i10] & 255;
                    byte[] bArr5 = parsableByteArray.IsEnabledMessage;
                    int i12 = parsableByteArray.ColorUtils;
                    parsableByteArray.ColorUtils = i12 + 1;
                    int i13 = bArr5[i12] & 255;
                    double d = i7;
                    double d2 = i9 - 128;
                    double d3 = i11 - 128;
                    int i14 = (int) (d + (d3 * 1.772d));
                    cueBuilder.ToggleMessage[i5] = Util.IsEnabledMessage(i14, 0, 255) | (Util.IsEnabledMessage((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (i13 << 24) | (Util.IsEnabledMessage((int) ((1.402d * d2) + d), 0, 255) << 16);
                }
                cueBuilder.WakelockPlusApi = true;
            }
        }

        static /* synthetic */ void ColorUtilsCompanion(CueBuilder cueBuilder, ParsableByteArray parsableByteArray, int i) {
            int iCoroutineDebuggingKt;
            if (i >= 4) {
                parsableByteArray.IsEnabledMessageCompanion(3);
                byte[] bArr = parsableByteArray.IsEnabledMessage;
                int i2 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i2 + 1;
                int i3 = bArr[i2] & 128;
                boolean z = false;
                int i4 = i - 4;
                if (i3 != 0) {
                    if (i4 < 7 || (iCoroutineDebuggingKt = parsableByteArray.CoroutineDebuggingKt()) < 4) {
                        return;
                    }
                    cueBuilder.FlutterError = parsableByteArray._CREATION();
                    cueBuilder.ColorUtilsCompanion = parsableByteArray._CREATION();
                    cueBuilder.ColorUtils.ColorUtilsCompanion(iCoroutineDebuggingKt - 4);
                    i4 = i - 11;
                }
                int i5 = cueBuilder.ColorUtils.ColorUtils;
                int i6 = cueBuilder.ColorUtils.ColorUtilsCompanion;
                if (i5 >= i6 || i4 <= 0) {
                    return;
                }
                int iMin = Math.min(i4, i6 - i5);
                parsableByteArray.IsEnabledMessageCompanion(cueBuilder.ColorUtils.IsEnabledMessage, i5, iMin);
                ParsableByteArray parsableByteArray2 = cueBuilder.ColorUtils;
                int i7 = i5 + iMin;
                if (i7 >= 0 && i7 <= parsableByteArray2.ColorUtilsCompanion) {
                    z = true;
                }
                Assertions.ColorUtilsCompanion(z);
                parsableByteArray2.ColorUtils = i7;
            }
        }

        static /* synthetic */ void FlutterError(CueBuilder cueBuilder, ParsableByteArray parsableByteArray, int i) {
            if (i >= 19) {
                cueBuilder.ToggleMessageCompanion = parsableByteArray._CREATION();
                cueBuilder.WakelockPlusApiCompanion = parsableByteArray._CREATION();
                parsableByteArray.IsEnabledMessageCompanion(11);
                cueBuilder.IsEnabledMessage = parsableByteArray._CREATION();
                cueBuilder.IsEnabledMessageCompanion = parsableByteArray._CREATION();
            }
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final void IsEnabledMessage(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer<CuesWithTiming> consumer) {
        int i3;
        int i4;
        int i5;
        ParsableByteArray parsableByteArray = this.IsEnabledMessageCompanion;
        parsableByteArray.IsEnabledMessage = bArr;
        parsableByteArray.ColorUtilsCompanion = i2 + i;
        parsableByteArray.ColorUtils = 0;
        ParsableByteArray parsableByteArray2 = this.IsEnabledMessageCompanion;
        Assertions.ColorUtilsCompanion(i >= 0 && i <= parsableByteArray2.ColorUtilsCompanion);
        parsableByteArray2.ColorUtils = i;
        ParsableByteArray parsableByteArray3 = this.IsEnabledMessageCompanion;
        if (parsableByteArray3.ColorUtilsCompanion - parsableByteArray3.ColorUtils > 0 && (parsableByteArray3.IsEnabledMessage[parsableByteArray3.ColorUtils] & 255) == 120) {
            if (this.ColorUtilsCompanion == null) {
                this.ColorUtilsCompanion = new Inflater();
            }
            if (Util.IsEnabledMessage(parsableByteArray3, this.FlutterError, this.ColorUtilsCompanion)) {
                byte[] bArr2 = this.FlutterError.IsEnabledMessage;
                int i6 = this.FlutterError.ColorUtilsCompanion;
                parsableByteArray3.IsEnabledMessage = bArr2;
                parsableByteArray3.ColorUtilsCompanion = i6;
                parsableByteArray3.ColorUtils = 0;
            }
        }
        this.ColorUtils.ColorUtilsCompanion();
        ArrayList arrayList = new ArrayList();
        while (true) {
            ParsableByteArray parsableByteArray4 = this.IsEnabledMessageCompanion;
            if (parsableByteArray4.ColorUtilsCompanion - parsableByteArray4.ColorUtils >= 3) {
                ParsableByteArray parsableByteArray5 = this.IsEnabledMessageCompanion;
                CueBuilder cueBuilder = this.ColorUtils;
                int i7 = parsableByteArray5.ColorUtilsCompanion;
                byte[] bArr3 = parsableByteArray5.IsEnabledMessage;
                int i8 = parsableByteArray5.ColorUtils;
                parsableByteArray5.ColorUtils = i8 + 1;
                int i9 = bArr3[i8] & 255;
                int i_CREATION = parsableByteArray5._CREATION();
                int i10 = parsableByteArray5.ColorUtils + i_CREATION;
                Cue cueColorUtilsCompanion = null;
                if (i10 > i7) {
                    Assertions.ColorUtilsCompanion(i7 >= 0 && i7 <= parsableByteArray5.ColorUtilsCompanion);
                    parsableByteArray5.ColorUtils = i7;
                } else {
                    if (i9 != 128) {
                        switch (i9) {
                            case 20:
                                CueBuilder.ColorUtils(cueBuilder, parsableByteArray5, i_CREATION);
                                break;
                            case 21:
                                CueBuilder.ColorUtilsCompanion(cueBuilder, parsableByteArray5, i_CREATION);
                                break;
                            case 22:
                                CueBuilder.FlutterError(cueBuilder, parsableByteArray5, i_CREATION);
                                break;
                        }
                    } else {
                        if (cueBuilder.ToggleMessageCompanion != 0 && cueBuilder.WakelockPlusApiCompanion != 0 && cueBuilder.FlutterError != 0 && cueBuilder.ColorUtilsCompanion != 0 && cueBuilder.ColorUtils.ColorUtilsCompanion != 0 && cueBuilder.ColorUtils.ColorUtils == cueBuilder.ColorUtils.ColorUtilsCompanion && cueBuilder.WakelockPlusApi) {
                            ParsableByteArray parsableByteArray6 = cueBuilder.ColorUtils;
                            Assertions.ColorUtilsCompanion(parsableByteArray6.ColorUtilsCompanion >= 0);
                            parsableByteArray6.ColorUtils = 0;
                            int i11 = cueBuilder.FlutterError * cueBuilder.ColorUtilsCompanion;
                            int[] iArr = new int[i11];
                            int i12 = 0;
                            while (i12 < i11) {
                                ParsableByteArray parsableByteArray7 = cueBuilder.ColorUtils;
                                byte[] bArr4 = parsableByteArray7.IsEnabledMessage;
                                int i13 = parsableByteArray7.ColorUtils;
                                parsableByteArray7.ColorUtils = i13 + 1;
                                int i14 = bArr4[i13] & 255;
                                if (i14 != 0) {
                                    i3 = i12 + 1;
                                    iArr[i12] = cueBuilder.ToggleMessage[i14];
                                } else {
                                    ParsableByteArray parsableByteArray8 = cueBuilder.ColorUtils;
                                    byte[] bArr5 = parsableByteArray8.IsEnabledMessage;
                                    int i15 = parsableByteArray8.ColorUtils;
                                    parsableByteArray8.ColorUtils = i15 + 1;
                                    byte b = bArr5[i15];
                                    if ((b & 255) != 0) {
                                        if ((b & SignedBytes.MAX_POWER_OF_TWO) == 0) {
                                            i4 = b & 63;
                                        } else {
                                            ParsableByteArray parsableByteArray9 = cueBuilder.ColorUtils;
                                            byte[] bArr6 = parsableByteArray9.IsEnabledMessage;
                                            int i16 = parsableByteArray9.ColorUtils;
                                            parsableByteArray9.ColorUtils = i16 + 1;
                                            i4 = (bArr6[i16] & 255) | ((b & 63) << 8);
                                        }
                                        if ((b & 128) == 0) {
                                            i5 = cueBuilder.ToggleMessage[0];
                                        } else {
                                            int[] iArr2 = cueBuilder.ToggleMessage;
                                            ParsableByteArray parsableByteArray10 = cueBuilder.ColorUtils;
                                            byte[] bArr7 = parsableByteArray10.IsEnabledMessage;
                                            int i17 = parsableByteArray10.ColorUtils;
                                            parsableByteArray10.ColorUtils = i17 + 1;
                                            i5 = iArr2[bArr7[i17] & 255];
                                        }
                                        i3 = i4 + i12;
                                        Arrays.fill(iArr, i12, i3, i5);
                                    }
                                }
                                i12 = i3;
                            }
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, cueBuilder.FlutterError, cueBuilder.ColorUtilsCompanion, Bitmap.Config.ARGB_8888);
                            Cue.Builder builder = new Cue.Builder();
                            builder.FlutterError = bitmapCreateBitmap;
                            builder.ToggleMessageCompanion = cueBuilder.IsEnabledMessage / cueBuilder.ToggleMessageCompanion;
                            builder.WakelockPlusApiCompanion = 0;
                            builder.ColorUtilsCompanion = cueBuilder.IsEnabledMessageCompanion / cueBuilder.WakelockPlusApiCompanion;
                            builder.IsEnabledMessage = 0;
                            builder.ColorUtils = 0;
                            builder.ToggleMessage = cueBuilder.FlutterError / cueBuilder.ToggleMessageCompanion;
                            builder.IsEnabledMessageCompanion = cueBuilder.ColorUtilsCompanion / cueBuilder.WakelockPlusApiCompanion;
                            cueColorUtilsCompanion = builder.ColorUtilsCompanion();
                        }
                        cueBuilder.ColorUtilsCompanion();
                    }
                    Assertions.ColorUtilsCompanion(i10 >= 0 && i10 <= parsableByteArray5.ColorUtilsCompanion);
                    parsableByteArray5.ColorUtils = i10;
                }
                if (cueColorUtilsCompanion != null) {
                    arrayList.add(cueColorUtilsCompanion);
                }
            } else {
                consumer.FlutterError(new CuesWithTiming(arrayList, C.TIME_UNSET, C.TIME_UNSET));
                return;
            }
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final /* synthetic */ void ColorUtils() {
        SubtitleParser.CC.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final /* synthetic */ Subtitle FlutterError(byte[] bArr, int i, int i2) {
        return SubtitleParser.CC.ColorUtilsCompanion(this, bArr, i, i2);
    }
}
