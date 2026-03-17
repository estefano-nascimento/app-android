package com.bumptech.glide.util;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class ContentLengthInputStream extends FilterInputStream {
    private final long FlutterError;
    private int IsEnabledMessageCompanion;

    public static InputStream ColorUtilsCompanion(InputStream inputStream, long j) {
        return new ContentLengthInputStream(inputStream, j);
    }

    private ContentLengthInputStream(InputStream inputStream, long j) {
        super(inputStream);
        this.FlutterError = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        int iMax;
        synchronized (this) {
            iMax = (int) Math.max(this.FlutterError - ((long) this.IsEnabledMessageCompanion), this.in.available());
        }
        return iMax;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i;
        synchronized (this) {
            i = super.read();
            ColorUtils(i >= 0 ? 1 : -1);
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int iColorUtils;
        synchronized (this) {
            iColorUtils = ColorUtils(super.read(bArr, i, i2));
        }
        return iColorUtils;
    }

    private int ColorUtils(int i) throws IOException {
        if (i >= 0) {
            this.IsEnabledMessageCompanion += i;
        } else if (this.FlutterError - ((long) this.IsEnabledMessageCompanion) > 0) {
            StringBuilder sb = new StringBuilder("Failed to read all expected data, expected: ");
            sb.append(this.FlutterError);
            sb.append(", but read: ");
            sb.append(this.IsEnabledMessageCompanion);
            throw new IOException(sb.toString());
        }
        return i;
    }
}
