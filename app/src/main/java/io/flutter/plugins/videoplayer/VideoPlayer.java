package io.flutter.plugins.videoplayer;

import android.content.Context;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.source.MediaSource;
import com.google.common.base.Supplier;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.view.TextureRegistry;

/* JADX INFO: loaded from: classes10.dex */
final class VideoPlayer implements TextureRegistry.SurfaceProducer.Callback {
    private ExoPlayer exoPlayer = createVideoPlayer();
    private final ExoPlayerProvider exoPlayerProvider;
    private final MediaItem mediaItem;
    private final VideoPlayerOptions options;
    private ExoPlayerState savedStateDuring;
    private final TextureRegistry.SurfaceProducer surfaceProducer;
    private final VideoPlayerCallbacks videoPlayerEvents;

    interface ExoPlayerProvider {
        ExoPlayer get();
    }

    static VideoPlayer create(final Context context, VideoPlayerCallbacks videoPlayerCallbacks, TextureRegistry.SurfaceProducer surfaceProducer, final VideoAsset videoAsset, VideoPlayerOptions videoPlayerOptions) {
        return new VideoPlayer(new ExoPlayerProvider() { // from class: io.flutter.plugins.videoplayer.VideoPlayer$$ExternalSyntheticLambda0
            @Override // io.flutter.plugins.videoplayer.VideoPlayer.ExoPlayerProvider
            public final ExoPlayer get() {
                return VideoPlayer.lambda$create$0(context, videoAsset);
            }
        }, videoPlayerCallbacks, surfaceProducer, videoAsset.getMediaItem(), videoPlayerOptions);
    }

    static /* synthetic */ ExoPlayer lambda$create$0(Context context, VideoAsset videoAsset) {
        ExoPlayer.Builder builder = new ExoPlayer.Builder(context);
        final MediaSource.Factory mediaSourceFactory = videoAsset.getMediaSourceFactory(context);
        Assertions.FlutterError(!builder.IsEnabledMessage);
        Assertions.FlutterError(mediaSourceFactory);
        builder._CREATION = new Supplier() { // from class: androidx.media3.exoplayer.ExoPlayer$Builder$$ExternalSyntheticLambda5
            @Override // com.google.common.base.Supplier
            public final Object get() {
                return ExoPlayer.Builder.ColorUtilsCompanion(mediaSourceFactory);
            }
        };
        Assertions.FlutterError(!builder.IsEnabledMessage);
        builder.IsEnabledMessage = true;
        return new ExoPlayerImpl(builder);
    }

    VideoPlayer(ExoPlayerProvider exoPlayerProvider, VideoPlayerCallbacks videoPlayerCallbacks, TextureRegistry.SurfaceProducer surfaceProducer, MediaItem mediaItem, VideoPlayerOptions videoPlayerOptions) {
        this.exoPlayerProvider = exoPlayerProvider;
        this.videoPlayerEvents = videoPlayerCallbacks;
        this.surfaceProducer = surfaceProducer;
        this.mediaItem = mediaItem;
        this.options = videoPlayerOptions;
        surfaceProducer.setCallback(this);
    }

    @Override // io.flutter.view.TextureRegistry.SurfaceProducer.Callback
    public final void onSurfaceCreated() {
        if (this.savedStateDuring != null) {
            ExoPlayer exoPlayerCreateVideoPlayer = createVideoPlayer();
            this.exoPlayer = exoPlayerCreateVideoPlayer;
            this.savedStateDuring.restore(exoPlayerCreateVideoPlayer);
            this.savedStateDuring = null;
        }
    }

    @Override // io.flutter.view.TextureRegistry.SurfaceProducer.Callback
    public final void onSurfaceDestroyed() {
        this.savedStateDuring = ExoPlayerState.save(this.exoPlayer);
        this.exoPlayer.IPostMessageService_Parcel();
    }

    private ExoPlayer createVideoPlayer() {
        ExoPlayer exoPlayer = this.exoPlayerProvider.get();
        exoPlayer.IsEnabledMessageCompanion(this.mediaItem);
        exoPlayer.IPostMessageService();
        exoPlayer.IsEnabledMessage(this.surfaceProducer.getSurface());
        exoPlayer.ColorUtilsCompanion(new ExoPlayerEventListener(exoPlayer, this.videoPlayerEvents, this.savedStateDuring != null));
        setAudioAttributes(exoPlayer, this.options.mixWithOthers);
        return exoPlayer;
    }

    final void sendBufferingUpdate() {
        this.videoPlayerEvents.onBufferingUpdate(this.exoPlayer.w_());
    }

    private static void setAudioAttributes(ExoPlayer exoPlayer, boolean z) {
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        builder.IsEnabledMessage = 3;
        exoPlayer.ColorUtilsCompanion(new AudioAttributes(builder.IsEnabledMessage, builder.ColorUtils, builder.IsEnabledMessageCompanion, builder.FlutterError, builder.ColorUtilsCompanion, (byte) 0), !z);
    }

    final void play() {
        this.exoPlayer.ToggleMessageCompanion();
    }

    final void pause() {
        this.exoPlayer.WakelockPlusApiCompanion();
    }

    final void setLooping(boolean z) {
        this.exoPlayer.FlutterError(z ? 2 : 0);
    }

    final void setVolume(double d) {
        this.exoPlayer.IsEnabledMessage((float) Math.max(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, Math.min(1.0d, d)));
    }

    final void setPlaybackSpeed(double d) {
        this.exoPlayer.ColorUtils(new PlaybackParameters((float) d));
    }

    final void seekTo(int i) {
        this.exoPlayer.IsEnabledMessage(i);
    }

    final long getPosition() {
        return this.exoPlayer.CoroutineDebuggingKt();
    }

    final void dispose() {
        this.exoPlayer.IPostMessageService_Parcel();
        this.surfaceProducer.release();
        this.surfaceProducer.setCallback(null);
    }
}
