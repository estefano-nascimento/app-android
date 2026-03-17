package com.bumptech.glide.util;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class MarkEnforcingInputStream extends FilterInputStream {
    private int ColorUtilsCompanion;

    public MarkEnforcingInputStream(InputStream inputStream) {
        super(inputStream);
        this.ColorUtilsCompanion = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        synchronized (this) {
            super.mark(i);
            this.ColorUtilsCompanion = i;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (IsEnabledMessage(1L) == -1) {
            return -1;
        }
        int i = super.read();
        int i2 = this.ColorUtilsCompanion;
        if (i2 != Integer.MIN_VALUE) {
            this.ColorUtilsCompanion = (int) (((long) i2) - 1);
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int iIsEnabledMessage = (int) IsEnabledMessage(i2);
        if (iIsEnabledMessage == -1) {
            return -1;
        }
        int i3 = super.read(bArr, i, iIsEnabledMessage);
        long j = i3;
        int i4 = this.ColorUtilsCompanion;
        if (i4 != Integer.MIN_VALUE && j != -1) {
            this.ColorUtilsCompanion = (int) (((long) i4) - j);
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        synchronized (this) {
            super.reset();
            this.ColorUtilsCompanion = Integer.MIN_VALUE;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long jIsEnabledMessage = IsEnabledMessage(j);
        if (jIsEnabledMessage == -1) {
            return 0L;
        }
        long jSkip = super.skip(jIsEnabledMessage);
        int i = this.ColorUtilsCompanion;
        if (i != Integer.MIN_VALUE && jSkip != -1) {
            this.ColorUtilsCompanion = (int) (((long) i) - jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        int i = this.ColorUtilsCompanion;
        if (i == Integer.MIN_VALUE) {
            return super.available();
        }
        return Math.min(i, super.available());
    }

    private long IsEnabledMessage(long j) {
        int i = this.ColorUtilsCompanion;
        if (i == 0) {
            return -1L;
        }
        if (i == Integer.MIN_VALUE) {
            return j;
        }
        long j2 = i;
        return j > j2 ? j2 : j;
    }
}
