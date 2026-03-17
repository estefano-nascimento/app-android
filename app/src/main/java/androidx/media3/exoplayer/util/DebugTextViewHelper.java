package androidx.media3.exoplayer.util;

import android.widget.TextView;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.ExoPlayer;
import com.dynatrace.android.agent.Global;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class DebugTextViewHelper {
    private final TextView ColorUtils;
    private final ExoPlayer ColorUtilsCompanion;
    private final Updater IsEnabledMessage;

    private static String IsEnabledMessageCompanion(DecoderCounters decoderCounters) {
        if (decoderCounters == null) {
            return "";
        }
        synchronized (decoderCounters) {
        }
        StringBuilder sb = new StringBuilder(" sib:");
        sb.append(decoderCounters.WakelockPlusApi);
        sb.append(" sb:");
        sb.append(decoderCounters.ToggleMessageCompanion);
        sb.append(" rb:");
        sb.append(decoderCounters.ToggleMessage);
        sb.append(" db:");
        sb.append(decoderCounters.IsEnabledMessageCompanion);
        sb.append(" mcdb:");
        sb.append(decoderCounters.Messages_gKt);
        sb.append(" dk:");
        sb.append(decoderCounters.FlutterError);
        return sb.toString();
    }

    final class Updater implements Player.Listener, Runnable {
        final /* synthetic */ DebugTextViewHelper IsEnabledMessage;

        @Override // androidx.media3.common.Player.Listener
        public final void onPlaybackStateChanged(int i) {
            this.IsEnabledMessage.ColorUtilsCompanion();
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onPlayWhenReadyChanged(boolean z, int i) {
            this.IsEnabledMessage.ColorUtilsCompanion();
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
            this.IsEnabledMessage.ColorUtilsCompanion();
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.IsEnabledMessage.ColorUtilsCompanion();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onVolumeChanged(float f) {
            Player.Listener.CC.ITrustedWebActivityCallback();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
            Player.Listener.CC.IEngagementSignalsCallbackStubProxy();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onTracksChanged(Tracks tracks) {
            Player.Listener.CC.IPostMessageService();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            Player.Listener.CC.IEngagementSignalsCallbackStub();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onTimelineChanged(Timeline timeline, int i) {
            Player.Listener.CC.IEngagementSignalsCallback_Parcel();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
            Player.Listener.CC.IPostMessageServiceDefault();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
            Player.Listener.CC.ICustomTabsService_Parcel();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            Player.Listener.CC.ICustomTabsServiceStubProxy();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onSeekForwardIncrementChanged(long j) {
            Player.Listener.CC.IEngagementSignalsCallbackDefault();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onSeekBackIncrementChanged(long j) {
            Player.Listener.CC.ICustomTabsServiceStub();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onRepeatModeChanged(int i) {
            Player.Listener.CC.IEngagementSignalsCallback();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onRenderedFirstFrame() {
            Player.Listener.CC.ICustomTabsCallbackStubProxy();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onPositionDiscontinuity(int i) {
            Player.Listener.CC.ICustomTabsServiceDefault();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
            Player.Listener.CC.ICustomTabsCallback_Parcel();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            Player.Listener.CC.ICustomTabsCallbackStub();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
            Player.Listener.CC.CoroutineDebuggingKt();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onPlayerError(PlaybackException playbackException) {
            Player.Listener.CC.ICustomTabsCallbackDefault();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
            Player.Listener.CC._BOUNDARY();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            Player.Listener.CC._CREATION();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onMetadata(Metadata metadata) {
            Player.Listener.CC.ArtificialStackFrames();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
            Player.Listener.CC.WakelockPlusApiCompanionExternalSyntheticLambda1();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onMediaItemTransition(MediaItem mediaItem, int i) {
            Player.Listener.CC.WakelockPlusApiCompanionExternalSyntheticLambda0();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
            Player.Listener.CC.WakelockPlusApiCompanioncodec2();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onLoadingChanged(boolean z) {
            Player.Listener.CC.WakelockPlusApiCodec();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onIsPlayingChanged(boolean z) {
            Player.Listener.CC.ToggleMessageCompanion();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onIsLoadingChanged(boolean z) {
            Player.Listener.CC.WakelockPlusApiCompanion();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onEvents(Player player, Player.Events events) {
            Player.Listener.CC.WakelockPlusApi();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
            Player.Listener.CC.ToggleMessage();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
            Player.Listener.CC.Messages_gKt();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onCues(List list) {
            Player.Listener.CC.IsEnabledMessageCompanion();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onCues(CueGroup cueGroup) {
            Player.Listener.CC.IsEnabledMessage();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
            Player.Listener.CC.ColorUtils();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onAudioSessionIdChanged(int i) {
            Player.Listener.CC.FlutterError();
        }

        @Override // androidx.media3.common.Player.Listener
        public final /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            Player.Listener.CC.ColorUtilsCompanion();
        }
    }

    protected final void ColorUtilsCompanion() {
        String string;
        String string2;
        String string3;
        TextView textView = this.ColorUtils;
        StringBuilder sb = new StringBuilder();
        int iICustomTabsCallback_Parcel = this.ColorUtilsCompanion.ICustomTabsCallback_Parcel();
        sb.append(String.format("playWhenReady:%s playbackState:%s item:%s", Boolean.valueOf(this.ColorUtilsCompanion.ICustomTabsService()), iICustomTabsCallback_Parcel != 1 ? iICustomTabsCallback_Parcel != 2 ? iICustomTabsCallback_Parcel != 3 ? iICustomTabsCallback_Parcel != 4 ? Global.UNKNOWN : "ended" : "ready" : "buffering" : "idle", Integer.valueOf(this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1())));
        Format formatITrustedWebActivityCallback = this.ColorUtilsCompanion.ITrustedWebActivityCallback();
        VideoSize videoSizeIEngagementSignalsCallback = this.ColorUtilsCompanion.IEngagementSignalsCallback();
        DecoderCounters decoderCountersIPostMessageServiceStubProxy = this.ColorUtilsCompanion.IPostMessageServiceStubProxy();
        String string4 = "";
        if (formatITrustedWebActivityCallback == null || decoderCountersIPostMessageServiceStubProxy == null) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder(Global.NEWLINE);
            sb2.append(formatITrustedWebActivityCallback.MediaBrowserCompatApi21Impl);
            sb2.append("(id:");
            sb2.append(formatITrustedWebActivityCallback.ITrustedWebActivityServiceStub);
            sb2.append(" r:");
            sb2.append(videoSizeIEngagementSignalsCallback.IsEnabledMessage);
            sb2.append("x");
            sb2.append(videoSizeIEngagementSignalsCallback.ColorUtils);
            ColorInfo colorInfo = formatITrustedWebActivityCallback.ITrustedWebActivityCallbackDefault;
            if (colorInfo == null || !colorInfo.ColorUtils()) {
                string2 = "";
            } else {
                StringBuilder sb3 = new StringBuilder(" colr:");
                sb3.append(colorInfo.IsEnabledMessageCompanion());
                string2 = sb3.toString();
            }
            sb2.append(string2);
            float f = videoSizeIEngagementSignalsCallback.ColorUtilsCompanion;
            if (f == -1.0f || f == 1.0f) {
                string3 = "";
            } else {
                StringBuilder sb4 = new StringBuilder(" par:");
                sb4.append(String.format(Locale.US, "%.02f", Float.valueOf(f)));
                string3 = sb4.toString();
            }
            sb2.append(string3);
            sb2.append(IsEnabledMessageCompanion(decoderCountersIPostMessageServiceStubProxy));
            sb2.append(" vfpo: ");
            long j = decoderCountersIPostMessageServiceStubProxy.WakelockPlusApiCompanionExternalSyntheticLambda0;
            int i = decoderCountersIPostMessageServiceStubProxy.ArtificialStackFrames;
            sb2.append(i == 0 ? "N/A" : String.valueOf((long) (j / ((double) i))));
            sb2.append(")");
            string = sb2.toString();
        }
        sb.append(string);
        Format formatIPostMessageServiceStub = this.ColorUtilsCompanion.IPostMessageServiceStub();
        DecoderCounters decoderCountersIEngagementSignalsCallbackStub = this.ColorUtilsCompanion.IEngagementSignalsCallbackStub();
        if (formatIPostMessageServiceStub != null && decoderCountersIEngagementSignalsCallbackStub != null) {
            StringBuilder sb5 = new StringBuilder(Global.NEWLINE);
            sb5.append(formatIPostMessageServiceStub.MediaBrowserCompatApi21Impl);
            sb5.append("(id:");
            sb5.append(formatIPostMessageServiceStub.ITrustedWebActivityServiceStub);
            sb5.append(" hz:");
            sb5.append(formatIPostMessageServiceStub.AudioAttributesImplBaseParcelizer);
            sb5.append(" ch:");
            sb5.append(formatIPostMessageServiceStub.IPostMessageService);
            sb5.append(IsEnabledMessageCompanion(decoderCountersIEngagementSignalsCallbackStub));
            sb5.append(")");
            string4 = sb5.toString();
        }
        sb.append(string4);
        textView.setText(sb.toString());
        this.ColorUtils.removeCallbacks(this.IsEnabledMessage);
        this.ColorUtils.postDelayed(this.IsEnabledMessage, 1000L);
    }
}
