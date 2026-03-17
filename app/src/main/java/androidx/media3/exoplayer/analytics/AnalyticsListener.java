package androidx.media3.exoplayer.analytics;

import android.util.SparseArray;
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
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import com.google.common.base.Objects;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public interface AnalyticsListener {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.analytics.AnalyticsListener$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void ArtificialStackFrames() {
        }

        public static void AudioAttributesCompatParcelizer() {
        }

        public static void AudioAttributesImplApi21Parcelizer() {
        }

        public static void AudioAttributesImplApi26Parcelizer() {
        }

        public static void AudioAttributesImplBaseParcelizer() {
        }

        public static void ColorUtils() {
        }

        public static void ColorUtilsCompanion() {
        }

        public static void CoroutineDebuggingKt() {
        }

        @Deprecated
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

        @Deprecated
        public static void IEngagementSignalsCallbackStub() {
        }

        public static void IEngagementSignalsCallbackStubProxy() {
        }

        public static void IEngagementSignalsCallback_Parcel() {
        }

        @Deprecated
        public static void INotificationSideChannel() {
        }

        public static void INotificationSideChannelDefault() {
        }

        public static void INotificationSideChannelStub() {
        }

        public static void INotificationSideChannelStubProxy() {
        }

        @Deprecated
        public static void INotificationSideChannel_Parcel() {
        }

        public static void IPostMessageService() {
        }

        public static void IPostMessageServiceDefault() {
        }

        public static void IPostMessageServiceStub() {
        }

        public static void IPostMessageServiceStubProxy() {
        }

        public static void IPostMessageService_Parcel() {
        }

        public static void ITrustedWebActivityCallback() {
        }

        public static void ITrustedWebActivityCallbackDefault() {
        }

        public static void ITrustedWebActivityCallbackStub() {
        }

        public static void ITrustedWebActivityCallbackStubProxy() {
        }

        public static void ITrustedWebActivityCallback_Parcel() {
        }

        public static void ITrustedWebActivityService() {
        }

        public static void ITrustedWebActivityServiceDefault() {
        }

        public static void ITrustedWebActivityServiceStub() {
        }

        public static void ITrustedWebActivityServiceStubProxy() {
        }

        @Deprecated
        public static void ITrustedWebActivityService_Parcel() {
        }

        public static void IconCompatParcelizer() {
        }

        public static void IsEnabledMessage() {
        }

        public static void IsEnabledMessageCompanion() {
        }

        @Deprecated
        public static void MediaBrowserCompat() {
        }

        public static void MediaBrowserCompatApi21Impl() {
        }

        public static void MediaBrowserCompatCallbackHandler() {
        }

        public static void MediaBrowserCompatConnectionCallback() {
        }

        public static void MediaBrowserCompatConnectionCallbackConnectionCallbackApi21() {
        }

        public static void MediaBrowserCompatConnectionCallbackConnectionCallbackInternal() {
        }

        public static void MediaBrowserCompatCustomActionCallback() {
        }

        public static void MediaBrowserCompatCustomActionResultReceiver() {
        }

        @Deprecated
        public static void MediaBrowserCompatItemCallback() {
        }

        public static void Messages_gKt() {
        }

        public static void RemoteActionCompatParcelizer() {
        }

        public static void ToggleMessage() {
        }

        public static void ToggleMessageCompanion() {
        }

        public static void WakelockPlusApi() {
        }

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

        @Deprecated
        public static void _CREATION() {
        }

        public static void read() {
        }

        public static void write() {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface EventFlags {
    }

    void ArtificialStackFrames();

    @Deprecated
    void ColorUtils();

    void ColorUtils(EventTime eventTime);

    void ColorUtils(EventTime eventTime, int i);

    void ColorUtils(EventTime eventTime, int i, long j);

    void ColorUtils(EventTime eventTime, int i, long j, long j2);

    void ColorUtils(EventTime eventTime, AudioAttributes audioAttributes);

    void ColorUtils(EventTime eventTime, PlaybackException playbackException);

    void ColorUtils(EventTime eventTime, PlaybackParameters playbackParameters);

    void ColorUtils(EventTime eventTime, Tracks tracks);

    void ColorUtils(EventTime eventTime, VideoSize videoSize);

    void ColorUtils(EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig);

    void ColorUtils(EventTime eventTime, String str);

    void ColorUtilsCompanion();

    void ColorUtilsCompanion(EventTime eventTime);

    void ColorUtilsCompanion(EventTime eventTime, int i);

    void ColorUtilsCompanion(EventTime eventTime, Format format);

    void ColorUtilsCompanion(EventTime eventTime, Metadata metadata);

    void ColorUtilsCompanion(EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i);

    void ColorUtilsCompanion(EventTime eventTime, String str);

    void ColorUtilsCompanion(EventTime eventTime, boolean z);

    void ColorUtilsCompanion(EventTime eventTime, boolean z, int i);

    void CoroutineDebuggingKt();

    void FlutterError();

    void FlutterError(Player player, Events events);

    void FlutterError(EventTime eventTime);

    void FlutterError(EventTime eventTime, float f);

    void FlutterError(EventTime eventTime, int i);

    void FlutterError(EventTime eventTime, int i, int i2);

    void FlutterError(EventTime eventTime, Format format);

    void FlutterError(EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig);

    void FlutterError(EventTime eventTime, MediaLoadData mediaLoadData);

    void FlutterError(EventTime eventTime, Exception exc);

    void FlutterError(EventTime eventTime, String str);

    void FlutterError(EventTime eventTime, boolean z);

    void ICustomTabsCallback();

    void ICustomTabsCallbackDefault();

    @Deprecated
    void ICustomTabsCallbackStub();

    @Deprecated
    void ICustomTabsCallbackStubProxy();

    void ICustomTabsCallback_Parcel();

    void ICustomTabsService();

    void ICustomTabsServiceDefault();

    void ICustomTabsServiceStub();

    void ICustomTabsServiceStubProxy();

    @Deprecated
    void IEngagementSignalsCallback();

    @Deprecated
    void IEngagementSignalsCallbackDefault();

    void IsEnabledMessage();

    void IsEnabledMessage(EventTime eventTime);

    void IsEnabledMessage(EventTime eventTime, int i);

    void IsEnabledMessage(EventTime eventTime, boolean z);

    void IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(EventTime eventTime);

    void IsEnabledMessageCompanion(EventTime eventTime, int i);

    void IsEnabledMessageCompanion(EventTime eventTime, DecoderCounters decoderCounters);

    void IsEnabledMessageCompanion(EventTime eventTime, MediaLoadData mediaLoadData);

    void IsEnabledMessageCompanion(EventTime eventTime, MediaLoadData mediaLoadData, IOException iOException);

    void IsEnabledMessageCompanion(EventTime eventTime, Object obj);

    void IsEnabledMessageCompanion(EventTime eventTime, String str);

    void IsEnabledMessageCompanion(EventTime eventTime, boolean z);

    void Messages_gKt();

    void Messages_gKt(EventTime eventTime, int i);

    @Deprecated
    void ToggleMessage();

    void ToggleMessage(EventTime eventTime);

    void ToggleMessage(EventTime eventTime, int i);

    void ToggleMessageCompanion();

    @Deprecated
    void WakelockPlusApi();

    void WakelockPlusApi(EventTime eventTime, int i);

    void WakelockPlusApiCodec();

    void WakelockPlusApiCompanion();

    void WakelockPlusApiCompanion(EventTime eventTime);

    @Deprecated
    void WakelockPlusApiCompanionExternalSyntheticLambda0();

    void WakelockPlusApiCompanionExternalSyntheticLambda1();

    void WakelockPlusApiCompanioncodec2();

    @Deprecated
    void _BOUNDARY();

    void _CREATION();

    public static final class Events {
        final SparseArray<EventTime> ColorUtils;
        final FlagSet ColorUtilsCompanion;

        public Events(FlagSet flagSet, SparseArray<EventTime> sparseArray) {
            this.ColorUtilsCompanion = flagSet;
            SparseArray<EventTime> sparseArray2 = new SparseArray<>(flagSet.IsEnabledMessage.size());
            for (int i = 0; i < flagSet.IsEnabledMessage.size(); i++) {
                Assertions.ColorUtilsCompanion(i, flagSet.IsEnabledMessage.size());
                int iKeyAt = flagSet.IsEnabledMessage.keyAt(i);
                sparseArray2.append(iKeyAt, (EventTime) Assertions.FlutterError(sparseArray.get(iKeyAt)));
            }
            this.ColorUtils = sparseArray2;
        }
    }

    public static final class EventTime {
        public final MediaSource.MediaPeriodId ColorUtils;
        public final int ColorUtilsCompanion;
        public final Timeline FlutterError;
        public final long IsEnabledMessage;
        public final long IsEnabledMessageCompanion;
        public final Timeline Messages_gKt;
        public final int ToggleMessage;
        public final long ToggleMessageCompanion;
        public final long WakelockPlusApi;
        public final MediaSource.MediaPeriodId WakelockPlusApiCompanion;

        public EventTime(long j, Timeline timeline, int i, MediaSource.MediaPeriodId mediaPeriodId, long j2, Timeline timeline2, int i2, MediaSource.MediaPeriodId mediaPeriodId2, long j3, long j4) {
            this.ToggleMessageCompanion = j;
            this.Messages_gKt = timeline;
            this.ToggleMessage = i;
            this.WakelockPlusApiCompanion = mediaPeriodId;
            this.IsEnabledMessageCompanion = j2;
            this.FlutterError = timeline2;
            this.ColorUtilsCompanion = i2;
            this.ColorUtils = mediaPeriodId2;
            this.IsEnabledMessage = j3;
            this.WakelockPlusApi = j4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            EventTime eventTime = (EventTime) obj;
            return this.ToggleMessageCompanion == eventTime.ToggleMessageCompanion && this.ToggleMessage == eventTime.ToggleMessage && this.IsEnabledMessageCompanion == eventTime.IsEnabledMessageCompanion && this.ColorUtilsCompanion == eventTime.ColorUtilsCompanion && this.IsEnabledMessage == eventTime.IsEnabledMessage && this.WakelockPlusApi == eventTime.WakelockPlusApi && Objects.equal(this.Messages_gKt, eventTime.Messages_gKt) && Objects.equal(this.WakelockPlusApiCompanion, eventTime.WakelockPlusApiCompanion) && Objects.equal(this.FlutterError, eventTime.FlutterError) && Objects.equal(this.ColorUtils, eventTime.ColorUtils);
        }

        public final int hashCode() {
            return Objects.hashCode(Long.valueOf(this.ToggleMessageCompanion), this.Messages_gKt, Integer.valueOf(this.ToggleMessage), this.WakelockPlusApiCompanion, Long.valueOf(this.IsEnabledMessageCompanion), this.FlutterError, Integer.valueOf(this.ColorUtilsCompanion), this.ColorUtils, Long.valueOf(this.IsEnabledMessage), Long.valueOf(this.WakelockPlusApi));
        }
    }
}
