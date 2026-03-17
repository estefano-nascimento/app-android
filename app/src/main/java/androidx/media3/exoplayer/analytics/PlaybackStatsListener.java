package androidx.media3.exoplayer.analytics;

import android.util.Pair;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.analytics.PlaybackSessionManager;
import androidx.media3.exoplayer.analytics.PlaybackStats;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class PlaybackStatsListener implements AnalyticsListener, PlaybackSessionManager.Listener {
    private final Map<String, AnalyticsListener.EventTime> ArtificialStackFrames;
    private long ColorUtils;
    private Format ColorUtilsCompanion;
    private long FlutterError;
    private Format ICustomTabsCallbackDefault;
    private final Callback IsEnabledMessage;
    private long IsEnabledMessageCompanion;
    private final boolean Messages_gKt;
    private int ToggleMessage;
    private String ToggleMessageCompanion;
    private PlaybackStats WakelockPlusApi;
    private final Map<String, PlaybackStatsTracker> WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;
    private final Timeline.Period WakelockPlusApiCompanionExternalSyntheticLambda0;
    private Exception WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final PlaybackSessionManager WakelockPlusApiCompanioncodec2;
    private VideoSize _BOUNDARY;

    public interface Callback {
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    public final void WakelockPlusApiCompanion(AnalyticsListener.EventTime eventTime, String str) {
        this.WakelockPlusApiCodec.put(str, new PlaybackStatsTracker(this.Messages_gKt, eventTime));
        this.ArtificialStackFrames.put(str, eventTime);
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    public final void IsEnabledMessage(AnalyticsListener.EventTime eventTime, String str) {
        ((PlaybackStatsTracker) Assertions.FlutterError(this.WakelockPlusApiCodec.get(str))).ICustomTabsCallback_Parcel = true;
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    public final void IsEnabledMessageCompanion(String str) {
        PlaybackStatsTracker playbackStatsTracker = (PlaybackStatsTracker) Assertions.FlutterError(this.WakelockPlusApiCodec.get(str));
        playbackStatsTracker.ICustomTabsServiceDefault = true;
        playbackStatsTracker.ICustomTabsCallbackStub = false;
    }

    @Override // androidx.media3.exoplayer.analytics.PlaybackSessionManager.Listener
    public final void IsEnabledMessage(AnalyticsListener.EventTime eventTime, String str, boolean z) {
        long j;
        int i;
        long j2;
        int i2;
        PlaybackStatsTracker playbackStatsTracker = (PlaybackStatsTracker) Assertions.FlutterError(this.WakelockPlusApiCodec.remove(str));
        boolean zEquals = str.equals(this.ToggleMessageCompanion);
        long j3 = C.TIME_UNSET;
        long j4 = zEquals ? this.FlutterError : -9223372036854775807L;
        int i3 = 11;
        if (playbackStatsTracker.Messages_gKt != 11 && !z) {
            i3 = 15;
        }
        playbackStatsTracker.IsEnabledMessageCompanion(eventTime.ToggleMessageCompanion, j4);
        playbackStatsTracker.IsEnabledMessage(eventTime.ToggleMessageCompanion);
        playbackStatsTracker.ColorUtils(eventTime.ToggleMessageCompanion);
        playbackStatsTracker.ColorUtils(i3, eventTime);
        long[] jArr = playbackStatsTracker.IPostMessageServiceDefault;
        List<long[]> list = playbackStatsTracker.ICustomTabsServiceStubProxy;
        int i4 = (playbackStatsTracker.ICustomTabsService || !playbackStatsTracker.WakelockPlusApiCompanioncodec2) ? 1 : 0;
        if (i4 == 0) {
            j3 = jArr[2];
        }
        long j5 = j3;
        int i5 = jArr[1] > 0 ? 1 : 0;
        List<PlaybackStats.EventTimeAndFormat> list2 = playbackStatsTracker.ITrustedWebActivityCallbackStub;
        List<PlaybackStats.EventTimeAndFormat> list3 = playbackStatsTracker.ColorUtilsCompanion;
        List<PlaybackStats.EventTimeAndPlaybackState> list4 = playbackStatsTracker.IPostMessageService;
        long j6 = playbackStatsTracker.ArtificialStackFrames;
        boolean z2 = playbackStatsTracker.ICustomTabsCallback_Parcel;
        boolean z3 = playbackStatsTracker.WakelockPlusApiCompanioncodec2;
        boolean z4 = playbackStatsTracker.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i6 = playbackStatsTracker.IEngagementSignalsCallback_Parcel;
        int i7 = playbackStatsTracker.IEngagementSignalsCallbackDefault;
        int i8 = playbackStatsTracker.IEngagementSignalsCallbackStubProxy;
        int i9 = playbackStatsTracker.IEngagementSignalsCallbackStub;
        long j7 = playbackStatsTracker.IEngagementSignalsCallback;
        boolean z5 = playbackStatsTracker.CoroutineDebuggingKt;
        long j8 = playbackStatsTracker.ITrustedWebActivityCallback;
        long j9 = playbackStatsTracker.IPostMessageServiceStubProxy;
        long j10 = playbackStatsTracker.IPostMessageServiceStub;
        long j11 = playbackStatsTracker.ITrustedWebActivityCallbackDefault;
        long j12 = playbackStatsTracker.FlutterError;
        long j13 = playbackStatsTracker.IsEnabledMessageCompanion;
        int i10 = playbackStatsTracker._CREATION;
        int i11 = i10 == -1 ? 0 : 1;
        long j14 = playbackStatsTracker.ICustomTabsCallbackDefault;
        if (j14 == -1) {
            j = j14;
            i = 0;
        } else {
            j = j14;
            i = 1;
        }
        long j15 = playbackStatsTracker.ICustomTabsCallback;
        if (j15 == -1) {
            j2 = j15;
            i2 = 0;
        } else {
            j2 = j15;
            i2 = 1;
        }
        long j16 = playbackStatsTracker.ToggleMessageCompanion;
        long j17 = playbackStatsTracker.IsEnabledMessage;
        long j18 = playbackStatsTracker.ToggleMessage;
        long j19 = playbackStatsTracker.ColorUtils;
        int i12 = playbackStatsTracker.WakelockPlusApiCodec;
        int i13 = i12 > 0 ? 1 : 0;
        int i14 = playbackStatsTracker.ICustomTabsService_Parcel;
        List<PlaybackStats.EventTimeAndException> list5 = playbackStatsTracker.WakelockPlusApiCompanionExternalSyntheticLambda0;
        List<PlaybackStats.EventTimeAndException> list6 = playbackStatsTracker.ICustomTabsServiceStub;
        this.WakelockPlusApi = PlaybackStats.ColorUtilsCompanion(this.WakelockPlusApi, new PlaybackStats(1, jArr, list4, list, j6, z2 ? 1 : 0, !z3 ? 1 : 0, z4 ? 1 : 0, i5, j5, i4 ^ 1, i6, i7, i8, i9, j7, z5 ? 1 : 0, list2, list3, j8, j9, j10, j11, j12, j13, i11, i, i10, j, i2, j2, j16, j17, j18, j19, i13, i12, i14, list5, list6));
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        if (this.ToggleMessageCompanion == null) {
            this.ToggleMessageCompanion = this.WakelockPlusApiCompanioncodec2.ColorUtils();
            this.FlutterError = positionInfo.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        this.WakelockPlusApiCompanion = i;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        if (mediaLoadData.WakelockPlusApi == 2 || mediaLoadData.WakelockPlusApi == 0) {
            this.ICustomTabsCallbackDefault = mediaLoadData.ColorUtilsCompanion;
        } else if (mediaLoadData.WakelockPlusApi == 1) {
            this.ColorUtilsCompanion = mediaLoadData.ColorUtilsCompanion;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15, types: [int] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r3v9, types: [androidx.media3.exoplayer.analytics.PlaybackStatsListener$PlaybackStatsTracker] */
    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void FlutterError(Player player, AnalyticsListener.Events events) {
        Iterator<String> it;
        boolean z;
        long j;
        ?? r1;
        Format format;
        AnalyticsListener.Events events2 = events;
        if (events2.ColorUtilsCompanion.IsEnabledMessage.size() == 0) {
            return;
        }
        for (int i = 0; i < events2.ColorUtilsCompanion.IsEnabledMessage.size(); i++) {
            FlagSet flagSet = events2.ColorUtilsCompanion;
            Assertions.ColorUtilsCompanion(i, flagSet.IsEnabledMessage.size());
            int iKeyAt = flagSet.IsEnabledMessage.keyAt(i);
            AnalyticsListener.EventTime eventTime = (AnalyticsListener.EventTime) Assertions.FlutterError(events2.ColorUtils.get(iKeyAt));
            if (iKeyAt == 0) {
                this.WakelockPlusApiCompanioncodec2.ColorUtils(eventTime);
            } else if (iKeyAt == 11) {
                this.WakelockPlusApiCompanioncodec2.IsEnabledMessage(eventTime, this.WakelockPlusApiCompanion);
            } else {
                this.WakelockPlusApiCompanioncodec2.IsEnabledMessage(eventTime);
            }
        }
        Iterator<String> it2 = this.WakelockPlusApiCodec.keySet().iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            AnalyticsListener.EventTime eventTime2 = null;
            boolean zFlutterError = false;
            for (int i2 = 0; i2 < events2.ColorUtilsCompanion.IsEnabledMessage.size(); i2++) {
                FlagSet flagSet2 = events2.ColorUtilsCompanion;
                Assertions.ColorUtilsCompanion(i2, flagSet2.IsEnabledMessage.size());
                AnalyticsListener.EventTime eventTime3 = (AnalyticsListener.EventTime) Assertions.FlutterError(events2.ColorUtils.get(flagSet2.IsEnabledMessage.keyAt(i2)));
                boolean zFlutterError2 = this.WakelockPlusApiCompanioncodec2.FlutterError(eventTime3, next);
                if (eventTime2 == null || ((zFlutterError2 && !zFlutterError) || (zFlutterError2 == zFlutterError && eventTime3.ToggleMessageCompanion > eventTime2.ToggleMessageCompanion))) {
                    eventTime2 = eventTime3;
                    zFlutterError = zFlutterError2;
                }
            }
            Assertions.FlutterError(eventTime2);
            if (zFlutterError || eventTime2.WakelockPlusApiCompanion == null || eventTime2.WakelockPlusApiCompanion.IsEnabledMessageCompanion == -1) {
                it = it2;
            } else {
                long jColorUtils = eventTime2.Messages_gKt.ColorUtils(eventTime2.WakelockPlusApiCompanion.IsEnabledMessage, this.WakelockPlusApiCompanionExternalSyntheticLambda0).ColorUtils(eventTime2.WakelockPlusApiCompanion.IsEnabledMessageCompanion);
                if (jColorUtils == Long.MIN_VALUE) {
                    jColorUtils = this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError;
                }
                it = it2;
                AnalyticsListener.EventTime eventTime4 = new AnalyticsListener.EventTime(eventTime2.ToggleMessageCompanion, eventTime2.Messages_gKt, eventTime2.ToggleMessage, new MediaSource.MediaPeriodId(eventTime2.WakelockPlusApiCompanion.IsEnabledMessage, eventTime2.WakelockPlusApiCompanion.ColorUtilsCompanion, eventTime2.WakelockPlusApiCompanion.IsEnabledMessageCompanion), Util.ColorUtils(jColorUtils + this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage), eventTime2.Messages_gKt, eventTime2.ColorUtilsCompanion, eventTime2.ColorUtils, eventTime2.IsEnabledMessage, eventTime2.WakelockPlusApi);
                next = next;
                zFlutterError = this.WakelockPlusApiCompanioncodec2.FlutterError(eventTime4, next);
                eventTime2 = eventTime4;
            }
            Pair pairCreate = Pair.create(eventTime2, Boolean.valueOf(zFlutterError));
            PlaybackStatsTracker playbackStatsTracker = this.WakelockPlusApiCodec.get(next);
            boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(events2, next, 11);
            boolean zIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(events2, next, 1018);
            boolean zIsEnabledMessageCompanion3 = IsEnabledMessageCompanion(events2, next, 1011);
            boolean zIsEnabledMessageCompanion4 = IsEnabledMessageCompanion(events2, next, 1000);
            boolean zIsEnabledMessageCompanion5 = IsEnabledMessageCompanion(events2, next, 10);
            boolean z2 = IsEnabledMessageCompanion(events2, next, 1003) || IsEnabledMessageCompanion(events2, next, 1024);
            boolean zIsEnabledMessageCompanion6 = IsEnabledMessageCompanion(events2, next, 1006);
            boolean zIsEnabledMessageCompanion7 = IsEnabledMessageCompanion(events2, next, 1004);
            boolean zIsEnabledMessageCompanion8 = IsEnabledMessageCompanion(events2, next, 25);
            AnalyticsListener.EventTime eventTime5 = (AnalyticsListener.EventTime) pairCreate.first;
            boolean zBooleanValue = ((Boolean) pairCreate.second).booleanValue();
            if (next.equals(this.ToggleMessageCompanion)) {
                z = zBooleanValue;
                j = this.FlutterError;
            } else {
                z = zBooleanValue;
                j = -9223372036854775807L;
            }
            int i3 = zIsEnabledMessageCompanion2 ? this.ToggleMessage : 0;
            PlaybackException playbackExceptionICustomTabsCallbackStubProxy = zIsEnabledMessageCompanion5 ? player.ICustomTabsCallbackStubProxy() : null;
            Exception exc = z2 ? this.WakelockPlusApiCompanionExternalSyntheticLambda1 : null;
            long j2 = zIsEnabledMessageCompanion6 ? this.ColorUtils : 0L;
            long j3 = zIsEnabledMessageCompanion6 ? this.IsEnabledMessageCompanion : 0L;
            Format format2 = zIsEnabledMessageCompanion7 ? this.ICustomTabsCallbackDefault : null;
            Format format3 = zIsEnabledMessageCompanion7 ? this.ColorUtilsCompanion : null;
            VideoSize videoSize = zIsEnabledMessageCompanion8 ? this._BOUNDARY : null;
            if (j != C.TIME_UNSET) {
                playbackStatsTracker.IsEnabledMessageCompanion(eventTime5.ToggleMessageCompanion, j);
                r1 = 1;
                playbackStatsTracker.ICustomTabsCallbackStub = true;
            } else {
                r1 = 1;
            }
            ?? r14 = 2;
            r14 = 2;
            r14 = 2;
            r14 = 2;
            if (player.ICustomTabsCallback_Parcel() != 2) {
                playbackStatsTracker.ICustomTabsCallbackStub = false;
            }
            int iICustomTabsCallback_Parcel = player.ICustomTabsCallback_Parcel();
            if (iICustomTabsCallback_Parcel == r1 || iICustomTabsCallback_Parcel == 4 || zIsEnabledMessageCompanion) {
                playbackStatsTracker.ICustomTabsServiceDefault = false;
            }
            if (playbackExceptionICustomTabsCallbackStubProxy != null) {
                playbackStatsTracker._BOUNDARY = r1;
                playbackStatsTracker.WakelockPlusApiCodec += r1;
                if (playbackStatsTracker.ICustomTabsCallbackStubProxy) {
                    playbackStatsTracker.WakelockPlusApiCompanionExternalSyntheticLambda0.add(new PlaybackStats.EventTimeAndException(eventTime5, playbackExceptionICustomTabsCallbackStubProxy));
                }
            } else if (player.ICustomTabsCallbackStubProxy() == null) {
                playbackStatsTracker._BOUNDARY = false;
            }
            if (playbackStatsTracker.ICustomTabsCallback_Parcel && !playbackStatsTracker.ICustomTabsServiceDefault) {
                Tracks tracksICustomTabsCallback = player.ICustomTabsCallback();
                if (tracksICustomTabsCallback.IsEnabledMessageCompanion(2)) {
                    format = null;
                } else {
                    format = null;
                    playbackStatsTracker.ColorUtilsCompanion(eventTime5, null);
                }
                if (!tracksICustomTabsCallback.IsEnabledMessageCompanion(1)) {
                    playbackStatsTracker.ColorUtils(eventTime5, format);
                }
            }
            if (format2 != null) {
                playbackStatsTracker.ColorUtilsCompanion(eventTime5, format2);
            }
            if (format3 != null) {
                playbackStatsTracker.ColorUtils(eventTime5, format3);
            }
            Format format4 = playbackStatsTracker.WakelockPlusApi;
            if (format4 != null && format4.INotificationSideChannel == -1 && videoSize != null) {
                Format.Builder builder = new Format.Builder(playbackStatsTracker.WakelockPlusApi, (byte) 0);
                builder.IPostMessageServiceStub = videoSize.IsEnabledMessage;
                builder.WakelockPlusApiCompanionExternalSyntheticLambda1 = videoSize.ColorUtils;
                playbackStatsTracker.ColorUtilsCompanion(eventTime5, new Format(builder, (byte) 0));
            }
            if (zIsEnabledMessageCompanion4) {
                playbackStatsTracker.IPostMessageService_Parcel = true;
            }
            if (zIsEnabledMessageCompanion3) {
                playbackStatsTracker.ColorUtils++;
            }
            playbackStatsTracker.ToggleMessage += (long) i3;
            playbackStatsTracker.ToggleMessageCompanion += j2;
            playbackStatsTracker.IsEnabledMessage += j3;
            if (exc != null) {
                playbackStatsTracker.ICustomTabsService_Parcel++;
                if (playbackStatsTracker.ICustomTabsCallbackStubProxy) {
                    playbackStatsTracker.ICustomTabsServiceStub.add(new PlaybackStats.EventTimeAndException(eventTime5, exc));
                }
            }
            int iICustomTabsCallback_Parcel2 = player.ICustomTabsCallback_Parcel();
            if (playbackStatsTracker.ICustomTabsCallbackStub && playbackStatsTracker.ICustomTabsCallback_Parcel) {
                r14 = 5;
            } else if (playbackStatsTracker._BOUNDARY) {
                r14 = 13;
            } else if (!playbackStatsTracker.ICustomTabsCallback_Parcel) {
                r14 = playbackStatsTracker.IPostMessageService_Parcel;
            } else if (playbackStatsTracker.ICustomTabsServiceDefault) {
                r14 = 14;
            } else if (iICustomTabsCallback_Parcel2 == 4) {
                r14 = 11;
            } else if (iICustomTabsCallback_Parcel2 == 2) {
                int i4 = playbackStatsTracker.Messages_gKt;
                if (i4 != 0 && i4 != 1 && i4 != 2 && i4 != 14) {
                    if (player.ICustomTabsService()) {
                        r14 = player.ICustomTabsServiceDefault() != 0 ? '\n' : (char) 6;
                    } else {
                        r14 = 7;
                    }
                }
            } else if (iICustomTabsCallback_Parcel2 != 3) {
                r14 = (iICustomTabsCallback_Parcel2 != 1 || playbackStatsTracker.Messages_gKt == 0) ? playbackStatsTracker.Messages_gKt : 12;
            } else if (player.ICustomTabsService()) {
                r14 = player.ICustomTabsServiceDefault() != 0 ? 9 : 3;
            } else {
                r14 = 4;
            }
            float f = player.ICustomTabsCallbackStub().FlutterError;
            if (playbackStatsTracker.Messages_gKt != r14 || playbackStatsTracker.WakelockPlusApiCompanion != f) {
                playbackStatsTracker.IsEnabledMessageCompanion(eventTime5.ToggleMessageCompanion, z ? eventTime5.IsEnabledMessageCompanion : -9223372036854775807L);
                playbackStatsTracker.IsEnabledMessage(eventTime5.ToggleMessageCompanion);
                playbackStatsTracker.ColorUtils(eventTime5.ToggleMessageCompanion);
            }
            playbackStatsTracker.WakelockPlusApiCompanion = f;
            if (playbackStatsTracker.Messages_gKt != r14) {
                playbackStatsTracker.ColorUtils((int) r14, eventTime5);
            }
            events2 = events;
            it2 = it;
        }
        this.ICustomTabsCallbackDefault = null;
        this.ColorUtilsCompanion = null;
        this.ToggleMessageCompanion = null;
        if (events.ColorUtilsCompanion.IsEnabledMessage.get(com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener.EVENT_PLAYER_RELEASED)) {
            this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion((AnalyticsListener.EventTime) Assertions.FlutterError(events.ColorUtils.get(com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener.EVENT_PLAYER_RELEASED)));
        }
    }

    private boolean IsEnabledMessageCompanion(AnalyticsListener.Events events, String str, int i) {
        return events.ColorUtilsCompanion.IsEnabledMessage.get(i) && this.WakelockPlusApiCompanioncodec2.FlutterError((AnalyticsListener.EventTime) Assertions.FlutterError(events.ColorUtils.get(i)), str);
    }

    static final class PlaybackStatsTracker {
        long ArtificialStackFrames;
        long ColorUtils;
        final List<PlaybackStats.EventTimeAndFormat> ColorUtilsCompanion;
        final boolean CoroutineDebuggingKt;
        long FlutterError;
        long ICustomTabsCallback;
        long ICustomTabsCallbackDefault;
        boolean ICustomTabsCallbackStub;
        final boolean ICustomTabsCallbackStubProxy;
        boolean ICustomTabsCallback_Parcel;
        boolean ICustomTabsService;
        boolean ICustomTabsServiceDefault;
        final List<PlaybackStats.EventTimeAndException> ICustomTabsServiceStub;
        final List<long[]> ICustomTabsServiceStubProxy;
        int ICustomTabsService_Parcel;
        long IEngagementSignalsCallback;
        int IEngagementSignalsCallbackDefault;
        int IEngagementSignalsCallbackStub;
        int IEngagementSignalsCallbackStubProxy;
        int IEngagementSignalsCallback_Parcel;
        final List<PlaybackStats.EventTimeAndPlaybackState> IPostMessageService;
        final long[] IPostMessageServiceDefault = new long[16];
        long IPostMessageServiceStub;
        long IPostMessageServiceStubProxy;
        boolean IPostMessageService_Parcel;
        long ITrustedWebActivityCallback;
        long ITrustedWebActivityCallbackDefault;
        final List<PlaybackStats.EventTimeAndFormat> ITrustedWebActivityCallbackStub;
        private long ITrustedWebActivityCallbackStubProxy;
        private Format ITrustedWebActivityCallback_Parcel;
        private long ITrustedWebActivityService;
        private long ITrustedWebActivityServiceDefault;
        private long ITrustedWebActivityServiceStub;
        long IsEnabledMessage;
        long IsEnabledMessageCompanion;
        int Messages_gKt;
        long ToggleMessage;
        long ToggleMessageCompanion;
        Format WakelockPlusApi;
        int WakelockPlusApiCodec;
        float WakelockPlusApiCompanion;
        final List<PlaybackStats.EventTimeAndException> WakelockPlusApiCompanionExternalSyntheticLambda0;
        boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
        boolean WakelockPlusApiCompanioncodec2;
        boolean _BOUNDARY;
        int _CREATION;

        private static boolean IsEnabledMessageCompanion(int i, int i2) {
            return ((i != 1 && i != 2 && i != 14) || i2 == 1 || i2 == 2 || i2 == 14 || i2 == 3 || i2 == 4 || i2 == 9 || i2 == 11) ? false : true;
        }

        public PlaybackStatsTracker(boolean z, AnalyticsListener.EventTime eventTime) {
            this.ICustomTabsCallbackStubProxy = z;
            this.IPostMessageService = z ? new ArrayList<>() : Collections.emptyList();
            this.ICustomTabsServiceStubProxy = z ? new ArrayList<>() : Collections.emptyList();
            this.ITrustedWebActivityCallbackStub = z ? new ArrayList<>() : Collections.emptyList();
            this.ColorUtilsCompanion = z ? new ArrayList<>() : Collections.emptyList();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = z ? new ArrayList<>() : Collections.emptyList();
            this.ICustomTabsServiceStub = z ? new ArrayList<>() : Collections.emptyList();
            boolean z2 = false;
            this.Messages_gKt = 0;
            this.ITrustedWebActivityCallbackStubProxy = eventTime.ToggleMessageCompanion;
            this.ArtificialStackFrames = C.TIME_UNSET;
            this.IEngagementSignalsCallback = C.TIME_UNSET;
            if (eventTime.WakelockPlusApiCompanion != null && eventTime.WakelockPlusApiCompanion.IsEnabledMessageCompanion != -1) {
                z2 = true;
            }
            this.CoroutineDebuggingKt = z2;
            this.ICustomTabsCallback = -1L;
            this.ICustomTabsCallbackDefault = -1L;
            this._CREATION = -1;
            this.WakelockPlusApiCompanion = 1.0f;
        }

        final void ColorUtils(int i, AnalyticsListener.EventTime eventTime) {
            Assertions.ColorUtilsCompanion(eventTime.ToggleMessageCompanion >= this.ITrustedWebActivityCallbackStubProxy);
            long j = eventTime.ToggleMessageCompanion;
            long j2 = this.ITrustedWebActivityCallbackStubProxy;
            long[] jArr = this.IPostMessageServiceDefault;
            int i2 = this.Messages_gKt;
            jArr[i2] = jArr[i2] + (j - j2);
            if (this.ArtificialStackFrames == C.TIME_UNSET) {
                this.ArtificialStackFrames = eventTime.ToggleMessageCompanion;
            }
            this.ICustomTabsService |= IsEnabledMessageCompanion(this.Messages_gKt, i);
            this.WakelockPlusApiCompanioncodec2 |= i == 3 || i == 4 || i == 9;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= i == 11;
            int i3 = this.Messages_gKt;
            if (i3 != 4 && i3 != 7 && (i == 4 || i == 7)) {
                this.IEngagementSignalsCallback_Parcel++;
            }
            if (i == 5) {
                this.IEngagementSignalsCallbackStubProxy++;
            }
            if (i3 != 6 && i3 != 7 && i3 != 10 && (i == 6 || i == 7 || i == 10)) {
                this.IEngagementSignalsCallbackStub++;
                this.ITrustedWebActivityService = eventTime.ToggleMessageCompanion;
            }
            int i4 = this.Messages_gKt;
            if ((i4 == 6 || i4 == 7 || i4 == 10) && i4 != 7 && i == 7) {
                this.IEngagementSignalsCallbackDefault++;
            }
            IsEnabledMessageCompanion(eventTime.ToggleMessageCompanion);
            this.Messages_gKt = i;
            this.ITrustedWebActivityCallbackStubProxy = eventTime.ToggleMessageCompanion;
            if (this.ICustomTabsCallbackStubProxy) {
                this.IPostMessageService.add(new PlaybackStats.EventTimeAndPlaybackState(eventTime, this.Messages_gKt));
            }
        }

        private void IsEnabledMessageCompanion(long j) {
            int i = this.Messages_gKt;
            if (i == 6 || i == 7 || i == 10) {
                long j2 = j - this.ITrustedWebActivityService;
                long j3 = this.IEngagementSignalsCallback;
                if (j3 == C.TIME_UNSET || j2 > j3) {
                    this.IEngagementSignalsCallback = j2;
                }
            }
        }

        final void IsEnabledMessageCompanion(long j, long j2) {
            if (this.ICustomTabsCallbackStubProxy) {
                if (this.Messages_gKt != 3) {
                    if (j2 == C.TIME_UNSET) {
                        return;
                    }
                    if (!this.ICustomTabsServiceStubProxy.isEmpty()) {
                        List<long[]> list = this.ICustomTabsServiceStubProxy;
                        long j3 = list.get(list.size() - 1)[1];
                        if (j3 != j2) {
                            this.ICustomTabsServiceStubProxy.add(new long[]{j, j3});
                        }
                    }
                }
                if (j2 != C.TIME_UNSET) {
                    this.ICustomTabsServiceStubProxy.add(new long[]{j, j2});
                } else {
                    if (this.ICustomTabsServiceStubProxy.isEmpty()) {
                        return;
                    }
                    this.ICustomTabsServiceStubProxy.add(ColorUtilsCompanion(j));
                }
            }
        }

        private long[] ColorUtilsCompanion(long j) {
            List<long[]> list = this.ICustomTabsServiceStubProxy;
            return new long[]{j, list.get(list.size() - 1)[1] + ((long) ((j - r0[0]) * this.WakelockPlusApiCompanion))};
        }

        final void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, Format format) {
            if (Util.IsEnabledMessageCompanion(this.WakelockPlusApi, format)) {
                return;
            }
            IsEnabledMessage(eventTime.ToggleMessageCompanion);
            if (format != null) {
                if (this._CREATION == -1 && format.INotificationSideChannel != -1) {
                    this._CREATION = format.INotificationSideChannel;
                }
                if (this.ICustomTabsCallbackDefault == -1 && format.IEngagementSignalsCallbackStubProxy != -1) {
                    this.ICustomTabsCallbackDefault = format.IEngagementSignalsCallbackStubProxy;
                }
            }
            this.WakelockPlusApi = format;
            if (this.ICustomTabsCallbackStubProxy) {
                this.ITrustedWebActivityCallbackStub.add(new PlaybackStats.EventTimeAndFormat(eventTime, format));
            }
        }

        final void ColorUtils(AnalyticsListener.EventTime eventTime, Format format) {
            if (Util.IsEnabledMessageCompanion(this.ITrustedWebActivityCallback_Parcel, format)) {
                return;
            }
            ColorUtils(eventTime.ToggleMessageCompanion);
            if (format != null && this.ICustomTabsCallback == -1 && format.IEngagementSignalsCallbackStubProxy != -1) {
                this.ICustomTabsCallback = format.IEngagementSignalsCallbackStubProxy;
            }
            this.ITrustedWebActivityCallback_Parcel = format;
            if (this.ICustomTabsCallbackStubProxy) {
                this.ColorUtilsCompanion.add(new PlaybackStats.EventTimeAndFormat(eventTime, format));
            }
        }

        final void IsEnabledMessage(long j) {
            Format format;
            if (this.Messages_gKt == 3 && (format = this.WakelockPlusApi) != null) {
                long j2 = (long) ((j - this.ITrustedWebActivityServiceStub) * this.WakelockPlusApiCompanion);
                if (format.INotificationSideChannel != -1) {
                    this.ITrustedWebActivityCallback += j2;
                    this.IPostMessageServiceStubProxy += ((long) this.WakelockPlusApi.INotificationSideChannel) * j2;
                }
                if (this.WakelockPlusApi.IEngagementSignalsCallbackStubProxy != -1) {
                    this.IPostMessageServiceStub += j2;
                    this.ITrustedWebActivityCallbackDefault += j2 * ((long) this.WakelockPlusApi.IEngagementSignalsCallbackStubProxy);
                }
            }
            this.ITrustedWebActivityServiceStub = j;
        }

        final void ColorUtils(long j) {
            Format format;
            if (this.Messages_gKt == 3 && (format = this.ITrustedWebActivityCallback_Parcel) != null && format.IEngagementSignalsCallbackStubProxy != -1) {
                long j2 = (long) ((j - this.ITrustedWebActivityServiceDefault) * this.WakelockPlusApiCompanion);
                this.FlutterError += j2;
                this.IsEnabledMessageCompanion += j2 * ((long) this.ITrustedWebActivityCallback_Parcel.IEngagementSignalsCallbackStubProxy);
            }
            this.ITrustedWebActivityServiceDefault = j;
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, float f) {
        AnalyticsListener.CC.MediaBrowserCompatCustomActionResultReceiver();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtils(AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
        this._BOUNDARY = videoSize;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IEngagementSignalsCallback() {
        AnalyticsListener.CC.MediaBrowserCompatItemCallback();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, Format format) {
        AnalyticsListener.CC.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsServiceStubProxy() {
        AnalyticsListener.CC.MediaBrowserCompatCustomActionCallback();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ToggleMessage(AnalyticsListener.EventTime eventTime) {
        AnalyticsListener.CC.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        AnalyticsListener.CC.AudioAttributesImplBaseParcelizer();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils(AnalyticsListener.EventTime eventTime, String str) {
        AnalyticsListener.CC.MediaBrowserCompatConnectionCallback();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, String str) {
        AnalyticsListener.CC.MediaBrowserCompatApi21Impl();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IEngagementSignalsCallbackDefault() {
        AnalyticsListener.CC.MediaBrowserCompat();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsServiceStub() {
        AnalyticsListener.CC.MediaBrowserCompatCallbackHandler();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        AnalyticsListener.CC.AudioAttributesImplApi21Parcelizer();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils(AnalyticsListener.EventTime eventTime, Tracks tracks) {
        AnalyticsListener.CC.IconCompatParcelizer();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsService() {
        AnalyticsListener.CC.write();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void WakelockPlusApi(AnalyticsListener.EventTime eventTime, int i) {
        AnalyticsListener.CC.AudioAttributesCompatParcelizer();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, int i, int i2) {
        AnalyticsListener.CC.AudioAttributesImplApi26Parcelizer();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessage(AnalyticsListener.EventTime eventTime, boolean z) {
        AnalyticsListener.CC.read();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, boolean z) {
        AnalyticsListener.CC.RemoteActionCompatParcelizer();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsCallbackStubProxy() {
        AnalyticsListener.CC.INotificationSideChannel_Parcel();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsServiceDefault() {
        AnalyticsListener.CC.INotificationSideChannelStubProxy();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsCallback_Parcel() {
        AnalyticsListener.CC.INotificationSideChannelStub();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ToggleMessage(AnalyticsListener.EventTime eventTime, int i) {
        AnalyticsListener.CC.INotificationSideChannelDefault();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, Object obj) {
        AnalyticsListener.CC.ITrustedWebActivityServiceStubProxy();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsCallbackStub() {
        AnalyticsListener.CC.INotificationSideChannel();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsCallbackDefault() {
        AnalyticsListener.CC.ITrustedWebActivityServiceStub();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void _BOUNDARY() {
        AnalyticsListener.CC.ITrustedWebActivityService_Parcel();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ICustomTabsCallback() {
        AnalyticsListener.CC.ITrustedWebActivityService();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void _CREATION() {
        AnalyticsListener.CC.ITrustedWebActivityCallback_Parcel();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        AnalyticsListener.CC.ITrustedWebActivityCallbackStubProxy();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void Messages_gKt(AnalyticsListener.EventTime eventTime, int i) {
        AnalyticsListener.CC.ITrustedWebActivityServiceDefault();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils(AnalyticsListener.EventTime eventTime, int i) {
        AnalyticsListener.CC.ITrustedWebActivityCallbackStub();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
        AnalyticsListener.CC.ITrustedWebActivityCallback();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        AnalyticsListener.CC.IPostMessageServiceStubProxy();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, Metadata metadata) {
        AnalyticsListener.CC.IPostMessageService_Parcel();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void CoroutineDebuggingKt() {
        AnalyticsListener.CC.IPostMessageServiceStub();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, int i) {
        AnalyticsListener.CC.ITrustedWebActivityCallbackDefault();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ArtificialStackFrames() {
        AnalyticsListener.CC.IPostMessageService();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        AnalyticsListener.CC.IEngagementSignalsCallbackStub();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void WakelockPlusApiCompanioncodec2() {
        AnalyticsListener.CC.IPostMessageServiceDefault();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData, IOException iOException) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = iOException;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void WakelockPlusApiCodec() {
        AnalyticsListener.CC.IEngagementSignalsCallbackStubProxy();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        AnalyticsListener.CC.IEngagementSignalsCallback_Parcel();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, boolean z) {
        AnalyticsListener.CC.IEngagementSignalsCallback();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, boolean z) {
        AnalyticsListener.CC.ICustomTabsServiceStubProxy();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, int i) {
        this.ToggleMessage = i;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void WakelockPlusApiCompanion(AnalyticsListener.EventTime eventTime) {
        AnalyticsListener.CC.ICustomTabsService_Parcel();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void FlutterError(AnalyticsListener.EventTime eventTime, Exception exc) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = exc;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, int i) {
        AnalyticsListener.CC.ICustomTabsCallbackStubProxy();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ToggleMessage() {
        AnalyticsListener.CC.ICustomTabsCallbackStub();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime) {
        AnalyticsListener.CC.ICustomTabsService();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils(AnalyticsListener.EventTime eventTime) {
        AnalyticsListener.CC.ICustomTabsServiceDefault();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime) {
        AnalyticsListener.CC.ICustomTabsCallback();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void Messages_gKt() {
        AnalyticsListener.CC.CoroutineDebuggingKt();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ToggleMessageCompanion() {
        AnalyticsListener.CC._BOUNDARY();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void WakelockPlusApi() {
        AnalyticsListener.CC._CREATION();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void WakelockPlusApiCompanion() {
        AnalyticsListener.CC.ICustomTabsCallbackDefault();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final void ColorUtils(AnalyticsListener.EventTime eventTime, int i, long j) {
        this.ColorUtils = i;
        this.IsEnabledMessageCompanion = j;
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessage() {
        AnalyticsListener.CC.ArtificialStackFrames();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
        AnalyticsListener.CC.WakelockPlusApiCompanioncodec2();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        AnalyticsListener.CC.WakelockPlusApiCodec();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig) {
        AnalyticsListener.CC.WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError() {
        AnalyticsListener.CC.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessage(AnalyticsListener.EventTime eventTime, int i) {
        AnalyticsListener.CC.WakelockPlusApiCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtilsCompanion() {
        AnalyticsListener.CC.WakelockPlusApi();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, Format format) {
        AnalyticsListener.CC.ToggleMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime) {
        AnalyticsListener.CC.Messages_gKt();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessage(AnalyticsListener.EventTime eventTime) {
        AnalyticsListener.CC.ToggleMessage();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, String str) {
        AnalyticsListener.CC.ColorUtils();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessageCompanion(AnalyticsListener.EventTime eventTime, String str) {
        AnalyticsListener.CC.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils() {
        AnalyticsListener.CC.FlutterError();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void IsEnabledMessageCompanion() {
        AnalyticsListener.CC.IsEnabledMessage();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public final /* synthetic */ void ColorUtils(AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
        AnalyticsListener.CC.ColorUtilsCompanion();
    }
}
