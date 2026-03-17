package androidx.media3.exoplayer;

import android.view.Surface;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.BasePlayer;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.MediaSource;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class SimpleExoPlayer extends BasePlayer implements ExoPlayer, ExoPlayer.AudioComponent, ExoPlayer.VideoComponent, ExoPlayer.TextComponent, ExoPlayer.DeviceComponent {
    private final ExoPlayerImpl ColorUtils;
    private final ConditionVariable IsEnabledMessage;

    @Deprecated
    public static final class Builder {
    }

    @Override // androidx.media3.common.Player
    public final VideoSize IEngagementSignalsCallback() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.IEngagementSignalsCallback();
    }

    @Override // androidx.media3.common.Player
    public final void IsEnabledMessage(Surface surface) {
        this.IsEnabledMessage.FlutterError();
        this.ColorUtils.IsEnabledMessage(surface);
    }

    @Override // androidx.media3.common.Player
    public final void ColorUtilsCompanion(AudioAttributes audioAttributes, boolean z) {
        this.IsEnabledMessage.FlutterError();
        this.ColorUtils.ColorUtilsCompanion(audioAttributes, z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final int ITrustedWebActivityCallbackDefault() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.ITrustedWebActivityCallbackDefault();
    }

    @Override // androidx.media3.common.Player
    public final void IsEnabledMessage(float f) {
        this.IsEnabledMessage.FlutterError();
        this.ColorUtils.IsEnabledMessage(f);
    }

    @Override // androidx.media3.common.Player
    public final float IPostMessageServiceDefault() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.IPostMessageServiceDefault();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void ColorUtils(boolean z) {
        this.IsEnabledMessage.FlutterError();
        this.ColorUtils.ColorUtils(z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final Format ITrustedWebActivityCallback() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.ITrustedWebActivityCallback();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final Format IPostMessageServiceStub() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.IPostMessageServiceStub();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final DecoderCounters IPostMessageServiceStubProxy() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.IPostMessageServiceStubProxy();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final DecoderCounters IEngagementSignalsCallbackStub() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.IEngagementSignalsCallbackStub();
    }

    @Override // androidx.media3.common.Player
    public final void ColorUtilsCompanion(Player.Listener listener) {
        this.IsEnabledMessage.FlutterError();
        this.ColorUtils.ColorUtilsCompanion.IsEnabledMessage((Player.Listener) Assertions.FlutterError(listener));
    }

    @Override // androidx.media3.common.Player
    public final int ICustomTabsCallback_Parcel() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.ICustomTabsCallback_Parcel();
    }

    @Override // androidx.media3.common.Player
    public final int ICustomTabsServiceDefault() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.ICustomTabsServiceDefault();
    }

    @Override // androidx.media3.common.Player
    public final void IPostMessageService() {
        this.IsEnabledMessage.FlutterError();
        this.ColorUtils.IPostMessageService();
    }

    @Override // androidx.media3.common.Player
    public final void ColorUtils(List<MediaItem> list, boolean z) {
        this.IsEnabledMessage.FlutterError();
        this.ColorUtils.ColorUtils(list, z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void IsEnabledMessage(MediaSource mediaSource) {
        this.IsEnabledMessage.FlutterError();
        this.ColorUtils.IsEnabledMessage(mediaSource);
    }

    @Override // androidx.media3.common.Player
    public final void IsEnabledMessageCompanion(boolean z) {
        this.IsEnabledMessage.FlutterError();
        this.ColorUtils.IsEnabledMessageCompanion(z);
    }

    @Override // androidx.media3.common.Player
    public final boolean ICustomTabsService() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.ICustomTabsService();
    }

    @Override // androidx.media3.common.Player
    public final int ICustomTabsService_Parcel() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.ICustomTabsService_Parcel();
    }

    @Override // androidx.media3.common.Player
    public final void FlutterError(int i) {
        this.IsEnabledMessage.FlutterError();
        this.ColorUtils.FlutterError(i);
    }

    @Override // androidx.media3.common.Player
    public final void ColorUtilsCompanion(boolean z) {
        this.IsEnabledMessage.FlutterError();
        this.ColorUtils.ColorUtilsCompanion(z);
    }

    @Override // androidx.media3.common.Player
    public final boolean ICustomTabsServiceStub() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.ICustomTabsServiceStub();
    }

    @Override // androidx.media3.common.BasePlayer
    public final void FlutterError(int i, long j, int i2, boolean z) {
        this.IsEnabledMessage.FlutterError();
        this.ColorUtils.FlutterError(i, j, i2, z);
    }

    @Override // androidx.media3.common.Player
    public final void ColorUtils(PlaybackParameters playbackParameters) {
        this.IsEnabledMessage.FlutterError();
        this.ColorUtils.ColorUtils(playbackParameters);
    }

    @Override // androidx.media3.common.Player
    public final PlaybackParameters ICustomTabsCallbackStub() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.ICustomTabsCallbackStub();
    }

    @Override // androidx.media3.common.Player
    public final void IEngagementSignalsCallback_Parcel() {
        this.IsEnabledMessage.FlutterError();
        this.ColorUtils.IEngagementSignalsCallback_Parcel();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void IPostMessageService_Parcel() {
        this.IsEnabledMessage.FlutterError();
        this.ColorUtils.IPostMessageService_Parcel();
    }

    @Override // androidx.media3.common.Player
    public final Tracks ICustomTabsCallback() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.ICustomTabsCallback();
    }

    @Override // androidx.media3.common.Player
    public final TrackSelectionParameters ICustomTabsServiceStubProxy() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.ICustomTabsServiceStubProxy();
    }

    @Override // androidx.media3.common.Player
    public final void ColorUtilsCompanion(TrackSelectionParameters trackSelectionParameters) {
        this.IsEnabledMessage.FlutterError();
        this.ColorUtils.ColorUtilsCompanion(trackSelectionParameters);
    }

    @Override // androidx.media3.common.Player
    public final Timeline ICustomTabsCallbackDefault() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.ICustomTabsCallbackDefault();
    }

    @Override // androidx.media3.common.Player
    public final int _CREATION() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils._CREATION();
    }

    @Override // androidx.media3.common.Player
    public final int WakelockPlusApiCompanionExternalSyntheticLambda1() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.media3.common.Player
    public final long _BOUNDARY() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils._BOUNDARY();
    }

    @Override // androidx.media3.common.Player
    public final long CoroutineDebuggingKt() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.CoroutineDebuggingKt();
    }

    @Override // androidx.media3.common.Player
    public final long w_() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.w_();
    }

    @Override // androidx.media3.common.Player
    public final long IEngagementSignalsCallbackDefault() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.IEngagementSignalsCallbackDefault();
    }

    @Override // androidx.media3.common.Player
    public final boolean IEngagementSignalsCallbackStubProxy() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.IEngagementSignalsCallbackStubProxy();
    }

    @Override // androidx.media3.common.Player
    public final int WakelockPlusApiCodec() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.WakelockPlusApiCodec();
    }

    @Override // androidx.media3.common.Player
    public final int WakelockPlusApiCompanioncodec2() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.WakelockPlusApiCompanioncodec2();
    }

    @Override // androidx.media3.common.Player
    public final long ArtificialStackFrames() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.ArtificialStackFrames();
    }

    @Override // androidx.media3.common.Player
    public final /* synthetic */ PlaybackException ICustomTabsCallbackStubProxy() {
        this.IsEnabledMessage.FlutterError();
        return this.ColorUtils.ICustomTabsCallbackStubProxy();
    }
}
