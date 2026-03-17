package androidx.media3.exoplayer.hls;

import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist;

/* JADX INFO: loaded from: classes6.dex */
public final class HlsManifest {
    public final HlsMediaPlaylist ColorUtils;
    public final HlsMultivariantPlaylist FlutterError;

    HlsManifest(HlsMultivariantPlaylist hlsMultivariantPlaylist, HlsMediaPlaylist hlsMediaPlaylist) {
        this.FlutterError = hlsMultivariantPlaylist;
        this.ColorUtils = hlsMediaPlaylist;
    }
}
