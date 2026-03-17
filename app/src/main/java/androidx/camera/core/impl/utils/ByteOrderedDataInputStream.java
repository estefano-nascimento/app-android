package androidx.camera.core.impl.utils;

import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes6.dex */
final class ByteOrderedDataInputStream extends InputStream implements DataInput {
    private static final ByteOrder FlutterError = ByteOrder.LITTLE_ENDIAN;
    private static final ByteOrder IsEnabledMessage = ByteOrder.BIG_ENDIAN;
    int ColorUtils;
    private ByteOrder ColorUtilsCompanion;
    final int IsEnabledMessageCompanion;
    private final DataInputStream ToggleMessage;

    @Override // java.io.InputStream
    public final int available() throws IOException {
        return this.ToggleMessage.available();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        this.ColorUtils++;
        return this.ToggleMessage.read();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.ToggleMessage.read(bArr, i, i2);
        this.ColorUtils += i3;
        return i3;
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() throws IOException {
        this.ColorUtils++;
        return this.ToggleMessage.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final String readLine() {
        throw new UnsupportedOperationException("readLine() not implemented.");
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() throws IOException {
        this.ColorUtils++;
        return this.ToggleMessage.readBoolean();
    }

    @Override // java.io.DataInput
    public final char readChar() throws IOException {
        this.ColorUtils += 2;
        return this.ToggleMessage.readChar();
    }

    @Override // java.io.DataInput
    public final String readUTF() throws IOException {
        this.ColorUtils += 2;
        return this.ToggleMessage.readUTF();
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.ColorUtils + i2;
        this.ColorUtils = i3;
        if (i3 > this.IsEnabledMessageCompanion) {
            throw new EOFException();
        }
        if (this.ToggleMessage.read(bArr, i, i2) != i2) {
            throw new IOException("Couldn't read up to the length of buffer");
        }
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        int length = this.ColorUtils + bArr.length;
        this.ColorUtils = length;
        if (length > this.IsEnabledMessageCompanion) {
            throw new EOFException();
        }
        if (this.ToggleMessage.read(bArr, 0, bArr.length) != bArr.length) {
            throw new IOException("Couldn't read up to the length of buffer");
        }
    }

    @Override // java.io.DataInput
    public final byte readByte() throws IOException {
        int i = this.ColorUtils + 1;
        this.ColorUtils = i;
        if (i > this.IsEnabledMessageCompanion) {
            throw new EOFException();
        }
        int i2 = this.ToggleMessage.read();
        if (i2 >= 0) {
            return (byte) i2;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final short readShort() throws IOException {
        int i = this.ColorUtils + 2;
        this.ColorUtils = i;
        if (i > this.IsEnabledMessageCompanion) {
            throw new EOFException();
        }
        int i2 = this.ToggleMessage.read();
        int i3 = this.ToggleMessage.read();
        if ((i2 | i3) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.ColorUtilsCompanion;
        if (byteOrder == FlutterError) {
            return (short) ((i3 << 8) + i2);
        }
        if (byteOrder == IsEnabledMessage) {
            return (short) ((i2 << 8) + i3);
        }
        StringBuilder sb = new StringBuilder("Invalid byte order: ");
        sb.append(this.ColorUtilsCompanion);
        throw new IOException(sb.toString());
    }

    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        int i = this.ColorUtils + 4;
        this.ColorUtils = i;
        if (i > this.IsEnabledMessageCompanion) {
            throw new EOFException();
        }
        int i2 = this.ToggleMessage.read();
        int i3 = this.ToggleMessage.read();
        int i4 = this.ToggleMessage.read();
        int i5 = this.ToggleMessage.read();
        if ((i2 | i3 | i4 | i5) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.ColorUtilsCompanion;
        if (byteOrder == FlutterError) {
            return (i5 << 24) + (i4 << 16) + (i3 << 8) + i2;
        }
        if (byteOrder == IsEnabledMessage) {
            return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
        }
        StringBuilder sb = new StringBuilder("Invalid byte order: ");
        sb.append(this.ColorUtilsCompanion);
        throw new IOException(sb.toString());
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i) throws IOException {
        int iMin = Math.min(i, this.IsEnabledMessageCompanion - this.ColorUtils);
        int iSkipBytes = 0;
        while (iSkipBytes < iMin) {
            iSkipBytes += this.ToggleMessage.skipBytes(iMin - iSkipBytes);
        }
        this.ColorUtils += iSkipBytes;
        return iSkipBytes;
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() throws IOException {
        int i = this.ColorUtils + 2;
        this.ColorUtils = i;
        if (i > this.IsEnabledMessageCompanion) {
            throw new EOFException();
        }
        int i2 = this.ToggleMessage.read();
        int i3 = this.ToggleMessage.read();
        if ((i2 | i3) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.ColorUtilsCompanion;
        if (byteOrder == FlutterError) {
            return (i3 << 8) + i2;
        }
        if (byteOrder == IsEnabledMessage) {
            return (i2 << 8) + i3;
        }
        StringBuilder sb = new StringBuilder("Invalid byte order: ");
        sb.append(this.ColorUtilsCompanion);
        throw new IOException(sb.toString());
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        int i = this.ColorUtils + 8;
        this.ColorUtils = i;
        if (i > this.IsEnabledMessageCompanion) {
            throw new EOFException();
        }
        int i2 = this.ToggleMessage.read();
        int i3 = this.ToggleMessage.read();
        int i4 = this.ToggleMessage.read();
        int i5 = this.ToggleMessage.read();
        int i6 = this.ToggleMessage.read();
        int i7 = this.ToggleMessage.read();
        int i8 = this.ToggleMessage.read();
        int i9 = this.ToggleMessage.read();
        if ((i2 | i3 | i4 | i5 | i6 | i7 | i8 | i9) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.ColorUtilsCompanion;
        if (byteOrder == FlutterError) {
            return (((long) i9) << 56) + (((long) i8) << 48) + (((long) i7) << 40) + (((long) i6) << 32) + (((long) i5) << 24) + (((long) i4) << 16) + (((long) i3) << 8) + ((long) i2);
        }
        if (byteOrder == IsEnabledMessage) {
            return (((long) i2) << 56) + (((long) i3) << 48) + (((long) i4) << 40) + (((long) i5) << 32) + (((long) i6) << 24) + (((long) i7) << 16) + (((long) i8) << 8) + ((long) i9);
        }
        StringBuilder sb = new StringBuilder("Invalid byte order: ");
        sb.append(this.ColorUtilsCompanion);
        throw new IOException(sb.toString());
    }

    @Override // java.io.DataInput
    public final float readFloat() throws IOException {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final double readDouble() throws IOException {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        synchronized (this.ToggleMessage) {
            this.ToggleMessage.mark(i);
        }
    }
}
