package com.appsamurai.storyly.exoplayer2.common;

import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.appsamurai.storyly.exoplayer2.common.Player;
import com.appsamurai.storyly.exoplayer2.common.audio.AudioAttributes;
import com.appsamurai.storyly.exoplayer2.common.metadata.Metadata;
import com.appsamurai.storyly.exoplayer2.common.text.Cue;
import com.appsamurai.storyly.exoplayer2.common.text.CueGroup;
import com.appsamurai.storyly.exoplayer2.common.trackselection.TrackSelectionParameters;
import com.appsamurai.storyly.exoplayer2.common.video.VideoSize;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class ForwardingPlayer implements Player {
    private final Player player;

    public ForwardingPlayer(Player player) {
        this.player = player;
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public Looper getApplicationLooper() {
        return this.player.getApplicationLooper();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void addListener(Player.Listener listener) {
        this.player.addListener(new ForwardingListener(this, listener));
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void removeListener(Player.Listener listener) {
        this.player.removeListener(new ForwardingListener(this, listener));
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setMediaItems(List<MediaItem> list) {
        this.player.setMediaItems(list);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setMediaItems(List<MediaItem> list, boolean z) {
        this.player.setMediaItems(list, z);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setMediaItems(List<MediaItem> list, int i, long j) {
        this.player.setMediaItems(list, i, j);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setMediaItem(MediaItem mediaItem) {
        this.player.setMediaItem(mediaItem);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setMediaItem(MediaItem mediaItem, long j) {
        this.player.setMediaItem(mediaItem, j);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setMediaItem(MediaItem mediaItem, boolean z) {
        this.player.setMediaItem(mediaItem, z);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void addMediaItem(MediaItem mediaItem) {
        this.player.addMediaItem(mediaItem);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void addMediaItem(int i, MediaItem mediaItem) {
        this.player.addMediaItem(i, mediaItem);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void addMediaItems(List<MediaItem> list) {
        this.player.addMediaItems(list);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void addMediaItems(int i, List<MediaItem> list) {
        this.player.addMediaItems(i, list);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void moveMediaItem(int i, int i2) {
        this.player.moveMediaItem(i, i2);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void moveMediaItems(int i, int i2, int i3) {
        this.player.moveMediaItems(i, i2, i3);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void removeMediaItem(int i) {
        this.player.removeMediaItem(i);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void removeMediaItems(int i, int i2) {
        this.player.removeMediaItems(i, i2);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void clearMediaItems() {
        this.player.clearMediaItems();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public boolean isCommandAvailable(int i) {
        return this.player.isCommandAvailable(i);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public boolean canAdvertiseSession() {
        return this.player.canAdvertiseSession();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public Player.Commands getAvailableCommands() {
        return this.player.getAvailableCommands();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void prepare() {
        this.player.prepare();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public int getPlaybackState() {
        return this.player.getPlaybackState();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public int getPlaybackSuppressionReason() {
        return this.player.getPlaybackSuppressionReason();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public boolean isPlaying() {
        return this.player.isPlaying();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public PlaybackException getPlayerError() {
        return this.player.getPlayerError();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void play() {
        this.player.play();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void pause() {
        this.player.pause();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setPlayWhenReady(boolean z) {
        this.player.setPlayWhenReady(z);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public boolean getPlayWhenReady() {
        return this.player.getPlayWhenReady();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setRepeatMode(int i) {
        this.player.setRepeatMode(i);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public int getRepeatMode() {
        return this.player.getRepeatMode();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setShuffleModeEnabled(boolean z) {
        this.player.setShuffleModeEnabled(z);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public boolean getShuffleModeEnabled() {
        return this.player.getShuffleModeEnabled();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public boolean isLoading() {
        return this.player.isLoading();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void seekToDefaultPosition() {
        this.player.seekToDefaultPosition();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void seekToDefaultPosition(int i) {
        this.player.seekToDefaultPosition(i);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void seekTo(long j) {
        this.player.seekTo(j);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void seekTo(int i, long j) {
        this.player.seekTo(i, j);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public long getSeekBackIncrement() {
        return this.player.getSeekBackIncrement();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void seekBack() {
        this.player.seekBack();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public long getSeekForwardIncrement() {
        return this.player.getSeekForwardIncrement();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void seekForward() {
        this.player.seekForward();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    @Deprecated
    public boolean hasPrevious() {
        return this.player.hasPrevious();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    @Deprecated
    public boolean hasPreviousWindow() {
        return this.player.hasPreviousWindow();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public boolean hasPreviousMediaItem() {
        return this.player.hasPreviousMediaItem();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    @Deprecated
    public void previous() {
        this.player.previous();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    @Deprecated
    public void seekToPreviousWindow() {
        this.player.seekToPreviousWindow();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void seekToPreviousMediaItem() {
        this.player.seekToPreviousMediaItem();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void seekToPrevious() {
        this.player.seekToPrevious();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public long getMaxSeekToPreviousPosition() {
        return this.player.getMaxSeekToPreviousPosition();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    @Deprecated
    public boolean hasNext() {
        return this.player.hasNext();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    @Deprecated
    public boolean hasNextWindow() {
        return this.player.hasNextWindow();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public boolean hasNextMediaItem() {
        return this.player.hasNextMediaItem();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    @Deprecated
    public void next() {
        this.player.next();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    @Deprecated
    public void seekToNextWindow() {
        this.player.seekToNextWindow();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void seekToNextMediaItem() {
        this.player.seekToNextMediaItem();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void seekToNext() {
        this.player.seekToNext();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        this.player.setPlaybackParameters(playbackParameters);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setPlaybackSpeed(float f) {
        this.player.setPlaybackSpeed(f);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public PlaybackParameters getPlaybackParameters() {
        return this.player.getPlaybackParameters();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void stop() {
        this.player.stop();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    @Deprecated
    public void stop(boolean z) {
        this.player.stop(z);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void release() {
        this.player.release();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public Tracks getCurrentTracks() {
        return this.player.getCurrentTracks();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public TrackSelectionParameters getTrackSelectionParameters() {
        return this.player.getTrackSelectionParameters();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
        this.player.setTrackSelectionParameters(trackSelectionParameters);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public MediaMetadata getMediaMetadata() {
        return this.player.getMediaMetadata();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public MediaMetadata getPlaylistMetadata() {
        return this.player.getPlaylistMetadata();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setPlaylistMetadata(MediaMetadata mediaMetadata) {
        this.player.setPlaylistMetadata(mediaMetadata);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public Object getCurrentManifest() {
        return this.player.getCurrentManifest();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public Timeline getCurrentTimeline() {
        return this.player.getCurrentTimeline();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public int getCurrentPeriodIndex() {
        return this.player.getCurrentPeriodIndex();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    @Deprecated
    public int getCurrentWindowIndex() {
        return this.player.getCurrentWindowIndex();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public int getCurrentMediaItemIndex() {
        return this.player.getCurrentMediaItemIndex();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    @Deprecated
    public int getNextWindowIndex() {
        return this.player.getNextWindowIndex();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public int getNextMediaItemIndex() {
        return this.player.getNextMediaItemIndex();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    @Deprecated
    public int getPreviousWindowIndex() {
        return this.player.getPreviousWindowIndex();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public int getPreviousMediaItemIndex() {
        return this.player.getPreviousMediaItemIndex();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public MediaItem getCurrentMediaItem() {
        return this.player.getCurrentMediaItem();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public int getMediaItemCount() {
        return this.player.getMediaItemCount();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public MediaItem getMediaItemAt(int i) {
        return this.player.getMediaItemAt(i);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public long getDuration() {
        return this.player.getDuration();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public long getCurrentPosition() {
        return this.player.getCurrentPosition();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public long getBufferedPosition() {
        return this.player.getBufferedPosition();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public int getBufferedPercentage() {
        return this.player.getBufferedPercentage();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public long getTotalBufferedDuration() {
        return this.player.getTotalBufferedDuration();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    @Deprecated
    public boolean isCurrentWindowDynamic() {
        return this.player.isCurrentWindowDynamic();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public boolean isCurrentMediaItemDynamic() {
        return this.player.isCurrentMediaItemDynamic();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    @Deprecated
    public boolean isCurrentWindowLive() {
        return this.player.isCurrentWindowLive();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public boolean isCurrentMediaItemLive() {
        return this.player.isCurrentMediaItemLive();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public long getCurrentLiveOffset() {
        return this.player.getCurrentLiveOffset();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    @Deprecated
    public boolean isCurrentWindowSeekable() {
        return this.player.isCurrentWindowSeekable();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public boolean isCurrentMediaItemSeekable() {
        return this.player.isCurrentMediaItemSeekable();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public boolean isPlayingAd() {
        return this.player.isPlayingAd();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public int getCurrentAdGroupIndex() {
        return this.player.getCurrentAdGroupIndex();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public int getCurrentAdIndexInAdGroup() {
        return this.player.getCurrentAdIndexInAdGroup();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public long getContentDuration() {
        return this.player.getContentDuration();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public long getContentPosition() {
        return this.player.getContentPosition();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public long getContentBufferedPosition() {
        return this.player.getContentBufferedPosition();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public AudioAttributes getAudioAttributes() {
        return this.player.getAudioAttributes();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setVolume(float f) {
        this.player.setVolume(f);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public float getVolume() {
        return this.player.getVolume();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public VideoSize getVideoSize() {
        return this.player.getVideoSize();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void clearVideoSurface() {
        this.player.clearVideoSurface();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void clearVideoSurface(Surface surface) {
        this.player.clearVideoSurface(surface);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setVideoSurface(Surface surface) {
        this.player.setVideoSurface(surface);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setVideoSurfaceHolder(SurfaceHolder surfaceHolder) {
        this.player.setVideoSurfaceHolder(surfaceHolder);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void clearVideoSurfaceHolder(SurfaceHolder surfaceHolder) {
        this.player.clearVideoSurfaceHolder(surfaceHolder);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setVideoSurfaceView(SurfaceView surfaceView) {
        this.player.setVideoSurfaceView(surfaceView);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void clearVideoSurfaceView(SurfaceView surfaceView) {
        this.player.clearVideoSurfaceView(surfaceView);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setVideoTextureView(TextureView textureView) {
        this.player.setVideoTextureView(textureView);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void clearVideoTextureView(TextureView textureView) {
        this.player.clearVideoTextureView(textureView);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public CueGroup getCurrentCues() {
        return this.player.getCurrentCues();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public DeviceInfo getDeviceInfo() {
        return this.player.getDeviceInfo();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public int getDeviceVolume() {
        return this.player.getDeviceVolume();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public boolean isDeviceMuted() {
        return this.player.isDeviceMuted();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setDeviceVolume(int i) {
        this.player.setDeviceVolume(i);
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void increaseDeviceVolume() {
        this.player.increaseDeviceVolume();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void decreaseDeviceVolume() {
        this.player.decreaseDeviceVolume();
    }

    @Override // com.appsamurai.storyly.exoplayer2.common.Player
    public void setDeviceMuted(boolean z) {
        this.player.setDeviceMuted(z);
    }

    static final class ForwardingListener implements Player.Listener {
        private final ForwardingPlayer forwardingPlayer;
        private final Player.Listener listener;

        public ForwardingListener(ForwardingPlayer forwardingPlayer, Player.Listener listener) {
            this.forwardingPlayer = forwardingPlayer;
            this.listener = listener;
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onEvents(Player player, Player.Events events) {
            this.listener.onEvents(this.forwardingPlayer, events);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onTimelineChanged(Timeline timeline, int i) {
            this.listener.onTimelineChanged(timeline, i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onMediaItemTransition(MediaItem mediaItem, int i) {
            this.listener.onMediaItemTransition(mediaItem, i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onTracksChanged(Tracks tracks) {
            this.listener.onTracksChanged(tracks);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
            this.listener.onMediaMetadataChanged(mediaMetadata);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
            this.listener.onPlaylistMetadataChanged(mediaMetadata);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onIsLoadingChanged(boolean z) {
            this.listener.onIsLoadingChanged(z);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onLoadingChanged(boolean z) {
            this.listener.onIsLoadingChanged(z);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onAvailableCommandsChanged(Player.Commands commands) {
            this.listener.onAvailableCommandsChanged(commands);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            this.listener.onTrackSelectionParametersChanged(trackSelectionParameters);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onPlayerStateChanged(boolean z, int i) {
            this.listener.onPlayerStateChanged(z, i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onPlaybackStateChanged(int i) {
            this.listener.onPlaybackStateChanged(i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onPlayWhenReadyChanged(boolean z, int i) {
            this.listener.onPlayWhenReadyChanged(z, i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onPlaybackSuppressionReasonChanged(int i) {
            this.listener.onPlaybackSuppressionReasonChanged(i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onIsPlayingChanged(boolean z) {
            this.listener.onIsPlayingChanged(z);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onRepeatModeChanged(int i) {
            this.listener.onRepeatModeChanged(i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onShuffleModeEnabledChanged(boolean z) {
            this.listener.onShuffleModeEnabledChanged(z);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onPlayerError(PlaybackException playbackException) {
            this.listener.onPlayerError(playbackException);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onPlayerErrorChanged(PlaybackException playbackException) {
            this.listener.onPlayerErrorChanged(playbackException);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onPositionDiscontinuity(int i) {
            this.listener.onPositionDiscontinuity(i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
            this.listener.onPositionDiscontinuity(positionInfo, positionInfo2, i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            this.listener.onPlaybackParametersChanged(playbackParameters);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onSeekBackIncrementChanged(long j) {
            this.listener.onSeekBackIncrementChanged(j);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onSeekForwardIncrementChanged(long j) {
            this.listener.onSeekForwardIncrementChanged(j);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onMaxSeekToPreviousPositionChanged(long j) {
            this.listener.onMaxSeekToPreviousPositionChanged(j);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onSeekProcessed() {
            this.listener.onSeekProcessed();
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onVideoSizeChanged(VideoSize videoSize) {
            this.listener.onVideoSizeChanged(videoSize);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onSurfaceSizeChanged(int i, int i2) {
            this.listener.onSurfaceSizeChanged(i, i2);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onRenderedFirstFrame() {
            this.listener.onRenderedFirstFrame();
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onAudioSessionIdChanged(int i) {
            this.listener.onAudioSessionIdChanged(i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            this.listener.onAudioAttributesChanged(audioAttributes);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onVolumeChanged(float f) {
            this.listener.onVolumeChanged(f);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onSkipSilenceEnabledChanged(boolean z) {
            this.listener.onSkipSilenceEnabledChanged(z);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onCues(List<Cue> list) {
            this.listener.onCues(list);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onCues(CueGroup cueGroup) {
            this.listener.onCues(cueGroup);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onMetadata(Metadata metadata) {
            this.listener.onMetadata(metadata);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onDeviceInfoChanged(DeviceInfo deviceInfo) {
            this.listener.onDeviceInfoChanged(deviceInfo);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onDeviceVolumeChanged(int i, boolean z) {
            this.listener.onDeviceVolumeChanged(i, z);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ForwardingListener)) {
                return false;
            }
            ForwardingListener forwardingListener = (ForwardingListener) obj;
            if (this.forwardingPlayer.equals(forwardingListener.forwardingPlayer)) {
                return this.listener.equals(forwardingListener.listener);
            }
            return false;
        }

        public final int hashCode() {
            return (this.forwardingPlayer.hashCode() * 31) + this.listener.hashCode();
        }
    }

    public Player getWrappedPlayer() {
        return this.player;
    }
}
