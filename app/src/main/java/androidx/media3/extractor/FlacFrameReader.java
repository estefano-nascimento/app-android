package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class FlacFrameReader {

    public static final class SampleNumberHolder {
        public long IsEnabledMessage;
    }

    public static boolean IsEnabledMessage(ExtractorInput extractorInput, FlacStreamMetadata flacStreamMetadata, int i, SampleNumberHolder sampleNumberHolder) throws IOException {
        long jFlutterError = extractorInput.FlutterError();
        byte[] bArr = new byte[2];
        boolean z = false;
        extractorInput.IsEnabledMessageCompanion(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i) {
            extractorInput.IsEnabledMessageCompanion();
            extractorInput.IsEnabledMessage((int) (jFlutterError - extractorInput.ColorUtilsCompanion()));
            return false;
        }
        ParsableByteArray parsableByteArray = new ParsableByteArray(16);
        System.arraycopy(bArr, 0, parsableByteArray.IsEnabledMessage, 0, 2);
        int iColorUtils = ExtractorUtil.ColorUtils(extractorInput, parsableByteArray.IsEnabledMessage, 2, 14);
        if (iColorUtils >= 0 && iColorUtils <= parsableByteArray.IsEnabledMessage.length) {
            z = true;
        }
        Assertions.ColorUtilsCompanion(z);
        parsableByteArray.ColorUtilsCompanion = iColorUtils;
        extractorInput.IsEnabledMessageCompanion();
        extractorInput.IsEnabledMessage((int) (jFlutterError - extractorInput.ColorUtilsCompanion()));
        return ColorUtilsCompanion(parsableByteArray, flacStreamMetadata, i, sampleNumberHolder);
    }

    public static long IsEnabledMessage(ExtractorInput extractorInput, FlacStreamMetadata flacStreamMetadata) throws IOException {
        extractorInput.IsEnabledMessageCompanion();
        extractorInput.IsEnabledMessage(1);
        byte[] bArr = new byte[1];
        extractorInput.IsEnabledMessageCompanion(bArr, 0, 1);
        boolean z = (bArr[0] & 1) == 1;
        extractorInput.IsEnabledMessage(2);
        int i = z ? 7 : 6;
        ParsableByteArray parsableByteArray = new ParsableByteArray(i);
        int iColorUtils = ExtractorUtil.ColorUtils(extractorInput, parsableByteArray.IsEnabledMessage, 0, i);
        Assertions.ColorUtilsCompanion(iColorUtils >= 0 && iColorUtils <= parsableByteArray.IsEnabledMessage.length);
        parsableByteArray.ColorUtilsCompanion = iColorUtils;
        extractorInput.IsEnabledMessageCompanion();
        SampleNumberHolder sampleNumberHolder = new SampleNumberHolder();
        if (!ColorUtilsCompanion(parsableByteArray, flacStreamMetadata, z, sampleNumberHolder)) {
            throw ParserException.ColorUtils(null, null);
        }
        return sampleNumberHolder.IsEnabledMessage;
    }

    public static int IsEnabledMessageCompanion(ParsableByteArray parsableByteArray, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                byte[] bArr = parsableByteArray.IsEnabledMessage;
                int i2 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i2 + 1;
                return (bArr[i2] & 255) + 1;
            case 7:
                return parsableByteArray._CREATION() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }

    private static boolean ColorUtilsCompanion(ParsableByteArray parsableByteArray, FlacStreamMetadata flacStreamMetadata, boolean z, SampleNumberHolder sampleNumberHolder) {
        try {
            long jICustomTabsCallbackStub = parsableByteArray.ICustomTabsCallbackStub();
            if (!z) {
                jICustomTabsCallbackStub *= (long) flacStreamMetadata.ColorUtilsCompanion;
            }
            sampleNumberHolder.IsEnabledMessage = jICustomTabsCallbackStub;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    private FlacFrameReader() {
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean ColorUtilsCompanion(androidx.media3.common.util.ParsableByteArray r17, androidx.media3.extractor.FlacStreamMetadata r18, int r19, androidx.media3.extractor.FlacFrameReader.SampleNumberHolder r20) {
        /*
            r0 = r17
            r1 = r18
            int r2 = r0.ColorUtils
            long r3 = r17.ICustomTabsCallbackDefault()
            r5 = 16
            long r5 = r3 >>> r5
            r7 = r19
            long r7 = (long) r7
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            r8 = 0
            if (r7 == 0) goto L17
            return r8
        L17:
            r9 = 1
            long r5 = r5 & r9
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            r6 = 1
            if (r5 != 0) goto L21
            r5 = r6
            goto L22
        L21:
            r5 = r8
        L22:
            r7 = 12
            long r11 = r3 >> r7
            r13 = 15
            long r11 = r11 & r13
            int r11 = (int) r11
            r12 = 8
            long r15 = r3 >> r12
            long r7 = r15 & r13
            int r7 = (int) r7
            r8 = 4
            long r15 = r3 >> r8
            long r13 = r13 & r15
            int r8 = (int) r13
            long r13 = r3 >> r6
            r15 = 7
            long r13 = r13 & r15
            int r13 = (int) r13
            long r3 = r3 & r9
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 != 0) goto L43
            r3 = r6
            goto L44
        L43:
            r3 = 0
        L44:
            r4 = 7
            if (r8 > r4) goto L4d
            int r4 = r1.IsEnabledMessage
            int r4 = r4 - r6
            if (r8 != r4) goto Lc1
            goto L56
        L4d:
            r4 = 10
            if (r8 > r4) goto Lc1
            int r4 = r1.IsEnabledMessage
            r8 = 2
            if (r4 != r8) goto Lc1
        L56:
            if (r13 != 0) goto L59
            goto L60
        L59:
            int r4 = r1.IsEnabledMessageCompanion
            if (r13 == r4) goto L60
            r8 = 0
            goto Lc3
        L60:
            if (r3 != 0) goto Lc1
            r3 = r20
            boolean r3 = ColorUtilsCompanion(r0, r1, r5, r3)
            if (r3 == 0) goto Lc1
            int r3 = IsEnabledMessageCompanion(r0, r11)
            r4 = -1
            if (r3 == r4) goto Lc1
            int r4 = r1.ColorUtilsCompanion
            if (r3 > r4) goto Lc1
            int r3 = r1.ToggleMessageCompanion
            if (r7 != 0) goto L7a
            goto La6
        L7a:
            r4 = 11
            if (r7 > r4) goto L83
            int r1 = r1.WakelockPlusApi
            if (r7 == r1) goto La6
            goto Lc1
        L83:
            r1 = 12
            if (r7 != r1) goto L98
            byte[] r1 = r0.IsEnabledMessage
            int r4 = r0.ColorUtils
            int r5 = r4 + 1
            r0.ColorUtils = r5
            r1 = r1[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 * 1000
            if (r1 != r3) goto Lc1
            goto La6
        L98:
            r1 = 14
            if (r7 > r1) goto Lc1
            int r4 = r17._CREATION()
            if (r7 != r1) goto La4
            int r4 = r4 * 10
        La4:
            if (r4 != r3) goto Lc1
        La6:
            byte[] r1 = r0.IsEnabledMessage
            int r3 = r0.ColorUtils
            int r4 = r3 + 1
            r0.ColorUtils = r4
            r1 = r1[r3]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r3 = r0.ColorUtils
            byte[] r0 = r0.IsEnabledMessage
            int r3 = r3 - r6
            r4 = 0
            int r0 = androidx.media3.common.util.Util.IsEnabledMessage(r0, r2, r3, r4)
            if (r1 == r0) goto Lbf
            goto Lc2
        Lbf:
            r8 = r6
            goto Lc3
        Lc1:
            r4 = 0
        Lc2:
            r8 = r4
        Lc3:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.FlacFrameReader.ColorUtilsCompanion(androidx.media3.common.util.ParsableByteArray, androidx.media3.extractor.FlacStreamMetadata, int, androidx.media3.extractor.FlacFrameReader$SampleNumberHolder):boolean");
    }
}
