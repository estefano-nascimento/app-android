package androidx.media3.exoplayer.dash.offline;

import androidx.media3.common.MediaItem;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.exoplayer.dash.BaseUrlExclusionList;
import androidx.media3.exoplayer.dash.manifest.DashManifest;
import androidx.media3.exoplayer.dash.manifest.DashManifestParser;
import androidx.media3.exoplayer.offline.SegmentDownloader;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import com.appsamurai.storyly.exoplayer2.core.audio.SilenceSkippingAudioProcessor;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final class DashDownloader extends SegmentDownloader<DashManifest> {
    private final BaseUrlExclusionList IsEnabledMessageCompanion;

    public DashDownloader(MediaItem mediaItem, CacheDataSource.Factory factory, Executor executor) {
        this(mediaItem, new DashManifestParser(), factory, executor);
    }

    private DashDownloader(MediaItem mediaItem, ParsingLoadable.Parser<DashManifest> parser, CacheDataSource.Factory factory, Executor executor) {
        super(mediaItem, parser, factory, executor, SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US);
        this.IsEnabledMessageCompanion = new BaseUrlExclusionList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0134 A[SYNTHETIC] */
    @Override // androidx.media3.exoplayer.offline.SegmentDownloader
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<androidx.media3.exoplayer.offline.SegmentDownloader.Segment> ColorUtilsCompanion(final androidx.media3.datasource.DataSource r30, androidx.media3.exoplayer.dash.manifest.DashManifest r31, boolean r32) throws java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.dash.offline.DashDownloader.ColorUtilsCompanion(androidx.media3.datasource.DataSource, androidx.media3.exoplayer.dash.manifest.DashManifest, boolean):java.util.List");
    }
}
