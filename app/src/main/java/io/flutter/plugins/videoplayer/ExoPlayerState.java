package io.flutter.plugins.videoplayer;

import androidx.media3.common.PlaybackParameters;
import androidx.media3.exoplayer.ExoPlayer;

/* JADX INFO: loaded from: classes10.dex */
final class ExoPlayerState {
    private final PlaybackParameters playbackParameters;
    private final long position;
    private final int repeatMode;
    private final float volume;

    static ExoPlayerState save(ExoPlayer exoPlayer) {
        return new ExoPlayerState(exoPlayer.CoroutineDebuggingKt(), exoPlayer.ICustomTabsService_Parcel(), exoPlayer.IPostMessageServiceDefault(), exoPlayer.ICustomTabsCallbackStub());
    }

    private ExoPlayerState(long j, int i, float f, PlaybackParameters playbackParameters) {
        this.position = j;
        this.repeatMode = i;
        this.volume = f;
        this.playbackParameters = playbackParameters;
    }

    final void restore(ExoPlayer exoPlayer) {
        exoPlayer.IsEnabledMessage(this.position);
        exoPlayer.FlutterError(this.repeatMode);
        exoPlayer.IsEnabledMessage(this.volume);
        exoPlayer.ColorUtils(this.playbackParameters);
    }
}
