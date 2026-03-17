package androidx.camera.core.impl.utils;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes6.dex */
class ByteOrderedDataOutputStream extends FilterOutputStream {
    final OutputStream ColorUtils;
    ByteOrder ColorUtilsCompanion;

    ByteOrderedDataOutputStream(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.ColorUtils = outputStream;
        this.ColorUtilsCompanion = byteOrder;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.ColorUtils.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.ColorUtils.write(bArr, i, i2);
    }

    public final void IsEnabledMessageCompanion(short s) throws IOException {
        if (this.ColorUtilsCompanion == ByteOrder.LITTLE_ENDIAN) {
            this.ColorUtils.write(s & 255);
            this.ColorUtils.write((s >>> 8) & 255);
        } else if (this.ColorUtilsCompanion == ByteOrder.BIG_ENDIAN) {
            this.ColorUtils.write((s >>> 8) & 255);
            this.ColorUtils.write(s & 255);
        }
    }

    public final void IsEnabledMessageCompanion(int i) throws IOException {
        if (this.ColorUtilsCompanion == ByteOrder.LITTLE_ENDIAN) {
            this.ColorUtils.write(i & 255);
            this.ColorUtils.write((i >>> 8) & 255);
            this.ColorUtils.write((i >>> 16) & 255);
            this.ColorUtils.write((i >>> 24) & 255);
            return;
        }
        if (this.ColorUtilsCompanion == ByteOrder.BIG_ENDIAN) {
            this.ColorUtils.write((i >>> 24) & 255);
            this.ColorUtils.write((i >>> 16) & 255);
            this.ColorUtils.write((i >>> 8) & 255);
            this.ColorUtils.write(i & 255);
        }
    }
}
