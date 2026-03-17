package org.bouncycastle.asn1;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.util.io.Streams;

/* JADX INFO: loaded from: classes11.dex */
class DefiniteLengthInputStream extends LimitedInputStream {
    private static final byte[] EMPTY_BYTES = new byte[0];
    private final int _originalLength;
    private int _remaining;

    byte[] toByteArray() throws IOException {
        if (this._remaining == 0) {
            return EMPTY_BYTES;
        }
        int limit = getLimit();
        int i = this._remaining;
        if (i >= limit) {
            StringBuilder sb = new StringBuilder("corrupted stream - out of bounds length found: ");
            sb.append(this._remaining);
            sb.append(" >= ");
            sb.append(limit);
            throw new IOException(sb.toString());
        }
        byte[] bArr = new byte[i];
        int fully = i - Streams.readFully(this._in, bArr, 0, i);
        this._remaining = fully;
        if (fully == 0) {
            setParentEofDetect(true);
            return bArr;
        }
        StringBuilder sb2 = new StringBuilder("DEF length ");
        sb2.append(this._originalLength);
        sb2.append(" object truncated by ");
        sb2.append(this._remaining);
        throw new EOFException(sb2.toString());
    }

    void readAllIntoByteArray(byte[] bArr) throws IOException {
        int i = this._remaining;
        if (i != bArr.length) {
            throw new IllegalArgumentException("buffer length not right for data");
        }
        if (i == 0) {
            return;
        }
        int limit = getLimit();
        int i2 = this._remaining;
        if (i2 >= limit) {
            StringBuilder sb = new StringBuilder("corrupted stream - out of bounds length found: ");
            sb.append(this._remaining);
            sb.append(" >= ");
            sb.append(limit);
            throw new IOException(sb.toString());
        }
        int fully = i2 - Streams.readFully(this._in, bArr, 0, bArr.length);
        this._remaining = fully;
        if (fully == 0) {
            setParentEofDetect(true);
            return;
        }
        StringBuilder sb2 = new StringBuilder("DEF length ");
        sb2.append(this._originalLength);
        sb2.append(" object truncated by ");
        sb2.append(this._remaining);
        throw new EOFException(sb2.toString());
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this._remaining;
        if (i3 == 0) {
            return -1;
        }
        int i4 = this._in.read(bArr, i, Math.min(i2, i3));
        if (i4 >= 0) {
            int i5 = this._remaining - i4;
            this._remaining = i5;
            if (i5 == 0) {
                setParentEofDetect(true);
            }
            return i4;
        }
        StringBuilder sb = new StringBuilder("DEF length ");
        sb.append(this._originalLength);
        sb.append(" object truncated by ");
        sb.append(this._remaining);
        throw new EOFException(sb.toString());
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this._remaining == 0) {
            return -1;
        }
        int i = this._in.read();
        if (i >= 0) {
            int i2 = this._remaining - 1;
            this._remaining = i2;
            if (i2 == 0) {
                setParentEofDetect(true);
            }
            return i;
        }
        StringBuilder sb = new StringBuilder("DEF length ");
        sb.append(this._originalLength);
        sb.append(" object truncated by ");
        sb.append(this._remaining);
        throw new EOFException(sb.toString());
    }

    int getRemaining() {
        return this._remaining;
    }

    DefiniteLengthInputStream(InputStream inputStream, int i, int i2) {
        super(inputStream, i2);
        if (i <= 0) {
            if (i < 0) {
                throw new IllegalArgumentException("negative lengths not allowed");
            }
            setParentEofDetect(true);
        }
        this._originalLength = i;
        this._remaining = i;
    }
}
