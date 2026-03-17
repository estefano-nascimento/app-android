package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.TrackOutput;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class SingleSampleMediaChunk extends BaseMediaChunk {
    private boolean ColorUtils;
    private final Format ToggleMessage;
    private long ToggleMessageCompanion;
    private final int WakelockPlusApi;

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void FlutterError() {
    }

    public SingleSampleMediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3, int i2, Format format2) {
        super(dataSource, dataSpec, format, i, obj, j, j2, C.TIME_UNSET, C.TIME_UNSET, j3);
        this.WakelockPlusApi = i2;
        this.ToggleMessage = format2;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void IsEnabledMessage() throws IOException {
        BaseMediaChunkOutput baseMediaChunkOutput = (BaseMediaChunkOutput) Assertions.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
        baseMediaChunkOutput.IsEnabledMessageCompanion(0L);
        TrackOutput trackOutputIsEnabledMessage = baseMediaChunkOutput.IsEnabledMessage(this.WakelockPlusApi);
        trackOutputIsEnabledMessage.ColorUtilsCompanion(this.ToggleMessage);
        try {
            DataSpec dataSpec = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            long j = this.ToggleMessageCompanion;
            long j2 = dataSpec.ToggleMessageCompanion;
            long jColorUtilsCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(dataSpec.IsEnabledMessage(j, j2 != -1 ? j2 - j : -1L));
            if (jColorUtilsCompanion != -1) {
                jColorUtilsCompanion += this.ToggleMessageCompanion;
            }
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ToggleMessageCompanion, jColorUtilsCompanion);
            for (int iColorUtils = 0; iColorUtils != -1; iColorUtils = trackOutputIsEnabledMessage.ColorUtils(defaultExtractorInput, Integer.MAX_VALUE, true)) {
                this.ToggleMessageCompanion += (long) iColorUtils;
            }
            trackOutputIsEnabledMessage.ColorUtilsCompanion(this.ArtificialStackFrames, 1, (int) this.ToggleMessageCompanion, 0, null);
            DataSourceUtil.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            this.ColorUtils = true;
        } catch (Throwable th) {
            DataSourceUtil.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.source.chunk.MediaChunk
    public final boolean ColorUtils() {
        return this.ColorUtils;
    }
}
