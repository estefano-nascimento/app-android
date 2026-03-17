package androidx.media3.exoplayer.dash;

import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UriUtil;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.dash.DashChunkSource;
import androidx.media3.exoplayer.dash.PlayerEmsgHandler;
import androidx.media3.exoplayer.dash.manifest.AdaptationSet;
import androidx.media3.exoplayer.dash.manifest.BaseUrl;
import androidx.media3.exoplayer.dash.manifest.DashManifest;
import androidx.media3.exoplayer.dash.manifest.RangedUri;
import androidx.media3.exoplayer.dash.manifest.Representation;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import androidx.media3.exoplayer.source.chunk.BaseMediaChunkIterator;
import androidx.media3.exoplayer.source.chunk.BundledChunkExtractor;
import androidx.media3.exoplayer.source.chunk.Chunk;
import androidx.media3.exoplayer.source.chunk.ChunkExtractor;
import androidx.media3.exoplayer.source.chunk.InitializationChunk;
import androidx.media3.exoplayer.source.chunk.MediaChunk;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.LoaderErrorThrower;
import androidx.media3.extractor.ChunkIndex;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.agent.Global;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultDashChunkSource implements DashChunkSource {
    private boolean ArtificialStackFrames;
    private final DataSource ColorUtils;
    private final int[] ColorUtilsCompanion;
    protected final RepresentationHolder[] FlutterError;
    private final int ICustomTabsCallbackDefault;
    private final CmcdConfiguration IsEnabledMessage;
    private final BaseUrlExclusionList IsEnabledMessageCompanion;
    private final LoaderErrorThrower Messages_gKt;
    private long ToggleMessage = C.TIME_UNSET;
    private IOException ToggleMessageCompanion;
    private final long WakelockPlusApi;
    private final PlayerEmsgHandler.PlayerTrackEmsgHandler WakelockPlusApiCodec;
    private DashManifest WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private ExoTrackSelection WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final int WakelockPlusApiCompanioncodec2;

    public static final class Factory implements DashChunkSource.Factory {
        private final ChunkExtractor.Factory ColorUtils;
        private final int FlutterError;
        private final DataSource.Factory IsEnabledMessageCompanion;

        @Override // androidx.media3.exoplayer.dash.DashChunkSource.Factory
        public final /* bridge */ /* synthetic */ DashChunkSource.Factory FlutterError(SubtitleParser.Factory factory) {
            this.ColorUtils.FlutterError(factory);
            return this;
        }

        @Override // androidx.media3.exoplayer.dash.DashChunkSource.Factory
        public final /* synthetic */ DashChunkSource.Factory IsEnabledMessageCompanion(boolean z) {
            this.ColorUtils.ColorUtils(z);
            return this;
        }

        public Factory(DataSource.Factory factory) {
            this(factory, (byte) 0);
        }

        private Factory(DataSource.Factory factory, byte b) {
            this(BundledChunkExtractor.IsEnabledMessage, factory, 1);
        }

        private Factory(ChunkExtractor.Factory factory, DataSource.Factory factory2, int i) {
            this.ColorUtils = factory;
            this.IsEnabledMessageCompanion = factory2;
            this.FlutterError = 1;
        }

        @Override // androidx.media3.exoplayer.dash.DashChunkSource.Factory
        public final DashChunkSource IsEnabledMessageCompanion(LoaderErrorThrower loaderErrorThrower, DashManifest dashManifest, BaseUrlExclusionList baseUrlExclusionList, int i, int[] iArr, ExoTrackSelection exoTrackSelection, int i2, long j, boolean z, List<Format> list, PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler, TransferListener transferListener, PlayerId playerId, CmcdConfiguration cmcdConfiguration) {
            DataSource dataSourceIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
            if (transferListener != null) {
                dataSourceIsEnabledMessage.ColorUtils(transferListener);
            }
            return new DefaultDashChunkSource(this.ColorUtils, loaderErrorThrower, dashManifest, baseUrlExclusionList, i, iArr, exoTrackSelection, i2, dataSourceIsEnabledMessage, j, this.FlutterError, z, list, playerTrackEmsgHandler, playerId, cmcdConfiguration);
        }

        @Override // androidx.media3.exoplayer.dash.DashChunkSource.Factory
        public final Format ColorUtilsCompanion(Format format) {
            return this.ColorUtils.ColorUtilsCompanion(format);
        }
    }

    public DefaultDashChunkSource(ChunkExtractor.Factory factory, LoaderErrorThrower loaderErrorThrower, DashManifest dashManifest, BaseUrlExclusionList baseUrlExclusionList, int i, int[] iArr, ExoTrackSelection exoTrackSelection, int i2, DataSource dataSource, long j, int i3, boolean z, List<Format> list, PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler, PlayerId playerId, CmcdConfiguration cmcdConfiguration) {
        this.Messages_gKt = loaderErrorThrower;
        this.WakelockPlusApiCompanion = dashManifest;
        this.IsEnabledMessageCompanion = baseUrlExclusionList;
        this.ColorUtilsCompanion = iArr;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = exoTrackSelection;
        this.ICustomTabsCallbackDefault = i2;
        this.ColorUtils = dataSource;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i;
        this.WakelockPlusApi = j;
        this.WakelockPlusApiCompanioncodec2 = i3;
        this.WakelockPlusApiCodec = playerTrackEmsgHandler;
        this.IsEnabledMessage = cmcdConfiguration;
        long jColorUtilsCompanion = Util.ColorUtilsCompanion(dashManifest.ColorUtilsCompanion(i));
        ArrayList<Representation> arrayListColorUtils = ColorUtils();
        this.FlutterError = new RepresentationHolder[exoTrackSelection.Messages_gKt()];
        int i4 = 0;
        while (i4 < this.FlutterError.length) {
            Representation representation = arrayListColorUtils.get(exoTrackSelection.ColorUtils(i4));
            BaseUrl baseUrlColorUtilsCompanion = baseUrlExclusionList.ColorUtilsCompanion(representation.IsEnabledMessage);
            RepresentationHolder[] representationHolderArr = this.FlutterError;
            if (baseUrlColorUtilsCompanion == null) {
                baseUrlColorUtilsCompanion = representation.IsEnabledMessage.get(0);
            }
            int i5 = i4;
            representationHolderArr[i5] = new RepresentationHolder(jColorUtilsCompanion, representation, baseUrlColorUtilsCompanion, factory.FlutterError(i2, representation.FlutterError, z, list, playerTrackEmsgHandler, playerId), 0L, representation.ColorUtils());
            i4 = i5 + 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007b  */
    @Override // androidx.media3.exoplayer.source.chunk.ChunkSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long IsEnabledMessage(long r17, androidx.media3.exoplayer.SeekParameters r19) {
        /*
            r16 = this;
            r1 = r17
            r7 = r16
            androidx.media3.exoplayer.dash.DefaultDashChunkSource$RepresentationHolder[] r0 = r7.FlutterError
            int r3 = r0.length
            r4 = 0
        L8:
            if (r4 >= r3) goto L8a
            r5 = r0[r4]
            androidx.media3.exoplayer.dash.DashSegmentIndex r6 = r5.IsEnabledMessage
            if (r6 == 0) goto L86
            androidx.media3.exoplayer.dash.DashSegmentIndex r6 = r5.IsEnabledMessage
            java.lang.Object r6 = androidx.media3.common.util.Assertions.IsEnabledMessageCompanion(r6)
            androidx.media3.exoplayer.dash.DashSegmentIndex r6 = (androidx.media3.exoplayer.dash.DashSegmentIndex) r6
            long r8 = r5.IsEnabledMessageCompanion
            long r8 = r6.FlutterError(r8)
            r10 = 0
            int r6 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r6 == 0) goto L86
            androidx.media3.exoplayer.dash.DashSegmentIndex r0 = r5.IsEnabledMessage
            java.lang.Object r0 = androidx.media3.common.util.Assertions.IsEnabledMessageCompanion(r0)
            androidx.media3.exoplayer.dash.DashSegmentIndex r0 = (androidx.media3.exoplayer.dash.DashSegmentIndex) r0
            long r3 = r5.IsEnabledMessageCompanion
            long r3 = r0.ColorUtilsCompanion(r1, r3)
            long r10 = r5.ColorUtils
            long r3 = r3 + r10
            androidx.media3.exoplayer.dash.DashSegmentIndex r0 = r5.IsEnabledMessage
            java.lang.Object r0 = androidx.media3.common.util.Assertions.IsEnabledMessageCompanion(r0)
            androidx.media3.exoplayer.dash.DashSegmentIndex r0 = (androidx.media3.exoplayer.dash.DashSegmentIndex) r0
            long r10 = r5.ColorUtils
            long r10 = r3 - r10
            long r10 = r0.IsEnabledMessage(r10)
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 >= 0) goto L7b
            r12 = -1
            int r0 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r0 == 0) goto L67
            androidx.media3.exoplayer.dash.DashSegmentIndex r0 = r5.IsEnabledMessage
            java.lang.Object r0 = androidx.media3.common.util.Assertions.IsEnabledMessageCompanion(r0)
            androidx.media3.exoplayer.dash.DashSegmentIndex r0 = (androidx.media3.exoplayer.dash.DashSegmentIndex) r0
            long r14 = r0.IsEnabledMessage()
            long r12 = r5.ColorUtils
            long r14 = r14 + r12
            long r14 = r14 + r8
            r8 = 1
            long r14 = r14 - r8
            int r0 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1))
            if (r0 >= 0) goto L7b
            goto L69
        L67:
            r8 = 1
        L69:
            long r3 = r3 + r8
            androidx.media3.exoplayer.dash.DashSegmentIndex r0 = r5.IsEnabledMessage
            java.lang.Object r0 = androidx.media3.common.util.Assertions.IsEnabledMessageCompanion(r0)
            androidx.media3.exoplayer.dash.DashSegmentIndex r0 = (androidx.media3.exoplayer.dash.DashSegmentIndex) r0
            long r5 = r5.ColorUtils
            long r3 = r3 - r5
            long r3 = r0.IsEnabledMessage(r3)
            r5 = r3
            goto L7c
        L7b:
            r5 = r10
        L7c:
            r0 = r19
            r1 = r17
            r3 = r10
            long r0 = r0.ColorUtilsCompanion(r1, r3, r5)
            return r0
        L86:
            int r4 = r4 + 1
            goto L8
        L8a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.dash.DefaultDashChunkSource.IsEnabledMessage(long, androidx.media3.exoplayer.SeekParameters):long");
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkSource
    public final void FlutterError() throws IOException {
        IOException iOException = this.ToggleMessageCompanion;
        if (iOException != null) {
            throw iOException;
        }
        this.Messages_gKt.FlutterError();
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkSource
    public final int IsEnabledMessage(long j, List<? extends MediaChunk> list) {
        if (this.ToggleMessageCompanion != null || this.WakelockPlusApiCompanionExternalSyntheticLambda1.Messages_gKt() < 2) {
            return list.size();
        }
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion(j, list);
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkSource
    public final boolean IsEnabledMessageCompanion(long j, Chunk chunk, List<? extends MediaChunk> list) {
        if (this.ToggleMessageCompanion != null) {
            return false;
        }
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(j, chunk, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x027b  */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r49v0 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [int] */
    @Override // androidx.media3.exoplayer.source.chunk.ChunkSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(androidx.media3.exoplayer.LoadingInfo r54, long r55, java.util.List<? extends androidx.media3.exoplayer.source.chunk.MediaChunk> r57, androidx.media3.exoplayer.source.chunk.ChunkHolder r58) {
        /*
            Method dump skipped, instruction units count: 1182
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.dash.DefaultDashChunkSource.IsEnabledMessage(androidx.media3.exoplayer.LoadingInfo, long, java.util.List, androidx.media3.exoplayer.source.chunk.ChunkHolder):void");
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkSource
    public final void IsEnabledMessage(Chunk chunk) {
        ChunkIndex chunkIndexFlutterError;
        if (chunk instanceof InitializationChunk) {
            int iIsEnabledMessageCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion(((InitializationChunk) chunk).ICustomTabsCallback);
            RepresentationHolder representationHolder = this.FlutterError[iIsEnabledMessageCompanion];
            if (representationHolder.IsEnabledMessage == null && (chunkIndexFlutterError = ((ChunkExtractor) Assertions.IsEnabledMessageCompanion(representationHolder.ColorUtilsCompanion)).FlutterError()) != null) {
                this.FlutterError[iIsEnabledMessageCompanion] = new RepresentationHolder(representationHolder.IsEnabledMessageCompanion, representationHolder.FlutterError, representationHolder.WakelockPlusApi, representationHolder.ColorUtilsCompanion, representationHolder.ColorUtils, new DashWrappingSegmentIndex(chunkIndexFlutterError, representationHolder.FlutterError.Messages_gKt));
            }
        }
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler = this.WakelockPlusApiCodec;
        if (playerTrackEmsgHandler != null) {
            if (playerTrackEmsgHandler.FlutterError == C.TIME_UNSET || chunk.WakelockPlusApiCodec > playerTrackEmsgHandler.FlutterError) {
                playerTrackEmsgHandler.FlutterError = chunk.WakelockPlusApiCodec;
            }
            PlayerEmsgHandler.this.IsEnabledMessageCompanion = true;
        }
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkSource
    public final boolean IsEnabledMessage(Chunk chunk, boolean z, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
        LoadErrorHandlingPolicy.FallbackSelection fallbackSelectionFlutterError;
        if (!z) {
            return false;
        }
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler = this.WakelockPlusApiCodec;
        if (playerTrackEmsgHandler != null) {
            long j = playerTrackEmsgHandler.FlutterError;
            boolean z2 = j != C.TIME_UNSET && j < chunk.ArtificialStackFrames;
            PlayerEmsgHandler playerEmsgHandler = PlayerEmsgHandler.this;
            if (playerEmsgHandler.ToggleMessageCompanion.IsEnabledMessageCompanion) {
                if (!playerEmsgHandler.IsEnabledMessage) {
                    if (z2) {
                        if (playerEmsgHandler.IsEnabledMessageCompanion) {
                            playerEmsgHandler.IsEnabledMessage = true;
                            playerEmsgHandler.IsEnabledMessageCompanion = false;
                            playerEmsgHandler.ToggleMessage.ColorUtilsCompanion();
                        }
                    }
                }
                return true;
            }
        }
        if (!this.WakelockPlusApiCompanion.IsEnabledMessageCompanion && (chunk instanceof MediaChunk) && (loadErrorInfo.ColorUtils instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) loadErrorInfo.ColorUtils).WakelockPlusApiCompanion == 404) {
            RepresentationHolder representationHolder = this.FlutterError[this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion(chunk.ICustomTabsCallback)];
            long jFlutterError = ((DashSegmentIndex) Assertions.IsEnabledMessageCompanion(representationHolder.IsEnabledMessage)).FlutterError(representationHolder.IsEnabledMessageCompanion);
            if (jFlutterError != -1 && jFlutterError != 0) {
                if (((MediaChunk) chunk).WakelockPlusApiCompanion() > ((((DashSegmentIndex) Assertions.IsEnabledMessageCompanion(representationHolder.IsEnabledMessage)).IsEnabledMessage() + representationHolder.ColorUtils) + jFlutterError) - 1) {
                    this.ArtificialStackFrames = true;
                    return true;
                }
            }
        }
        RepresentationHolder representationHolder2 = this.FlutterError[this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion(chunk.ICustomTabsCallback)];
        BaseUrl baseUrlColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(representationHolder2.FlutterError.IsEnabledMessage);
        if (baseUrlColorUtilsCompanion != null && !representationHolder2.WakelockPlusApi.equals(baseUrlColorUtilsCompanion)) {
            return true;
        }
        ExoTrackSelection exoTrackSelection = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        ImmutableList<BaseUrl> immutableList = representationHolder2.FlutterError.IsEnabledMessage;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int iMessages_gKt = exoTrackSelection.Messages_gKt();
        int i = 0;
        for (int i2 = 0; i2 < iMessages_gKt; i2++) {
            if (exoTrackSelection.IsEnabledMessage(i2, jElapsedRealtime)) {
                i++;
            }
        }
        int iFlutterError = BaseUrlExclusionList.FlutterError(immutableList);
        LoadErrorHandlingPolicy.FallbackOptions fallbackOptions = new LoadErrorHandlingPolicy.FallbackOptions(iFlutterError, iFlutterError - this.IsEnabledMessageCompanion.IsEnabledMessage(immutableList), iMessages_gKt, i);
        if ((!fallbackOptions.ColorUtilsCompanion(2) && !fallbackOptions.ColorUtilsCompanion(1)) || (fallbackSelectionFlutterError = loadErrorHandlingPolicy.FlutterError(fallbackOptions, loadErrorInfo)) == null || !fallbackOptions.ColorUtilsCompanion(fallbackSelectionFlutterError.ColorUtils)) {
            return false;
        }
        if (fallbackSelectionFlutterError.ColorUtils == 2) {
            ExoTrackSelection exoTrackSelection2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            return exoTrackSelection2.IsEnabledMessageCompanion(exoTrackSelection2.IsEnabledMessageCompanion(chunk.ICustomTabsCallback), fallbackSelectionFlutterError.IsEnabledMessage);
        }
        if (fallbackSelectionFlutterError.ColorUtils != 1) {
            return false;
        }
        BaseUrlExclusionList baseUrlExclusionList = this.IsEnabledMessageCompanion;
        BaseUrl baseUrl = representationHolder2.WakelockPlusApi;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() + fallbackSelectionFlutterError.IsEnabledMessage;
        BaseUrlExclusionList.IsEnabledMessageCompanion(baseUrl.IsEnabledMessageCompanion, jElapsedRealtime2, baseUrlExclusionList.ColorUtils);
        if (baseUrl.IsEnabledMessage != Integer.MIN_VALUE) {
            BaseUrlExclusionList.IsEnabledMessageCompanion(Integer.valueOf(baseUrl.IsEnabledMessage), jElapsedRealtime2, baseUrlExclusionList.IsEnabledMessage);
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkSource
    public final void ColorUtilsCompanion() {
        for (RepresentationHolder representationHolder : this.FlutterError) {
            ChunkExtractor chunkExtractor = representationHolder.ColorUtilsCompanion;
            if (chunkExtractor != null) {
                chunkExtractor.IsEnabledMessageCompanion();
            }
        }
    }

    private static long FlutterError(RepresentationHolder representationHolder, MediaChunk mediaChunk, long j, long j2, long j3) {
        if (mediaChunk != null) {
            return mediaChunk.WakelockPlusApiCompanion();
        }
        return Util.IsEnabledMessage(((DashSegmentIndex) Assertions.IsEnabledMessageCompanion(representationHolder.IsEnabledMessage)).ColorUtilsCompanion(j, representationHolder.IsEnabledMessageCompanion) + representationHolder.ColorUtils, j2, j3);
    }

    @RequiresNonNull
    private ArrayList<Representation> ColorUtils() {
        List<AdaptationSet> list = this.WakelockPlusApiCompanion.WakelockPlusApiCompanion.get(this.WakelockPlusApiCompanionExternalSyntheticLambda0).IsEnabledMessage;
        ArrayList<Representation> arrayList = new ArrayList<>();
        for (int i : this.ColorUtilsCompanion) {
            arrayList.addAll(list.get(i).ColorUtilsCompanion);
        }
        return arrayList;
    }

    private long FlutterError(long j) {
        if (this.WakelockPlusApiCompanion.ColorUtils == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        long j2 = this.WakelockPlusApiCompanion.ColorUtils;
        DashManifest dashManifest = this.WakelockPlusApiCompanion;
        return j - Util.ColorUtilsCompanion(j2 + dashManifest.WakelockPlusApiCompanion.get(this.WakelockPlusApiCompanionExternalSyntheticLambda0).ColorUtils);
    }

    private static Pair<String, String> ColorUtils(long j, RangedUri rangedUri, RepresentationHolder representationHolder) {
        long j2 = j + 1;
        if (j2 >= ((DashSegmentIndex) Assertions.IsEnabledMessageCompanion(representationHolder.IsEnabledMessage)).FlutterError(representationHolder.IsEnabledMessageCompanion)) {
            return null;
        }
        RangedUri rangedUriColorUtilsCompanion = ((DashSegmentIndex) Assertions.IsEnabledMessageCompanion(representationHolder.IsEnabledMessage)).ColorUtilsCompanion(j2 - representationHolder.ColorUtils);
        String strFlutterError = UriUtil.FlutterError(UriUtil.IsEnabledMessageCompanion(representationHolder.WakelockPlusApi.ColorUtilsCompanion, rangedUri.ColorUtils), UriUtil.IsEnabledMessageCompanion(representationHolder.WakelockPlusApi.ColorUtilsCompanion, rangedUriColorUtilsCompanion.ColorUtils));
        StringBuilder sb = new StringBuilder();
        sb.append(rangedUriColorUtilsCompanion.IsEnabledMessage);
        sb.append(Global.HYPHEN);
        String string = sb.toString();
        if (rangedUriColorUtilsCompanion.IsEnabledMessageCompanion != -1) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(rangedUriColorUtilsCompanion.IsEnabledMessage + rangedUriColorUtilsCompanion.IsEnabledMessageCompanion);
            string = sb2.toString();
        }
        return new Pair<>(strFlutterError, string);
    }

    private RepresentationHolder ColorUtilsCompanion(int i) {
        RepresentationHolder representationHolder = this.FlutterError[i];
        BaseUrl baseUrlColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(representationHolder.FlutterError.IsEnabledMessage);
        if (baseUrlColorUtilsCompanion == null || baseUrlColorUtilsCompanion.equals(representationHolder.WakelockPlusApi)) {
            return representationHolder;
        }
        RepresentationHolder representationHolder2 = new RepresentationHolder(representationHolder.IsEnabledMessageCompanion, representationHolder.FlutterError, baseUrlColorUtilsCompanion, representationHolder.ColorUtilsCompanion, representationHolder.ColorUtils, representationHolder.IsEnabledMessage);
        this.FlutterError[i] = representationHolder2;
        return representationHolder2;
    }

    protected static final class RepresentationSegmentIterator extends BaseMediaChunkIterator {
        private final RepresentationHolder ColorUtilsCompanion;
        private final long IsEnabledMessage;

        public RepresentationSegmentIterator(RepresentationHolder representationHolder, long j, long j2, long j3) {
            super(j, j2);
            this.ColorUtilsCompanion = representationHolder;
            this.IsEnabledMessage = j3;
        }

        @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
        public final long ColorUtilsCompanion() {
            FlutterError();
            RepresentationHolder representationHolder = this.ColorUtilsCompanion;
            return ((DashSegmentIndex) Assertions.IsEnabledMessageCompanion(representationHolder.IsEnabledMessage)).IsEnabledMessage(ColorUtils() - representationHolder.ColorUtils);
        }

        @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
        public final long IsEnabledMessage() {
            FlutterError();
            return this.ColorUtilsCompanion.ColorUtils(ColorUtils());
        }
    }

    protected static final class RepresentationHolder {
        final long ColorUtils;
        final ChunkExtractor ColorUtilsCompanion;
        public final Representation FlutterError;
        public final DashSegmentIndex IsEnabledMessage;
        final long IsEnabledMessageCompanion;
        public final BaseUrl WakelockPlusApi;

        RepresentationHolder(long j, Representation representation, BaseUrl baseUrl, ChunkExtractor chunkExtractor, long j2, DashSegmentIndex dashSegmentIndex) {
            this.IsEnabledMessageCompanion = j;
            this.FlutterError = representation;
            this.WakelockPlusApi = baseUrl;
            this.ColorUtils = j2;
            this.ColorUtilsCompanion = chunkExtractor;
            this.IsEnabledMessage = dashSegmentIndex;
        }

        public final long ColorUtils(long j) {
            return ((DashSegmentIndex) Assertions.IsEnabledMessageCompanion(this.IsEnabledMessage)).IsEnabledMessage(j - this.ColorUtils) + ((DashSegmentIndex) Assertions.IsEnabledMessageCompanion(this.IsEnabledMessage)).IsEnabledMessageCompanion(j - this.ColorUtils, this.IsEnabledMessageCompanion);
        }

        public final long FlutterError(long j) {
            return ((((DashSegmentIndex) Assertions.IsEnabledMessageCompanion(this.IsEnabledMessage)).IsEnabledMessage(this.IsEnabledMessageCompanion, j) + this.ColorUtils) + ((DashSegmentIndex) Assertions.IsEnabledMessageCompanion(this.IsEnabledMessage)).FlutterError(this.IsEnabledMessageCompanion, j)) - 1;
        }

        public final boolean IsEnabledMessage(long j, long j2) {
            return ((DashSegmentIndex) Assertions.IsEnabledMessageCompanion(this.IsEnabledMessage)).FlutterError() || j2 == C.TIME_UNSET || ColorUtils(j) <= j2;
        }
    }

    @Override // androidx.media3.exoplayer.dash.DashChunkSource
    public final void ColorUtils(DashManifest dashManifest, int i) {
        long jColorUtilsCompanion;
        ArrayList<Representation> arrayListColorUtils;
        int i2;
        RepresentationHolder representationHolder;
        ArrayList<Representation> arrayList;
        int i3;
        RepresentationHolder[] representationHolderArr;
        long jColorUtilsCompanion2;
        long jColorUtilsCompanion3;
        RepresentationHolder representationHolder2;
        DefaultDashChunkSource defaultDashChunkSource = this;
        try {
            defaultDashChunkSource.WakelockPlusApiCompanion = dashManifest;
            defaultDashChunkSource.WakelockPlusApiCompanionExternalSyntheticLambda0 = i;
            jColorUtilsCompanion = Util.ColorUtilsCompanion(dashManifest.ColorUtilsCompanion(i));
            arrayListColorUtils = ColorUtils();
            i2 = 0;
        } catch (BehindLiveWindowException e) {
            e = e;
            defaultDashChunkSource = this;
        }
        while (i2 < defaultDashChunkSource.FlutterError.length) {
            Representation representation = arrayListColorUtils.get(defaultDashChunkSource.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(i2));
            RepresentationHolder[] representationHolderArr2 = defaultDashChunkSource.FlutterError;
            RepresentationHolder representationHolder3 = representationHolderArr2[i2];
            DashSegmentIndex dashSegmentIndexColorUtils = representationHolder3.FlutterError.ColorUtils();
            DashSegmentIndex dashSegmentIndexColorUtils2 = representation.ColorUtils();
            if (dashSegmentIndexColorUtils == null) {
                try {
                    representationHolder = new RepresentationHolder(jColorUtilsCompanion, representation, representationHolder3.WakelockPlusApi, representationHolder3.ColorUtilsCompanion, representationHolder3.ColorUtils, dashSegmentIndexColorUtils);
                    arrayList = arrayListColorUtils;
                    i3 = i2;
                    representationHolderArr = representationHolderArr2;
                } catch (BehindLiveWindowException e2) {
                    e = e2;
                }
            } else {
                if (!dashSegmentIndexColorUtils.FlutterError()) {
                    representationHolder2 = new RepresentationHolder(jColorUtilsCompanion, representation, representationHolder3.WakelockPlusApi, representationHolder3.ColorUtilsCompanion, representationHolder3.ColorUtils, dashSegmentIndexColorUtils2);
                } else {
                    long jFlutterError = dashSegmentIndexColorUtils.FlutterError(jColorUtilsCompanion);
                    if (jFlutterError == 0) {
                        representationHolder2 = new RepresentationHolder(jColorUtilsCompanion, representation, representationHolder3.WakelockPlusApi, representationHolder3.ColorUtilsCompanion, representationHolder3.ColorUtils, dashSegmentIndexColorUtils2);
                    } else {
                        Assertions.IsEnabledMessageCompanion(dashSegmentIndexColorUtils2);
                        long jIsEnabledMessage = dashSegmentIndexColorUtils.IsEnabledMessage();
                        long jIsEnabledMessage2 = dashSegmentIndexColorUtils.IsEnabledMessage(jIsEnabledMessage);
                        long j = jFlutterError + jIsEnabledMessage;
                        arrayList = arrayListColorUtils;
                        long j2 = j - 1;
                        long jIsEnabledMessage3 = dashSegmentIndexColorUtils.IsEnabledMessage(j2);
                        long jIsEnabledMessageCompanion = dashSegmentIndexColorUtils.IsEnabledMessageCompanion(j2, jColorUtilsCompanion);
                        long jIsEnabledMessage4 = dashSegmentIndexColorUtils2.IsEnabledMessage();
                        i3 = i2;
                        representationHolderArr = representationHolderArr2;
                        long jIsEnabledMessage5 = dashSegmentIndexColorUtils2.IsEnabledMessage(jIsEnabledMessage4);
                        long j3 = representationHolder3.ColorUtils;
                        long j4 = jIsEnabledMessage3 + jIsEnabledMessageCompanion;
                        if (j4 == jIsEnabledMessage5) {
                            jColorUtilsCompanion2 = j;
                        } else {
                            if (j4 < jIsEnabledMessage5) {
                                throw new BehindLiveWindowException();
                            }
                            if (jIsEnabledMessage5 < jIsEnabledMessage2) {
                                jColorUtilsCompanion3 = j3 - (dashSegmentIndexColorUtils2.ColorUtilsCompanion(jIsEnabledMessage2, jColorUtilsCompanion) - jIsEnabledMessage);
                                representationHolder = new RepresentationHolder(jColorUtilsCompanion, representation, representationHolder3.WakelockPlusApi, representationHolder3.ColorUtilsCompanion, jColorUtilsCompanion3, dashSegmentIndexColorUtils2);
                            } else {
                                jColorUtilsCompanion2 = dashSegmentIndexColorUtils.ColorUtilsCompanion(jIsEnabledMessage5, jColorUtilsCompanion);
                            }
                        }
                        jColorUtilsCompanion3 = j3 + (jColorUtilsCompanion2 - jIsEnabledMessage4);
                        representationHolder = new RepresentationHolder(jColorUtilsCompanion, representation, representationHolder3.WakelockPlusApi, representationHolder3.ColorUtilsCompanion, jColorUtilsCompanion3, dashSegmentIndexColorUtils2);
                    }
                    defaultDashChunkSource.ToggleMessageCompanion = e;
                    return;
                }
                arrayList = arrayListColorUtils;
                i3 = i2;
                representationHolderArr = representationHolderArr2;
                representationHolder = representationHolder2;
            }
            representationHolderArr[i3] = representationHolder;
            i2 = i3 + 1;
            defaultDashChunkSource = this;
            arrayListColorUtils = arrayList;
        }
    }

    @Override // androidx.media3.exoplayer.dash.DashChunkSource
    public final void IsEnabledMessageCompanion(ExoTrackSelection exoTrackSelection) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = exoTrackSelection;
    }
}
