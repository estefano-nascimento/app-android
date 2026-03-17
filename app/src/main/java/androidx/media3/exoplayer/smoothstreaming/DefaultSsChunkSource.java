package androidx.media3.exoplayer.smoothstreaming;

import android.net.Uri;
import android.os.SystemClock;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UriUtil;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.smoothstreaming.SsChunkSource;
import androidx.media3.exoplayer.smoothstreaming.manifest.SsManifest;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import androidx.media3.exoplayer.source.chunk.BaseMediaChunkIterator;
import androidx.media3.exoplayer.source.chunk.BundledChunkExtractor;
import androidx.media3.exoplayer.source.chunk.Chunk;
import androidx.media3.exoplayer.source.chunk.ChunkExtractor;
import androidx.media3.exoplayer.source.chunk.ChunkHolder;
import androidx.media3.exoplayer.source.chunk.ContainerMediaChunk;
import androidx.media3.exoplayer.source.chunk.MediaChunk;
import androidx.media3.exoplayer.source.chunk.MediaChunkIterator;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.TrackSelectionUtil;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.LoaderErrorThrower;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.mp4.Track;
import androidx.media3.extractor.text.DefaultSubtitleParserFactory;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultSsChunkSource implements SsChunkSource {
    private final CmcdConfiguration ColorUtils;
    private IOException ColorUtilsCompanion;
    private int FlutterError;
    private final ChunkExtractor[] IsEnabledMessage;
    private final DataSource IsEnabledMessageCompanion;
    private final LoaderErrorThrower Messages_gKt;
    private SsManifest ToggleMessage;
    private long ToggleMessageCompanion = C.TIME_UNSET;
    private final int WakelockPlusApi;
    private ExoTrackSelection WakelockPlusApiCompanion;

    @Override // androidx.media3.exoplayer.source.chunk.ChunkSource
    public final void IsEnabledMessage(Chunk chunk) {
    }

    public static final class Factory implements SsChunkSource.Factory {
        private SubtitleParser.Factory ColorUtilsCompanion = new DefaultSubtitleParserFactory();
        private boolean FlutterError;
        private final DataSource.Factory IsEnabledMessageCompanion;

        public Factory(DataSource.Factory factory) {
            this.IsEnabledMessageCompanion = factory;
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.SsChunkSource.Factory
        public final Format ColorUtils(Format format) {
            String string;
            if (!this.FlutterError || !this.ColorUtilsCompanion.ColorUtils(format)) {
                return format;
            }
            Format.Builder builder = new Format.Builder(format, (byte) 0);
            builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames("application/x-media3-cues");
            builder.WakelockPlusApiCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(format);
            StringBuilder sb = new StringBuilder();
            sb.append(format.MediaBrowserCompatApi21Impl);
            if (format.IPostMessageServiceStub != null) {
                StringBuilder sb2 = new StringBuilder(" ");
                sb2.append(format.IPostMessageServiceStub);
                string = sb2.toString();
            } else {
                string = "";
            }
            sb.append(string);
            builder.ColorUtilsCompanion = sb.toString();
            builder.IPostMessageService = Long.MAX_VALUE;
            return new Format(builder, (byte) 0);
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.SsChunkSource.Factory
        public final SsChunkSource FlutterError(LoaderErrorThrower loaderErrorThrower, SsManifest ssManifest, int i, ExoTrackSelection exoTrackSelection, TransferListener transferListener, CmcdConfiguration cmcdConfiguration) {
            DataSource dataSourceIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
            if (transferListener != null) {
                dataSourceIsEnabledMessage.ColorUtils(transferListener);
            }
            return new DefaultSsChunkSource(loaderErrorThrower, ssManifest, i, exoTrackSelection, dataSourceIsEnabledMessage, cmcdConfiguration, this.ColorUtilsCompanion, this.FlutterError);
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.SsChunkSource.Factory
        public final /* bridge */ /* synthetic */ SsChunkSource.Factory IsEnabledMessageCompanion(boolean z) {
            this.FlutterError = z;
            return this;
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.SsChunkSource.Factory
        public final /* bridge */ /* synthetic */ SsChunkSource.Factory ColorUtilsCompanion(SubtitleParser.Factory factory) {
            this.ColorUtilsCompanion = factory;
            return this;
        }
    }

    public DefaultSsChunkSource(LoaderErrorThrower loaderErrorThrower, SsManifest ssManifest, int i, ExoTrackSelection exoTrackSelection, DataSource dataSource, CmcdConfiguration cmcdConfiguration, SubtitleParser.Factory factory, boolean z) {
        this.Messages_gKt = loaderErrorThrower;
        this.ToggleMessage = ssManifest;
        this.WakelockPlusApi = i;
        this.WakelockPlusApiCompanion = exoTrackSelection;
        this.IsEnabledMessageCompanion = dataSource;
        this.ColorUtils = cmcdConfiguration;
        SsManifest.StreamElement streamElement = ssManifest.WakelockPlusApi[i];
        this.IsEnabledMessage = new ChunkExtractor[exoTrackSelection.Messages_gKt()];
        for (int i2 = 0; i2 < this.IsEnabledMessage.length; i2++) {
            int iColorUtils = exoTrackSelection.ColorUtils(i2);
            Format format = streamElement.ColorUtilsCompanion[iColorUtils];
            this.IsEnabledMessage[i2] = new BundledChunkExtractor(new FragmentedMp4Extractor(factory, !z ? 35 : 3, null, new Track(iColorUtils, streamElement.ArtificialStackFrames, streamElement.WakelockPlusApiCompanionExternalSyntheticLambda1, C.TIME_UNSET, ssManifest.ColorUtilsCompanion, format, 0, format.ITrustedWebActivityService != null ? ((SsManifest.ProtectionElement) Assertions.FlutterError(ssManifest.ToggleMessageCompanion)).ColorUtils : null, streamElement.ArtificialStackFrames == 2 ? 4 : 0, null, null), ImmutableList.of(), null), streamElement.ArtificialStackFrames, format);
        }
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkSource
    public final long IsEnabledMessage(long j, SeekParameters seekParameters) {
        long j2;
        SsManifest.StreamElement streamElement = this.ToggleMessage.WakelockPlusApi[this.WakelockPlusApi];
        int iColorUtilsCompanion = Util.ColorUtilsCompanion(streamElement.IsEnabledMessageCompanion, j, true);
        long j3 = streamElement.IsEnabledMessageCompanion[iColorUtilsCompanion];
        if (j3 >= j || iColorUtilsCompanion >= streamElement.ColorUtils - 1) {
            j2 = j3;
        } else {
            j2 = streamElement.IsEnabledMessageCompanion[iColorUtilsCompanion + 1];
        }
        return seekParameters.ColorUtilsCompanion(j, j3, j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    @Override // androidx.media3.exoplayer.smoothstreaming.SsChunkSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(androidx.media3.exoplayer.smoothstreaming.manifest.SsManifest r10) {
        /*
            r9 = this;
            androidx.media3.exoplayer.smoothstreaming.manifest.SsManifest r0 = r9.ToggleMessage
            androidx.media3.exoplayer.smoothstreaming.manifest.SsManifest$StreamElement[] r0 = r0.WakelockPlusApi
            int r1 = r9.WakelockPlusApi
            r0 = r0[r1]
            int r1 = r0.ColorUtils
            androidx.media3.exoplayer.smoothstreaming.manifest.SsManifest$StreamElement[] r2 = r10.WakelockPlusApi
            int r3 = r9.WakelockPlusApi
            r2 = r2[r3]
            if (r1 == 0) goto L37
            int r3 = r2.ColorUtils
            if (r3 == 0) goto L37
            int r3 = r1 + (-1)
            long[] r4 = r0.IsEnabledMessageCompanion
            r5 = r4[r3]
            long r3 = r0.IsEnabledMessageCompanion(r3)
            long[] r2 = r2.IsEnabledMessageCompanion
            r7 = 0
            r7 = r2[r7]
            long r5 = r5 + r3
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 <= 0) goto L37
            int r1 = r9.FlutterError
            long[] r0 = r0.IsEnabledMessageCompanion
            r2 = 1
            int r0 = androidx.media3.common.util.Util.ColorUtilsCompanion(r0, r7, r2)
            int r1 = r1 + r0
            r9.FlutterError = r1
            goto L3c
        L37:
            int r0 = r9.FlutterError
            int r0 = r0 + r1
            r9.FlutterError = r0
        L3c:
            r9.ToggleMessage = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.smoothstreaming.DefaultSsChunkSource.IsEnabledMessageCompanion(androidx.media3.exoplayer.smoothstreaming.manifest.SsManifest):void");
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkSource
    public final void FlutterError() throws IOException {
        IOException iOException = this.ColorUtilsCompanion;
        if (iOException != null) {
            throw iOException;
        }
        this.Messages_gKt.FlutterError();
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkSource
    public final int IsEnabledMessage(long j, List<? extends MediaChunk> list) {
        if (this.ColorUtilsCompanion != null || this.WakelockPlusApiCompanion.Messages_gKt() < 2) {
            return list.size();
        }
        return this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(j, list);
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkSource
    public final boolean IsEnabledMessageCompanion(long j, Chunk chunk, List<? extends MediaChunk> list) {
        if (this.ColorUtilsCompanion != null) {
            return false;
        }
        return this.WakelockPlusApiCompanion.ColorUtils(j, chunk, list);
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkSource
    public final void IsEnabledMessage(LoadingInfo loadingInfo, long j, List<? extends MediaChunk> list, ChunkHolder chunkHolder) {
        int iWakelockPlusApiCompanion;
        long jIsEnabledMessageCompanion;
        CmcdData.Factory factory;
        if (this.ColorUtilsCompanion != null) {
            return;
        }
        SsManifest.StreamElement streamElement = this.ToggleMessage.WakelockPlusApi[this.WakelockPlusApi];
        if (streamElement.ColorUtils == 0) {
            chunkHolder.FlutterError = !this.ToggleMessage.ColorUtils;
            return;
        }
        if (!list.isEmpty()) {
            iWakelockPlusApiCompanion = (int) (list.get(list.size() - 1).WakelockPlusApiCompanion() - ((long) this.FlutterError));
            if (iWakelockPlusApiCompanion < 0) {
                this.ColorUtilsCompanion = new BehindLiveWindowException();
                return;
            }
        } else {
            iWakelockPlusApiCompanion = Util.ColorUtilsCompanion(streamElement.IsEnabledMessageCompanion, j, true);
        }
        if (iWakelockPlusApiCompanion >= streamElement.ColorUtils) {
            chunkHolder.FlutterError = !this.ToggleMessage.ColorUtils;
            return;
        }
        long j2 = loadingInfo.ColorUtilsCompanion;
        long j3 = j - j2;
        if (this.ToggleMessage.ColorUtils) {
            SsManifest.StreamElement streamElement2 = this.ToggleMessage.WakelockPlusApi[this.WakelockPlusApi];
            int i = streamElement2.ColorUtils - 1;
            jIsEnabledMessageCompanion = (streamElement2.IsEnabledMessageCompanion[i] + streamElement2.IsEnabledMessageCompanion(i)) - j2;
        } else {
            jIsEnabledMessageCompanion = -9223372036854775807L;
        }
        int iMessages_gKt = this.WakelockPlusApiCompanion.Messages_gKt();
        MediaChunkIterator[] mediaChunkIteratorArr = new MediaChunkIterator[iMessages_gKt];
        for (int i2 = 0; i2 < iMessages_gKt; i2++) {
            mediaChunkIteratorArr[i2] = new StreamElementIterator(streamElement, this.WakelockPlusApiCompanion.ColorUtils(i2), iWakelockPlusApiCompanion);
        }
        this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(j2, j3, jIsEnabledMessageCompanion, list, mediaChunkIteratorArr);
        long j4 = streamElement.IsEnabledMessageCompanion[iWakelockPlusApiCompanion];
        long jIsEnabledMessageCompanion2 = j4 + streamElement.IsEnabledMessageCompanion(iWakelockPlusApiCompanion);
        long j5 = !list.isEmpty() ? -9223372036854775807L : j;
        int i3 = this.FlutterError;
        int iFlutterError = this.WakelockPlusApiCompanion.FlutterError();
        ChunkExtractor chunkExtractor = this.IsEnabledMessage[iFlutterError];
        int iColorUtils = this.WakelockPlusApiCompanion.ColorUtils(iFlutterError);
        Uri uriIsEnabledMessage = streamElement.IsEnabledMessage(iColorUtils, iWakelockPlusApiCompanion);
        CmcdConfiguration cmcdConfiguration = this.ColorUtils;
        if (cmcdConfiguration != null) {
            factory = new CmcdData.Factory(cmcdConfiguration, this.WakelockPlusApiCompanion, Math.max(0L, j3), loadingInfo.IsEnabledMessage, "s", this.ToggleMessage.ColorUtils, loadingInfo.FlutterError(this.ToggleMessageCompanion), list.isEmpty());
            long j6 = jIsEnabledMessageCompanion2 - j4;
            Assertions.ColorUtilsCompanion(j6 >= 0);
            factory.ColorUtilsCompanion = j6;
            factory.FlutterError = CmcdData.Factory.ColorUtils(this.WakelockPlusApiCompanion);
            int i4 = iWakelockPlusApiCompanion + 1;
            if (i4 < streamElement.ColorUtils) {
                factory.IsEnabledMessageCompanion = UriUtil.FlutterError(uriIsEnabledMessage, streamElement.IsEnabledMessage(iColorUtils, i4));
            }
        } else {
            factory = null;
        }
        this.ToggleMessageCompanion = SystemClock.elapsedRealtime();
        Format formatWakelockPlusApiCompanion = this.WakelockPlusApiCompanion.WakelockPlusApiCompanion();
        DataSource dataSource = this.IsEnabledMessageCompanion;
        int iColorUtilsCompanion = this.WakelockPlusApiCompanion.ColorUtilsCompanion();
        Object objColorUtils = this.WakelockPlusApiCompanion.ColorUtils();
        int i5 = iWakelockPlusApiCompanion + i3;
        DataSpec.Builder builder = new DataSpec.Builder();
        builder.ToggleMessage = uriIsEnabledMessage;
        DataSpec dataSpecColorUtils = builder.ColorUtils();
        chunkHolder.ColorUtils = new ContainerMediaChunk(dataSource, factory != null ? factory.IsEnabledMessageCompanion().IsEnabledMessageCompanion(dataSpecColorUtils) : dataSpecColorUtils, formatWakelockPlusApiCompanion, iColorUtilsCompanion, objColorUtils, j4, jIsEnabledMessageCompanion2, j5, C.TIME_UNSET, i5, 1, j4, chunkExtractor);
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkSource
    public final boolean IsEnabledMessage(Chunk chunk, boolean z, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
        LoadErrorHandlingPolicy.FallbackSelection fallbackSelectionFlutterError = loadErrorHandlingPolicy.FlutterError(TrackSelectionUtil.IsEnabledMessage(this.WakelockPlusApiCompanion), loadErrorInfo);
        if (z && fallbackSelectionFlutterError != null && fallbackSelectionFlutterError.ColorUtils == 2) {
            ExoTrackSelection exoTrackSelection = this.WakelockPlusApiCompanion;
            if (exoTrackSelection.IsEnabledMessageCompanion(exoTrackSelection.IsEnabledMessageCompanion(chunk.ICustomTabsCallback), fallbackSelectionFlutterError.IsEnabledMessage)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkSource
    public final void ColorUtilsCompanion() {
        for (ChunkExtractor chunkExtractor : this.IsEnabledMessage) {
            chunkExtractor.IsEnabledMessageCompanion();
        }
    }

    static final class StreamElementIterator extends BaseMediaChunkIterator {
        private final SsManifest.StreamElement IsEnabledMessage;
        private final int IsEnabledMessageCompanion;

        public StreamElementIterator(SsManifest.StreamElement streamElement, int i, int i2) {
            super(i2, streamElement.ColorUtils - 1);
            this.IsEnabledMessage = streamElement;
            this.IsEnabledMessageCompanion = i;
        }

        @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
        public final long ColorUtilsCompanion() {
            FlutterError();
            SsManifest.StreamElement streamElement = this.IsEnabledMessage;
            return streamElement.IsEnabledMessageCompanion[(int) ColorUtils()];
        }

        @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
        public final long IsEnabledMessage() {
            FlutterError();
            SsManifest.StreamElement streamElement = this.IsEnabledMessage;
            return streamElement.IsEnabledMessageCompanion[(int) ColorUtils()] + this.IsEnabledMessage.IsEnabledMessageCompanion((int) ColorUtils());
        }
    }

    @Override // androidx.media3.exoplayer.smoothstreaming.SsChunkSource
    public final void IsEnabledMessageCompanion(ExoTrackSelection exoTrackSelection) {
        this.WakelockPlusApiCompanion = exoTrackSelection;
    }
}
