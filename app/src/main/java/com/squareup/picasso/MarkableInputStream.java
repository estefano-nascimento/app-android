package com.squareup.picasso;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
final class MarkableInputStream extends InputStream {
    private long ColorUtils;
    private final InputStream ColorUtilsCompanion;
    private long FlutterError;
    private int IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    private long ToggleMessage;
    private long WakelockPlusApi;

    MarkableInputStream(InputStream inputStream) {
        this(inputStream, (byte) 0);
    }

    private MarkableInputStream(InputStream inputStream, byte b) {
        this(inputStream, 4096);
    }

    private MarkableInputStream(InputStream inputStream, int i) {
        this.FlutterError = -1L;
        this.IsEnabledMessageCompanion = true;
        this.IsEnabledMessage = -1;
        this.ColorUtilsCompanion = inputStream.markSupported() ? inputStream : new BufferedInputStream(inputStream, 4096);
        this.IsEnabledMessage = 1024;
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.FlutterError = IsEnabledMessage(i);
    }

    public final long IsEnabledMessage(int i) {
        long j = this.WakelockPlusApi + ((long) i);
        if (this.ColorUtils < j) {
            ColorUtils(j);
        }
        return this.WakelockPlusApi;
    }

    private void ColorUtils(long j) {
        try {
            long j2 = this.ToggleMessage;
            long j3 = this.WakelockPlusApi;
            if (j2 < j3 && j3 <= this.ColorUtils) {
                this.ColorUtilsCompanion.reset();
                this.ColorUtilsCompanion.mark((int) (j - this.ToggleMessage));
                IsEnabledMessage(this.ToggleMessage, this.WakelockPlusApi);
            } else {
                this.ToggleMessage = j3;
                this.ColorUtilsCompanion.mark((int) (j - j3));
            }
            this.ColorUtils = j;
        } catch (IOException e) {
            StringBuilder sb = new StringBuilder("Unable to mark: ");
            sb.append(e);
            throw new IllegalStateException(sb.toString());
        }
    }

    @Override // java.io.InputStream
    public final void reset() throws IOException {
        ColorUtilsCompanion(this.FlutterError);
    }

    public final void ColorUtilsCompanion(long j) throws IOException {
        if (this.WakelockPlusApi > this.ColorUtils || j < this.ToggleMessage) {
            throw new IOException("Cannot reset");
        }
        this.ColorUtilsCompanion.reset();
        IsEnabledMessage(this.ToggleMessage, j);
        this.WakelockPlusApi = j;
    }

    private void IsEnabledMessage(long j, long j2) throws IOException {
        while (j < j2) {
            long jSkip = this.ColorUtilsCompanion.skip(j2 - j);
            if (jSkip == 0) {
                if (read() == -1) {
                    return;
                } else {
                    jSkip = 1;
                }
            }
            j += jSkip;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (!this.IsEnabledMessageCompanion) {
            long j = this.WakelockPlusApi;
            long j2 = this.ColorUtils;
            if (j + 1 > j2) {
                ColorUtils(j2 + ((long) this.IsEnabledMessage));
            }
        }
        int i = this.ColorUtilsCompanion.read();
        if (i != -1) {
            this.WakelockPlusApi++;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        if (!this.IsEnabledMessageCompanion) {
            long j = this.WakelockPlusApi;
            if (((long) bArr.length) + j > this.ColorUtils) {
                ColorUtils(j + ((long) bArr.length) + ((long) this.IsEnabledMessage));
            }
        }
        int i = this.ColorUtilsCompanion.read(bArr);
        if (i != -1) {
            this.WakelockPlusApi += (long) i;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (!this.IsEnabledMessageCompanion) {
            long j = this.WakelockPlusApi + ((long) i2);
            if (j > this.ColorUtils) {
                ColorUtils(j + ((long) this.IsEnabledMessage));
            }
        }
        int i3 = this.ColorUtilsCompanion.read(bArr, i, i2);
        if (i3 != -1) {
            this.WakelockPlusApi += (long) i3;
        }
        return i3;
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        if (!this.IsEnabledMessageCompanion) {
            long j2 = this.WakelockPlusApi + j;
            if (j2 > this.ColorUtils) {
                ColorUtils(j2 + ((long) this.IsEnabledMessage));
            }
        }
        long jSkip = this.ColorUtilsCompanion.skip(j);
        this.WakelockPlusApi += jSkip;
        return jSkip;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        return this.ColorUtilsCompanion.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.ColorUtilsCompanion.close();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.ColorUtilsCompanion.markSupported();
    }
}
