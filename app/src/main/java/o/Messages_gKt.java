package o;

import com.google.common.base.Ascii;
import io.flutter.embedding.android.KeyboardMap;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes10.dex */
public class Messages_gKt extends FilterInputStream {
    private static final short ColorUtilsCompanion = (short) ((Math.sqrt(5.0d) - 1.0d) * Math.pow(2.0d, 15.0d));
    private int ArtificialStackFrames;
    private int ColorUtils;
    private byte[] FlutterError;
    private int ICustomTabsCallback;
    private byte[] IsEnabledMessage;
    private byte[] IsEnabledMessageCompanion;
    private int Messages_gKt;
    private int ToggleMessage;
    private int ToggleMessageCompanion;
    private int WakelockPlusApi;
    private final int WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private int WakelockPlusApiCompanioncodec2;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    public Messages_gKt(InputStream inputStream, int[] iArr, int i, byte[] bArr, int i2, int i3) throws IOException {
        this(inputStream, iArr, i, bArr, i2, i3, (byte) 0);
    }

    private Messages_gKt(InputStream inputStream, int[] iArr, int i, byte[] bArr, int i2, int i3, byte b) throws IOException {
        super(new BufferedInputStream(inputStream, 4096));
        this.ToggleMessageCompanion = Integer.MAX_VALUE;
        this.ICustomTabsCallback = 1;
        this.FlutterError = new byte[8];
        this.IsEnabledMessage = new byte[8];
        this.IsEnabledMessageCompanion = new byte[8];
        this.ColorUtils = 8;
        this.Messages_gKt = 8;
        this.WakelockPlusApi = Math.min(Math.max(i2, 5), 16);
        this.WakelockPlusApiCompanion = i3;
        if (i3 == 3) {
            System.arraycopy(bArr, 0, this.IsEnabledMessage, 0, 8);
        }
        long j = (((long) iArr[1]) & KeyboardMap.kValueMask) | ((((long) iArr[0]) & KeyboardMap.kValueMask) << 32);
        if (i != 0) {
            int i4 = (int) j;
            this.ToggleMessage = i4;
            this.ArtificialStackFrames = i4 * i;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i ^ i4;
            this.WakelockPlusApiCompanioncodec2 = (int) (j >> 32);
        } else {
            this.ToggleMessage = (int) j;
            long j2 = j >> 3;
            short s = ColorUtilsCompanion;
            this.ArtificialStackFrames = (int) ((((long) s) * j2) >> 32);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (int) (j >> 32);
            this.WakelockPlusApiCompanioncodec2 = (int) (j2 + ((long) s));
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 100;
        this.WakelockPlusApiCodec = 100;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        IsEnabledMessage();
        int i = this.ColorUtils;
        if (i >= this.Messages_gKt) {
            return -1;
        }
        byte[] bArr = this.FlutterError;
        this.ColorUtils = i + 1;
        return bArr[i] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            IsEnabledMessage();
            int i5 = this.ColorUtils;
            if (i5 >= this.Messages_gKt) {
                if (i4 == i) {
                    return -1;
                }
                return i2 - (i3 - i4);
            }
            byte[] bArr2 = this.FlutterError;
            this.ColorUtils = i5 + 1;
            bArr[i4] = bArr2[i5];
        }
        return i2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long j2 = 0;
        while (j2 < j && read() != -1) {
            j2++;
        }
        return j2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        IsEnabledMessage();
        return this.Messages_gKt - this.ColorUtils;
    }

    private void ColorUtilsCompanion() {
        if (this.WakelockPlusApiCompanion == 3) {
            byte[] bArr = this.FlutterError;
            System.arraycopy(bArr, 0, this.IsEnabledMessageCompanion, 0, bArr.length);
        }
        byte[] bArr2 = this.FlutterError;
        int i = ((bArr2[0] << Ascii.CAN) & (-16777216)) + ((bArr2[1] << 16) & 16711680) + ((bArr2[2] << 8) & 65280) + (bArr2[3] & 255);
        int i2 = ((-16777216) & (bArr2[4] << Ascii.CAN)) + (16711680 & (bArr2[5] << 16)) + (65280 & (bArr2[6] << 8)) + (bArr2[7] & 255);
        int i3 = 0;
        while (true) {
            int i4 = this.WakelockPlusApi;
            if (i3 >= i4) {
                break;
            }
            short s = ColorUtilsCompanion;
            i2 -= ((((i4 - i3) * s) + i) ^ ((i << 4) + this.WakelockPlusApiCompanionExternalSyntheticLambda1)) ^ ((i >>> 5) + this.WakelockPlusApiCompanioncodec2);
            i -= (((i2 << 4) + this.ToggleMessage) ^ ((s * (i4 - i3)) + i2)) ^ ((i2 >>> 5) + this.ArtificialStackFrames);
            i3++;
        }
        byte[] bArr3 = this.FlutterError;
        bArr3[0] = (byte) (i >> 24);
        bArr3[1] = (byte) (i >> 16);
        bArr3[2] = (byte) (i >> 8);
        bArr3[3] = (byte) i;
        bArr3[4] = (byte) (i2 >> 24);
        bArr3[5] = (byte) (i2 >> 16);
        bArr3[6] = (byte) (i2 >> 8);
        bArr3[7] = (byte) i2;
        if (this.WakelockPlusApiCompanion == 3) {
            for (int i5 = 0; i5 < 8; i5++) {
                byte[] bArr4 = this.FlutterError;
                bArr4[i5] = (byte) (bArr4[i5] ^ this.IsEnabledMessage[i5]);
            }
            byte[] bArr5 = this.IsEnabledMessageCompanion;
            System.arraycopy(bArr5, 0, this.IsEnabledMessage, 0, bArr5.length);
        }
    }

    private int IsEnabledMessage() throws IOException {
        if (this.ToggleMessageCompanion == Integer.MAX_VALUE) {
            this.ToggleMessageCompanion = this.in.read();
        }
        if (this.ColorUtils == 8) {
            byte[] bArr = this.FlutterError;
            int i = this.ToggleMessageCompanion;
            bArr[0] = (byte) i;
            if (i < 0) {
                throw new IllegalStateException("unexpected block size");
            }
            int i2 = 1;
            do {
                int i3 = this.in.read(this.FlutterError, i2, 8 - i2);
                if (i3 <= 0) {
                    break;
                }
                i2 += i3;
            } while (i2 < 8);
            if (i2 < 8) {
                throw new IllegalStateException("unexpected block size");
            }
            int i4 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (i4 == this.WakelockPlusApiCodec) {
                ColorUtilsCompanion();
            } else {
                if (this.ICustomTabsCallback <= i4) {
                    ColorUtilsCompanion();
                }
                int i5 = this.ICustomTabsCallback;
                if (i5 < this.WakelockPlusApiCodec) {
                    this.ICustomTabsCallback = i5 + 1;
                } else {
                    this.ICustomTabsCallback = 1;
                }
            }
            int i6 = this.in.read();
            this.ToggleMessageCompanion = i6;
            this.ColorUtils = 0;
            this.Messages_gKt = i6 < 0 ? 8 - (this.FlutterError[7] & 255) : 8;
        }
        return this.Messages_gKt;
    }
}
