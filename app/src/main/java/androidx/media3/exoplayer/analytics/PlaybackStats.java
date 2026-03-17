package androidx.media3.exoplayer.analytics;

import androidx.media3.common.Format;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class PlaybackStats {
    public static final PlaybackStats IsEnabledMessage = ColorUtilsCompanion(new PlaybackStats[0]);
    public final int ArtificialStackFrames;
    public final int ColorUtils;
    public final int ColorUtilsCompanion;
    public final List<EventTimeAndException> CoroutineDebuggingKt;
    public final int FlutterError;
    public final List<EventTimeAndPlaybackState> ICustomTabsCallback;
    public final int ICustomTabsCallbackDefault;
    public final long ICustomTabsCallbackStub;
    public final long ICustomTabsCallbackStubProxy;
    public final long ICustomTabsCallback_Parcel;
    public final long ICustomTabsService;
    public final long ICustomTabsServiceDefault;
    public final int ICustomTabsServiceStub;
    public final long ICustomTabsServiceStubProxy;
    public final long ICustomTabsService_Parcel;
    public final long IEngagementSignalsCallback;
    public final int IEngagementSignalsCallbackDefault;
    public final int IEngagementSignalsCallbackStub;
    public final long IEngagementSignalsCallbackStubProxy;
    public final long IEngagementSignalsCallback_Parcel;
    public final int IPostMessageService;
    public final int IPostMessageServiceDefault;
    public final int IPostMessageServiceStub;
    public final long IPostMessageServiceStubProxy;
    public final List<EventTimeAndFormat> IPostMessageService_Parcel;
    public final long ITrustedWebActivityCallback;
    public final long ITrustedWebActivityCallbackDefault;
    private final long[] ITrustedWebActivityCallbackStubProxy;
    public final List<EventTimeAndFormat> IsEnabledMessageCompanion;
    public final int Messages_gKt;
    public final List<EventTimeAndException> ToggleMessage;
    public final long ToggleMessageCompanion;
    public final int WakelockPlusApi;
    public final int WakelockPlusApiCodec;
    public final int WakelockPlusApiCompanion;
    public final int WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final int WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final long WakelockPlusApiCompanioncodec2;
    public final int _BOUNDARY;
    public final List<long[]> _CREATION;

    public static final class EventTimeAndPlaybackState {
        public final AnalyticsListener.EventTime IsEnabledMessage;
        public final int IsEnabledMessageCompanion;

        public EventTimeAndPlaybackState(AnalyticsListener.EventTime eventTime, int i) {
            this.IsEnabledMessage = eventTime;
            this.IsEnabledMessageCompanion = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            EventTimeAndPlaybackState eventTimeAndPlaybackState = (EventTimeAndPlaybackState) obj;
            if (this.IsEnabledMessageCompanion != eventTimeAndPlaybackState.IsEnabledMessageCompanion) {
                return false;
            }
            return this.IsEnabledMessage.equals(eventTimeAndPlaybackState.IsEnabledMessage);
        }

        public final int hashCode() {
            return (this.IsEnabledMessage.hashCode() * 31) + this.IsEnabledMessageCompanion;
        }
    }

    public static final class EventTimeAndFormat {
        public final AnalyticsListener.EventTime ColorUtilsCompanion;
        public final Format IsEnabledMessageCompanion;

        public EventTimeAndFormat(AnalyticsListener.EventTime eventTime, Format format) {
            this.ColorUtilsCompanion = eventTime;
            this.IsEnabledMessageCompanion = format;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            EventTimeAndFormat eventTimeAndFormat = (EventTimeAndFormat) obj;
            if (!this.ColorUtilsCompanion.equals(eventTimeAndFormat.ColorUtilsCompanion)) {
                return false;
            }
            Format format = this.IsEnabledMessageCompanion;
            Format format2 = eventTimeAndFormat.IsEnabledMessageCompanion;
            return format != null ? format.equals(format2) : format2 == null;
        }

        public final int hashCode() {
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            Format format = this.IsEnabledMessageCompanion;
            return (iHashCode * 31) + (format != null ? format.hashCode() : 0);
        }
    }

    public static final class EventTimeAndException {
        public final AnalyticsListener.EventTime ColorUtils;
        public final Exception IsEnabledMessage;

        public EventTimeAndException(AnalyticsListener.EventTime eventTime, Exception exc) {
            this.ColorUtils = eventTime;
            this.IsEnabledMessage = exc;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            EventTimeAndException eventTimeAndException = (EventTimeAndException) obj;
            if (this.ColorUtils.equals(eventTimeAndException.ColorUtils)) {
                return this.IsEnabledMessage.equals(eventTimeAndException.IsEnabledMessage);
            }
            return false;
        }

        public final int hashCode() {
            return (this.ColorUtils.hashCode() * 31) + this.IsEnabledMessage.hashCode();
        }
    }

    public static PlaybackStats ColorUtilsCompanion(PlaybackStats... playbackStatsArr) {
        PlaybackStats[] playbackStatsArr2 = playbackStatsArr;
        int i = 16;
        long[] jArr = new long[16];
        int length = playbackStatsArr2.length;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        long jMax = -9223372036854775807L;
        long jMin = -9223372036854775807L;
        long j11 = -9223372036854775807L;
        int i2 = -1;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        long j12 = -1;
        int i17 = 0;
        long j13 = -1;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        while (i3 < length) {
            PlaybackStats playbackStats = playbackStatsArr2[i3];
            i4 += playbackStats._BOUNDARY;
            int i21 = 0;
            while (i21 < i) {
                jArr[i21] = jArr[i21] + playbackStats.ITrustedWebActivityCallbackStubProxy[i21];
                i21++;
                i = 16;
            }
            if (jMin == C.TIME_UNSET) {
                jMin = playbackStats.ToggleMessageCompanion;
            } else {
                long j14 = playbackStats.ToggleMessageCompanion;
                if (j14 != C.TIME_UNSET) {
                    jMin = Math.min(jMin, j14);
                }
            }
            i5 += playbackStats.WakelockPlusApiCompanionExternalSyntheticLambda0;
            i6 += playbackStats.ColorUtils;
            i7 += playbackStats.WakelockPlusApi;
            i8 += playbackStats.FlutterError;
            if (j11 == C.TIME_UNSET) {
                j11 = playbackStats.IEngagementSignalsCallback_Parcel;
            } else {
                long j15 = playbackStats.IEngagementSignalsCallback_Parcel;
                if (j15 != C.TIME_UNSET) {
                    j11 += j15;
                }
            }
            i9 += playbackStats.IPostMessageServiceStub;
            i10 += playbackStats.IEngagementSignalsCallbackStub;
            i11 += playbackStats.IEngagementSignalsCallbackDefault;
            i12 += playbackStats.IPostMessageService;
            i13 += playbackStats.IPostMessageServiceDefault;
            if (jMax == C.TIME_UNSET) {
                jMax = playbackStats.WakelockPlusApiCompanioncodec2;
            } else {
                long j16 = playbackStats.WakelockPlusApiCompanioncodec2;
                if (j16 != C.TIME_UNSET) {
                    jMax = Math.max(jMax, j16);
                }
            }
            i14 += playbackStats.ColorUtilsCompanion;
            j += playbackStats.ITrustedWebActivityCallback;
            j2 += playbackStats.IPostMessageServiceStubProxy;
            j3 += playbackStats.IEngagementSignalsCallbackStubProxy;
            j4 += playbackStats.ITrustedWebActivityCallbackDefault;
            j5 += playbackStats.ICustomTabsServiceDefault;
            j6 += playbackStats.ICustomTabsCallback_Parcel;
            i15 += playbackStats.WakelockPlusApiCodec;
            i16 += playbackStats.ArtificialStackFrames;
            if (i2 == -1) {
                i2 = playbackStats.ICustomTabsServiceStub;
            } else {
                int i22 = playbackStats.ICustomTabsServiceStub;
                if (i22 != -1) {
                    i2 += i22;
                }
            }
            if (j12 == -1) {
                j12 = playbackStats.IEngagementSignalsCallback;
            } else {
                long j17 = playbackStats.IEngagementSignalsCallback;
                if (j17 != -1) {
                    j12 += j17;
                }
            }
            i17 += playbackStats.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (j13 == -1) {
                j13 = playbackStats.ICustomTabsService_Parcel;
            } else {
                long j18 = playbackStats.ICustomTabsService_Parcel;
                if (j18 != -1) {
                    j13 += j18;
                }
            }
            j7 += playbackStats.ICustomTabsCallbackStub;
            j8 += playbackStats.ICustomTabsService;
            j9 += playbackStats.ICustomTabsServiceStubProxy;
            j10 += playbackStats.ICustomTabsCallbackStubProxy;
            i18 += playbackStats.WakelockPlusApiCompanion;
            i19 += playbackStats.Messages_gKt;
            i20 += playbackStats.ICustomTabsCallbackDefault;
            i3++;
            playbackStatsArr2 = playbackStatsArr;
            i = 16;
        }
        return new PlaybackStats(i4, jArr, Collections.emptyList(), Collections.emptyList(), jMin, i5, i6, i7, i8, j11, i9, i10, i11, i12, i13, jMax, i14, Collections.emptyList(), Collections.emptyList(), j, j2, j3, j4, j5, j6, i15, i16, i2, j12, i17, j13, j7, j8, j9, j10, i18, i19, i20, Collections.emptyList(), Collections.emptyList());
    }

    PlaybackStats(int i, long[] jArr, List<EventTimeAndPlaybackState> list, List<long[]> list2, long j, int i2, int i3, int i4, int i5, long j2, int i6, int i7, int i8, int i9, int i10, long j3, int i11, List<EventTimeAndFormat> list3, List<EventTimeAndFormat> list4, long j4, long j5, long j6, long j7, long j8, long j9, int i12, int i13, int i14, long j10, int i15, long j11, long j12, long j13, long j14, long j15, int i16, int i17, int i18, List<EventTimeAndException> list5, List<EventTimeAndException> list6) {
        this._BOUNDARY = i;
        this.ITrustedWebActivityCallbackStubProxy = jArr;
        this.ICustomTabsCallback = Collections.unmodifiableList(list);
        this._CREATION = Collections.unmodifiableList(list2);
        this.ToggleMessageCompanion = j;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i2;
        this.ColorUtils = i3;
        this.WakelockPlusApi = i4;
        this.FlutterError = i5;
        this.IEngagementSignalsCallback_Parcel = j2;
        this.IPostMessageServiceStub = i6;
        this.IEngagementSignalsCallbackStub = i7;
        this.IEngagementSignalsCallbackDefault = i8;
        this.IPostMessageService = i9;
        this.IPostMessageServiceDefault = i10;
        this.WakelockPlusApiCompanioncodec2 = j3;
        this.ColorUtilsCompanion = i11;
        this.IPostMessageService_Parcel = Collections.unmodifiableList(list3);
        this.IsEnabledMessageCompanion = Collections.unmodifiableList(list4);
        this.ITrustedWebActivityCallback = j4;
        this.IPostMessageServiceStubProxy = j5;
        this.IEngagementSignalsCallbackStubProxy = j6;
        this.ITrustedWebActivityCallbackDefault = j7;
        this.ICustomTabsServiceDefault = j8;
        this.ICustomTabsCallback_Parcel = j9;
        this.WakelockPlusApiCodec = i12;
        this.ArtificialStackFrames = i13;
        this.ICustomTabsServiceStub = i14;
        this.IEngagementSignalsCallback = j10;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i15;
        this.ICustomTabsService_Parcel = j11;
        this.ICustomTabsCallbackStub = j12;
        this.ICustomTabsService = j13;
        this.ICustomTabsServiceStubProxy = j14;
        this.ICustomTabsCallbackStubProxy = j15;
        this.WakelockPlusApiCompanion = i16;
        this.Messages_gKt = i17;
        this.ICustomTabsCallbackDefault = i18;
        this.ToggleMessage = Collections.unmodifiableList(list5);
        this.CoroutineDebuggingKt = Collections.unmodifiableList(list6);
    }
}
