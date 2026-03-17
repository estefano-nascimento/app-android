package androidx.media3.datasource;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface DataSink {

    public interface Factory {
        DataSink ColorUtilsCompanion();
    }

    void ColorUtils() throws IOException;

    void ColorUtils(DataSpec dataSpec) throws IOException;

    void IsEnabledMessage(byte[] bArr, int i, int i2) throws IOException;
}
