package androidx.media3.exoplayer.source.chunk;

import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface ChunkSource {
    void ColorUtilsCompanion();

    void FlutterError() throws IOException;

    int IsEnabledMessage(long j, List<? extends MediaChunk> list);

    long IsEnabledMessage(long j, SeekParameters seekParameters);

    void IsEnabledMessage(LoadingInfo loadingInfo, long j, List<? extends MediaChunk> list, ChunkHolder chunkHolder);

    void IsEnabledMessage(Chunk chunk);

    boolean IsEnabledMessage(Chunk chunk, boolean z, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, LoadErrorHandlingPolicy loadErrorHandlingPolicy);

    boolean IsEnabledMessageCompanion(long j, Chunk chunk, List<? extends MediaChunk> list);
}
