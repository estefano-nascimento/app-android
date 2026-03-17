package androidx.media3.extractor.ogg;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorUtil;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class OggPageHeader {
    public int ColorUtils;
    public long ColorUtilsCompanion;
    public int FlutterError;
    public long IsEnabledMessageCompanion;
    public int Messages_gKt;
    public int ToggleMessage;
    public int ToggleMessageCompanion;
    public long WakelockPlusApi;
    public long WakelockPlusApiCompanion;
    public final int[] IsEnabledMessage = new int[255];
    private final ParsableByteArray WakelockPlusApiCodec = new ParsableByteArray(255);

    OggPageHeader() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        if (r10 == (-1)) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
    
        if (r9.ColorUtilsCompanion() >= r10) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        if (r9.FlutterError(1) != (-1)) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean FlutterError(androidx.media3.extractor.ExtractorInput r9, long r10) throws java.io.IOException {
        /*
            r8 = this;
            long r0 = r9.ColorUtilsCompanion()
            long r2 = r9.FlutterError()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = r1
        L11:
            androidx.media3.common.util.Assertions.ColorUtilsCompanion(r0)
            androidx.media3.common.util.ParsableByteArray r0 = r8.WakelockPlusApiCodec
            r3 = 4
            r0.ColorUtilsCompanion(r3)
        L1a:
            r4 = -1
            int r0 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r0 == 0) goto L2b
            long r4 = r9.ColorUtilsCompanion()
            r6 = 4
            long r4 = r4 + r6
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 >= 0) goto L58
        L2b:
            androidx.media3.common.util.ParsableByteArray r4 = r8.WakelockPlusApiCodec
            byte[] r4 = r4.IsEnabledMessage
            boolean r4 = androidx.media3.extractor.ExtractorUtil.IsEnabledMessage(r9, r4, r3, r2)
            if (r4 == 0) goto L58
            androidx.media3.common.util.ParsableByteArray r0 = r8.WakelockPlusApiCodec
            int r4 = r0.ColorUtilsCompanion
            if (r4 < 0) goto L3d
            r4 = r2
            goto L3e
        L3d:
            r4 = r1
        L3e:
            androidx.media3.common.util.Assertions.ColorUtilsCompanion(r4)
            r0.ColorUtils = r1
            androidx.media3.common.util.ParsableByteArray r0 = r8.WakelockPlusApiCodec
            long r4 = r0.ICustomTabsCallbackDefault()
            r6 = 1332176723(0x4f676753, double:6.58182753E-315)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L54
            r9.IsEnabledMessageCompanion()
            return r2
        L54:
            r9.IsEnabledMessageCompanion(r2)
            goto L1a
        L58:
            if (r0 == 0) goto L62
            long r3 = r9.ColorUtilsCompanion()
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r3 >= 0) goto L69
        L62:
            int r3 = r9.FlutterError(r2)
            r4 = -1
            if (r3 != r4) goto L58
        L69:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.ogg.OggPageHeader.FlutterError(androidx.media3.extractor.ExtractorInput, long):boolean");
    }

    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput, boolean z) throws IOException {
        ColorUtils();
        this.WakelockPlusApiCodec.ColorUtilsCompanion(27);
        if (!ExtractorUtil.IsEnabledMessage(extractorInput, this.WakelockPlusApiCodec.IsEnabledMessage, 27, z) || this.WakelockPlusApiCodec.ICustomTabsCallbackDefault() != 1332176723) {
            return false;
        }
        ParsableByteArray parsableByteArray = this.WakelockPlusApiCodec;
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i + 1;
        int i2 = bArr[i] & 255;
        this.ToggleMessageCompanion = i2;
        if (i2 != 0) {
            if (z) {
                return false;
            }
            throw ParserException.IsEnabledMessageCompanion("unsupported bit stream revision");
        }
        ParsableByteArray parsableByteArray2 = this.WakelockPlusApiCodec;
        byte[] bArr2 = parsableByteArray2.IsEnabledMessage;
        int i3 = parsableByteArray2.ColorUtils;
        parsableByteArray2.ColorUtils = i3 + 1;
        this.Messages_gKt = bArr2[i3] & 255;
        this.ColorUtilsCompanion = this.WakelockPlusApiCodec.ColorUtilsCompanion();
        this.WakelockPlusApiCompanion = this.WakelockPlusApiCodec.WakelockPlusApiCompanion();
        this.WakelockPlusApi = this.WakelockPlusApiCodec.WakelockPlusApiCompanion();
        this.IsEnabledMessageCompanion = this.WakelockPlusApiCodec.WakelockPlusApiCompanion();
        ParsableByteArray parsableByteArray3 = this.WakelockPlusApiCodec;
        byte[] bArr3 = parsableByteArray3.IsEnabledMessage;
        int i4 = parsableByteArray3.ColorUtils;
        parsableByteArray3.ColorUtils = i4 + 1;
        int i5 = bArr3[i4] & 255;
        this.ToggleMessage = i5;
        this.FlutterError = i5 + 27;
        this.WakelockPlusApiCodec.ColorUtilsCompanion(i5);
        if (!ExtractorUtil.IsEnabledMessage(extractorInput, this.WakelockPlusApiCodec.IsEnabledMessage, this.ToggleMessage, z)) {
            return false;
        }
        for (int i6 = 0; i6 < this.ToggleMessage; i6++) {
            int[] iArr = this.IsEnabledMessage;
            ParsableByteArray parsableByteArray4 = this.WakelockPlusApiCodec;
            byte[] bArr4 = parsableByteArray4.IsEnabledMessage;
            int i7 = parsableByteArray4.ColorUtils;
            parsableByteArray4.ColorUtils = i7 + 1;
            iArr[i6] = bArr4[i7] & 255;
            this.ColorUtils += this.IsEnabledMessage[i6];
        }
        return true;
    }

    public final void ColorUtils() {
        this.ToggleMessageCompanion = 0;
        this.Messages_gKt = 0;
        this.ColorUtilsCompanion = 0L;
        this.WakelockPlusApiCompanion = 0L;
        this.WakelockPlusApi = 0L;
        this.IsEnabledMessageCompanion = 0L;
        this.ToggleMessage = 0;
        this.FlutterError = 0;
        this.ColorUtils = 0;
    }
}
