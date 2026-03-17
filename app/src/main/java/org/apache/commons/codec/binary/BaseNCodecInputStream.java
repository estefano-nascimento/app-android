package org.apache.commons.codec.binary;

import java.io.FilterInputStream;
import java.io.IOException;
import org.apache.commons.codec.binary.BaseNCodec;

/* JADX INFO: loaded from: classes11.dex */
public class BaseNCodecInputStream extends FilterInputStream {
    private final boolean ColorUtils;
    private final BaseNCodec ColorUtilsCompanion;
    private final byte[] IsEnabledMessage;
    private final BaseNCodec.Context IsEnabledMessageCompanion;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        return !this.IsEnabledMessageCompanion.ColorUtils ? 1 : 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        synchronized (this) {
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i = read(this.IsEnabledMessage, 0, 1);
        while (i == 0) {
            i = read(this.IsEnabledMessage, 0, 1);
        }
        if (i <= 0) {
            return -1;
        }
        byte b = this.IsEnabledMessage[0];
        return b < 0 ? b + 256 : b;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i < 0 || i2 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i > bArr.length || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return 0;
        }
        int iColorUtils = 0;
        while (iColorUtils == 0) {
            if (!BaseNCodec.FlutterError(this.IsEnabledMessageCompanion)) {
                byte[] bArr2 = new byte[this.ColorUtils ? 4096 : 8192];
                int i3 = this.in.read(bArr2);
                if (this.ColorUtils) {
                    this.ColorUtilsCompanion.IsEnabledMessageCompanion(bArr2, 0, i3, this.IsEnabledMessageCompanion);
                } else {
                    this.ColorUtilsCompanion.ColorUtilsCompanion(bArr2, 0, i3, this.IsEnabledMessageCompanion);
                }
            }
            iColorUtils = BaseNCodec.ColorUtils(bArr, i, i2, this.IsEnabledMessageCompanion);
        }
        return iColorUtils;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        synchronized (this) {
            throw new IOException("mark/reset not supported");
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        int i;
        if (j < 0) {
            StringBuilder sb = new StringBuilder("Negative skip length: ");
            sb.append(j);
            throw new IllegalArgumentException(sb.toString());
        }
        byte[] bArr = new byte[512];
        long j2 = j;
        while (j2 > 0 && (i = read(bArr, 0, (int) Math.min(512L, j2))) != -1) {
            j2 -= (long) i;
        }
        return j - j2;
    }
}
