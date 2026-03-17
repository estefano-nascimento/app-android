package com.android.volley.toolbox;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class PoolingByteArrayOutputStream extends ByteArrayOutputStream {
    private final ByteArrayPool ColorUtilsCompanion;

    public PoolingByteArrayOutputStream(ByteArrayPool byteArrayPool, int i) {
        this.ColorUtilsCompanion = byteArrayPool;
        this.buf = byteArrayPool.IsEnabledMessageCompanion(Math.max(i, 256));
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.ColorUtilsCompanion.IsEnabledMessage(this.buf);
        this.buf = null;
        super.close();
    }

    public void finalize() {
        this.ColorUtilsCompanion.IsEnabledMessage(this.buf);
    }

    private void ColorUtils(int i) {
        if (this.count + i <= this.buf.length) {
            return;
        }
        byte[] bArrIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion((this.count + i) * 2);
        System.arraycopy(this.buf, 0, bArrIsEnabledMessageCompanion, 0, this.count);
        this.ColorUtilsCompanion.IsEnabledMessage(this.buf);
        this.buf = bArrIsEnabledMessageCompanion;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        synchronized (this) {
            ColorUtils(i2);
            super.write(bArr, i, i2);
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public void write(int i) {
        synchronized (this) {
            ColorUtils(1);
            super.write(i);
        }
    }
}
