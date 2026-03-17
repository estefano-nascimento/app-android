package androidx.media3.exoplayer.smoothstreaming.offline;

import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.exoplayer.offline.FilterableManifest;
import androidx.media3.exoplayer.offline.SegmentDownloader;
import androidx.media3.exoplayer.smoothstreaming.manifest.SsManifest;
import androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import com.appsamurai.storyly.exoplayer2.core.audio.SilenceSkippingAudioProcessor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final class SsDownloader extends SegmentDownloader<SsManifest> {
    @Override // androidx.media3.exoplayer.offline.SegmentDownloader
    public final /* synthetic */ List ColorUtilsCompanion(DataSource dataSource, FilterableManifest filterableManifest, boolean z) throws InterruptedException, IOException {
        ArrayList arrayList = new ArrayList();
        for (SsManifest.StreamElement streamElement : ((SsManifest) filterableManifest).WakelockPlusApi) {
            for (int i = 0; i < streamElement.ColorUtilsCompanion.length; i++) {
                for (int i2 = 0; i2 < streamElement.ColorUtils; i2++) {
                    arrayList.add(new SegmentDownloader.Segment(streamElement.IsEnabledMessageCompanion[i2], new DataSpec(streamElement.IsEnabledMessage(i, i2))));
                }
            }
        }
        return arrayList;
    }

    private SsDownloader(MediaItem mediaItem, ParsingLoadable.Parser<SsManifest> parser, CacheDataSource.Factory factory, Executor executor) {
        super(mediaItem, parser, factory, executor, SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US);
    }

    public SsDownloader(MediaItem mediaItem, CacheDataSource.Factory factory, Executor executor) {
        MediaItem.Builder builder = new MediaItem.Builder(mediaItem, (byte) 0);
        builder.ToggleMessageCompanion = Util.FlutterError(((MediaItem.LocalConfiguration) Assertions.FlutterError(mediaItem.IsEnabledMessage)).ToggleMessage);
        this(builder.ColorUtils(), new SsManifestParser(), factory, executor);
    }
}
