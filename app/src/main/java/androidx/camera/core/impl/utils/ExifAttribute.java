package androidx.camera.core.impl.utils;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes6.dex */
final class ExifAttribute {
    public final byte[] FlutterError;
    public final int Messages_gKt;
    public final int WakelockPlusApi;
    public final long WakelockPlusApiCompanion;
    static final Charset IsEnabledMessage = StandardCharsets.US_ASCII;
    static final String[] IsEnabledMessageCompanion = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    static final int[] ColorUtils = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    static final byte[] ColorUtilsCompanion = {65, 83, 67, 73, 73, 0, 0, 0};

    private ExifAttribute(int i, int i2, byte[] bArr) {
        this(i, i2, bArr, (byte) 0);
    }

    private ExifAttribute(int i, int i2, byte[] bArr, byte b) {
        this.Messages_gKt = i;
        this.WakelockPlusApi = i2;
        this.WakelockPlusApiCompanion = -1L;
        this.FlutterError = bArr;
    }

    public static ExifAttribute ColorUtils(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ColorUtils[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i : iArr) {
            byteBufferWrap.putShort((short) i);
        }
        return new ExifAttribute(3, iArr.length, byteBufferWrap.array());
    }

    public static ExifAttribute ColorUtilsCompanion(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ColorUtils[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j : jArr) {
            byteBufferWrap.putInt((int) j);
        }
        return new ExifAttribute(4, jArr.length, byteBufferWrap.array());
    }

    public static ExifAttribute ColorUtilsCompanion(long j, ByteOrder byteOrder) {
        return ColorUtilsCompanion(new long[]{j}, byteOrder);
    }

    public static ExifAttribute IsEnabledMessage(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ColorUtils[9] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i : iArr) {
            byteBufferWrap.putInt(i);
        }
        return new ExifAttribute(9, iArr.length, byteBufferWrap.array());
    }

    public static ExifAttribute FlutterError(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new ExifAttribute(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
        }
        byte[] bytes = str.getBytes(IsEnabledMessage);
        return new ExifAttribute(1, bytes.length, bytes);
    }

    public static ExifAttribute IsEnabledMessage(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append((char) 0);
        byte[] bytes = sb.toString().getBytes(IsEnabledMessage);
        return new ExifAttribute(2, bytes.length, bytes);
    }

    public static ExifAttribute ColorUtilsCompanion(LongRational[] longRationalArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ColorUtils[5] * longRationalArr.length]);
        byteBufferWrap.order(byteOrder);
        for (LongRational longRational : longRationalArr) {
            byteBufferWrap.putInt((int) longRational.FlutterError);
            byteBufferWrap.putInt((int) longRational.IsEnabledMessage);
        }
        return new ExifAttribute(5, longRationalArr.length, byteBufferWrap.array());
    }

    public static ExifAttribute ColorUtils(LongRational[] longRationalArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ColorUtils[10] * longRationalArr.length]);
        byteBufferWrap.order(byteOrder);
        for (LongRational longRational : longRationalArr) {
            byteBufferWrap.putInt((int) longRational.FlutterError);
            byteBufferWrap.putInt((int) longRational.IsEnabledMessage);
        }
        return new ExifAttribute(10, longRationalArr.length, byteBufferWrap.array());
    }

    public static ExifAttribute IsEnabledMessage(double[] dArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ColorUtils[12] * dArr.length]);
        byteBufferWrap.order(byteOrder);
        for (double d : dArr) {
            byteBufferWrap.putDouble(d);
        }
        return new ExifAttribute(12, dArr.length, byteBufferWrap.array());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(IsEnabledMessageCompanion[this.Messages_gKt]);
        sb.append(", data length:");
        sb.append(this.FlutterError.length);
        sb.append(")");
        return sb.toString();
    }
}
