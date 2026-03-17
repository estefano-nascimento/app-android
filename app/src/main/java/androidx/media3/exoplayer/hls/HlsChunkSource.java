package androidx.media3.exoplayer.hls;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UriUtil;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import androidx.media3.exoplayer.source.chunk.BaseMediaChunkIterator;
import androidx.media3.exoplayer.source.chunk.Chunk;
import androidx.media3.exoplayer.source.chunk.DataChunk;
import androidx.media3.exoplayer.source.chunk.MediaChunk;
import androidx.media3.exoplayer.source.chunk.MediaChunkIterator;
import androidx.media3.exoplayer.trackselection.BaseTrackSelection;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
class HlsChunkSource {
    final Format[] ArtificialStackFrames;
    final CmcdConfiguration ColorUtils;
    IOException ColorUtilsCompanion;
    boolean CoroutineDebuggingKt;
    final HlsExtractorFactory FlutterError;
    final TrackGroup ICustomTabsCallback;
    final TimestampAdjusterProvider ICustomTabsCallbackDefault;
    private final DataSource ICustomTabsCallbackStub;
    ExoTrackSelection ICustomTabsService;
    boolean IsEnabledMessage;
    Uri IsEnabledMessageCompanion;
    final DataSource ToggleMessageCompanion;
    final HlsPlaylistTracker WakelockPlusApiCodec;
    boolean WakelockPlusApiCompanion;
    final Uri[] WakelockPlusApiCompanionExternalSyntheticLambda0;
    final PlayerId WakelockPlusApiCompanionExternalSyntheticLambda1;
    final List<Format> WakelockPlusApiCompanioncodec2;
    final long _CREATION;
    long WakelockPlusApi = C.TIME_UNSET;
    final FullSegmentEncryptionKeyCache Messages_gKt = new FullSegmentEncryptionKeyCache();
    byte[] _BOUNDARY = Util.ColorUtilsCompanion;
    long ToggleMessage = C.TIME_UNSET;

    public static final class HlsChunkHolder {
        public Chunk IsEnabledMessageCompanion = null;
        public boolean ColorUtils = false;
        public Uri FlutterError = null;
    }

    public HlsChunkSource(HlsExtractorFactory hlsExtractorFactory, HlsPlaylistTracker hlsPlaylistTracker, Uri[] uriArr, Format[] formatArr, HlsDataSourceFactory hlsDataSourceFactory, TransferListener transferListener, TimestampAdjusterProvider timestampAdjusterProvider, long j, List<Format> list, PlayerId playerId, CmcdConfiguration cmcdConfiguration) {
        this.FlutterError = hlsExtractorFactory;
        this.WakelockPlusApiCodec = hlsPlaylistTracker;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = uriArr;
        this.ArtificialStackFrames = formatArr;
        this.ICustomTabsCallbackDefault = timestampAdjusterProvider;
        this._CREATION = j;
        this.WakelockPlusApiCompanioncodec2 = list;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = playerId;
        this.ColorUtils = cmcdConfiguration;
        DataSource dataSourceIsEnabledMessageCompanion = hlsDataSourceFactory.IsEnabledMessageCompanion();
        this.ToggleMessageCompanion = dataSourceIsEnabledMessageCompanion;
        if (transferListener != null) {
            dataSourceIsEnabledMessageCompanion.ColorUtils(transferListener);
        }
        this.ICustomTabsCallbackStub = hlsDataSourceFactory.IsEnabledMessageCompanion();
        this.ICustomTabsCallback = new TrackGroup(formatArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < uriArr.length; i++) {
            if ((formatArr[i].write & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        this.ICustomTabsService = new InitializationTrackSelection(this.ICustomTabsCallback, Ints.toArray(arrayList));
    }

    public final void ColorUtils() throws IOException {
        IOException iOException = this.ColorUtilsCompanion;
        if (iOException != null) {
            throw iOException;
        }
        Uri uri = this.IsEnabledMessageCompanion;
        if (uri == null || !this.CoroutineDebuggingKt) {
            return;
        }
        this.WakelockPlusApiCodec.IsEnabledMessage(uri);
    }

    public final void ColorUtilsCompanion() {
        this.WakelockPlusApiCodec.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0[this.ICustomTabsService.WakelockPlusApi()]);
        this.ColorUtilsCompanion = null;
    }

    public final int IsEnabledMessage(HlsMediaChunk hlsMediaChunk) {
        List<HlsMediaPlaylist.Part> list;
        int i = -1;
        if (hlsMediaChunk.WakelockPlusApiCompanion == -1) {
            return 1;
        }
        Uri[] uriArr = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        TrackGroup trackGroup = this.ICustomTabsCallback;
        Format format = hlsMediaChunk.ICustomTabsCallback;
        int i2 = 0;
        while (true) {
            Format[] formatArr = trackGroup.IsEnabledMessageCompanion;
            if (i2 >= formatArr.length) {
                break;
            }
            if (format == formatArr[i2]) {
                i = i2;
                break;
            }
            i2++;
        }
        HlsMediaPlaylist hlsMediaPlaylist = (HlsMediaPlaylist) Assertions.FlutterError(this.WakelockPlusApiCodec.ColorUtilsCompanion(uriArr[i], false));
        int i3 = (int) (hlsMediaChunk._BOUNDARY - hlsMediaPlaylist.Messages_gKt);
        if (i3 < 0) {
            return 1;
        }
        if (i3 < hlsMediaPlaylist.ArtificialStackFrames.size()) {
            list = hlsMediaPlaylist.ArtificialStackFrames.get(i3).IsEnabledMessageCompanion;
        } else {
            list = hlsMediaPlaylist._BOUNDARY;
        }
        if (hlsMediaChunk.WakelockPlusApiCompanion >= list.size()) {
            return 2;
        }
        HlsMediaPlaylist.Part part = list.get(hlsMediaChunk.WakelockPlusApiCompanion);
        if (part.IsEnabledMessageCompanion) {
            return 0;
        }
        return !Util.IsEnabledMessageCompanion(Uri.parse(UriUtil.ColorUtils(hlsMediaPlaylist.ICustomTabsCallback, part.WakelockPlusApiCompanionExternalSyntheticLambda0)), hlsMediaChunk.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApi) ? 2 : 1;
    }

    static SegmentBaseHolder IsEnabledMessageCompanion(HlsMediaPlaylist hlsMediaPlaylist, long j, int i) {
        int i2 = (int) (j - hlsMediaPlaylist.Messages_gKt);
        if (i2 == hlsMediaPlaylist.ArtificialStackFrames.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < hlsMediaPlaylist._BOUNDARY.size()) {
                return new SegmentBaseHolder(hlsMediaPlaylist._BOUNDARY.get(i), j, i);
            }
            return null;
        }
        HlsMediaPlaylist.Segment segment = hlsMediaPlaylist.ArtificialStackFrames.get(i2);
        if (i == -1) {
            return new SegmentBaseHolder(segment, j, -1);
        }
        if (i < segment.IsEnabledMessageCompanion.size()) {
            return new SegmentBaseHolder(segment.IsEnabledMessageCompanion.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < hlsMediaPlaylist.ArtificialStackFrames.size()) {
            return new SegmentBaseHolder(hlsMediaPlaylist.ArtificialStackFrames.get(i3), j + 1, -1);
        }
        if (hlsMediaPlaylist._BOUNDARY.isEmpty()) {
            return null;
        }
        return new SegmentBaseHolder(hlsMediaPlaylist._BOUNDARY.get(0), j + 1, 0);
    }

    public final MediaChunkIterator[] ColorUtils(HlsMediaChunk hlsMediaChunk, long j) {
        int i;
        List listOf;
        boolean z = false;
        if (hlsMediaChunk != null) {
            TrackGroup trackGroup = this.ICustomTabsCallback;
            Format format = hlsMediaChunk.ICustomTabsCallback;
            int i2 = 0;
            while (true) {
                Format[] formatArr = trackGroup.IsEnabledMessageCompanion;
                if (i2 >= formatArr.length) {
                    break;
                }
                if (format == formatArr[i2]) {
                    i = i2;
                    break;
                }
                i2++;
            }
        } else {
            i = -1;
        }
        int iMessages_gKt = this.ICustomTabsService.Messages_gKt();
        MediaChunkIterator[] mediaChunkIteratorArr = new MediaChunkIterator[iMessages_gKt];
        int i3 = 0;
        while (i3 < iMessages_gKt) {
            int iColorUtils = this.ICustomTabsService.ColorUtils(i3);
            Uri uri = this.WakelockPlusApiCompanionExternalSyntheticLambda0[iColorUtils];
            if (!this.WakelockPlusApiCodec.IsEnabledMessageCompanion(uri)) {
                mediaChunkIteratorArr[i3] = MediaChunkIterator.FlutterError;
            } else {
                HlsMediaPlaylist hlsMediaPlaylistColorUtilsCompanion = this.WakelockPlusApiCodec.ColorUtilsCompanion(uri, z);
                Assertions.FlutterError(hlsMediaPlaylistColorUtilsCompanion);
                long jColorUtilsCompanion = hlsMediaPlaylistColorUtilsCompanion._CREATION - this.WakelockPlusApiCodec.ColorUtilsCompanion();
                Pair<Long, Integer> pairIsEnabledMessage = IsEnabledMessage(hlsMediaChunk, iColorUtils != i ? true : z, hlsMediaPlaylistColorUtilsCompanion, jColorUtilsCompanion, j);
                long jLongValue = ((Long) pairIsEnabledMessage.first).longValue();
                int iIntValue = ((Integer) pairIsEnabledMessage.second).intValue();
                String str = hlsMediaPlaylistColorUtilsCompanion.ICustomTabsCallback;
                int i4 = (int) (jLongValue - hlsMediaPlaylistColorUtilsCompanion.Messages_gKt);
                if (i4 < 0 || hlsMediaPlaylistColorUtilsCompanion.ArtificialStackFrames.size() < i4) {
                    listOf = ImmutableList.of();
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i4 < hlsMediaPlaylistColorUtilsCompanion.ArtificialStackFrames.size()) {
                        if (iIntValue != -1) {
                            HlsMediaPlaylist.Segment segment = hlsMediaPlaylistColorUtilsCompanion.ArtificialStackFrames.get(i4);
                            if (iIntValue == 0) {
                                arrayList.add(segment);
                            } else if (iIntValue < segment.IsEnabledMessageCompanion.size()) {
                                List<HlsMediaPlaylist.Part> list = segment.IsEnabledMessageCompanion;
                                arrayList.addAll(list.subList(iIntValue, list.size()));
                            }
                            i4++;
                        }
                        arrayList.addAll(hlsMediaPlaylistColorUtilsCompanion.ArtificialStackFrames.subList(i4, hlsMediaPlaylistColorUtilsCompanion.ArtificialStackFrames.size()));
                        iIntValue = 0;
                    }
                    if (hlsMediaPlaylistColorUtilsCompanion.ToggleMessage != C.TIME_UNSET) {
                        if (iIntValue == -1) {
                            iIntValue = 0;
                        }
                        if (iIntValue < hlsMediaPlaylistColorUtilsCompanion._BOUNDARY.size()) {
                            arrayList.addAll(hlsMediaPlaylistColorUtilsCompanion._BOUNDARY.subList(iIntValue, hlsMediaPlaylistColorUtilsCompanion._BOUNDARY.size()));
                        }
                    }
                    listOf = Collections.unmodifiableList(arrayList);
                }
                mediaChunkIteratorArr[i3] = new HlsMediaPlaylistSegmentIterator(str, jColorUtilsCompanion, listOf);
            }
            i3++;
            z = false;
        }
        return mediaChunkIteratorArr;
    }

    final Chunk ColorUtilsCompanion(Uri uri, int i, boolean z, CmcdData.Factory factory) {
        if (uri == null) {
            return null;
        }
        byte[] bArrRemove = this.Messages_gKt.ColorUtilsCompanion.remove(Assertions.FlutterError(uri));
        if (bArrRemove == null) {
            DataSpec.Builder builder = new DataSpec.Builder();
            builder.ToggleMessage = uri;
            builder.FlutterError = 1;
            DataSpec dataSpecColorUtils = builder.ColorUtils();
            if (factory != null) {
                if (z) {
                    factory.FlutterError = "i";
                }
                dataSpecColorUtils = factory.IsEnabledMessageCompanion().IsEnabledMessageCompanion(dataSpecColorUtils);
            }
            return new EncryptionKeyChunk(this.ICustomTabsCallbackStub, dataSpecColorUtils, this.ArtificialStackFrames[i], this.ICustomTabsService.ColorUtilsCompanion(), this.ICustomTabsService.ColorUtils(), this._BOUNDARY);
        }
        this.Messages_gKt.ColorUtilsCompanion.put((Uri) Assertions.FlutterError(uri), (byte[]) Assertions.FlutterError(bArrRemove));
        return null;
    }

    static Uri IsEnabledMessage(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist.SegmentBase segmentBase) {
        if (segmentBase == null || segmentBase.WakelockPlusApi == null) {
            return null;
        }
        return UriUtil.IsEnabledMessageCompanion(hlsMediaPlaylist.ICustomTabsCallback, segmentBase.WakelockPlusApi);
    }

    static final class SegmentBaseHolder {
        public final long ColorUtils;
        public final int FlutterError;
        public final boolean IsEnabledMessage;
        public final HlsMediaPlaylist.SegmentBase IsEnabledMessageCompanion;

        public SegmentBaseHolder(HlsMediaPlaylist.SegmentBase segmentBase, long j, int i) {
            this.IsEnabledMessageCompanion = segmentBase;
            this.ColorUtils = j;
            this.FlutterError = i;
            this.IsEnabledMessage = (segmentBase instanceof HlsMediaPlaylist.Part) && ((HlsMediaPlaylist.Part) segmentBase).IsEnabledMessageCompanion;
        }
    }

    static final class InitializationTrackSelection extends BaseTrackSelection {
        private int IsEnabledMessageCompanion;

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final Object ColorUtils() {
            return null;
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final int ColorUtilsCompanion() {
            return 0;
        }

        public InitializationTrackSelection(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
            this.IsEnabledMessageCompanion = IsEnabledMessageCompanion(trackGroup.IsEnabledMessageCompanion[iArr[0]]);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final void IsEnabledMessageCompanion(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] mediaChunkIteratorArr) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (IsEnabledMessage(this.IsEnabledMessageCompanion, jElapsedRealtime)) {
                for (int i = this.IsEnabledMessage - 1; i >= 0; i--) {
                    if (!IsEnabledMessage(i, jElapsedRealtime)) {
                        this.IsEnabledMessageCompanion = i;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
        public final int FlutterError() {
            return this.IsEnabledMessageCompanion;
        }
    }

    final Pair<Long, Integer> IsEnabledMessage(HlsMediaChunk hlsMediaChunk, boolean z, HlsMediaPlaylist hlsMediaPlaylist, long j, long j2) {
        List<HlsMediaPlaylist.Part> list;
        long jWakelockPlusApiCompanion;
        if (hlsMediaChunk == null || z) {
            long j3 = hlsMediaPlaylist.ColorUtilsCompanion;
            if (hlsMediaChunk != null && !this.IsEnabledMessage) {
                j2 = hlsMediaChunk.ArtificialStackFrames;
            }
            if (!hlsMediaPlaylist.FlutterError && j2 >= j3 + j) {
                return new Pair<>(Long.valueOf(hlsMediaPlaylist.Messages_gKt + ((long) hlsMediaPlaylist.ArtificialStackFrames.size())), -1);
            }
            long j4 = j2 - j;
            int i = 0;
            int iIsEnabledMessageCompanion = Util.IsEnabledMessageCompanion((List<? extends Comparable<? super Long>>) hlsMediaPlaylist.ArtificialStackFrames, Long.valueOf(j4), true, !this.WakelockPlusApiCodec.FlutterError() || hlsMediaChunk == null);
            long j5 = ((long) iIsEnabledMessageCompanion) + hlsMediaPlaylist.Messages_gKt;
            if (iIsEnabledMessageCompanion >= 0) {
                HlsMediaPlaylist.Segment segment = hlsMediaPlaylist.ArtificialStackFrames.get(iIsEnabledMessageCompanion);
                if (j4 < segment.WakelockPlusApiCompanionExternalSyntheticLambda1 + segment.Messages_gKt) {
                    list = segment.IsEnabledMessageCompanion;
                } else {
                    list = hlsMediaPlaylist._BOUNDARY;
                }
                while (true) {
                    if (i >= list.size()) {
                        break;
                    }
                    HlsMediaPlaylist.Part part = list.get(i);
                    if (j4 >= part.WakelockPlusApiCompanionExternalSyntheticLambda1 + part.Messages_gKt) {
                        i++;
                    } else if (part.ColorUtilsCompanion) {
                        j5 += list == hlsMediaPlaylist._BOUNDARY ? 1L : 0L;
                        i = i;
                    }
                }
            }
            return new Pair<>(Long.valueOf(j5), Integer.valueOf(i));
        }
        if (hlsMediaChunk.IsEnabledMessage) {
            if (hlsMediaChunk.WakelockPlusApiCompanion == -1) {
                jWakelockPlusApiCompanion = hlsMediaChunk.WakelockPlusApiCompanion();
            } else {
                jWakelockPlusApiCompanion = hlsMediaChunk._BOUNDARY;
            }
            return new Pair<>(Long.valueOf(jWakelockPlusApiCompanion), Integer.valueOf(hlsMediaChunk.WakelockPlusApiCompanion != -1 ? hlsMediaChunk.WakelockPlusApiCompanion + 1 : -1));
        }
        return new Pair<>(Long.valueOf(hlsMediaChunk._BOUNDARY), Integer.valueOf(hlsMediaChunk.WakelockPlusApiCompanion));
    }

    static final class EncryptionKeyChunk extends DataChunk {
        byte[] FlutterError;

        public EncryptionKeyChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i, Object obj, byte[] bArr) {
            super(dataSource, dataSpec, format, i, obj, bArr);
        }

        @Override // androidx.media3.exoplayer.source.chunk.DataChunk
        public final void ColorUtils(byte[] bArr, int i) {
            this.FlutterError = Arrays.copyOf(bArr, i);
        }
    }

    static final class HlsMediaPlaylistSegmentIterator extends BaseMediaChunkIterator {
        private final List<HlsMediaPlaylist.SegmentBase> ColorUtils;
        private final String ColorUtilsCompanion;
        private final long IsEnabledMessageCompanion;

        public HlsMediaPlaylistSegmentIterator(String str, long j, List<HlsMediaPlaylist.SegmentBase> list) {
            super(0L, list.size() - 1);
            this.ColorUtilsCompanion = str;
            this.IsEnabledMessageCompanion = j;
            this.ColorUtils = list;
        }

        @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
        public final long ColorUtilsCompanion() {
            FlutterError();
            return this.IsEnabledMessageCompanion + this.ColorUtils.get((int) ColorUtils()).WakelockPlusApiCompanionExternalSyntheticLambda1;
        }

        @Override // androidx.media3.exoplayer.source.chunk.MediaChunkIterator
        public final long IsEnabledMessage() {
            FlutterError();
            HlsMediaPlaylist.SegmentBase segmentBase = this.ColorUtils.get((int) ColorUtils());
            return this.IsEnabledMessageCompanion + segmentBase.WakelockPlusApiCompanionExternalSyntheticLambda1 + segmentBase.Messages_gKt;
        }
    }
}
