package androidx.media3.extractor;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import com.appsamurai.storyly.exoplayer2.common.PlaybackException;
import com.google.common.primitives.SignedBytes;
import com.google.logging.type.LogSeverity;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class Ac4Util {
    private static final int[] ColorUtilsCompanion = {PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT, 2000, 1920, 1601, 1600, 1001, 1000, 960, LogSeverity.EMERGENCY_VALUE, LogSeverity.EMERGENCY_VALUE, 480, 400, 400, 2048};

    public static final class SyncFrameInfo {
        public final int ColorUtils;
        public final int ColorUtilsCompanion;
        public final int FlutterError;
        public final int IsEnabledMessage;
        public final int IsEnabledMessageCompanion;

        /* synthetic */ SyncFrameInfo(int i, int i2, int i3, int i4) {
            this(i, 2, i2, i3, i4);
        }

        private SyncFrameInfo(int i, int i2, int i3, int i4, int i5) {
            this.IsEnabledMessageCompanion = i;
            this.FlutterError = 2;
            this.ColorUtilsCompanion = i3;
            this.IsEnabledMessage = i4;
            this.ColorUtils = i5;
        }
    }

    public static Format ColorUtilsCompanion(ParsableByteArray parsableByteArray, String str, String str2, DrmInitData drmInitData) {
        parsableByteArray.IsEnabledMessageCompanion(1);
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i + 1;
        int i2 = ((bArr[i] & 32) >> 5) == 1 ? com.appsamurai.storyly.exoplayer2.extractor.audio.OpusUtil.SAMPLE_RATE : 44100;
        Format.Builder builder = new Format.Builder();
        builder.WakelockPlusApiCompanioncodec2 = str;
        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AC4);
        builder.FlutterError = 2;
        builder.ICustomTabsServiceStubProxy = i2;
        builder.Messages_gKt = drmInitData;
        builder._BOUNDARY = str2;
        return new Format(builder, (byte) 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.media3.extractor.Ac4Util.SyncFrameInfo FlutterError(androidx.media3.common.util.ParsableBitArray r10) {
        /*
            r0 = 16
            int r1 = r10.IsEnabledMessage(r0)
            int r0 = r10.IsEnabledMessage(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L18
            r0 = 24
            int r0 = r10.IsEnabledMessage(r0)
            r2 = 7
            goto L19
        L18:
            r2 = r3
        L19:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L21
            int r0 = r0 + 2
        L21:
            r1 = 2
            int r2 = r10.IsEnabledMessage(r1)
            r4 = 0
            r5 = 3
            if (r2 != r5) goto L3c
            r6 = r4
        L2b:
            int r7 = r10.IsEnabledMessage(r1)
            int r6 = r6 + r7
            boolean r7 = r10.ColorUtilsCompanion()
            if (r7 != 0) goto L38
            int r2 = r2 + r6
            goto L3c
        L38:
            int r6 = r6 + 1
            int r6 = r6 << r1
            goto L2b
        L3c:
            r6 = 10
            int r6 = r10.IsEnabledMessage(r6)
            boolean r7 = r10.ColorUtilsCompanion()
            if (r7 == 0) goto L51
            int r7 = r10.IsEnabledMessage(r5)
            if (r7 <= 0) goto L51
            r10.ColorUtils(r1)
        L51:
            boolean r7 = r10.ColorUtilsCompanion()
            r8 = 48000(0xbb80, float:6.7262E-41)
            r9 = 44100(0xac44, float:6.1797E-41)
            if (r7 == 0) goto L5f
            r7 = r8
            goto L60
        L5f:
            r7 = r9
        L60:
            int r10 = r10.IsEnabledMessage(r3)
            if (r7 != r9) goto L6f
            r9 = 13
            if (r10 != r9) goto L6f
            int[] r1 = androidx.media3.extractor.Ac4Util.ColorUtilsCompanion
            r4 = r1[r10]
            goto L9b
        L6f:
            if (r7 != r8) goto L9b
            int[] r8 = androidx.media3.extractor.Ac4Util.ColorUtilsCompanion
            int r9 = r8.length
            if (r10 >= r9) goto L9b
            r4 = r8[r10]
            int r6 = r6 % 5
            r8 = 8
            r9 = 1
            if (r6 == r9) goto L94
            r9 = 11
            if (r6 == r1) goto L8f
            if (r6 == r5) goto L94
            if (r6 == r3) goto L88
            goto L9b
        L88:
            if (r10 == r5) goto L99
            if (r10 == r8) goto L99
            if (r10 != r9) goto L9b
            goto L99
        L8f:
            if (r10 == r8) goto L99
            if (r10 != r9) goto L9b
            goto L99
        L94:
            if (r10 == r5) goto L99
            if (r10 == r8) goto L99
            goto L9b
        L99:
            int r4 = r4 + 1
        L9b:
            androidx.media3.extractor.Ac4Util$SyncFrameInfo r10 = new androidx.media3.extractor.Ac4Util$SyncFrameInfo
            r10.<init>(r2, r7, r0, r4)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.Ac4Util.FlutterError(androidx.media3.common.util.ParsableBitArray):androidx.media3.extractor.Ac4Util$SyncFrameInfo");
    }

    public static int IsEnabledMessageCompanion(byte[] bArr, int i) {
        int i2 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i3 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i3 == 65535) {
            i3 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i2 = 4;
        }
        if (i == 44097) {
            i2 += 2;
        }
        return i3 + i2;
    }

    public static int IsEnabledMessage(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return FlutterError(new ParsableBitArray(bArr)).ColorUtils;
    }

    public static void IsEnabledMessage(int i, ParsableByteArray parsableByteArray) {
        parsableByteArray.ColorUtilsCompanion(7);
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        bArr[0] = -84;
        bArr[1] = SignedBytes.MAX_POWER_OF_TWO;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i >> 16) & 255);
        bArr[5] = (byte) ((i >> 8) & 255);
        bArr[6] = (byte) (i & 255);
    }

    private Ac4Util() {
    }
}
