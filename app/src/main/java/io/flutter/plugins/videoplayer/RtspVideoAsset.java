package io.flutter.plugins.videoplayer;

import android.content.Context;
import android.net.Uri;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.rtsp.RtspMediaSource;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes10.dex */
final class RtspVideoAsset extends VideoAsset {
    RtspVideoAsset(String str) {
        super(str);
    }

    @Override // io.flutter.plugins.videoplayer.VideoAsset
    final MediaItem getMediaItem() {
        MediaItem.Builder builder = new MediaItem.Builder();
        String str = this.assetUrl;
        builder.ToggleMessageCompanion = str == null ? null : Uri.parse(str);
        return builder.ColorUtils();
    }

    @Override // io.flutter.plugins.videoplayer.VideoAsset
    final MediaSource.Factory getMediaSourceFactory(Context context) {
        return new RtspMediaSource.Factory();
    }
}
