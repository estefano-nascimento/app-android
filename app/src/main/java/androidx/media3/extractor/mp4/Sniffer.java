package androidx.media3.extractor.mp4;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.SniffFailure;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class Sniffer {
    private static final int[] IsEnabledMessage = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, com.appsamurai.storyly.exoplayer2.extractor.extractor.mp4.Atom.TYPE_avc1, com.appsamurai.storyly.exoplayer2.extractor.extractor.mp4.Atom.TYPE_hvc1, com.appsamurai.storyly.exoplayer2.extractor.extractor.mp4.Atom.TYPE_hev1, com.appsamurai.storyly.exoplayer2.extractor.extractor.mp4.Atom.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, com.appsamurai.storyly.exoplayer2.extractor.extractor.mp4.Sniffer.BRAND_QUICKTIME, 1297305174, 1684175153, 1769172332, 1885955686};

    public static SniffFailure FlutterError(ExtractorInput extractorInput) throws IOException {
        return ColorUtilsCompanion(extractorInput, true, false);
    }

    public static SniffFailure ColorUtilsCompanion(ExtractorInput extractorInput, boolean z) throws IOException {
        return ColorUtilsCompanion(extractorInput, false, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static SniffFailure ColorUtilsCompanion(ExtractorInput extractorInput, boolean z, boolean z2) throws IOException {
        int i;
        int i2;
        int i3;
        long jWakelockPlusApi;
        int i4;
        long j;
        int i5;
        boolean z3;
        int[] iArr;
        long jColorUtils = extractorInput.ColorUtils();
        long j2 = -1;
        long j3 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        if (jColorUtils != -1 && jColorUtils <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j3 = jColorUtils;
        }
        int i6 = (int) j3;
        ParsableByteArray parsableByteArray = new ParsableByteArray(64);
        int i7 = 0;
        int i8 = 0;
        boolean z4 = false;
        while (i8 < i6) {
            parsableByteArray.ColorUtilsCompanion(8);
            if (!extractorInput.ColorUtils(parsableByteArray.IsEnabledMessage, i7, 8, true)) {
                break;
            }
            long jICustomTabsCallbackDefault = parsableByteArray.ICustomTabsCallbackDefault();
            int iFlutterError = parsableByteArray.FlutterError();
            if (jICustomTabsCallbackDefault == 1) {
                extractorInput.IsEnabledMessageCompanion(parsableByteArray.IsEnabledMessage, 8, 8);
                i3 = 16;
                Assertions.ColorUtilsCompanion(16 <= parsableByteArray.IsEnabledMessage.length ? 1 : i7);
                parsableByteArray.ColorUtilsCompanion = 16;
                i2 = i8;
                jWakelockPlusApi = parsableByteArray.WakelockPlusApi();
            } else {
                if (jICustomTabsCallbackDefault == 0) {
                    long jColorUtils2 = extractorInput.ColorUtils();
                    if (jColorUtils2 != j2) {
                        jICustomTabsCallbackDefault = (jColorUtils2 - extractorInput.FlutterError()) + 8;
                    }
                }
                i2 = i8;
                i3 = 8;
                jWakelockPlusApi = jICustomTabsCallbackDefault;
            }
            long j4 = i3;
            if (jWakelockPlusApi < j4) {
                return new AtomSizeTooSmallSniffFailure(iFlutterError, jWakelockPlusApi, i3);
            }
            int i9 = i2 + i3;
            if (iFlutterError == 1836019574) {
                i6 += (int) jWakelockPlusApi;
                if (jColorUtils == -1 || i6 <= jColorUtils) {
                    j = jColorUtils;
                } else {
                    j = jColorUtils;
                    i6 = (int) jColorUtils;
                }
                i8 = i9;
                i5 = 0;
            } else {
                if (iFlutterError == 1836019558 || iFlutterError == 1836475768) {
                    i = 1;
                    break;
                }
                if (iFlutterError == 1835295092) {
                    i4 = iFlutterError;
                    z4 = true;
                } else {
                    i4 = iFlutterError;
                }
                j = jColorUtils;
                if ((((long) i9) + jWakelockPlusApi) - j4 >= i6) {
                    i = 0;
                    break;
                }
                int i10 = (int) (jWakelockPlusApi - j4);
                int i11 = i9 + i10;
                int i12 = i4;
                if (i12 != 1718909296) {
                    i5 = 0;
                    if (i10 != 0) {
                        extractorInput.IsEnabledMessage(i10);
                    }
                } else {
                    if (i10 < 8) {
                        return new AtomSizeTooSmallSniffFailure(i12, i10, 8);
                    }
                    parsableByteArray.ColorUtilsCompanion(i10);
                    i5 = 0;
                    extractorInput.IsEnabledMessageCompanion(parsableByteArray.IsEnabledMessage, 0, i10);
                    int iFlutterError2 = parsableByteArray.FlutterError();
                    if (ColorUtilsCompanion(iFlutterError2, z2)) {
                        z4 = true;
                    }
                    parsableByteArray.IsEnabledMessageCompanion(4);
                    int i13 = (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils) / 4;
                    if (!z4 && i13 > 0) {
                        iArr = new int[i13];
                        int i14 = 0;
                        while (true) {
                            if (i14 >= i13) {
                                z3 = z4;
                                break;
                            }
                            int iFlutterError3 = parsableByteArray.FlutterError();
                            iArr[i14] = iFlutterError3;
                            if (ColorUtilsCompanion(iFlutterError3, z2)) {
                                z3 = true;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        z3 = z4;
                        iArr = null;
                    }
                    if (!z3) {
                        return new UnsupportedBrandsSniffFailure(iFlutterError2, iArr);
                    }
                    z4 = z3;
                }
                i8 = i11;
            }
            i7 = i5;
            jColorUtils = j;
            j2 = -1;
        }
        i = i7;
        if (!z4) {
            return NoDeclaredBrandSniffFailure.IsEnabledMessage;
        }
        if (z == i) {
            return null;
        }
        if (i != 0) {
            return IncorrectFragmentationSniffFailure.IsEnabledMessageCompanion;
        }
        return IncorrectFragmentationSniffFailure.ColorUtilsCompanion;
    }

    private static boolean ColorUtilsCompanion(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579 && z) {
            return true;
        }
        for (int i2 : IsEnabledMessage) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    private Sniffer() {
    }
}
