package androidx.media3.extractor;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class Ac3Util {
    private static final int[] ColorUtils = {1, 2, 3, 6};
    private static final int[] IsEnabledMessage = {com.appsamurai.storyly.exoplayer2.extractor.audio.OpusUtil.SAMPLE_RATE, 44100, 32000};
    private static final int[] IsEnabledMessageCompanion = {24000, 22050, com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND};
    private static final int[] ColorUtilsCompanion = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] FlutterError = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};
    private static final int[] ToggleMessage = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static final class SyncFrameInfo {
        public final int ColorUtils;
        public final int ColorUtilsCompanion;
        public final String FlutterError;
        public final int IsEnabledMessage;
        public final int IsEnabledMessageCompanion;
        public final int WakelockPlusApi;
        public final int WakelockPlusApiCompanion;

        /* JADX INFO: loaded from: classes2.dex */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface StreamType {
        }

        /* synthetic */ SyncFrameInfo(String str, int i, int i2, int i3, int i4, int i5, int i6, byte b) {
            this(str, i, i2, i3, i4, i5, i6);
        }

        private SyncFrameInfo(String str, int i, int i2, int i3, int i4, int i5, int i6) {
            this.FlutterError = str;
            this.WakelockPlusApiCompanion = i;
            this.IsEnabledMessage = i2;
            this.WakelockPlusApi = i3;
            this.ColorUtilsCompanion = i4;
            this.ColorUtils = i5;
            this.IsEnabledMessageCompanion = i6;
        }
    }

    public static Format IsEnabledMessage(ParsableByteArray parsableByteArray, String str, String str2, DrmInitData drmInitData) {
        ParsableBitArray parsableBitArray = new ParsableBitArray();
        parsableBitArray.FlutterError(parsableByteArray);
        int i = IsEnabledMessage[parsableBitArray.IsEnabledMessage(2)];
        parsableBitArray.ColorUtils(8);
        int i2 = ColorUtilsCompanion[parsableBitArray.IsEnabledMessage(3)];
        if (parsableBitArray.IsEnabledMessage(1) != 0) {
            i2++;
        }
        int i3 = FlutterError[parsableBitArray.IsEnabledMessage(5)] * 1000;
        if (parsableBitArray.IsEnabledMessage != 0) {
            parsableBitArray.IsEnabledMessage = 0;
            parsableBitArray.FlutterError++;
            parsableBitArray.FlutterError();
        }
        Assertions.FlutterError(parsableBitArray.IsEnabledMessage == 0);
        int i4 = parsableBitArray.FlutterError;
        Assertions.ColorUtilsCompanion(i4 >= 0 && i4 <= parsableByteArray.ColorUtilsCompanion);
        parsableByteArray.ColorUtils = i4;
        Format.Builder builder = new Format.Builder();
        builder.WakelockPlusApiCompanioncodec2 = str;
        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AC3);
        builder.FlutterError = i2;
        builder.ICustomTabsServiceStubProxy = i;
        builder.Messages_gKt = drmInitData;
        builder._BOUNDARY = str2;
        builder.IsEnabledMessageCompanion = i3;
        builder.ICustomTabsServiceDefault = i3;
        return new Format(builder, (byte) 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.media3.common.Format IsEnabledMessageCompanion(androidx.media3.common.util.ParsableByteArray r8, java.lang.String r9, java.lang.String r10, androidx.media3.common.DrmInitData r11) {
        /*
            androidx.media3.common.util.ParsableBitArray r0 = new androidx.media3.common.util.ParsableBitArray
            r0.<init>()
            r0.FlutterError(r8)
            r1 = 13
            int r1 = r0.IsEnabledMessage(r1)
            r2 = 3
            r0.ColorUtils(r2)
            r3 = 2
            int r3 = r0.IsEnabledMessage(r3)
            int[] r4 = androidx.media3.extractor.Ac3Util.IsEnabledMessage
            r3 = r4[r3]
            r4 = 10
            r0.ColorUtils(r4)
            int[] r4 = androidx.media3.extractor.Ac3Util.ColorUtilsCompanion
            int r5 = r0.IsEnabledMessage(r2)
            r4 = r4[r5]
            r5 = 1
            int r6 = r0.IsEnabledMessage(r5)
            if (r6 == 0) goto L31
            int r4 = r4 + 1
        L31:
            r0.ColorUtils(r2)
            r2 = 4
            int r2 = r0.IsEnabledMessage(r2)
            r0.ColorUtils(r5)
            if (r2 <= 0) goto L4d
            r2 = 6
            r0.ColorUtils(r2)
            int r2 = r0.IsEnabledMessage(r5)
            if (r2 == 0) goto L4a
            int r4 = r4 + 2
        L4a:
            r0.ColorUtils(r5)
        L4d:
            int r2 = r0.ColorUtilsCompanion
            int r6 = r0.FlutterError
            int r2 = r2 - r6
            int r2 = r2 * 8
            int r6 = r0.IsEnabledMessage
            int r2 = r2 - r6
            r6 = 7
            if (r2 <= r6) goto L66
            r0.ColorUtils(r6)
            int r2 = r0.IsEnabledMessage(r5)
            if (r2 == 0) goto L66
            java.lang.String r2 = "audio/eac3-joc"
            goto L68
        L66:
            java.lang.String r2 = "audio/eac3"
        L68:
            int r6 = r0.IsEnabledMessage
            r7 = 0
            if (r6 == 0) goto L77
            r0.IsEnabledMessage = r7
            int r6 = r0.FlutterError
            int r6 = r6 + r5
            r0.FlutterError = r6
            r0.FlutterError()
        L77:
            int r6 = r0.IsEnabledMessage
            if (r6 != 0) goto L7d
            r6 = r5
            goto L7e
        L7d:
            r6 = r7
        L7e:
            androidx.media3.common.util.Assertions.FlutterError(r6)
            int r0 = r0.FlutterError
            if (r0 < 0) goto L8a
            int r6 = r8.ColorUtilsCompanion
            if (r0 > r6) goto L8a
            goto L8b
        L8a:
            r5 = r7
        L8b:
            androidx.media3.common.util.Assertions.ColorUtilsCompanion(r5)
            r8.ColorUtils = r0
            androidx.media3.common.Format$Builder r8 = new androidx.media3.common.Format$Builder
            r8.<init>()
            r8.WakelockPlusApiCompanioncodec2 = r9
            java.lang.String r9 = androidx.media3.common.MimeTypes.ArtificialStackFrames(r2)
            r8.IEngagementSignalsCallback = r9
            r8.FlutterError = r4
            r8.ICustomTabsServiceStubProxy = r3
            r8.Messages_gKt = r11
            r8._BOUNDARY = r10
            int r1 = r1 * 1000
            r8.ICustomTabsServiceDefault = r1
            androidx.media3.common.Format r9 = new androidx.media3.common.Format
            r9.<init>(r8, r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.Ac3Util.IsEnabledMessageCompanion(androidx.media3.common.util.ParsableByteArray, java.lang.String, java.lang.String, androidx.media3.common.DrmInitData):androidx.media3.common.Format");
    }

    public static int IsEnabledMessageCompanion(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b = bArr[4];
        return ColorUtilsCompanion((b & 192) >> 6, b & 63);
    }

    public static int IsEnabledMessage(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return ColorUtils[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static int IsEnabledMessageCompanion(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        for (int i = iPosition; i <= iLimit - 10; i++) {
            if ((Util.FlutterError(byteBuffer, i + 4) & (-2)) == -126718022) {
                return i - iPosition;
            }
        }
        return -1;
    }

    public static int ColorUtils(byte[] bArr) {
        if (bArr[4] != -8 || bArr[5] != 114 || bArr[6] != 111) {
            return 0;
        }
        byte b = bArr[7];
        if ((b & 254) == 186) {
            return 40 << ((bArr[(b & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
        }
        return 0;
    }

    public static int IsEnabledMessage(ByteBuffer byteBuffer, int i) {
        boolean z = (byteBuffer.get((byteBuffer.position() + i) + 7) & 255) == 187;
        return 40 << ((byteBuffer.get((byteBuffer.position() + i) + (z ? 9 : 8)) >> 4) & 7);
    }

    private static int ColorUtilsCompanion(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0) {
            return -1;
        }
        int[] iArr = IsEnabledMessage;
        if (i >= iArr.length || i2 < 0) {
            return -1;
        }
        int[] iArr2 = ToggleMessage;
        if (i3 >= iArr2.length) {
            return -1;
        }
        int i4 = iArr[i];
        if (i4 == 44100) {
            return (iArr2[i3] + (i2 % 2)) * 2;
        }
        int i5 = FlutterError[i3];
        return i4 == 32000 ? i5 * 6 : i5 * 4;
    }

    private Ac3Util() {
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.media3.extractor.Ac3Util.SyncFrameInfo FlutterError(androidx.media3.common.util.ParsableBitArray r30) {
        /*
            Method dump skipped, instruction units count: 672
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.Ac3Util.FlutterError(androidx.media3.common.util.ParsableBitArray):androidx.media3.extractor.Ac3Util$SyncFrameInfo");
    }
}
