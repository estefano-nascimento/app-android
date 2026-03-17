package com.bumptech.glide.load.data;

import com.google.common.base.Ascii;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class ExifOrientationStream extends FilterInputStream {
    private int IsEnabledMessage;
    private final byte IsEnabledMessageCompanion;
    private static final byte[] FlutterError = {-1, -31, 0, Ascii.FS, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, Ascii.DC2, 0, 2, 0, 0, 0, 1, 0};
    private static final int ColorUtilsCompanion = 29;
    private static final int ColorUtils = 31;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    public ExifOrientationStream(InputStream inputStream, int i) {
        super(inputStream);
        if (i >= -1 && i <= 8) {
            this.IsEnabledMessageCompanion = (byte) i;
        } else {
            StringBuilder sb = new StringBuilder("Cannot add invalid orientation: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i;
        int i2;
        int i3 = this.IsEnabledMessage;
        if (i3 < 2 || i3 > (i2 = ColorUtils)) {
            i = super.read();
        } else {
            i = i3 == i2 ? this.IsEnabledMessageCompanion : FlutterError[i3 - 2] & 255;
        }
        if (i != -1) {
            this.IsEnabledMessage++;
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4 = this.IsEnabledMessage;
        int i5 = ColorUtils;
        if (i4 > i5) {
            i3 = super.read(bArr, i, i2);
        } else if (i4 == i5) {
            bArr[i] = this.IsEnabledMessageCompanion;
            i3 = 1;
        } else if (i4 < 2) {
            i3 = super.read(bArr, i, 2 - i4);
        } else {
            int iMin = Math.min(i5 - i4, i2);
            System.arraycopy(FlutterError, this.IsEnabledMessage - 2, bArr, i, iMin);
            i3 = iMin;
        }
        if (i3 > 0) {
            this.IsEnabledMessage += i3;
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = super.skip(j);
        if (jSkip > 0) {
            this.IsEnabledMessage = (int) (((long) this.IsEnabledMessage) + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() throws IOException {
        throw new UnsupportedOperationException();
    }
}
