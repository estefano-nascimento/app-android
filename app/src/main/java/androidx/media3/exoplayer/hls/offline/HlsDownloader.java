package androidx.media3.exoplayer.hls.offline;

import android.net.Uri;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.UriUtil;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser;
import androidx.media3.exoplayer.offline.SegmentDownloader;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import com.appsamurai.storyly.exoplayer2.core.audio.SilenceSkippingAudioProcessor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final class HlsDownloader extends SegmentDownloader<HlsPlaylist> {
    public HlsDownloader(MediaItem mediaItem, CacheDataSource.Factory factory, Executor executor) {
        this(mediaItem, new HlsPlaylistParser(), factory, executor);
    }

    private HlsDownloader(MediaItem mediaItem, ParsingLoadable.Parser<HlsPlaylist> parser, CacheDataSource.Factory factory, Executor executor) {
        super(mediaItem, parser, factory, executor, SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // androidx.media3.exoplayer.offline.SegmentDownloader
    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
    public List<SegmentDownloader.Segment> ColorUtilsCompanion(DataSource dataSource, HlsPlaylist hlsPlaylist, boolean z) throws InterruptedException, IOException {
        ArrayList<DataSpec> arrayList = new ArrayList();
        if (hlsPlaylist instanceof HlsMultivariantPlaylist) {
            List<Uri> list = ((HlsMultivariantPlaylist) hlsPlaylist).ColorUtilsCompanion;
            for (int i = 0; i < list.size(); i++) {
                arrayList.add(SegmentDownloader.IsEnabledMessage(list.get(i)));
            }
        } else {
            arrayList.add(SegmentDownloader.IsEnabledMessage(Uri.parse(hlsPlaylist.ICustomTabsCallback)));
        }
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        for (DataSpec dataSpec : arrayList) {
            arrayList2.add(new SegmentDownloader.Segment(0L, dataSpec));
            try {
                HlsMediaPlaylist hlsMediaPlaylist = (HlsMediaPlaylist) FlutterError(dataSource, dataSpec, z);
                List<HlsMediaPlaylist.Segment> list2 = hlsMediaPlaylist.ArtificialStackFrames;
                HlsMediaPlaylist.Segment segment = null;
                for (int i2 = 0; i2 < list2.size(); i2++) {
                    HlsMediaPlaylist.Segment segment2 = list2.get(i2);
                    HlsMediaPlaylist.Segment segment3 = segment2.WakelockPlusApiCodec;
                    if (segment3 != null && segment3 != segment) {
                        IsEnabledMessage(hlsMediaPlaylist, segment3, hashSet, arrayList2);
                        segment = segment3;
                    }
                    IsEnabledMessage(hlsMediaPlaylist, segment2, hashSet, arrayList2);
                }
            } catch (IOException e) {
                if (!z) {
                    throw e;
                }
            }
        }
        return arrayList2;
    }

    private static void IsEnabledMessage(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist.Segment segment, HashSet<Uri> hashSet, ArrayList<SegmentDownloader.Segment> arrayList) {
        String str = hlsMediaPlaylist.ICustomTabsCallback;
        long j = hlsMediaPlaylist._CREATION + segment.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (segment.WakelockPlusApi != null) {
            Uri uriIsEnabledMessageCompanion = UriUtil.IsEnabledMessageCompanion(str, segment.WakelockPlusApi);
            if (hashSet.add(uriIsEnabledMessageCompanion)) {
                arrayList.add(new SegmentDownloader.Segment(j, SegmentDownloader.IsEnabledMessage(uriIsEnabledMessageCompanion)));
            }
        }
        arrayList.add(new SegmentDownloader.Segment(j, new DataSpec(UriUtil.IsEnabledMessageCompanion(str, segment.WakelockPlusApiCompanionExternalSyntheticLambda0), segment.ColorUtils, segment.IsEnabledMessage)));
    }
}
