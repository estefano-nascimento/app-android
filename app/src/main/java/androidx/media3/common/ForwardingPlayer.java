package androidx.media3.common;

import android.view.Surface;
import androidx.media3.common.Player;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.CueGroup;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ForwardingPlayer implements Player {
    private final Player FlutterError;

    @Override // androidx.media3.common.Player
    public final void ColorUtilsCompanion(Player.Listener listener) {
        this.FlutterError.ColorUtilsCompanion(new ForwardingListener(this, listener));
    }

    @Override // androidx.media3.common.Player
    public final void ColorUtils(List<MediaItem> list, boolean z) {
        this.FlutterError.ColorUtils(list, z);
    }

    @Override // androidx.media3.common.Player
    public final void IsEnabledMessageCompanion(MediaItem mediaItem) {
        this.FlutterError.IsEnabledMessageCompanion(mediaItem);
    }

    @Override // androidx.media3.common.Player
    public final void IPostMessageService() {
        this.FlutterError.IPostMessageService();
    }

    @Override // androidx.media3.common.Player
    public final int ICustomTabsCallback_Parcel() {
        return this.FlutterError.ICustomTabsCallback_Parcel();
    }

    @Override // androidx.media3.common.Player
    public final int ICustomTabsServiceDefault() {
        return this.FlutterError.ICustomTabsServiceDefault();
    }

    @Override // androidx.media3.common.Player
    public final PlaybackException ICustomTabsCallbackStubProxy() {
        return this.FlutterError.ICustomTabsCallbackStubProxy();
    }

    @Override // androidx.media3.common.Player
    public final void ToggleMessageCompanion() {
        this.FlutterError.ToggleMessageCompanion();
    }

    @Override // androidx.media3.common.Player
    public final void WakelockPlusApiCompanion() {
        this.FlutterError.WakelockPlusApiCompanion();
    }

    @Override // androidx.media3.common.Player
    public final void IsEnabledMessageCompanion(boolean z) {
        this.FlutterError.IsEnabledMessageCompanion(z);
    }

    @Override // androidx.media3.common.Player
    public final boolean ICustomTabsService() {
        return this.FlutterError.ICustomTabsService();
    }

    @Override // androidx.media3.common.Player
    public final void FlutterError(int i) {
        this.FlutterError.FlutterError(i);
    }

    @Override // androidx.media3.common.Player
    public final int ICustomTabsService_Parcel() {
        return this.FlutterError.ICustomTabsService_Parcel();
    }

    @Override // androidx.media3.common.Player
    public final void ColorUtilsCompanion(boolean z) {
        this.FlutterError.ColorUtilsCompanion(z);
    }

    @Override // androidx.media3.common.Player
    public final boolean ICustomTabsServiceStub() {
        return this.FlutterError.ICustomTabsServiceStub();
    }

    @Override // androidx.media3.common.Player
    public final void ToggleMessage() {
        this.FlutterError.ToggleMessage();
    }

    @Override // androidx.media3.common.Player
    public final void IsEnabledMessage(long j) {
        this.FlutterError.IsEnabledMessage(j);
    }

    @Override // androidx.media3.common.Player
    public final void FlutterError(int i, long j) {
        this.FlutterError.FlutterError(i, j);
    }

    @Override // androidx.media3.common.Player
    public final boolean IsEnabledMessage() {
        return this.FlutterError.IsEnabledMessage();
    }

    @Override // androidx.media3.common.Player
    public final boolean IsEnabledMessageCompanion() {
        return this.FlutterError.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player
    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    @Override // androidx.media3.common.Player
    public final void ColorUtils(PlaybackParameters playbackParameters) {
        this.FlutterError.ColorUtils(playbackParameters);
    }

    @Override // androidx.media3.common.Player
    public final PlaybackParameters ICustomTabsCallbackStub() {
        return this.FlutterError.ICustomTabsCallbackStub();
    }

    @Override // androidx.media3.common.Player
    public final void IEngagementSignalsCallback_Parcel() {
        this.FlutterError.IEngagementSignalsCallback_Parcel();
    }

    @Override // androidx.media3.common.Player
    public final Tracks ICustomTabsCallback() {
        return this.FlutterError.ICustomTabsCallback();
    }

    @Override // androidx.media3.common.Player
    public final TrackSelectionParameters ICustomTabsServiceStubProxy() {
        return this.FlutterError.ICustomTabsServiceStubProxy();
    }

    @Override // androidx.media3.common.Player
    public final void ColorUtilsCompanion(TrackSelectionParameters trackSelectionParameters) {
        this.FlutterError.ColorUtilsCompanion(trackSelectionParameters);
    }

    @Override // androidx.media3.common.Player
    public final Timeline ICustomTabsCallbackDefault() {
        return this.FlutterError.ICustomTabsCallbackDefault();
    }

    @Override // androidx.media3.common.Player
    public final int _CREATION() {
        return this.FlutterError._CREATION();
    }

    @Override // androidx.media3.common.Player
    public final int WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.media3.common.Player
    public final int FlutterError() {
        return this.FlutterError.FlutterError();
    }

    @Override // androidx.media3.common.Player
    public final long _BOUNDARY() {
        return this.FlutterError._BOUNDARY();
    }

    @Override // androidx.media3.common.Player
    public final long CoroutineDebuggingKt() {
        return this.FlutterError.CoroutineDebuggingKt();
    }

    @Override // androidx.media3.common.Player
    public final long w_() {
        return this.FlutterError.w_();
    }

    @Override // androidx.media3.common.Player
    public final long IEngagementSignalsCallbackDefault() {
        return this.FlutterError.IEngagementSignalsCallbackDefault();
    }

    @Override // androidx.media3.common.Player
    public final boolean ColorUtilsCompanion() {
        return this.FlutterError.ColorUtilsCompanion();
    }

    @Override // androidx.media3.common.Player
    public final boolean Messages_gKt() {
        return this.FlutterError.Messages_gKt();
    }

    @Override // androidx.media3.common.Player
    public final boolean WakelockPlusApi() {
        return this.FlutterError.WakelockPlusApi();
    }

    @Override // androidx.media3.common.Player
    public final boolean IEngagementSignalsCallbackStubProxy() {
        return this.FlutterError.IEngagementSignalsCallbackStubProxy();
    }

    @Override // androidx.media3.common.Player
    public final int WakelockPlusApiCodec() {
        return this.FlutterError.WakelockPlusApiCodec();
    }

    @Override // androidx.media3.common.Player
    public final int WakelockPlusApiCompanioncodec2() {
        return this.FlutterError.WakelockPlusApiCompanioncodec2();
    }

    @Override // androidx.media3.common.Player
    public final long ArtificialStackFrames() {
        return this.FlutterError.ArtificialStackFrames();
    }

    @Override // androidx.media3.common.Player
    public final void IsEnabledMessage(float f) {
        this.FlutterError.IsEnabledMessage(f);
    }

    @Override // androidx.media3.common.Player
    public final float IPostMessageServiceDefault() {
        return this.FlutterError.IPostMessageServiceDefault();
    }

    @Override // androidx.media3.common.Player
    public final VideoSize IEngagementSignalsCallback() {
        return this.FlutterError.IEngagementSignalsCallback();
    }

    @Override // androidx.media3.common.Player
    public final void IsEnabledMessage(Surface surface) {
        this.FlutterError.IsEnabledMessage(surface);
    }

    @Override // androidx.media3.common.Player
    public final void ColorUtilsCompanion(AudioAttributes audioAttributes, boolean z) {
        this.FlutterError.ColorUtilsCompanion(audioAttributes, z);
    }

    static final class ForwardingListener implements Player.Listener {
        private final ForwardingPlayer IsEnabledMessage;
        private final Player.Listener IsEnabledMessageCompanion;

        public ForwardingListener(ForwardingPlayer forwardingPlayer, Player.Listener listener) {
            this.IsEnabledMessage = forwardingPlayer;
            this.IsEnabledMessageCompanion = listener;
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onEvents(Player player, Player.Events events) {
            this.IsEnabledMessageCompanion.onEvents(this.IsEnabledMessage, events);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onTimelineChanged(Timeline timeline, int i) {
            this.IsEnabledMessageCompanion.onTimelineChanged(timeline, i);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onMediaItemTransition(MediaItem mediaItem, int i) {
            this.IsEnabledMessageCompanion.onMediaItemTransition(mediaItem, i);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onTracksChanged(Tracks tracks) {
            this.IsEnabledMessageCompanion.onTracksChanged(tracks);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
            this.IsEnabledMessageCompanion.onMediaMetadataChanged(mediaMetadata);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
            this.IsEnabledMessageCompanion.onPlaylistMetadataChanged(mediaMetadata);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onIsLoadingChanged(boolean z) {
            this.IsEnabledMessageCompanion.onIsLoadingChanged(z);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onLoadingChanged(boolean z) {
            this.IsEnabledMessageCompanion.onIsLoadingChanged(z);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onAvailableCommandsChanged(Player.Commands commands) {
            this.IsEnabledMessageCompanion.onAvailableCommandsChanged(commands);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            this.IsEnabledMessageCompanion.onTrackSelectionParametersChanged(trackSelectionParameters);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onPlayerStateChanged(boolean z, int i) {
            this.IsEnabledMessageCompanion.onPlayerStateChanged(z, i);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onPlaybackStateChanged(int i) {
            this.IsEnabledMessageCompanion.onPlaybackStateChanged(i);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onPlayWhenReadyChanged(boolean z, int i) {
            this.IsEnabledMessageCompanion.onPlayWhenReadyChanged(z, i);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onPlaybackSuppressionReasonChanged(int i) {
            this.IsEnabledMessageCompanion.onPlaybackSuppressionReasonChanged(i);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onIsPlayingChanged(boolean z) {
            this.IsEnabledMessageCompanion.onIsPlayingChanged(z);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onRepeatModeChanged(int i) {
            this.IsEnabledMessageCompanion.onRepeatModeChanged(i);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onShuffleModeEnabledChanged(boolean z) {
            this.IsEnabledMessageCompanion.onShuffleModeEnabledChanged(z);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onPlayerError(PlaybackException playbackException) {
            this.IsEnabledMessageCompanion.onPlayerError(playbackException);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onPlayerErrorChanged(PlaybackException playbackException) {
            this.IsEnabledMessageCompanion.onPlayerErrorChanged(playbackException);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onPositionDiscontinuity(int i) {
            this.IsEnabledMessageCompanion.onPositionDiscontinuity(i);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
            this.IsEnabledMessageCompanion.onPositionDiscontinuity(positionInfo, positionInfo2, i);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            this.IsEnabledMessageCompanion.onPlaybackParametersChanged(playbackParameters);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onSeekBackIncrementChanged(long j) {
            this.IsEnabledMessageCompanion.onSeekBackIncrementChanged(j);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onSeekForwardIncrementChanged(long j) {
            this.IsEnabledMessageCompanion.onSeekForwardIncrementChanged(j);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onMaxSeekToPreviousPositionChanged(long j) {
            this.IsEnabledMessageCompanion.onMaxSeekToPreviousPositionChanged(j);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onVideoSizeChanged(VideoSize videoSize) {
            this.IsEnabledMessageCompanion.onVideoSizeChanged(videoSize);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onSurfaceSizeChanged(int i, int i2) {
            this.IsEnabledMessageCompanion.onSurfaceSizeChanged(i, i2);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onRenderedFirstFrame() {
            this.IsEnabledMessageCompanion.onRenderedFirstFrame();
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onAudioSessionIdChanged(int i) {
            this.IsEnabledMessageCompanion.onAudioSessionIdChanged(i);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            this.IsEnabledMessageCompanion.onAudioAttributesChanged(audioAttributes);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onVolumeChanged(float f) {
            this.IsEnabledMessageCompanion.onVolumeChanged(f);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onSkipSilenceEnabledChanged(boolean z) {
            this.IsEnabledMessageCompanion.onSkipSilenceEnabledChanged(z);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onCues(List<Cue> list) {
            this.IsEnabledMessageCompanion.onCues(list);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onCues(CueGroup cueGroup) {
            this.IsEnabledMessageCompanion.onCues(cueGroup);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onMetadata(Metadata metadata) {
            this.IsEnabledMessageCompanion.onMetadata(metadata);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onDeviceInfoChanged(DeviceInfo deviceInfo) {
            this.IsEnabledMessageCompanion.onDeviceInfoChanged(deviceInfo);
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onDeviceVolumeChanged(int i, boolean z) {
            this.IsEnabledMessageCompanion.onDeviceVolumeChanged(i, z);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ForwardingListener)) {
                return false;
            }
            ForwardingListener forwardingListener = (ForwardingListener) obj;
            if (this.IsEnabledMessage.equals(forwardingListener.IsEnabledMessage)) {
                return this.IsEnabledMessageCompanion.equals(forwardingListener.IsEnabledMessageCompanion);
            }
            return false;
        }

        public final int hashCode() {
            return (this.IsEnabledMessage.hashCode() * 31) + this.IsEnabledMessageCompanion.hashCode();
        }
    }
}
