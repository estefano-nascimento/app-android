package androidx.media3.common;

import android.view.Surface;
import androidx.media3.common.FlagSet;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.base.Objects;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface Player {

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Command {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DiscontinuityReason {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Event {
    }

    public interface Listener {

        /* JADX INFO: renamed from: androidx.media3.common.Player$Listener$-CC */
        public final /* synthetic */ class CC {
            public static void ArtificialStackFrames() {
            }

            public static void ColorUtils() {
            }

            public static void ColorUtilsCompanion() {
            }

            public static void CoroutineDebuggingKt() {
            }

            public static void FlutterError() {
            }

            public static void ICustomTabsCallback() {
            }

            public static void ICustomTabsCallbackDefault() {
            }

            @Deprecated
            public static void ICustomTabsCallbackStub() {
            }

            public static void ICustomTabsCallbackStubProxy() {
            }

            public static void ICustomTabsCallback_Parcel() {
            }

            public static void ICustomTabsService() {
            }

            @Deprecated
            public static void ICustomTabsServiceDefault() {
            }

            public static void ICustomTabsServiceStub() {
            }

            public static void ICustomTabsServiceStubProxy() {
            }

            public static void ICustomTabsService_Parcel() {
            }

            public static void IEngagementSignalsCallback() {
            }

            public static void IEngagementSignalsCallbackDefault() {
            }

            public static void IEngagementSignalsCallbackStub() {
            }

            public static void IEngagementSignalsCallbackStubProxy() {
            }

            public static void IEngagementSignalsCallback_Parcel() {
            }

            public static void IPostMessageService() {
            }

            public static void IPostMessageServiceDefault() {
            }

            public static void ITrustedWebActivityCallback() {
            }

            public static void IsEnabledMessage() {
            }

            @Deprecated
            public static void IsEnabledMessageCompanion() {
            }

            public static void Messages_gKt() {
            }

            public static void ToggleMessage() {
            }

            public static void ToggleMessageCompanion() {
            }

            public static void WakelockPlusApi() {
            }

            @Deprecated
            public static void WakelockPlusApiCodec() {
            }

            public static void WakelockPlusApiCompanion() {
            }

            public static void WakelockPlusApiCompanionExternalSyntheticLambda0() {
            }

            public static void WakelockPlusApiCompanionExternalSyntheticLambda1() {
            }

            public static void WakelockPlusApiCompanioncodec2() {
            }

            public static void _BOUNDARY() {
            }

            public static void _CREATION() {
            }
        }

        void onAudioAttributesChanged(AudioAttributes audioAttributes);

        void onAudioSessionIdChanged(int i);

        void onAvailableCommandsChanged(Commands commands);

        void onCues(CueGroup cueGroup);

        @Deprecated
        void onCues(List<Cue> list);

        void onDeviceInfoChanged(DeviceInfo deviceInfo);

        void onDeviceVolumeChanged(int i, boolean z);

        void onEvents(Player player, Events events);

        void onIsLoadingChanged(boolean z);

        void onIsPlayingChanged(boolean z);

        @Deprecated
        void onLoadingChanged(boolean z);

        void onMaxSeekToPreviousPositionChanged(long j);

        void onMediaItemTransition(MediaItem mediaItem, int i);

        void onMediaMetadataChanged(MediaMetadata mediaMetadata);

        void onMetadata(Metadata metadata);

        void onPlayWhenReadyChanged(boolean z, int i);

        void onPlaybackParametersChanged(PlaybackParameters playbackParameters);

        void onPlaybackStateChanged(int i);

        void onPlaybackSuppressionReasonChanged(int i);

        void onPlayerError(PlaybackException playbackException);

        void onPlayerErrorChanged(PlaybackException playbackException);

        @Deprecated
        void onPlayerStateChanged(boolean z, int i);

        void onPlaylistMetadataChanged(MediaMetadata mediaMetadata);

        @Deprecated
        void onPositionDiscontinuity(int i);

        void onPositionDiscontinuity(PositionInfo positionInfo, PositionInfo positionInfo2, int i);

        void onRenderedFirstFrame();

        void onRepeatModeChanged(int i);

        void onSeekBackIncrementChanged(long j);

        void onSeekForwardIncrementChanged(long j);

        void onShuffleModeEnabledChanged(boolean z);

        void onSkipSilenceEnabledChanged(boolean z);

        void onSurfaceSizeChanged(int i, int i2);

        void onTimelineChanged(Timeline timeline, int i);

        void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters);

        void onTracksChanged(Tracks tracks);

        void onVideoSizeChanged(VideoSize videoSize);

        void onVolumeChanged(float f);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MediaItemTransitionReason {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlayWhenReadyChangeReason {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlaybackSuppressionReason {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface RepeatMode {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface TimelineChangeReason {
    }

    long ArtificialStackFrames();

    void ColorUtils(PlaybackParameters playbackParameters);

    void ColorUtils(List<MediaItem> list, boolean z);

    void ColorUtilsCompanion(AudioAttributes audioAttributes, boolean z);

    void ColorUtilsCompanion(Listener listener);

    void ColorUtilsCompanion(TrackSelectionParameters trackSelectionParameters);

    void ColorUtilsCompanion(boolean z);

    boolean ColorUtilsCompanion();

    long CoroutineDebuggingKt();

    int FlutterError();

    void FlutterError(int i);

    void FlutterError(int i, long j);

    Tracks ICustomTabsCallback();

    Timeline ICustomTabsCallbackDefault();

    PlaybackParameters ICustomTabsCallbackStub();

    PlaybackException ICustomTabsCallbackStubProxy();

    int ICustomTabsCallback_Parcel();

    boolean ICustomTabsService();

    int ICustomTabsServiceDefault();

    boolean ICustomTabsServiceStub();

    TrackSelectionParameters ICustomTabsServiceStubProxy();

    int ICustomTabsService_Parcel();

    VideoSize IEngagementSignalsCallback();

    long IEngagementSignalsCallbackDefault();

    boolean IEngagementSignalsCallbackStubProxy();

    void IEngagementSignalsCallback_Parcel();

    void IPostMessageService();

    float IPostMessageServiceDefault();

    void IsEnabledMessage(float f);

    void IsEnabledMessage(long j);

    void IsEnabledMessage(Surface surface);

    boolean IsEnabledMessage();

    void IsEnabledMessageCompanion(MediaItem mediaItem);

    void IsEnabledMessageCompanion(boolean z);

    boolean IsEnabledMessageCompanion();

    boolean Messages_gKt();

    void ToggleMessage();

    void ToggleMessageCompanion();

    boolean WakelockPlusApi();

    int WakelockPlusApiCodec();

    void WakelockPlusApiCompanion();

    void WakelockPlusApiCompanionExternalSyntheticLambda0();

    int WakelockPlusApiCompanionExternalSyntheticLambda1();

    int WakelockPlusApiCompanioncodec2();

    long _BOUNDARY();

    int _CREATION();

    long w_();

    public static final class Events {
        private final FlagSet FlutterError;

        public Events(FlagSet flagSet) {
            this.FlutterError = flagSet;
        }

        public final int hashCode() {
            return this.FlutterError.hashCode();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Events) {
                return this.FlutterError.equals(((Events) obj).FlutterError);
            }
            return false;
        }
    }

    public static final class PositionInfo {
        public final Object ArtificialStackFrames;
        public final int IsEnabledMessageCompanion;
        public final MediaItem Messages_gKt;
        public final int ToggleMessage;
        public final int ToggleMessageCompanion;
        public final int WakelockPlusApi;
        public final long WakelockPlusApiCompanion;
        public final long WakelockPlusApiCompanionExternalSyntheticLambda0;

        @Deprecated
        public final int WakelockPlusApiCompanionExternalSyntheticLambda1;
        public final Object WakelockPlusApiCompanioncodec2;
        static final String ColorUtilsCompanion = Util.WakelockPlusApi(0);
        private static final String ICustomTabsCallbackDefault = Util.WakelockPlusApi(1);
        static final String IsEnabledMessage = Util.WakelockPlusApi(2);
        static final String FlutterError = Util.WakelockPlusApi(3);
        static final String ColorUtils = Util.WakelockPlusApi(4);
        private static final String WakelockPlusApiCodec = Util.WakelockPlusApi(5);
        private static final String _BOUNDARY = Util.WakelockPlusApi(6);

        public PositionInfo(Object obj, int i, MediaItem mediaItem, Object obj2, int i2, long j, long j2, int i3, int i4) {
            this.WakelockPlusApiCompanioncodec2 = obj;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i;
            this.ToggleMessage = i;
            this.Messages_gKt = mediaItem;
            this.ArtificialStackFrames = obj2;
            this.WakelockPlusApi = i2;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = j;
            this.WakelockPlusApiCompanion = j2;
            this.IsEnabledMessageCompanion = i3;
            this.ToggleMessageCompanion = i4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            PositionInfo positionInfo = (PositionInfo) obj;
            return this.ToggleMessage == positionInfo.ToggleMessage && this.WakelockPlusApi == positionInfo.WakelockPlusApi && this.WakelockPlusApiCompanionExternalSyntheticLambda0 == positionInfo.WakelockPlusApiCompanionExternalSyntheticLambda0 && this.WakelockPlusApiCompanion == positionInfo.WakelockPlusApiCompanion && this.IsEnabledMessageCompanion == positionInfo.IsEnabledMessageCompanion && this.ToggleMessageCompanion == positionInfo.ToggleMessageCompanion && Objects.equal(this.Messages_gKt, positionInfo.Messages_gKt) && Objects.equal(this.WakelockPlusApiCompanioncodec2, positionInfo.WakelockPlusApiCompanioncodec2) && Objects.equal(this.ArtificialStackFrames, positionInfo.ArtificialStackFrames);
        }

        public final int hashCode() {
            return Objects.hashCode(this.WakelockPlusApiCompanioncodec2, Integer.valueOf(this.ToggleMessage), this.Messages_gKt, this.ArtificialStackFrames, Integer.valueOf(this.WakelockPlusApi), Long.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda0), Long.valueOf(this.WakelockPlusApiCompanion), Integer.valueOf(this.IsEnabledMessageCompanion), Integer.valueOf(this.ToggleMessageCompanion));
        }
    }

    public static final class Commands {
        public static final Commands ColorUtils;
        private static final String ColorUtilsCompanion;
        private final FlagSet IsEnabledMessage;

        /* synthetic */ Commands(FlagSet flagSet, byte b) {
            this(flagSet);
        }

        public static final class Builder {
            private static final int[] FlutterError = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};
            public final FlagSet.Builder ColorUtilsCompanion = new FlagSet.Builder();

            public final Builder IsEnabledMessage(Commands commands) {
                FlagSet.Builder builder = this.ColorUtilsCompanion;
                FlagSet flagSet = commands.IsEnabledMessage;
                for (int i = 0; i < flagSet.IsEnabledMessage.size(); i++) {
                    Assertions.ColorUtilsCompanion(i, flagSet.IsEnabledMessage.size());
                    int iKeyAt = flagSet.IsEnabledMessage.keyAt(i);
                    Assertions.FlutterError(!builder.ColorUtils);
                    builder.ColorUtilsCompanion.append(iKeyAt, true);
                }
                return this;
            }

            public final Commands ColorUtils() {
                FlagSet.Builder builder = this.ColorUtilsCompanion;
                Assertions.FlutterError(!builder.ColorUtils);
                builder.ColorUtils = true;
                return new Commands(new FlagSet(builder.ColorUtilsCompanion, (byte) 0), (byte) 0);
            }

            public final Builder IsEnabledMessageCompanion(int i, boolean z) {
                FlagSet.Builder builder = this.ColorUtilsCompanion;
                if (z) {
                    Assertions.FlutterError(!builder.ColorUtils);
                    builder.ColorUtilsCompanion.append(i, true);
                }
                return this;
            }
        }

        static {
            FlagSet.Builder builder = new Builder().ColorUtilsCompanion;
            Assertions.FlutterError(!builder.ColorUtils);
            builder.ColorUtils = true;
            ColorUtils = new Commands(new FlagSet(builder.ColorUtilsCompanion, (byte) 0), (byte) 0);
            ColorUtilsCompanion = Util.WakelockPlusApi(0);
        }

        private Commands(FlagSet flagSet) {
            this.IsEnabledMessage = flagSet;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Commands) {
                return this.IsEnabledMessage.equals(((Commands) obj).IsEnabledMessage);
            }
            return false;
        }

        public final int hashCode() {
            return this.IsEnabledMessage.hashCode();
        }
    }
}
