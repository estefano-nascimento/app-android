package androidx.media3.exoplayer.smoothstreaming;

import androidx.media3.common.Format;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.smoothstreaming.manifest.SsManifest;
import androidx.media3.exoplayer.source.chunk.ChunkSource;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.LoaderErrorThrower;
import androidx.media3.extractor.text.SubtitleParser;

/* JADX INFO: loaded from: classes6.dex */
public interface SsChunkSource extends ChunkSource {

    public interface Factory {
        Format ColorUtils(Format format);

        Factory ColorUtilsCompanion(SubtitleParser.Factory factory);

        SsChunkSource FlutterError(LoaderErrorThrower loaderErrorThrower, SsManifest ssManifest, int i, ExoTrackSelection exoTrackSelection, TransferListener transferListener, CmcdConfiguration cmcdConfiguration);

        Factory IsEnabledMessageCompanion(boolean z);
    }

    void IsEnabledMessageCompanion(SsManifest ssManifest);

    void IsEnabledMessageCompanion(ExoTrackSelection exoTrackSelection);
}
