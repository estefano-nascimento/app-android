package androidx.media3.exoplayer.source.mediaparser;

import android.media.MediaParser$SeekableInputReader;
import androidx.media3.common.DataReader;
import androidx.media3.common.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class InputReaderAdapterV30 implements MediaParser$SeekableInputReader {
    public long ColorUtils;
    public DataReader ColorUtilsCompanion;
    public long FlutterError;
    public long IsEnabledMessageCompanion;

    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int iColorUtilsCompanion = ((DataReader) Util.ColorUtilsCompanion(this.ColorUtilsCompanion)).ColorUtilsCompanion(bArr, i, i2);
        this.FlutterError += (long) iColorUtilsCompanion;
        return iColorUtilsCompanion;
    }

    public final void seekToPosition(long j) {
        this.IsEnabledMessageCompanion = j;
    }

    public final long getPosition() {
        return this.FlutterError;
    }

    public final long getLength() {
        return this.ColorUtils;
    }
}
