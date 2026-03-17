package androidx.media3.common;

import android.graphics.Rect;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.Timeline;
import androidx.media3.common.Tracks;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SimpleBasePlayer extends BasePlayer {
    private final HashSet<ListenableFuture<?>> ColorUtils;
    private final ListenerSet<Player.Listener> ColorUtilsCompanion;
    final Timeline.Period FlutterError;
    private final HandlerWrapper IsEnabledMessage;
    private boolean Messages_gKt;
    private State ToggleMessage;

    static /* synthetic */ ListenableFuture FlutterError(ListenableFuture listenableFuture) throws Exception {
        return listenableFuture;
    }

    static /* synthetic */ State WakelockPlusApi(State state) {
        return state;
    }

    protected abstract State IEngagementSignalsCallbackStub();

    protected static final class State {
        public final boolean ArtificialStackFrames;
        public final PositionSupplier ColorUtils;
        public final PositionSupplier ColorUtilsCompanion;
        public final long CoroutineDebuggingKt;
        public final AudioAttributes FlutterError;
        public final int ICustomTabsCallback;
        public final boolean ICustomTabsCallbackDefault;
        public final int ICustomTabsCallbackStub;
        public final int ICustomTabsCallbackStubProxy;
        public final PlaybackParameters ICustomTabsCallback_Parcel;
        public final PlaybackException ICustomTabsService;
        public final ImmutableList<MediaItemData> ICustomTabsServiceDefault;
        public final int ICustomTabsServiceStub;
        public final long ICustomTabsServiceStubProxy;
        public final MediaMetadata ICustomTabsService_Parcel;
        public final int IEngagementSignalsCallback;
        public final long IEngagementSignalsCallbackDefault;
        public final boolean IEngagementSignalsCallbackStub;
        public final Size IEngagementSignalsCallbackStubProxy;
        public final Metadata IEngagementSignalsCallback_Parcel;
        public final Timeline IPostMessageService;
        public final PositionSupplier IPostMessageServiceDefault;
        public final VideoSize IPostMessageServiceStub;
        public final TrackSelectionParameters ITrustedWebActivityCallback;
        public final float ITrustedWebActivityCallbackDefault;
        public final PositionSupplier IsEnabledMessage;
        public final Player.Commands IsEnabledMessageCompanion;
        public final int Messages_gKt;
        public final int ToggleMessage;
        public final CueGroup ToggleMessageCompanion;
        public final PositionSupplier WakelockPlusApi;
        public final DeviceInfo WakelockPlusApiCodec;
        public final int WakelockPlusApiCompanion;
        public final int WakelockPlusApiCompanionExternalSyntheticLambda0;
        public final long WakelockPlusApiCompanionExternalSyntheticLambda1;
        public final boolean WakelockPlusApiCompanioncodec2;
        public final boolean _BOUNDARY;
        public final boolean _CREATION;

        /* synthetic */ State(Builder builder, byte b) {
            this(builder);
        }

        public static final class Builder {
            boolean ArtificialStackFrames;
            PositionSupplier ColorUtils;
            Long ColorUtilsCompanion;
            int CoroutineDebuggingKt;
            AudioAttributes FlutterError;
            PlaybackException ICustomTabsCallback;
            boolean ICustomTabsCallbackDefault;
            TrackSelectionParameters ICustomTabsCallbackStub;
            PositionSupplier ICustomTabsCallbackStubProxy;
            Size ICustomTabsCallback_Parcel;
            float ICustomTabsService;
            private Long ICustomTabsServiceDefault;
            private DeviceInfo ICustomTabsServiceStub;
            private PositionSupplier ICustomTabsServiceStubProxy;
            private PositionSupplier ICustomTabsService_Parcel;
            private Player.Commands IEngagementSignalsCallback;
            private CueGroup IEngagementSignalsCallbackDefault;
            private ImmutableList<MediaItemData> IEngagementSignalsCallbackStub;
            private int IEngagementSignalsCallbackStubProxy;
            private long IEngagementSignalsCallback_Parcel;
            private int IPostMessageService;
            private long IPostMessageServiceDefault;
            private Timeline IPostMessageServiceStub;
            private Metadata IPostMessageServiceStubProxy;
            private long IPostMessageService_Parcel;
            private long ITrustedWebActivityCallback;
            private VideoSize ITrustedWebActivityCallbackDefault;
            int IsEnabledMessage;
            PositionSupplier IsEnabledMessageCompanion;
            boolean Messages_gKt;
            int ToggleMessage;
            boolean ToggleMessageCompanion;
            int WakelockPlusApi;
            boolean WakelockPlusApiCodec;
            int WakelockPlusApiCompanion;
            boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
            PlaybackParameters WakelockPlusApiCompanionExternalSyntheticLambda1;
            int WakelockPlusApiCompanioncodec2;
            int _BOUNDARY;
            MediaMetadata _CREATION;

            /* synthetic */ Builder(State state, byte b) {
                this(state);
            }

            public Builder() {
                this.IEngagementSignalsCallback = Player.Commands.ColorUtils;
                this.WakelockPlusApiCodec = false;
                this.WakelockPlusApiCompanioncodec2 = 1;
                this._BOUNDARY = 1;
                this.IEngagementSignalsCallbackStubProxy = 0;
                this.ICustomTabsCallback = null;
                this.CoroutineDebuggingKt = 0;
                this.ICustomTabsCallbackDefault = false;
                this.ArtificialStackFrames = false;
                this.ITrustedWebActivityCallback = 5000L;
                this.IPostMessageService_Parcel = com.appsamurai.storyly.exoplayer2.common.C.DEFAULT_SEEK_FORWARD_INCREMENT_MS;
                this.IEngagementSignalsCallback_Parcel = com.appsamurai.storyly.exoplayer2.common.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = PlaybackParameters.ColorUtils;
                this.ICustomTabsCallbackStub = TrackSelectionParameters.FlutterError;
                this.FlutterError = AudioAttributes.IsEnabledMessageCompanion;
                this.ICustomTabsService = 1.0f;
                this.ITrustedWebActivityCallbackDefault = VideoSize.FlutterError;
                this.IEngagementSignalsCallbackDefault = CueGroup.IsEnabledMessage;
                this.ICustomTabsServiceStub = DeviceInfo.ColorUtils;
                this.WakelockPlusApiCompanion = 0;
                this.Messages_gKt = false;
                this.ICustomTabsCallback_Parcel = Size.IsEnabledMessageCompanion;
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
                this.IPostMessageServiceStubProxy = new Metadata(com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET, new Metadata.Entry[0]);
                this.IEngagementSignalsCallbackStub = ImmutableList.of();
                this.IPostMessageServiceStub = Timeline.ColorUtilsCompanion;
                this._CREATION = MediaMetadata.FlutterError;
                this.WakelockPlusApi = -1;
                this.IsEnabledMessage = -1;
                this.ToggleMessage = -1;
                this.ColorUtilsCompanion = null;
                this.ICustomTabsService_Parcel = PositionSupplier.CC.IsEnabledMessageCompanion(com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET);
                this.ICustomTabsServiceDefault = null;
                this.ICustomTabsServiceStubProxy = PositionSupplier.IsEnabledMessageCompanion;
                this.ColorUtils = PositionSupplier.CC.IsEnabledMessageCompanion(com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET);
                this.IsEnabledMessageCompanion = PositionSupplier.IsEnabledMessageCompanion;
                this.ICustomTabsCallbackStubProxy = PositionSupplier.IsEnabledMessageCompanion;
                this.ToggleMessageCompanion = false;
                this.IPostMessageService = 5;
                this.IPostMessageServiceDefault = 0L;
            }

            private Builder(State state) {
                this.IEngagementSignalsCallback = state.IsEnabledMessageCompanion;
                this.WakelockPlusApiCodec = state._CREATION;
                this.WakelockPlusApiCompanioncodec2 = state.ICustomTabsCallback;
                this._BOUNDARY = state.ICustomTabsCallbackStubProxy;
                this.IEngagementSignalsCallbackStubProxy = state.ICustomTabsCallbackStub;
                this.ICustomTabsCallback = state.ICustomTabsService;
                this.CoroutineDebuggingKt = state.ICustomTabsServiceStub;
                this.ICustomTabsCallbackDefault = state.IEngagementSignalsCallbackStub;
                this.ArtificialStackFrames = state._BOUNDARY;
                this.ITrustedWebActivityCallback = state.ICustomTabsServiceStubProxy;
                this.IPostMessageService_Parcel = state.IEngagementSignalsCallbackDefault;
                this.IEngagementSignalsCallback_Parcel = state.CoroutineDebuggingKt;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = state.ICustomTabsCallback_Parcel;
                this.ICustomTabsCallbackStub = state.ITrustedWebActivityCallback;
                this.FlutterError = state.FlutterError;
                this.ICustomTabsService = state.ITrustedWebActivityCallbackDefault;
                this.ITrustedWebActivityCallbackDefault = state.IPostMessageServiceStub;
                this.IEngagementSignalsCallbackDefault = state.ToggleMessageCompanion;
                this.ICustomTabsServiceStub = state.WakelockPlusApiCodec;
                this.WakelockPlusApiCompanion = state.WakelockPlusApiCompanionExternalSyntheticLambda0;
                this.Messages_gKt = state.WakelockPlusApiCompanioncodec2;
                this.ICustomTabsCallback_Parcel = state.IEngagementSignalsCallbackStubProxy;
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = state.ICustomTabsCallbackDefault;
                this.IPostMessageServiceStubProxy = state.IEngagementSignalsCallback_Parcel;
                this.IEngagementSignalsCallbackStub = state.ICustomTabsServiceDefault;
                this.IPostMessageServiceStub = state.IPostMessageService;
                this._CREATION = state.ICustomTabsService_Parcel;
                this.WakelockPlusApi = state.ToggleMessage;
                this.IsEnabledMessage = state.Messages_gKt;
                this.ToggleMessage = state.WakelockPlusApiCompanion;
                this.ColorUtilsCompanion = null;
                this.ICustomTabsService_Parcel = state.WakelockPlusApi;
                this.ICustomTabsServiceDefault = null;
                this.ICustomTabsServiceStubProxy = state.ColorUtilsCompanion;
                this.ColorUtils = state.IsEnabledMessage;
                this.IsEnabledMessageCompanion = state.ColorUtils;
                this.ICustomTabsCallbackStubProxy = state.IPostMessageServiceDefault;
                this.ToggleMessageCompanion = state.ArtificialStackFrames;
                this.IPostMessageService = state.IEngagementSignalsCallback;
                this.IPostMessageServiceDefault = state.WakelockPlusApiCompanionExternalSyntheticLambda1;
            }

            public final Builder FlutterError(List<MediaItemData> list) {
                HashSet hashSet = new HashSet();
                for (int i = 0; i < list.size(); i++) {
                    Assertions.FlutterError(hashSet.add(list.get(i).WakelockPlusApiCompanionExternalSyntheticLambda1), "Duplicate MediaItemData UID in playlist");
                }
                this.IEngagementSignalsCallbackStub = ImmutableList.copyOf((Collection) list);
                this.IPostMessageServiceStub = new PlaylistTimeline(this.IEngagementSignalsCallbackStub);
                return this;
            }
        }

        private State(Builder builder) {
            int i;
            if (builder.IPostMessageServiceStub.IsEnabledMessage() != 0) {
                int i2 = builder.WakelockPlusApi;
                if (i2 == -1) {
                    i = 0;
                } else {
                    Assertions.FlutterError(builder.WakelockPlusApi < builder.IPostMessageServiceStub.IsEnabledMessage(), "currentMediaItemIndex must be less than playlist.size()");
                    i = i2;
                }
                if (builder.IsEnabledMessage != -1) {
                    Timeline.Period period = new Timeline.Period();
                    builder.IPostMessageServiceStub.IsEnabledMessage(SimpleBasePlayer.IsEnabledMessageCompanion(builder.IPostMessageServiceStub, i, builder.ColorUtilsCompanion != null ? builder.ColorUtilsCompanion.longValue() : builder.ICustomTabsService_Parcel.IsEnabledMessageCompanion(), new Timeline.Window(), period), period, false);
                    Assertions.FlutterError(builder.IsEnabledMessage < period.IsEnabledMessageCompanion.ColorUtilsCompanion, "PeriodData has less ad groups than adGroupIndex");
                    int i3 = builder.IsEnabledMessage;
                    AdPlaybackState adPlaybackState = period.IsEnabledMessageCompanion;
                    int i4 = adPlaybackState.WakelockPlusApiCompanion;
                    int i5 = (i3 < i4 ? AdPlaybackState.FlutterError : adPlaybackState.ColorUtils[i3 - i4]).FlutterError;
                    if (i5 != -1) {
                        Assertions.FlutterError(builder.ToggleMessage < i5, "Ad group has less ads than adIndexInGroupIndex");
                    }
                }
            } else {
                Assertions.FlutterError(builder._BOUNDARY == 1 || builder._BOUNDARY == 4, "Empty playlist only allowed in STATE_IDLE or STATE_ENDED");
                Assertions.FlutterError(builder.IsEnabledMessage == -1 && builder.ToggleMessage == -1, "Ads not allowed if playlist is empty");
            }
            if (builder.ICustomTabsCallback != null) {
                Assertions.FlutterError(builder._BOUNDARY == 1, "Player error only allowed in STATE_IDLE");
            }
            if (builder._BOUNDARY == 1 || builder._BOUNDARY == 4) {
                Assertions.FlutterError(!builder.ArtificialStackFrames, "isLoading only allowed when not in STATE_IDLE or STATE_ENDED");
            }
            PositionSupplier positionSupplierFlutterError = builder.ColorUtilsCompanion != null ? (builder.IsEnabledMessage == -1 && builder.WakelockPlusApiCodec && builder._BOUNDARY == 3 && builder.IEngagementSignalsCallbackStubProxy == 0 && builder.ColorUtilsCompanion.longValue() != com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET) ? PositionSupplier.CC.FlutterError(builder.ColorUtilsCompanion.longValue(), builder.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError) : PositionSupplier.CC.IsEnabledMessageCompanion(builder.ColorUtilsCompanion.longValue()) : builder.ICustomTabsService_Parcel;
            PositionSupplier positionSupplierFlutterError2 = builder.ICustomTabsServiceDefault != null ? (builder.IsEnabledMessage != -1 && builder.WakelockPlusApiCodec && builder._BOUNDARY == 3 && builder.IEngagementSignalsCallbackStubProxy == 0) ? PositionSupplier.CC.FlutterError(builder.ICustomTabsServiceDefault.longValue(), 1.0f) : PositionSupplier.CC.IsEnabledMessageCompanion(builder.ICustomTabsServiceDefault.longValue()) : builder.ICustomTabsServiceStubProxy;
            this.IsEnabledMessageCompanion = builder.IEngagementSignalsCallback;
            this._CREATION = builder.WakelockPlusApiCodec;
            this.ICustomTabsCallback = builder.WakelockPlusApiCompanioncodec2;
            this.ICustomTabsCallbackStubProxy = builder._BOUNDARY;
            this.ICustomTabsCallbackStub = builder.IEngagementSignalsCallbackStubProxy;
            this.ICustomTabsService = builder.ICustomTabsCallback;
            this.ICustomTabsServiceStub = builder.CoroutineDebuggingKt;
            this.IEngagementSignalsCallbackStub = builder.ICustomTabsCallbackDefault;
            this._BOUNDARY = builder.ArtificialStackFrames;
            this.ICustomTabsServiceStubProxy = builder.ITrustedWebActivityCallback;
            this.IEngagementSignalsCallbackDefault = builder.IPostMessageService_Parcel;
            this.CoroutineDebuggingKt = builder.IEngagementSignalsCallback_Parcel;
            this.ICustomTabsCallback_Parcel = builder.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.ITrustedWebActivityCallback = builder.ICustomTabsCallbackStub;
            this.FlutterError = builder.FlutterError;
            this.ITrustedWebActivityCallbackDefault = builder.ICustomTabsService;
            this.IPostMessageServiceStub = builder.ITrustedWebActivityCallbackDefault;
            this.ToggleMessageCompanion = builder.IEngagementSignalsCallbackDefault;
            this.WakelockPlusApiCodec = builder.ICustomTabsServiceStub;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = builder.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanioncodec2 = builder.Messages_gKt;
            this.IEngagementSignalsCallbackStubProxy = builder.ICustomTabsCallback_Parcel;
            this.ICustomTabsCallbackDefault = builder.WakelockPlusApiCompanionExternalSyntheticLambda0;
            this.IEngagementSignalsCallback_Parcel = builder.IPostMessageServiceStubProxy;
            this.ICustomTabsServiceDefault = builder.IEngagementSignalsCallbackStub;
            this.IPostMessageService = builder.IPostMessageServiceStub;
            this.ICustomTabsService_Parcel = builder._CREATION;
            this.ToggleMessage = builder.WakelockPlusApi;
            this.Messages_gKt = builder.IsEnabledMessage;
            this.WakelockPlusApiCompanion = builder.ToggleMessage;
            this.WakelockPlusApi = positionSupplierFlutterError;
            this.ColorUtilsCompanion = positionSupplierFlutterError2;
            this.IsEnabledMessage = builder.ColorUtils;
            this.ColorUtils = builder.IsEnabledMessageCompanion;
            this.IPostMessageServiceDefault = builder.ICustomTabsCallbackStubProxy;
            this.ArtificialStackFrames = builder.ToggleMessageCompanion;
            this.IEngagementSignalsCallback = builder.IPostMessageService;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = builder.IPostMessageServiceDefault;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof State)) {
                return false;
            }
            State state = (State) obj;
            return this._CREATION == state._CREATION && this.ICustomTabsCallback == state.ICustomTabsCallback && this.IsEnabledMessageCompanion.equals(state.IsEnabledMessageCompanion) && this.ICustomTabsCallbackStubProxy == state.ICustomTabsCallbackStubProxy && this.ICustomTabsCallbackStub == state.ICustomTabsCallbackStub && Util.IsEnabledMessageCompanion(this.ICustomTabsService, state.ICustomTabsService) && this.ICustomTabsServiceStub == state.ICustomTabsServiceStub && this.IEngagementSignalsCallbackStub == state.IEngagementSignalsCallbackStub && this._BOUNDARY == state._BOUNDARY && this.ICustomTabsServiceStubProxy == state.ICustomTabsServiceStubProxy && this.IEngagementSignalsCallbackDefault == state.IEngagementSignalsCallbackDefault && this.CoroutineDebuggingKt == state.CoroutineDebuggingKt && this.ICustomTabsCallback_Parcel.equals(state.ICustomTabsCallback_Parcel) && this.ITrustedWebActivityCallback.equals(state.ITrustedWebActivityCallback) && this.FlutterError.equals(state.FlutterError) && this.ITrustedWebActivityCallbackDefault == state.ITrustedWebActivityCallbackDefault && this.IPostMessageServiceStub.equals(state.IPostMessageServiceStub) && this.ToggleMessageCompanion.equals(state.ToggleMessageCompanion) && this.WakelockPlusApiCodec.equals(state.WakelockPlusApiCodec) && this.WakelockPlusApiCompanionExternalSyntheticLambda0 == state.WakelockPlusApiCompanionExternalSyntheticLambda0 && this.WakelockPlusApiCompanioncodec2 == state.WakelockPlusApiCompanioncodec2 && this.IEngagementSignalsCallbackStubProxy.equals(state.IEngagementSignalsCallbackStubProxy) && this.ICustomTabsCallbackDefault == state.ICustomTabsCallbackDefault && this.IEngagementSignalsCallback_Parcel.equals(state.IEngagementSignalsCallback_Parcel) && this.ICustomTabsServiceDefault.equals(state.ICustomTabsServiceDefault) && this.ICustomTabsService_Parcel.equals(state.ICustomTabsService_Parcel) && this.ToggleMessage == state.ToggleMessage && this.Messages_gKt == state.Messages_gKt && this.WakelockPlusApiCompanion == state.WakelockPlusApiCompanion && this.WakelockPlusApi.equals(state.WakelockPlusApi) && this.ColorUtilsCompanion.equals(state.ColorUtilsCompanion) && this.IsEnabledMessage.equals(state.IsEnabledMessage) && this.ColorUtils.equals(state.ColorUtils) && this.IPostMessageServiceDefault.equals(state.IPostMessageServiceDefault) && this.ArtificialStackFrames == state.ArtificialStackFrames && this.IEngagementSignalsCallback == state.IEngagementSignalsCallback && this.WakelockPlusApiCompanionExternalSyntheticLambda1 == state.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }

        public final int hashCode() {
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            boolean z = this._CREATION;
            int i = this.ICustomTabsCallback;
            int i2 = this.ICustomTabsCallbackStubProxy;
            int i3 = this.ICustomTabsCallbackStub;
            PlaybackException playbackException = this.ICustomTabsService;
            int iHashCode2 = playbackException == null ? 0 : playbackException.hashCode();
            int i4 = this.ICustomTabsServiceStub;
            boolean z2 = this.IEngagementSignalsCallbackStub;
            boolean z3 = this._BOUNDARY;
            long j = this.ICustomTabsServiceStubProxy;
            int i5 = (int) (j ^ (j >>> 32));
            long j2 = this.IEngagementSignalsCallbackDefault;
            int i6 = (int) (j2 ^ (j2 >>> 32));
            long j3 = this.CoroutineDebuggingKt;
            int i7 = (int) (j3 ^ (j3 >>> 32));
            int iHashCode3 = this.ICustomTabsCallback_Parcel.hashCode();
            int iHashCode4 = this.ITrustedWebActivityCallback.hashCode();
            int iHashCode5 = this.FlutterError.hashCode();
            int iFloatToRawIntBits = Float.floatToRawIntBits(this.ITrustedWebActivityCallbackDefault);
            int iHashCode6 = this.IPostMessageServiceStub.hashCode();
            int iHashCode7 = this.ToggleMessageCompanion.hashCode();
            int iHashCode8 = this.WakelockPlusApiCodec.hashCode();
            int i8 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            boolean z4 = this.WakelockPlusApiCompanioncodec2;
            int iHashCode9 = this.IEngagementSignalsCallbackStubProxy.hashCode();
            boolean z5 = this.ICustomTabsCallbackDefault;
            int iHashCode10 = this.IEngagementSignalsCallback_Parcel.hashCode();
            int iHashCode11 = this.ICustomTabsServiceDefault.hashCode();
            int iHashCode12 = this.ICustomTabsService_Parcel.hashCode();
            int i9 = this.ToggleMessage;
            int i10 = this.Messages_gKt;
            int i11 = this.WakelockPlusApiCompanion;
            int iHashCode13 = this.WakelockPlusApi.hashCode();
            int iHashCode14 = this.ColorUtilsCompanion.hashCode();
            int iHashCode15 = this.IsEnabledMessage.hashCode();
            int iHashCode16 = this.ColorUtils.hashCode();
            int iHashCode17 = this.IPostMessageServiceDefault.hashCode();
            boolean z6 = this.ArtificialStackFrames;
            int i12 = this.IEngagementSignalsCallback;
            long j4 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            return ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode + 217) * 31) + (z ? 1 : 0)) * 31) + i) * 31) + i2) * 31) + i3) * 31) + iHashCode2) * 31) + i4) * 31) + (z2 ? 1 : 0)) * 31) + (z3 ? 1 : 0)) * 31) + i5) * 31) + i6) * 31) + i7) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iFloatToRawIntBits) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + i8) * 31) + (z4 ? 1 : 0)) * 31) + iHashCode9) * 31) + (z5 ? 1 : 0)) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + i9) * 31) + i10) * 31) + i11) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode17) * 31) + (z6 ? 1 : 0)) * 31) + i12) * 31) + ((int) ((j4 >>> 32) ^ j4));
        }
    }

    static final class PlaylistTimeline extends Timeline {
        private final ImmutableList<MediaItemData> ColorUtils;
        private final int[] FlutterError;
        private final int[] IsEnabledMessage;
        private final HashMap<Object, Integer> IsEnabledMessageCompanion;

        public PlaylistTimeline(ImmutableList<MediaItemData> immutableList) {
            int size = immutableList.size();
            this.ColorUtils = immutableList;
            this.IsEnabledMessage = new int[size];
            int i = 0;
            int i2 = 0;
            while (true) {
                int size2 = 1;
                if (i >= size) {
                    break;
                }
                MediaItemData mediaItemData = immutableList.get(i);
                this.IsEnabledMessage[i] = i2;
                if (!mediaItemData.WakelockPlusApiCompanioncodec2.isEmpty()) {
                    size2 = mediaItemData.WakelockPlusApiCompanioncodec2.size();
                }
                i2 += size2;
                i++;
            }
            this.FlutterError = new int[i2];
            this.IsEnabledMessageCompanion = new HashMap<>();
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                MediaItemData mediaItemData2 = immutableList.get(i4);
                int i5 = 0;
                while (true) {
                    if (i5 < (mediaItemData2.WakelockPlusApiCompanioncodec2.isEmpty() ? 1 : mediaItemData2.WakelockPlusApiCompanioncodec2.size())) {
                        this.IsEnabledMessageCompanion.put(MediaItemData.ColorUtils(mediaItemData2, i5), Integer.valueOf(i3));
                        this.FlutterError[i3] = i4;
                        i3++;
                        i5++;
                    }
                }
            }
        }

        @Override // androidx.media3.common.Timeline
        public final int IsEnabledMessage() {
            return this.ColorUtils.size();
        }

        @Override // androidx.media3.common.Timeline
        public final int FlutterError(int i, int i2, boolean z) {
            return super.FlutterError(i, i2, z);
        }

        @Override // androidx.media3.common.Timeline
        public final int IsEnabledMessageCompanion(int i, int i2, boolean z) {
            return super.IsEnabledMessageCompanion(i, i2, z);
        }

        @Override // androidx.media3.common.Timeline
        public final int IsEnabledMessage(boolean z) {
            return super.IsEnabledMessage(z);
        }

        @Override // androidx.media3.common.Timeline
        public final int ColorUtils(boolean z) {
            return super.ColorUtils(z);
        }

        @Override // androidx.media3.common.Timeline
        public final Timeline.Window IsEnabledMessageCompanion(int i, Timeline.Window window, long j) {
            return MediaItemData.FlutterError(this.ColorUtils.get(i), this.IsEnabledMessage[i], window);
        }

        @Override // androidx.media3.common.Timeline
        public final int FlutterError() {
            return this.FlutterError.length;
        }

        @Override // androidx.media3.common.Timeline
        public final Timeline.Period ColorUtils(Object obj, Timeline.Period period) {
            return IsEnabledMessage(((Integer) Assertions.FlutterError(this.IsEnabledMessageCompanion.get(obj))).intValue(), period, true);
        }

        @Override // androidx.media3.common.Timeline
        public final Timeline.Period IsEnabledMessage(int i, Timeline.Period period, boolean z) {
            int i2 = this.FlutterError[i];
            return MediaItemData.IsEnabledMessage(this.ColorUtils.get(i2), i2, i - this.IsEnabledMessage[i2], period);
        }

        @Override // androidx.media3.common.Timeline
        public final int ColorUtils(Object obj) {
            Integer num = this.IsEnabledMessageCompanion.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // androidx.media3.common.Timeline
        public final Object ColorUtils(int i) {
            int i2 = this.FlutterError[i];
            return MediaItemData.ColorUtils(this.ColorUtils.get(i2), i - this.IsEnabledMessage[i2]);
        }
    }

    protected static final class MediaItemData {
        public final long ArtificialStackFrames;
        public final long ColorUtils;
        public final long ColorUtilsCompanion;
        private final long[] CoroutineDebuggingKt;
        public final boolean FlutterError;
        public final long ICustomTabsCallback;
        public final boolean IsEnabledMessage;
        public final long IsEnabledMessageCompanion;
        public final boolean Messages_gKt;
        public final MediaItem ToggleMessage;
        public final MediaMetadata ToggleMessageCompanion;
        public final MediaItem.LiveConfiguration WakelockPlusApi;
        public final long WakelockPlusApiCodec;
        public final Object WakelockPlusApiCompanion;
        public final Tracks WakelockPlusApiCompanionExternalSyntheticLambda0;
        public final Object WakelockPlusApiCompanionExternalSyntheticLambda1;
        public final ImmutableList<PeriodData> WakelockPlusApiCompanioncodec2;
        private final MediaMetadata _BOUNDARY;

        /* synthetic */ MediaItemData(Builder builder, byte b) {
            this(builder);
        }

        static /* synthetic */ Object ColorUtils(MediaItemData mediaItemData, int i) {
            if (mediaItemData.WakelockPlusApiCompanioncodec2.isEmpty()) {
                return mediaItemData.WakelockPlusApiCompanionExternalSyntheticLambda1;
            }
            return Pair.create(mediaItemData.WakelockPlusApiCompanionExternalSyntheticLambda1, mediaItemData.WakelockPlusApiCompanioncodec2.get(i).IsEnabledMessage);
        }

        static /* synthetic */ Timeline.Window FlutterError(MediaItemData mediaItemData, int i, Timeline.Window window) {
            window.ColorUtils(mediaItemData.WakelockPlusApiCompanionExternalSyntheticLambda1, mediaItemData.ToggleMessage, mediaItemData.WakelockPlusApiCompanion, mediaItemData.ArtificialStackFrames, mediaItemData.ICustomTabsCallback, mediaItemData.ColorUtilsCompanion, mediaItemData.Messages_gKt, mediaItemData.IsEnabledMessage, mediaItemData.WakelockPlusApi, mediaItemData.ColorUtils, mediaItemData.IsEnabledMessageCompanion, i, (i + (mediaItemData.WakelockPlusApiCompanioncodec2.isEmpty() ? 1 : mediaItemData.WakelockPlusApiCompanioncodec2.size())) - 1, mediaItemData.WakelockPlusApiCodec);
            window.Messages_gKt = mediaItemData.FlutterError;
            return window;
        }

        static /* synthetic */ Timeline.Period IsEnabledMessage(MediaItemData mediaItemData, int i, int i2, Timeline.Period period) {
            if (mediaItemData.WakelockPlusApiCompanioncodec2.isEmpty()) {
                Object obj = mediaItemData.WakelockPlusApiCompanionExternalSyntheticLambda1;
                period.IsEnabledMessageCompanion(obj, obj, i, mediaItemData.WakelockPlusApiCodec + mediaItemData.IsEnabledMessageCompanion, 0L, AdPlaybackState.IsEnabledMessage, mediaItemData.FlutterError);
            } else {
                PeriodData periodData = mediaItemData.WakelockPlusApiCompanioncodec2.get(i2);
                Object obj2 = periodData.IsEnabledMessage;
                period.IsEnabledMessageCompanion(obj2, Pair.create(mediaItemData.WakelockPlusApiCompanionExternalSyntheticLambda1, obj2), i, periodData.ColorUtilsCompanion, mediaItemData.CoroutineDebuggingKt[i2], periodData.ColorUtils, periodData.IsEnabledMessageCompanion);
            }
            return period;
        }

        public static final class Builder {
            private Object WakelockPlusApiCompanioncodec2;
            private Tracks ArtificialStackFrames = Tracks.FlutterError;
            MediaItem ColorUtils = MediaItem.ColorUtilsCompanion;
            private MediaMetadata ToggleMessageCompanion = null;
            private Object Messages_gKt = null;
            private MediaItem.LiveConfiguration WakelockPlusApi = null;
            private long WakelockPlusApiCodec = com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET;
            private long CoroutineDebuggingKt = com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET;
            private long WakelockPlusApiCompanion = com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET;
            private boolean ToggleMessage = false;
            boolean IsEnabledMessage = false;
            private long IsEnabledMessageCompanion = 0;
            private long ColorUtilsCompanion = com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET;
            private long WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
            boolean FlutterError = false;
            private ImmutableList<PeriodData> WakelockPlusApiCompanionExternalSyntheticLambda1 = ImmutableList.of();

            public Builder(Object obj) {
                this.WakelockPlusApiCompanioncodec2 = obj;
            }
        }

        private MediaItemData(Builder builder) {
            if (builder.WakelockPlusApi == null) {
                Assertions.FlutterError(builder.WakelockPlusApiCodec == com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET, "presentationStartTimeMs can only be set if liveConfiguration != null");
                Assertions.FlutterError(builder.CoroutineDebuggingKt == com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET, "windowStartTimeMs can only be set if liveConfiguration != null");
                Assertions.FlutterError(builder.WakelockPlusApiCompanion == com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET, "elapsedRealtimeEpochOffsetMs can only be set if liveConfiguration != null");
            } else if (builder.WakelockPlusApiCodec != com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET && builder.CoroutineDebuggingKt != com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET) {
                Assertions.FlutterError(builder.CoroutineDebuggingKt >= builder.WakelockPlusApiCodec, "windowStartTimeMs can't be less than presentationStartTimeMs");
            }
            int size = builder.WakelockPlusApiCompanionExternalSyntheticLambda1.size();
            if (builder.ColorUtilsCompanion != com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET) {
                Assertions.FlutterError(builder.IsEnabledMessageCompanion <= builder.ColorUtilsCompanion, "defaultPositionUs can't be greater than durationUs");
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = builder.WakelockPlusApiCompanioncodec2;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = builder.ArtificialStackFrames;
            this.ToggleMessage = builder.ColorUtils;
            this.ToggleMessageCompanion = builder.ToggleMessageCompanion;
            this.WakelockPlusApiCompanion = builder.Messages_gKt;
            this.WakelockPlusApi = builder.WakelockPlusApi;
            this.ArtificialStackFrames = builder.WakelockPlusApiCodec;
            this.ICustomTabsCallback = builder.CoroutineDebuggingKt;
            this.ColorUtilsCompanion = builder.WakelockPlusApiCompanion;
            this.Messages_gKt = builder.ToggleMessage;
            this.IsEnabledMessage = builder.IsEnabledMessage;
            this.ColorUtils = builder.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = builder.ColorUtilsCompanion;
            long j = builder.WakelockPlusApiCompanionExternalSyntheticLambda0;
            this.WakelockPlusApiCodec = j;
            this.FlutterError = builder.FlutterError;
            ImmutableList<PeriodData> immutableList = builder.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.WakelockPlusApiCompanioncodec2 = immutableList;
            long[] jArr = new long[immutableList.size()];
            this.CoroutineDebuggingKt = jArr;
            if (!immutableList.isEmpty()) {
                jArr[0] = -j;
                int i = 0;
                while (i < size - 1) {
                    long[] jArr2 = this.CoroutineDebuggingKt;
                    int i2 = i + 1;
                    jArr2[i2] = jArr2[i] + this.WakelockPlusApiCompanioncodec2.get(i).ColorUtilsCompanion;
                    i = i2;
                }
            }
            MediaMetadata mediaMetadata = this.ToggleMessageCompanion;
            if (mediaMetadata == null) {
                MediaItem mediaItem = this.ToggleMessage;
                Tracks tracks = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                MediaMetadata.Builder builder2 = new MediaMetadata.Builder();
                int size2 = tracks.ColorUtilsCompanion.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    Tracks.Group group = tracks.ColorUtilsCompanion.get(i3);
                    for (int i4 = 0; i4 < group.Messages_gKt; i4++) {
                        if (group.WakelockPlusApi[i4]) {
                            Format format = group.WakelockPlusApiCompanion.IsEnabledMessageCompanion[i4];
                            if (format.INotificationSideChannelStubProxy != null) {
                                for (int i5 = 0; i5 < format.INotificationSideChannelStubProxy.entries.length; i5++) {
                                    format.INotificationSideChannelStubProxy.entries[i5].FlutterError(builder2);
                                }
                            }
                        }
                    }
                }
                mediaMetadata = new MediaMetadata(builder2.IsEnabledMessageCompanion(mediaItem.Messages_gKt), (byte) 0);
            }
            this._BOUNDARY = mediaMetadata;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaItemData)) {
                return false;
            }
            MediaItemData mediaItemData = (MediaItemData) obj;
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1.equals(mediaItemData.WakelockPlusApiCompanionExternalSyntheticLambda1) && this.WakelockPlusApiCompanionExternalSyntheticLambda0.equals(mediaItemData.WakelockPlusApiCompanionExternalSyntheticLambda0) && this.ToggleMessage.equals(mediaItemData.ToggleMessage) && Util.IsEnabledMessageCompanion(this.ToggleMessageCompanion, mediaItemData.ToggleMessageCompanion) && Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, mediaItemData.WakelockPlusApiCompanion) && Util.IsEnabledMessageCompanion(this.WakelockPlusApi, mediaItemData.WakelockPlusApi) && this.ArtificialStackFrames == mediaItemData.ArtificialStackFrames && this.ICustomTabsCallback == mediaItemData.ICustomTabsCallback && this.ColorUtilsCompanion == mediaItemData.ColorUtilsCompanion && this.Messages_gKt == mediaItemData.Messages_gKt && this.IsEnabledMessage == mediaItemData.IsEnabledMessage && this.ColorUtils == mediaItemData.ColorUtils && this.IsEnabledMessageCompanion == mediaItemData.IsEnabledMessageCompanion && this.WakelockPlusApiCodec == mediaItemData.WakelockPlusApiCodec && this.FlutterError == mediaItemData.FlutterError && this.WakelockPlusApiCompanioncodec2.equals(mediaItemData.WakelockPlusApiCompanioncodec2);
        }

        public final int hashCode() {
            int iHashCode = this.WakelockPlusApiCompanionExternalSyntheticLambda1.hashCode();
            int iHashCode2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0.hashCode();
            int iHashCode3 = this.ToggleMessage.hashCode();
            MediaMetadata mediaMetadata = this.ToggleMessageCompanion;
            int iHashCode4 = mediaMetadata == null ? 0 : mediaMetadata.hashCode();
            Object obj = this.WakelockPlusApiCompanion;
            int iHashCode5 = obj == null ? 0 : obj.hashCode();
            MediaItem.LiveConfiguration liveConfiguration = this.WakelockPlusApi;
            int iHashCode6 = liveConfiguration != null ? liveConfiguration.hashCode() : 0;
            long j = this.ArtificialStackFrames;
            int i = (int) (j ^ (j >>> 32));
            long j2 = this.ICustomTabsCallback;
            int i2 = (int) (j2 ^ (j2 >>> 32));
            long j3 = this.ColorUtilsCompanion;
            int i3 = (int) (j3 ^ (j3 >>> 32));
            boolean z = this.Messages_gKt;
            boolean z2 = this.IsEnabledMessage;
            long j4 = this.ColorUtils;
            int i4 = (int) (j4 ^ (j4 >>> 32));
            long j5 = this.IsEnabledMessageCompanion;
            int i5 = (int) (j5 ^ (j5 >>> 32));
            long j6 = this.WakelockPlusApiCodec;
            return ((((((((((((((((((((((((((((((iHashCode + 217) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + i) * 31) + i2) * 31) + i3) * 31) + (z ? 1 : 0)) * 31) + (z2 ? 1 : 0)) * 31) + i4) * 31) + i5) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31) + (this.FlutterError ? 1 : 0)) * 31) + this.WakelockPlusApiCompanioncodec2.hashCode();
        }
    }

    protected static final class PeriodData {
        public final AdPlaybackState ColorUtils;
        public final long ColorUtilsCompanion;
        public final Object IsEnabledMessage;
        public final boolean IsEnabledMessageCompanion;

        public static final class Builder {
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PeriodData)) {
                return false;
            }
            PeriodData periodData = (PeriodData) obj;
            return this.IsEnabledMessage.equals(periodData.IsEnabledMessage) && this.ColorUtilsCompanion == periodData.ColorUtilsCompanion && this.ColorUtils.equals(periodData.ColorUtils) && this.IsEnabledMessageCompanion == periodData.IsEnabledMessageCompanion;
        }

        public final int hashCode() {
            int iHashCode = this.IsEnabledMessage.hashCode();
            long j = this.ColorUtilsCompanion;
            return ((((((iHashCode + 217) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.ColorUtils.hashCode()) * 31) + (this.IsEnabledMessageCompanion ? 1 : 0);
        }
    }

    protected interface PositionSupplier {
        public static final PositionSupplier IsEnabledMessageCompanion = CC.IsEnabledMessageCompanion(0);

        long IsEnabledMessageCompanion();

        /* JADX INFO: renamed from: androidx.media3.common.SimpleBasePlayer$PositionSupplier$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static /* synthetic */ long ColorUtilsCompanion(long j) {
                return j;
            }

            public static PositionSupplier IsEnabledMessageCompanion(final long j) {
                return new PositionSupplier() { // from class: androidx.media3.common.SimpleBasePlayer$PositionSupplier$$ExternalSyntheticLambda1
                    @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
                    public final long IsEnabledMessageCompanion() {
                        return SimpleBasePlayer.PositionSupplier.CC.ColorUtilsCompanion(j);
                    }
                };
            }

            public static PositionSupplier FlutterError(final long j, final float f) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                return new PositionSupplier() { // from class: androidx.media3.common.SimpleBasePlayer$PositionSupplier$$ExternalSyntheticLambda0
                    @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
                    public final long IsEnabledMessageCompanion() {
                        return SimpleBasePlayer.PositionSupplier.CC.ColorUtilsCompanion(j, jElapsedRealtime, f);
                    }
                };
            }

            public static /* synthetic */ long ColorUtilsCompanion(long j, long j2, float f) {
                return j + ((long) ((SystemClock.elapsedRealtime() - j2) * f));
            }

            static {
                PositionSupplier positionSupplier = PositionSupplier.IsEnabledMessageCompanion;
            }
        }
    }

    static /* synthetic */ State FlutterError(List list, State state, int i, long j) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            arrayList.add(ColorUtilsCompanion((MediaItem) list.get(i2)));
        }
        return FlutterError(state, arrayList, i, j);
    }

    static /* synthetic */ State IsEnabledMessage(boolean z, State state, int i, long j) {
        return !z ? FlutterError(state, state.ICustomTabsServiceDefault, i, j) : state;
    }

    static MediaItemData ColorUtilsCompanion(MediaItem mediaItem) {
        byte b = 0;
        MediaItemData.Builder builder = new MediaItemData.Builder(new PlaceholderUid(b));
        builder.ColorUtils = mediaItem;
        builder.IsEnabledMessage = true;
        builder.FlutterError = true;
        return new MediaItemData(builder, b);
    }

    static /* synthetic */ void IsEnabledMessageCompanion(int i, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, Player.Listener listener) {
        listener.onPositionDiscontinuity(i);
        listener.onPositionDiscontinuity(positionInfo, positionInfo2, i);
    }

    static /* synthetic */ void IsEnabledMessage(State state, Player.Listener listener) {
        listener.onLoadingChanged(state._BOUNDARY);
        listener.onIsLoadingChanged(state._BOUNDARY);
    }

    static /* synthetic */ void ICustomTabsCallbackStub(State state, Player.Listener listener) {
        listener.onCues(state.ToggleMessageCompanion.ColorUtilsCompanion);
        listener.onCues(state.ToggleMessageCompanion);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25, types: [int] */
    /* JADX WARN: Type inference failed for: r9v37 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ void IsEnabledMessage(com.google.common.util.concurrent.ListenableFuture r24) {
        /*
            Method dump skipped, instruction units count: 1156
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.common.SimpleBasePlayer.IsEnabledMessage(com.google.common.util.concurrent.ListenableFuture):void");
    }

    private static Tracks ToggleMessage(State state) {
        if (state.ICustomTabsServiceDefault.isEmpty()) {
            return Tracks.FlutterError;
        }
        return state.ICustomTabsServiceDefault.get(state.ToggleMessage != -1 ? state.ToggleMessage : 0).WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    private static MediaMetadata WakelockPlusApiCompanionExternalSyntheticLambda0(State state) {
        if (!state.ICustomTabsServiceDefault.isEmpty()) {
            return state.ICustomTabsServiceDefault.get(state.ToggleMessage != -1 ? state.ToggleMessage : 0)._BOUNDARY;
        }
        return MediaMetadata.FlutterError;
    }

    private static long IsEnabledMessageCompanion(long j, State state) {
        if (j != com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET) {
            return j;
        }
        if (state.ICustomTabsServiceDefault.isEmpty()) {
            return 0L;
        }
        return Util.ColorUtils(state.ICustomTabsServiceDefault.get(state.ToggleMessage != -1 ? state.ToggleMessage : 0).ColorUtils);
    }

    private static long FlutterError(State state, Object obj, Timeline.Period period) {
        if (state.Messages_gKt != -1) {
            return state.ColorUtilsCompanion.IsEnabledMessageCompanion();
        }
        return IsEnabledMessageCompanion(state.WakelockPlusApi.IsEnabledMessageCompanion(), state) - Util.ColorUtils(state.IPostMessageService.ColorUtils(obj, period).IsEnabledMessage);
    }

    private static long ColorUtils(State state, Object obj, Timeline.Period period) {
        long jIsEnabledMessageCompanion;
        state.IPostMessageService.ColorUtils(obj, period);
        if (state.Messages_gKt == -1) {
            jIsEnabledMessageCompanion = period.FlutterError;
        } else {
            jIsEnabledMessageCompanion = period.IsEnabledMessageCompanion(state.Messages_gKt, state.WakelockPlusApiCompanion);
        }
        return Util.ColorUtils(jIsEnabledMessageCompanion);
    }

    private static Size FlutterError(SurfaceHolder surfaceHolder) {
        if (!surfaceHolder.getSurface().isValid()) {
            return Size.ColorUtilsCompanion;
        }
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        return new Size(surfaceFrame.width(), surfaceFrame.height());
    }

    private static int IsEnabledMessageCompanion(List<MediaItemData> list, Timeline timeline, int i, Timeline.Period period) {
        if (list.isEmpty()) {
            if (i >= timeline.IsEnabledMessage()) {
                return -1;
            }
            return i;
        }
        Object objColorUtils = MediaItemData.ColorUtils(list.get(i), 0);
        if (timeline.ColorUtils(objColorUtils) == -1) {
            return -1;
        }
        return timeline.ColorUtils(objColorUtils, period).Messages_gKt;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static androidx.media3.common.SimpleBasePlayer.State ColorUtils(androidx.media3.common.SimpleBasePlayer.State.Builder r15, androidx.media3.common.SimpleBasePlayer.State r16, long r17, java.util.List<androidx.media3.common.SimpleBasePlayer.MediaItemData> r19, int r20, long r21, boolean r23) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.common.SimpleBasePlayer.ColorUtils(androidx.media3.common.SimpleBasePlayer$State$Builder, androidx.media3.common.SimpleBasePlayer$State, long, java.util.List, int, long, boolean):androidx.media3.common.SimpleBasePlayer$State");
    }

    static final class PlaceholderUid {
        private PlaceholderUid() {
        }

        /* synthetic */ PlaceholderUid(byte b) {
            this();
        }
    }

    public static /* synthetic */ void ColorUtils(SimpleBasePlayer simpleBasePlayer, Runnable runnable) {
        if (simpleBasePlayer.IsEnabledMessage.IsEnabledMessageCompanion() == Looper.myLooper()) {
            runnable.run();
        } else {
            simpleBasePlayer.IsEnabledMessage.ColorUtils(runnable);
        }
    }

    static /* synthetic */ int IsEnabledMessageCompanion(Timeline timeline, int i, long j, Timeline.Window window, Timeline.Period period) {
        return timeline.ColorUtils(((Pair) Assertions.FlutterError(timeline.IsEnabledMessageCompanion(window, period, i, Util.ColorUtilsCompanion(j), 0L))).first);
    }

    private static int ColorUtils(State state, Timeline.Window window, Timeline.Period period) {
        int i = state.ToggleMessage != -1 ? state.ToggleMessage : 0;
        if (state.IPostMessageService.IsEnabledMessage() == 0) {
            return i;
        }
        Timeline timeline = state.IPostMessageService;
        return timeline.ColorUtils(((Pair) Assertions.FlutterError(timeline.IsEnabledMessageCompanion(window, period, i, Util.ColorUtilsCompanion(IsEnabledMessageCompanion(state.WakelockPlusApi.IsEnabledMessageCompanion(), state)), 0L))).first);
    }

    private static Player.PositionInfo ColorUtils(State state, boolean z, Timeline.Window window, Timeline.Period period) {
        MediaItem mediaItem;
        Object obj;
        int i;
        Object obj2;
        long jIsEnabledMessageCompanion;
        long jIsEnabledMessageCompanion2;
        int i2 = state.ToggleMessage != -1 ? state.ToggleMessage : 0;
        if (state.IPostMessageService.IsEnabledMessage() == 0) {
            obj2 = null;
            mediaItem = null;
            obj = null;
            i = -1;
        } else {
            int iColorUtils = ColorUtils(state, window, period);
            Object obj3 = state.IPostMessageService.IsEnabledMessage(iColorUtils, period, true).WakelockPlusApi;
            Object obj4 = state.IPostMessageService.IsEnabledMessageCompanion(i2, window, 0L).CoroutineDebuggingKt;
            mediaItem = window.ArtificialStackFrames;
            obj = obj3;
            i = iColorUtils;
            obj2 = obj4;
        }
        if (z) {
            long j = state.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (state.Messages_gKt == -1) {
                jIsEnabledMessageCompanion2 = j;
                jIsEnabledMessageCompanion = jIsEnabledMessageCompanion2;
            } else {
                jIsEnabledMessageCompanion2 = j;
                jIsEnabledMessageCompanion = IsEnabledMessageCompanion(state.WakelockPlusApi.IsEnabledMessageCompanion(), state);
            }
        } else {
            long jIsEnabledMessageCompanion3 = IsEnabledMessageCompanion(state.WakelockPlusApi.IsEnabledMessageCompanion(), state);
            jIsEnabledMessageCompanion = jIsEnabledMessageCompanion3;
            jIsEnabledMessageCompanion2 = state.Messages_gKt != -1 ? state.ColorUtilsCompanion.IsEnabledMessageCompanion() : jIsEnabledMessageCompanion3;
        }
        return new Player.PositionInfo(obj2, i2, mediaItem, obj, i, jIsEnabledMessageCompanion2, jIsEnabledMessageCompanion, state.Messages_gKt, state.WakelockPlusApiCompanion);
    }

    static State FlutterError(State state, List<MediaItemData> list, Timeline.Period period) {
        State.Builder builder = new State.Builder(state, (byte) 0);
        builder.FlutterError(list);
        Timeline timeline = builder.IPostMessageServiceStub;
        long jIsEnabledMessageCompanion = state.WakelockPlusApi.IsEnabledMessageCompanion();
        int i = state.ToggleMessage != -1 ? state.ToggleMessage : 0;
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(state.ICustomTabsServiceDefault, timeline, i, period);
        long j = iIsEnabledMessageCompanion == -1 ? com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET : jIsEnabledMessageCompanion;
        while (true) {
            i++;
            if (iIsEnabledMessageCompanion != -1 || i >= state.ICustomTabsServiceDefault.size()) {
                break;
            }
            iIsEnabledMessageCompanion = IsEnabledMessageCompanion(state.ICustomTabsServiceDefault, timeline, i, period);
        }
        if (state.ICustomTabsCallbackStubProxy != 1 && iIsEnabledMessageCompanion == -1) {
            builder._BOUNDARY = 4;
            builder.ArtificialStackFrames = false;
        }
        return ColorUtils(builder, state, jIsEnabledMessageCompanion, list, iIsEnabledMessageCompanion, j, true);
    }

    static State FlutterError(State state, List<MediaItemData> list, int i, long j) {
        State.Builder builder = new State.Builder(state, (byte) 0);
        builder.FlutterError(list);
        if (state.ICustomTabsCallbackStubProxy != 1) {
            if (!list.isEmpty() && (i == -1 || i < list.size())) {
                builder._BOUNDARY = 2;
            } else {
                builder._BOUNDARY = 4;
                builder.ArtificialStackFrames = false;
            }
        }
        return ColorUtils(builder, state, state.WakelockPlusApi.IsEnabledMessageCompanion(), list, i, j, false);
    }

    static /* synthetic */ State FlutterError(State state) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        builder.ICustomTabsCallback_Parcel = Size.ColorUtilsCompanion;
        return new State(builder, b);
    }

    static /* synthetic */ State IsEnabledMessage(State state) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        int iMax = Math.max(0, state.WakelockPlusApiCompanionExternalSyntheticLambda0 - 1);
        Assertions.ColorUtilsCompanion(iMax >= 0);
        builder.WakelockPlusApiCompanion = iMax;
        return new State(builder, b);
    }

    static /* synthetic */ State ColorUtils(State state) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        int iMax = Math.max(0, state.WakelockPlusApiCompanionExternalSyntheticLambda0 - 1);
        Assertions.ColorUtilsCompanion(iMax >= 0);
        builder.WakelockPlusApiCompanion = iMax;
        return new State(builder, b);
    }

    static /* synthetic */ State ColorUtilsCompanion(State state) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        int i = state.WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        Assertions.ColorUtilsCompanion(i >= 0);
        builder.WakelockPlusApiCompanion = i;
        return new State(builder, b);
    }

    static /* synthetic */ State IsEnabledMessageCompanion(State state) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        int i = state.WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        Assertions.ColorUtilsCompanion(i >= 0);
        builder.WakelockPlusApiCompanion = i;
        return new State(builder, b);
    }

    static /* synthetic */ State ToggleMessageCompanion(State state) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        builder.ICustomTabsCallback = null;
        builder._BOUNDARY = state.IPostMessageService.IsEnabledMessage() == 0 ? 4 : 2;
        return new State(builder, b);
    }

    static /* synthetic */ State ColorUtils(State state, AudioAttributes audioAttributes) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        builder.FlutterError = audioAttributes;
        return new State(builder, b);
    }

    static /* synthetic */ State IsEnabledMessageCompanion(State state, boolean z) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        builder.Messages_gKt = z;
        return new State(builder, b);
    }

    static /* synthetic */ State FlutterError(State state, boolean z) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        builder.Messages_gKt = z;
        return new State(builder, b);
    }

    static /* synthetic */ State IsEnabledMessage(State state, int i) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        Assertions.ColorUtilsCompanion(i >= 0);
        builder.WakelockPlusApiCompanion = i;
        return new State(builder, b);
    }

    static /* synthetic */ State ColorUtilsCompanion(State state, int i) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        Assertions.ColorUtilsCompanion(i >= 0);
        builder.WakelockPlusApiCompanion = i;
        return new State(builder, b);
    }

    static /* synthetic */ State IsEnabledMessage(State state, boolean z) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        builder.WakelockPlusApiCodec = z;
        builder.WakelockPlusApiCompanioncodec2 = 1;
        return new State(builder, b);
    }

    static /* synthetic */ State ColorUtilsCompanion(State state, PlaybackParameters playbackParameters) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        builder.WakelockPlusApiCompanionExternalSyntheticLambda1 = playbackParameters;
        return new State(builder, b);
    }

    static /* synthetic */ State IsEnabledMessageCompanion(State state, MediaMetadata mediaMetadata) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        builder._CREATION = mediaMetadata;
        return new State(builder, b);
    }

    static /* synthetic */ State IsEnabledMessageCompanion(State state, int i) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        builder.CoroutineDebuggingKt = i;
        return new State(builder, b);
    }

    static /* synthetic */ State ColorUtilsCompanion(State state, boolean z) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        builder.ICustomTabsCallbackDefault = z;
        return new State(builder, b);
    }

    static /* synthetic */ State FlutterError(State state, TrackSelectionParameters trackSelectionParameters) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        builder.ICustomTabsCallbackStub = trackSelectionParameters;
        return new State(builder, b);
    }

    static /* synthetic */ State WakelockPlusApiCompanion(State state) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        builder.ICustomTabsCallback_Parcel = Size.IsEnabledMessageCompanion;
        return new State(builder, b);
    }

    static /* synthetic */ State ColorUtilsCompanion(State state, SurfaceHolder surfaceHolder) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        builder.ICustomTabsCallback_Parcel = FlutterError(surfaceHolder);
        return new State(builder, b);
    }

    static /* synthetic */ State FlutterError(State state, SurfaceView surfaceView) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        builder.ICustomTabsCallback_Parcel = FlutterError(surfaceView.getHolder());
        return new State(builder, b);
    }

    static /* synthetic */ State FlutterError(State state, Size size) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        builder.ICustomTabsCallback_Parcel = size;
        return new State(builder, b);
    }

    static /* synthetic */ State IsEnabledMessage(State state, float f) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        Assertions.ColorUtilsCompanion(f >= 0.0f && f <= 1.0f);
        builder.ICustomTabsService = f;
        return new State(builder, b);
    }

    static /* synthetic */ State Messages_gKt(State state) {
        byte b = 0;
        State.Builder builder = new State.Builder(state, b);
        builder._BOUNDARY = 1;
        builder.ICustomTabsCallbackStubProxy = PositionSupplier.IsEnabledMessageCompanion;
        builder.ColorUtils = PositionSupplier.CC.IsEnabledMessageCompanion(IsEnabledMessageCompanion(state.WakelockPlusApi.IsEnabledMessageCompanion(), state));
        builder.IsEnabledMessageCompanion = state.ColorUtilsCompanion;
        builder.ArtificialStackFrames = false;
        return new State(builder, b);
    }
}
