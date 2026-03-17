package androidx.media3.datasource;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class ByteArrayDataSink implements DataSink {
    private ByteArrayOutputStream FlutterError;

    @Override // androidx.media3.datasource.DataSink
    public final void ColorUtils(DataSpec dataSpec) {
        if (dataSpec.ToggleMessageCompanion == -1) {
            this.FlutterError = new ByteArrayOutputStream();
        } else {
            Assertions.ColorUtilsCompanion(dataSpec.ToggleMessageCompanion <= 2147483647L);
            this.FlutterError = new ByteArrayOutputStream((int) dataSpec.ToggleMessageCompanion);
        }
    }

    @Override // androidx.media3.datasource.DataSink
    public final void ColorUtils() throws IOException {
        ((ByteArrayOutputStream) Util.ColorUtilsCompanion(this.FlutterError)).close();
    }

    @Override // androidx.media3.datasource.DataSink
    public final void IsEnabledMessage(byte[] bArr, int i, int i2) throws IOException {
        ((ByteArrayOutputStream) Util.ColorUtilsCompanion(this.FlutterError)).write(bArr, i, i2);
    }
}
