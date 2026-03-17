package androidx.emoji2.text.flatbuffer;

import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes6.dex */
public class ArrayReadWriteBuf implements ReadWriteBuf {
    private byte[] FlutterError;
    private int IsEnabledMessage;

    public ArrayReadWriteBuf() {
        this(10);
    }

    public ArrayReadWriteBuf(int i) {
        this(new byte[i]);
    }

    private ArrayReadWriteBuf(byte[] bArr) {
        this.FlutterError = bArr;
        this.IsEnabledMessage = 0;
    }

    public ArrayReadWriteBuf(byte[] bArr, byte b) {
        this.FlutterError = bArr;
        this.IsEnabledMessage = 1;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public final byte ColorUtils(int i) {
        return this.FlutterError[i];
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public final short WakelockPlusApiCompanion(int i) {
        byte[] bArr = this.FlutterError;
        return (short) ((bArr[i] & 255) | (bArr[i + 1] << 8));
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public final int ColorUtilsCompanion(int i) {
        byte[] bArr = this.FlutterError;
        return (bArr[i] & 255) | (bArr[i + 3] << Ascii.CAN) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 1] & 255) << 8);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public final long IsEnabledMessageCompanion(int i) {
        byte[] bArr = this.FlutterError;
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((255 & ((long) bArr[i + 6])) << 48) | (((long) bArr[i + 7]) << 56);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public final float FlutterError(int i) {
        return Float.intBitsToFloat(ColorUtilsCompanion(i));
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public final double IsEnabledMessage(int i) {
        return Double.longBitsToDouble(IsEnabledMessageCompanion(i));
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public final String ColorUtils(int i, int i2) {
        return Utf8Safe.ColorUtilsCompanion(this.FlutterError, i, i2);
    }
}
