package androidx.media3.exoplayer.hls.playlist;

import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.offline.FilteringManifestParser;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class FilteringHlsPlaylistParserFactory implements HlsPlaylistParserFactory {
    private final List<StreamKey> ColorUtils;
    private final HlsPlaylistParserFactory IsEnabledMessage;

    public FilteringHlsPlaylistParserFactory(HlsPlaylistParserFactory hlsPlaylistParserFactory, List<StreamKey> list) {
        this.IsEnabledMessage = hlsPlaylistParserFactory;
        this.ColorUtils = list;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistParserFactory
    public final ParsingLoadable.Parser<HlsPlaylist> ColorUtilsCompanion() {
        return new FilteringManifestParser(this.IsEnabledMessage.ColorUtilsCompanion(), this.ColorUtils);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistParserFactory
    public final ParsingLoadable.Parser<HlsPlaylist> IsEnabledMessage(HlsMultivariantPlaylist hlsMultivariantPlaylist, HlsMediaPlaylist hlsMediaPlaylist) {
        return new FilteringManifestParser(this.IsEnabledMessage.IsEnabledMessage(hlsMultivariantPlaylist, hlsMediaPlaylist), this.ColorUtils);
    }
}
