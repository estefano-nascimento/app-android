package com.bumptech.glide.load.data;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class BufferedOutputStream extends OutputStream {
    private ArrayPool ColorUtils;
    private byte[] ColorUtilsCompanion;
    private final OutputStream IsEnabledMessage;
    private int IsEnabledMessageCompanion;

    public BufferedOutputStream(OutputStream outputStream, ArrayPool arrayPool) {
        this(outputStream, arrayPool, (byte) 0);
    }

    private BufferedOutputStream(OutputStream outputStream, ArrayPool arrayPool, byte b) {
        this.IsEnabledMessage = outputStream;
        this.ColorUtils = arrayPool;
        this.ColorUtilsCompanion = (byte[]) arrayPool.IsEnabledMessageCompanion(C.DEFAULT_BUFFER_SEGMENT_SIZE, byte[].class);
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        byte[] bArr = this.ColorUtilsCompanion;
        int i2 = this.IsEnabledMessageCompanion;
        this.IsEnabledMessageCompanion = i2 + 1;
        bArr[i2] = (byte) i;
        FlutterError();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.IsEnabledMessageCompanion;
            if (i6 == 0 && i4 >= this.ColorUtilsCompanion.length) {
                this.IsEnabledMessage.write(bArr, i5, i4);
                return;
            }
            int iMin = Math.min(i4, this.ColorUtilsCompanion.length - i6);
            System.arraycopy(bArr, i5, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, iMin);
            this.IsEnabledMessageCompanion += iMin;
            i3 += iMin;
            FlutterError();
        } while (i3 < i2);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i = this.IsEnabledMessageCompanion;
        if (i > 0) {
            this.IsEnabledMessage.write(this.ColorUtilsCompanion, 0, i);
            this.IsEnabledMessageCompanion = 0;
        }
        this.IsEnabledMessage.flush();
    }

    private void FlutterError() throws IOException {
        int i = this.IsEnabledMessageCompanion;
        byte[] bArr = this.ColorUtilsCompanion;
        if (i != bArr.length || i <= 0) {
            return;
        }
        this.IsEnabledMessage.write(bArr, 0, i);
        this.IsEnabledMessageCompanion = 0;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        try {
            flush();
            this.IsEnabledMessage.close();
            byte[] bArr = this.ColorUtilsCompanion;
            if (bArr != null) {
                this.ColorUtils.FlutterError(bArr);
                this.ColorUtilsCompanion = null;
            }
        } catch (Throwable th) {
            this.IsEnabledMessage.close();
            throw th;
        }
    }
}
