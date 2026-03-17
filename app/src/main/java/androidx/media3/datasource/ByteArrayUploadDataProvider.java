package androidx.media3.datasource;

import android.net.http.UploadDataProvider;
import android.net.http.UploadDataSink;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
final class ByteArrayUploadDataProvider extends UploadDataProvider {
    private int FlutterError;
    private final byte[] IsEnabledMessageCompanion;

    public ByteArrayUploadDataProvider(byte[] bArr) {
        this.IsEnabledMessageCompanion = bArr;
    }

    public final long getLength() {
        return this.IsEnabledMessageCompanion.length;
    }

    public final void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
        int iMin = Math.min(byteBuffer.remaining(), this.IsEnabledMessageCompanion.length - this.FlutterError);
        byteBuffer.put(this.IsEnabledMessageCompanion, this.FlutterError, iMin);
        this.FlutterError += iMin;
        uploadDataSink.onReadSucceeded(false);
    }

    public final void rewind(UploadDataSink uploadDataSink) throws IOException {
        this.FlutterError = 0;
        uploadDataSink.onRewindSucceeded();
    }
}
