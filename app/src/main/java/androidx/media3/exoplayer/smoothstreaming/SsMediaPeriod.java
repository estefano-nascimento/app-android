package androidx.media3.exoplayer.smoothstreaming;

import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.smoothstreaming.SsChunkSource;
import androidx.media3.exoplayer.smoothstreaming.manifest.SsManifest;
import androidx.media3.exoplayer.source.CompositeSequenceableLoaderFactory;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.SequenceableLoader;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.source.chunk.ChunkSampleStream;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.LoaderErrorThrower;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
final class SsMediaPeriod implements MediaPeriod, SequenceableLoader.Callback<ChunkSampleStream<SsChunkSource>> {
    private final MediaSourceEventListener.EventDispatcher ArtificialStackFrames;
    private final SsChunkSource.Factory ColorUtils;
    SsManifest ColorUtilsCompanion;
    private final Allocator FlutterError;
    MediaPeriod.Callback IsEnabledMessage;
    ChunkSampleStream<SsChunkSource>[] IsEnabledMessageCompanion;
    private final CmcdConfiguration Messages_gKt;
    private SequenceableLoader ToggleMessage;
    private final DrmSessionEventListener.EventDispatcher ToggleMessageCompanion;
    private final CompositeSequenceableLoaderFactory WakelockPlusApi;
    private final TrackGroupArray WakelockPlusApiCodec;
    private final DrmSessionManager WakelockPlusApiCompanion;
    private final LoaderErrorThrower WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final TransferListener WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final LoadErrorHandlingPolicy WakelockPlusApiCompanioncodec2;

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long ToggleMessageCompanion() {
        return C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
    public final /* synthetic */ void ColorUtilsCompanion(SequenceableLoader sequenceableLoader) {
        ((MediaPeriod.Callback) Assertions.FlutterError(this.IsEnabledMessage)).ColorUtilsCompanion(this);
    }

    public SsMediaPeriod(SsManifest ssManifest, SsChunkSource.Factory factory, TransferListener transferListener, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, CmcdConfiguration cmcdConfiguration, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, LoaderErrorThrower loaderErrorThrower, Allocator allocator) {
        this.ColorUtilsCompanion = ssManifest;
        this.ColorUtils = factory;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = transferListener;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = loaderErrorThrower;
        this.Messages_gKt = cmcdConfiguration;
        this.WakelockPlusApiCompanion = drmSessionManager;
        this.ToggleMessageCompanion = eventDispatcher;
        this.WakelockPlusApiCompanioncodec2 = loadErrorHandlingPolicy;
        this.ArtificialStackFrames = eventDispatcher2;
        this.FlutterError = allocator;
        this.WakelockPlusApi = compositeSequenceableLoaderFactory;
        TrackGroup[] trackGroupArr = new TrackGroup[ssManifest.WakelockPlusApi.length];
        for (int i = 0; i < ssManifest.WakelockPlusApi.length; i++) {
            Format[] formatArr = ssManifest.WakelockPlusApi[i].ColorUtilsCompanion;
            Format[] formatArr2 = new Format[formatArr.length];
            for (int i2 = 0; i2 < formatArr.length; i2++) {
                Format format = formatArr[i2];
                Format.Builder builder = new Format.Builder(format, (byte) 0);
                builder.ToggleMessageCompanion = drmSessionManager.IsEnabledMessage(format);
                formatArr2[i2] = factory.ColorUtils(new Format(builder, (byte) 0));
            }
            trackGroupArr[i] = new TrackGroup(Integer.toString(i), formatArr2);
        }
        this.WakelockPlusApiCodec = new TrackGroupArray(trackGroupArr);
        this.IsEnabledMessageCompanion = new ChunkSampleStream[0];
        this.ToggleMessage = compositeSequenceableLoaderFactory.FlutterError();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessage(MediaPeriod.Callback callback, long j) {
        this.IsEnabledMessage = callback;
        callback.ColorUtilsCompanion((MediaPeriod) this);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessageCompanion() throws IOException {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessageCompanion(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        int i;
        ExoTrackSelection exoTrackSelection;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < exoTrackSelectionArr.length) {
            SampleStream sampleStream = sampleStreamArr[i2];
            if (sampleStream != null) {
                ChunkSampleStream chunkSampleStream = (ChunkSampleStream) sampleStream;
                if (exoTrackSelectionArr[i2] != null && zArr[i2]) {
                    ((SsChunkSource) chunkSampleStream.ColorUtils).IsEnabledMessageCompanion((ExoTrackSelection) Assertions.FlutterError(exoTrackSelectionArr[i2]));
                    arrayList.add(chunkSampleStream);
                } else {
                    chunkSampleStream.IsEnabledMessage((ChunkSampleStream.ReleaseCallback) null);
                    sampleStreamArr[i2] = null;
                }
            }
            if (sampleStreamArr[i2] != null || (exoTrackSelection = exoTrackSelectionArr[i2]) == null) {
                i = i2;
            } else {
                int iIndexOf = this.WakelockPlusApiCodec.ColorUtils.indexOf(exoTrackSelection.ToggleMessageCompanion());
                if (iIndexOf < 0) {
                    iIndexOf = -1;
                }
                i = i2;
                ChunkSampleStream chunkSampleStream2 = new ChunkSampleStream(this.ColorUtilsCompanion.WakelockPlusApi[iIndexOf].ArtificialStackFrames, null, null, this.ColorUtils.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ColorUtilsCompanion, iIndexOf, exoTrackSelection, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.Messages_gKt), this, this.FlutterError, j, this.WakelockPlusApiCompanion, this.ToggleMessageCompanion, this.WakelockPlusApiCompanioncodec2, this.ArtificialStackFrames);
                arrayList.add(chunkSampleStream2);
                sampleStreamArr[i] = chunkSampleStream2;
                zArr2[i] = true;
            }
            i2 = i + 1;
        }
        ChunkSampleStream<SsChunkSource>[] chunkSampleStreamArr = new ChunkSampleStream[arrayList.size()];
        this.IsEnabledMessageCompanion = chunkSampleStreamArr;
        arrayList.toArray(chunkSampleStreamArr);
        this.ToggleMessage = this.WakelockPlusApi.ColorUtilsCompanion(arrayList, Lists.transform(arrayList, new Function() { // from class: androidx.media3.exoplayer.smoothstreaming.SsMediaPeriod$$ExternalSyntheticLambda0
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return ImmutableList.of(Integer.valueOf(((ChunkSampleStream) obj).WakelockPlusApiCompanion));
            }
        }));
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void ColorUtilsCompanion(long j, boolean z) {
        for (ChunkSampleStream<SsChunkSource> chunkSampleStream : this.IsEnabledMessageCompanion) {
            chunkSampleStream.IsEnabledMessageCompanion(j, z);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final void IsEnabledMessageCompanion(long j) {
        this.ToggleMessage.IsEnabledMessageCompanion(j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean FlutterError(LoadingInfo loadingInfo) {
        return this.ToggleMessage.FlutterError(loadingInfo);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean A_() {
        return this.ToggleMessage.A_();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long IsEnabledMessage() {
        return this.ToggleMessage.IsEnabledMessage();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long ColorUtils() {
        return this.ToggleMessage.ColorUtils();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessage(long j) {
        for (ChunkSampleStream<SsChunkSource> chunkSampleStream : this.IsEnabledMessageCompanion) {
            chunkSampleStream.ColorUtilsCompanion(j);
        }
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long FlutterError(long j, SeekParameters seekParameters) {
        for (ChunkSampleStream<SsChunkSource> chunkSampleStream : this.IsEnabledMessageCompanion) {
            if (chunkSampleStream.WakelockPlusApiCompanion == 2) {
                return chunkSampleStream.ColorUtils.IsEnabledMessage(j, seekParameters);
            }
        }
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final TrackGroupArray FlutterError() {
        return this.WakelockPlusApiCodec;
    }
}
