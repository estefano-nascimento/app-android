package org.apache.commons.codec.binary;

import java.io.FilterOutputStream;
import java.io.IOException;
import org.apache.commons.codec.binary.BaseNCodec;

/* JADX INFO: loaded from: classes11.dex */
public class BaseNCodecOutputStream extends FilterOutputStream {
    private final boolean ColorUtils;
    private final BaseNCodec.Context ColorUtilsCompanion;
    private final byte[] IsEnabledMessage;
    private final BaseNCodec IsEnabledMessageCompanion;

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.IsEnabledMessage;
        bArr[0] = (byte) i;
        write(bArr, 0, 1);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (i < 0 || i2 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i > bArr.length || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 > 0) {
            if (this.ColorUtils) {
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(bArr, i, i2, this.ColorUtilsCompanion);
            } else {
                this.IsEnabledMessageCompanion.ColorUtilsCompanion(bArr, i, i2, this.ColorUtilsCompanion);
            }
            IsEnabledMessage(false);
        }
    }

    private void IsEnabledMessage(boolean z) throws IOException {
        byte[] bArr;
        int iColorUtils;
        int iColorUtils2 = BaseNCodec.ColorUtils(this.ColorUtilsCompanion);
        if (iColorUtils2 > 0 && (iColorUtils = BaseNCodec.ColorUtils((bArr = new byte[iColorUtils2]), 0, iColorUtils2, this.ColorUtilsCompanion)) > 0) {
            this.out.write(bArr, 0, iColorUtils);
        }
        if (z) {
            this.out.flush();
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        IsEnabledMessage(true);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.ColorUtils) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this.IsEnabledMessage, 0, -1, this.ColorUtilsCompanion);
        } else {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.IsEnabledMessage, 0, -1, this.ColorUtilsCompanion);
        }
        flush();
        this.out.close();
    }
}
