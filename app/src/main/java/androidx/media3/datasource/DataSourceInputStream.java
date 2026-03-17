package androidx.media3.datasource;

import androidx.media3.common.util.Assertions;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public final class DataSourceInputStream extends InputStream {
    private final DataSource ColorUtils;
    private final DataSpec FlutterError;
    private long ToggleMessageCompanion;
    private boolean IsEnabledMessageCompanion = false;
    private boolean IsEnabledMessage = false;
    private final byte[] ColorUtilsCompanion = new byte[1];

    public DataSourceInputStream(DataSource dataSource, DataSpec dataSpec) {
        this.ColorUtils = dataSource;
        this.FlutterError = dataSpec;
    }

    public final void ColorUtils() throws IOException {
        if (this.IsEnabledMessageCompanion) {
            return;
        }
        this.ColorUtils.ColorUtilsCompanion(this.FlutterError);
        this.IsEnabledMessageCompanion = true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (read(this.ColorUtilsCompanion) != -1) {
            return this.ColorUtilsCompanion[0] & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        Assertions.FlutterError(!this.IsEnabledMessage);
        if (!this.IsEnabledMessageCompanion) {
            this.ColorUtils.ColorUtilsCompanion(this.FlutterError);
            this.IsEnabledMessageCompanion = true;
        }
        int iColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(bArr, i, i2);
        if (iColorUtilsCompanion == -1) {
            return -1;
        }
        this.ToggleMessageCompanion += (long) iColorUtilsCompanion;
        return iColorUtilsCompanion;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.IsEnabledMessage) {
            return;
        }
        this.ColorUtils.ColorUtilsCompanion();
        this.IsEnabledMessage = true;
    }
}
