package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MediaChunk extends Chunk {
    public final long _BOUNDARY;

    public abstract boolean ColorUtils();

    public MediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3) {
        super(dataSource, dataSpec, 1, format, i, obj, j, j2);
        Assertions.FlutterError(format);
        this._BOUNDARY = j3;
    }

    public long WakelockPlusApiCompanion() {
        long j = this._BOUNDARY;
        if (j != -1) {
            return 1 + j;
        }
        return -1L;
    }
}
