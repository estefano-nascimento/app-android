package androidx.media3.common.util;

import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableSet;
import com.google.common.primitives.Chars;
import com.google.errorprone.annotations.CheckReturnValue;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
@CheckReturnValue
public final class ParsableByteArray {
    private static final char[] FlutterError = {'\r', '\n'};
    private static final char[] IsEnabledMessageCompanion = {'\n'};
    private static final ImmutableSet<Charset> WakelockPlusApiCompanion = ImmutableSet.of(Charsets.US_ASCII, Charsets.UTF_8, Charsets.UTF_16, Charsets.UTF_16BE, Charsets.UTF_16LE);
    public int ColorUtils;
    public int ColorUtilsCompanion;
    public byte[] IsEnabledMessage;

    public ParsableByteArray() {
        this.IsEnabledMessage = Util.ColorUtilsCompanion;
    }

    public ParsableByteArray(int i) {
        this.IsEnabledMessage = new byte[i];
        this.ColorUtilsCompanion = i;
    }

    public ParsableByteArray(byte[] bArr) {
        this.IsEnabledMessage = bArr;
        this.ColorUtilsCompanion = bArr.length;
    }

    public ParsableByteArray(byte[] bArr, int i) {
        this.IsEnabledMessage = bArr;
        this.ColorUtilsCompanion = i;
    }

    public final void ColorUtilsCompanion(int i) {
        byte[] bArr = this.IsEnabledMessage;
        if (bArr.length < i) {
            bArr = new byte[i];
        }
        this.IsEnabledMessage = bArr;
        this.ColorUtilsCompanion = i;
        this.ColorUtils = 0;
    }

    public final void IsEnabledMessage(int i) {
        Assertions.ColorUtilsCompanion(i >= 0 && i <= this.ColorUtilsCompanion);
        this.ColorUtils = i;
    }

    public final void IsEnabledMessageCompanion(int i) {
        int i2 = this.ColorUtils + i;
        Assertions.ColorUtilsCompanion(i2 >= 0 && i2 <= this.ColorUtilsCompanion);
        this.ColorUtils = i2;
    }

    public final void IsEnabledMessageCompanion(byte[] bArr, int i, int i2) {
        System.arraycopy(this.IsEnabledMessage, this.ColorUtils, bArr, i, i2);
        this.ColorUtils += i2;
    }

    public final char IsEnabledMessage(Charset charset) {
        boolean zContains = WakelockPlusApiCompanion.contains(charset);
        StringBuilder sb = new StringBuilder("Unsupported charset: ");
        sb.append(charset);
        Assertions.FlutterError(zContains, sb.toString());
        return (char) (ColorUtilsCompanion(charset) >> 16);
    }

    public final int WakelockPlusApiCodec() {
        byte[] bArr = this.IsEnabledMessage;
        int i = this.ColorUtils;
        this.ColorUtils = i + 1;
        return bArr[i] & 255;
    }

    public final int _CREATION() {
        byte[] bArr = this.IsEnabledMessage;
        int i = this.ColorUtils;
        byte b = bArr[i];
        this.ColorUtils = i + 2;
        return (bArr[i + 1] & 255) | ((b & 255) << 8);
    }

    public final int ToggleMessageCompanion() {
        byte[] bArr = this.IsEnabledMessage;
        int i = this.ColorUtils;
        byte b = bArr[i];
        this.ColorUtils = i + 2;
        return ((bArr[i + 1] & 255) << 8) | (b & 255);
    }

    public final short WakelockPlusApiCompanionExternalSyntheticLambda1() {
        byte[] bArr = this.IsEnabledMessage;
        int i = this.ColorUtils;
        byte b = bArr[i];
        this.ColorUtils = i + 2;
        return (short) ((bArr[i + 1] & 255) | ((b & 255) << 8));
    }

    public final short ToggleMessage() {
        byte[] bArr = this.IsEnabledMessage;
        int i = this.ColorUtils;
        byte b = bArr[i];
        this.ColorUtils = i + 2;
        return (short) (((bArr[i + 1] & 255) << 8) | (b & 255));
    }

    public final int CoroutineDebuggingKt() {
        byte[] bArr = this.IsEnabledMessage;
        int i = this.ColorUtils;
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        this.ColorUtils = i + 3;
        return (bArr[i + 2] & 255) | ((b2 & 255) << 8) | ((b & 255) << 16);
    }

    public final long ICustomTabsCallbackDefault() {
        byte[] bArr = this.IsEnabledMessage;
        int i = this.ColorUtils;
        long j = bArr[i];
        long j2 = bArr[i + 1];
        long j3 = bArr[i + 2];
        this.ColorUtils = i + 4;
        return (((long) bArr[i + 3]) & 255) | ((j & 255) << 24) | ((j2 & 255) << 16) | ((j3 & 255) << 8);
    }

    public final long WakelockPlusApiCompanion() {
        byte[] bArr = this.IsEnabledMessage;
        int i = this.ColorUtils;
        long j = bArr[i];
        long j2 = bArr[i + 1];
        long j3 = bArr[i + 2];
        this.ColorUtils = i + 4;
        return ((((long) bArr[i + 3]) & 255) << 24) | (j & 255) | ((j2 & 255) << 8) | ((j3 & 255) << 16);
    }

    public final int FlutterError() {
        byte[] bArr = this.IsEnabledMessage;
        int i = this.ColorUtils;
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        byte b3 = bArr[i + 2];
        this.ColorUtils = i + 4;
        return (bArr[i + 3] & 255) | ((b2 & 255) << 16) | ((b & 255) << 24) | ((b3 & 255) << 8);
    }

    public final int IsEnabledMessageCompanion() {
        byte[] bArr = this.IsEnabledMessage;
        int i = this.ColorUtils;
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        byte b3 = bArr[i + 2];
        this.ColorUtils = i + 4;
        return ((bArr[i + 3] & 255) << 24) | ((b2 & 255) << 8) | (b & 255) | ((b3 & 255) << 16);
    }

    public final long WakelockPlusApi() {
        byte[] bArr = this.IsEnabledMessage;
        int i = this.ColorUtils;
        long j = bArr[i];
        long j2 = bArr[i + 1];
        long j3 = bArr[i + 2];
        long j4 = bArr[i + 3];
        long j5 = bArr[i + 4];
        long j6 = bArr[i + 5];
        long j7 = bArr[i + 6];
        this.ColorUtils = i + 8;
        return (((long) bArr[i + 7]) & 255) | ((j & 255) << 56) | ((j2 & 255) << 48) | ((j3 & 255) << 40) | ((j4 & 255) << 32) | ((j5 & 255) << 24) | ((j6 & 255) << 16) | ((j7 & 255) << 8);
    }

    public final long ColorUtilsCompanion() {
        byte[] bArr = this.IsEnabledMessage;
        int i = this.ColorUtils;
        long j = bArr[i];
        long j2 = bArr[i + 1];
        long j3 = bArr[i + 2];
        long j4 = bArr[i + 3];
        long j5 = bArr[i + 4];
        long j6 = bArr[i + 5];
        long j7 = bArr[i + 6];
        this.ColorUtils = i + 8;
        return ((((long) bArr[i + 7]) & 255) << 56) | (j & 255) | ((j2 & 255) << 8) | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((j5 & 255) << 32) | ((j6 & 255) << 40) | ((j7 & 255) << 48);
    }

    public final int ArtificialStackFrames() {
        byte[] bArr = this.IsEnabledMessage;
        int i = this.ColorUtils;
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        this.ColorUtils = i + 4;
        return (b2 & 255) | ((b & 255) << 8);
    }

    public final int WakelockPlusApiCompanionExternalSyntheticLambda0() {
        byte[] bArr = this.IsEnabledMessage;
        int i = this.ColorUtils;
        int i2 = bArr[i] & 255;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 14) | (i2 << 21) | ((bArr[i + 2] & 255) << 7);
        this.ColorUtils = i + 4;
        return (bArr[i3] & 255) | i4;
    }

    public final int _BOUNDARY() {
        int iFlutterError = FlutterError();
        if (iFlutterError >= 0) {
            return iFlutterError;
        }
        StringBuilder sb = new StringBuilder("Top bit not zero: ");
        sb.append(iFlutterError);
        throw new IllegalStateException(sb.toString());
    }

    public final int Messages_gKt() {
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (iIsEnabledMessageCompanion >= 0) {
            return iIsEnabledMessageCompanion;
        }
        StringBuilder sb = new StringBuilder("Top bit not zero: ");
        sb.append(iIsEnabledMessageCompanion);
        throw new IllegalStateException(sb.toString());
    }

    public final long ICustomTabsCallback() {
        long jWakelockPlusApi = WakelockPlusApi();
        if (jWakelockPlusApi >= 0) {
            return jWakelockPlusApi;
        }
        StringBuilder sb = new StringBuilder("Top bit not zero: ");
        sb.append(jWakelockPlusApi);
        throw new IllegalStateException(sb.toString());
    }

    public final String FlutterError(int i) {
        String str = new String(this.IsEnabledMessage, this.ColorUtils, i, Charsets.UTF_8);
        this.ColorUtils += i;
        return str;
    }

    public final String ColorUtils(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = this.ColorUtils;
        int i3 = (i2 + i) - 1;
        String strColorUtilsCompanion = Util.ColorUtilsCompanion(this.IsEnabledMessage, i2, (i3 >= this.ColorUtilsCompanion || this.IsEnabledMessage[i3] != 0) ? i : i - 1);
        this.ColorUtils += i;
        return strColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String IsEnabledMessageCompanion(java.nio.charset.Charset r5) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.common.util.ParsableByteArray.IsEnabledMessageCompanion(java.nio.charset.Charset):java.lang.String");
    }

    public final long ICustomTabsCallbackStub() {
        int i;
        int i2;
        long j = this.IsEnabledMessage[this.ColorUtils];
        int i3 = 7;
        while (true) {
            if (i3 < 0) {
                break;
            }
            int i4 = 1 << i3;
            if ((((long) i4) & j) != 0) {
                i3--;
            } else if (i3 < 6) {
                j &= (long) (i4 - 1);
                i2 = 7 - i3;
            } else if (i3 == 7) {
                i2 = 1;
            }
        }
        i2 = 0;
        if (i2 == 0) {
            StringBuilder sb = new StringBuilder("Invalid UTF-8 sequence first byte: ");
            sb.append(j);
            throw new NumberFormatException(sb.toString());
        }
        for (i = 1; i < i2; i++) {
            byte b = this.IsEnabledMessage[this.ColorUtils + i];
            if ((b & 192) != 128) {
                StringBuilder sb2 = new StringBuilder("Invalid UTF-8 sequence continuation byte: ");
                sb2.append(j);
                throw new NumberFormatException(sb2.toString());
            }
            j = (j << 6) | ((long) (b & 63));
        }
        this.ColorUtils += i2;
        return j;
    }

    private char ColorUtilsCompanion(Charset charset, char[] cArr) {
        int iColorUtilsCompanion = ColorUtilsCompanion(charset);
        if (iColorUtilsCompanion == 0) {
            return (char) 0;
        }
        char c = (char) (iColorUtilsCompanion >> 16);
        if (!Chars.contains(cArr, c)) {
            return (char) 0;
        }
        this.ColorUtils += iColorUtilsCompanion & 65535;
        return c;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int ColorUtilsCompanion(java.nio.charset.Charset r5) {
        /*
            r4 = this;
            java.nio.charset.Charset r0 = com.google.common.base.Charsets.UTF_8
            boolean r0 = r5.equals(r0)
            r1 = 1
            if (r0 != 0) goto L11
            java.nio.charset.Charset r0 = com.google.common.base.Charsets.US_ASCII
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L27
        L11:
            int r0 = r4.ColorUtilsCompanion
            int r2 = r4.ColorUtils
            int r0 = r0 - r2
            if (r0 <= 0) goto L27
            byte[] r5 = r4.IsEnabledMessage
            r5 = r5[r2]
            int r5 = com.google.common.primitives.UnsignedBytes.toInt(r5)
            long r2 = (long) r5
            char r5 = com.google.common.primitives.Chars.checkedCast(r2)
            byte r5 = (byte) r5
            goto L68
        L27:
            java.nio.charset.Charset r0 = com.google.common.base.Charsets.UTF_16
            boolean r0 = r5.equals(r0)
            r2 = 2
            if (r0 != 0) goto L38
            java.nio.charset.Charset r0 = com.google.common.base.Charsets.UTF_16BE
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L4b
        L38:
            int r0 = r4.ColorUtilsCompanion
            int r3 = r4.ColorUtils
            int r0 = r0 - r3
            if (r0 < r2) goto L4b
            byte[] r5 = r4.IsEnabledMessage
            r0 = r5[r3]
            int r3 = r3 + r1
            r5 = r5[r3]
            char r5 = com.google.common.primitives.Chars.fromBytes(r0, r5)
            goto L66
        L4b:
            java.nio.charset.Charset r0 = com.google.common.base.Charsets.UTF_16LE
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L71
            int r5 = r4.ColorUtilsCompanion
            int r0 = r4.ColorUtils
            int r5 = r5 - r0
            if (r5 < r2) goto L71
            byte[] r5 = r4.IsEnabledMessage
            int r1 = r0 + 1
            r1 = r5[r1]
            r5 = r5[r0]
            char r5 = com.google.common.primitives.Chars.fromBytes(r1, r5)
        L66:
            byte r5 = (byte) r5
            r1 = r2
        L68:
            long r2 = (long) r5
            char r5 = com.google.common.primitives.Chars.checkedCast(r2)
            int r5 = r5 << 16
            int r5 = r5 + r1
            return r5
        L71:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.common.util.ParsableByteArray.ColorUtilsCompanion(java.nio.charset.Charset):int");
    }

    public final String WakelockPlusApiCompanioncodec2() {
        int i = this.ColorUtilsCompanion;
        int i2 = this.ColorUtils;
        if (i - i2 == 0) {
            return null;
        }
        while (i2 < this.ColorUtilsCompanion && this.IsEnabledMessage[i2] != 0) {
            i2++;
        }
        byte[] bArr = this.IsEnabledMessage;
        int i3 = this.ColorUtils;
        String strColorUtilsCompanion = Util.ColorUtilsCompanion(bArr, i3, i2 - i3);
        this.ColorUtils = i2;
        if (i2 < this.ColorUtilsCompanion) {
            this.ColorUtils = i2 + 1;
        }
        return strColorUtilsCompanion;
    }

    public final Charset ICustomTabsService() {
        int i = this.ColorUtilsCompanion;
        int i2 = this.ColorUtils;
        if (i - i2 >= 3) {
            byte[] bArr = this.IsEnabledMessage;
            if (bArr[i2] == -17 && bArr[i2 + 1] == -69 && bArr[i2 + 2] == -65) {
                this.ColorUtils = i2 + 3;
                return Charsets.UTF_8;
            }
        }
        if (i - i2 < 2) {
            return null;
        }
        byte[] bArr2 = this.IsEnabledMessage;
        byte b = bArr2[i2];
        if (b == -2 && bArr2[i2 + 1] == -1) {
            this.ColorUtils = i2 + 2;
            return Charsets.UTF_16BE;
        }
        if (b != -1 || bArr2[i2 + 1] != -2) {
            return null;
        }
        this.ColorUtils = i2 + 2;
        return Charsets.UTF_16LE;
    }

    public final int IsEnabledMessage() {
        return this.ColorUtils;
    }

    public final byte[] ColorUtils() {
        return this.IsEnabledMessage;
    }
}
