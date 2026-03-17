package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.TrackOutput;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class ContainerMediaChunk extends BaseMediaChunk {
    private final int ColorUtils;
    private final long Messages_gKt;
    private final ChunkExtractor ToggleMessage;
    private boolean ToggleMessageCompanion;
    private long WakelockPlusApi;
    private volatile boolean WakelockPlusApiCompanion;

    public ContainerMediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, ChunkExtractor chunkExtractor) {
        super(dataSource, dataSpec, format, i, obj, j, j2, j3, j4, j5);
        this.ColorUtils = i2;
        this.Messages_gKt = j6;
        this.ToggleMessage = chunkExtractor;
    }

    @Override // androidx.media3.exoplayer.source.chunk.MediaChunk
    public final long WakelockPlusApiCompanion() {
        return this._BOUNDARY + ((long) this.ColorUtils);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void IsEnabledMessage() throws IOException {
        BaseMediaChunkOutput baseMediaChunkOutput = (BaseMediaChunkOutput) Assertions.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
        if (this.WakelockPlusApi == 0) {
            baseMediaChunkOutput.IsEnabledMessageCompanion(this.Messages_gKt);
            this.ToggleMessage.IsEnabledMessage(baseMediaChunkOutput, this.ColorUtilsCompanion == C.TIME_UNSET ? -9223372036854775807L : this.ColorUtilsCompanion - this.Messages_gKt, this.IsEnabledMessage != C.TIME_UNSET ? this.IsEnabledMessage - this.Messages_gKt : -9223372036854775807L);
        }
        try {
            DataSpec dataSpec = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            long j = this.WakelockPlusApi;
            long j2 = dataSpec.ToggleMessageCompanion;
            DataSpec dataSpecIsEnabledMessage = dataSpec.IsEnabledMessage(j, j2 != -1 ? j2 - j : -1L);
            DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(this.WakelockPlusApiCompanionExternalSyntheticLambda1, dataSpecIsEnabledMessage.ToggleMessage, this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(dataSpecIsEnabledMessage));
            while (!this.WakelockPlusApiCompanion && this.ToggleMessage.ColorUtilsCompanion(defaultExtractorInput)) {
                try {
                } finally {
                    this.WakelockPlusApi = defaultExtractorInput.ColorUtilsCompanion() - this.WakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessage;
                }
            }
            if (MimeTypes.Messages_gKt(this.ICustomTabsCallback.IPostMessageService_Parcel) && ((this.ICustomTabsCallback.MediaBrowserCompatItemCallback > 1 || this.ICustomTabsCallback.MediaBrowserCompatCustomActionCallback > 1) && this.ICustomTabsCallback.MediaBrowserCompatItemCallback != -1 && this.ICustomTabsCallback.MediaBrowserCompatCustomActionCallback != -1)) {
                TrackOutput trackOutputIsEnabledMessage = baseMediaChunkOutput.IsEnabledMessage(4);
                int i = this.ICustomTabsCallback.MediaBrowserCompatItemCallback * this.ICustomTabsCallback.MediaBrowserCompatCustomActionCallback;
                long j3 = (this.WakelockPlusApiCodec - this.ArtificialStackFrames) / ((long) i);
                for (int i2 = 1; i2 < i; i2++) {
                    trackOutputIsEnabledMessage.FlutterError(new ParsableByteArray(), 0);
                    trackOutputIsEnabledMessage.ColorUtilsCompanion(((long) i2) * j3, 0, 0, 0, null);
                }
            }
            DataSourceUtil.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            this.ToggleMessageCompanion = !this.WakelockPlusApiCompanion;
        } catch (Throwable th) {
            DataSourceUtil.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.source.chunk.MediaChunk
    public final boolean ColorUtils() {
        return this.ToggleMessageCompanion;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void FlutterError() {
        this.WakelockPlusApiCompanion = true;
    }
}
