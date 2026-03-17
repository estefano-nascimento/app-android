package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.Format;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseMediaChunk extends MediaChunk {
    public final long ColorUtilsCompanion;
    int[] FlutterError;
    public final long IsEnabledMessage;
    BaseMediaChunkOutput IsEnabledMessageCompanion;

    public BaseMediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3, long j4, long j5) {
        super(dataSource, dataSpec, format, i, obj, j, j2, j5);
        this.ColorUtilsCompanion = j3;
        this.IsEnabledMessage = j4;
    }
}
