package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.Format;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import androidx.media3.exoplayer.source.chunk.ChunkExtractor;
import androidx.media3.extractor.DefaultExtractorInput;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class InitializationChunk extends Chunk {
    ChunkExtractor.TrackOutputProvider ColorUtils;
    private final ChunkExtractor ColorUtilsCompanion;
    private volatile boolean FlutterError;
    private long IsEnabledMessageCompanion;

    public InitializationChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i, Object obj, ChunkExtractor chunkExtractor) {
        super(dataSource, dataSpec, 2, format, i, obj, C.TIME_UNSET, C.TIME_UNSET);
        this.ColorUtilsCompanion = chunkExtractor;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void IsEnabledMessage() throws IOException {
        if (this.IsEnabledMessageCompanion == 0) {
            this.ColorUtilsCompanion.IsEnabledMessage(this.ColorUtils, C.TIME_UNSET, C.TIME_UNSET);
        }
        try {
            DataSpec dataSpec = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            long j = this.IsEnabledMessageCompanion;
            long j2 = dataSpec.ToggleMessageCompanion;
            DataSpec dataSpecIsEnabledMessage = dataSpec.IsEnabledMessage(j, j2 != -1 ? j2 - j : -1L);
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(this.WakelockPlusApiCompanionExternalSyntheticLambda1, dataSpecIsEnabledMessage.ToggleMessage, this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(dataSpecIsEnabledMessage));
            while (!this.FlutterError && this.ColorUtilsCompanion.ColorUtilsCompanion(defaultExtractorInput)) {
                try {
                } finally {
                    this.IsEnabledMessageCompanion = defaultExtractorInput.ColorUtilsCompanion() - this.WakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessage;
                }
            }
        } finally {
            DataSourceUtil.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void FlutterError() {
        this.FlutterError = true;
    }
}
