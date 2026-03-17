package androidx.media3.exoplayer.analytics;

import android.os.Looper;
import android.util.SparseArray;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.FlagSet;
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
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultAnalyticsCollector implements AnalyticsCollector {
    private ListenerSet<AnalyticsListener> ColorUtils;
    private final Clock ColorUtilsCompanion;
    private boolean FlutterError;
    final SparseArray<AnalyticsListener.EventTime> IsEnabledMessage;
    private HandlerWrapper IsEnabledMessageCompanion;
    private Player ToggleMessage;
    private final Timeline.Period ToggleMessageCompanion;
    private final Timeline.Window WakelockPlusApi;
    private final MediaPeriodQueueTracker WakelockPlusApiCompanion;

    static /* synthetic */ void IsEnabledMessage() {
    }

    @Override // androidx.media3.common.Player.Listener
    public void onEvents(Player player, Player.Events events) {
    }

    @Override // androidx.media3.common.Player.Listener
    public void onLoadingChanged(boolean z) {
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPositionDiscontinuity(int i) {
    }

    @Override // androidx.media3.common.Player.Listener
    public void onRenderedFirstFrame() {
    }

    public DefaultAnalyticsCollector(Clock clock) {
        this.ColorUtilsCompanion = (Clock) Assertions.FlutterError(clock);
        this.ColorUtils = new ListenerSet<>(Util.ColorUtils(), clock, new ListenerSet.IterationFinishedEvent() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda13
            @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
            public final void FlutterError(Object obj, FlagSet flagSet) {
                DefaultAnalyticsCollector.IsEnabledMessage();
            }
        });
        Timeline.Period period = new Timeline.Period();
        this.ToggleMessageCompanion = period;
        this.WakelockPlusApi = new Timeline.Window();
        this.WakelockPlusApiCompanion = new MediaPeriodQueueTracker(period);
        this.IsEnabledMessage = new SparseArray<>();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void ColorUtilsCompanion(AnalyticsListener analyticsListener) {
        Assertions.FlutterError(analyticsListener);
        this.ColorUtils.IsEnabledMessage(analyticsListener);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void FlutterError(final Player player, Looper looper) {
        Assertions.FlutterError(this.ToggleMessage == null || this.WakelockPlusApiCompanion.IsEnabledMessageCompanion.isEmpty());
        this.ToggleMessage = (Player) Assertions.FlutterError(player);
        this.IsEnabledMessageCompanion = this.ColorUtilsCompanion.FlutterError(looper, null);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        this.ColorUtils = new ListenerSet<>(listenerSet.FlutterError, looper, listenerSet.IsEnabledMessageCompanion, new ListenerSet.IterationFinishedEvent() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda29
            @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
            public final void FlutterError(Object obj, FlagSet flagSet) {
                AnalyticsListener analyticsListener = (AnalyticsListener) obj;
                analyticsListener.FlutterError(player, new AnalyticsListener.Events(flagSet, this.IsEnabledMessage.IsEnabledMessage));
            }
        }, listenerSet.IsEnabledMessage);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void ColorUtils() {
        ((HandlerWrapper) Assertions.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion)).ColorUtils(new Runnable() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda60
            @Override // java.lang.Runnable
            public final void run() {
                DefaultAnalyticsCollector.FlutterError(this.ColorUtilsCompanion);
            }
        });
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void IsEnabledMessageCompanion(List<MediaSource.MediaPeriodId> list, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaPeriodQueueTracker mediaPeriodQueueTracker = this.WakelockPlusApiCompanion;
        Player player = (Player) Assertions.FlutterError(this.ToggleMessage);
        mediaPeriodQueueTracker.IsEnabledMessageCompanion = ImmutableList.copyOf((Collection) list);
        if (!list.isEmpty()) {
            mediaPeriodQueueTracker.ColorUtils = list.get(0);
            mediaPeriodQueueTracker.Messages_gKt = (MediaSource.MediaPeriodId) Assertions.FlutterError(mediaPeriodId);
        }
        if (mediaPeriodQueueTracker.FlutterError == null) {
            mediaPeriodQueueTracker.FlutterError = MediaPeriodQueueTracker.ColorUtils(player, mediaPeriodQueueTracker.IsEnabledMessageCompanion, mediaPeriodQueueTracker.ColorUtils, mediaPeriodQueueTracker.ColorUtilsCompanion);
        }
        mediaPeriodQueueTracker.ColorUtils(player.ICustomTabsCallbackDefault());
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void FlutterError() {
        if (this.FlutterError) {
            return;
        }
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        this.FlutterError = true;
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda62
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                ((AnalyticsListener) obj).ICustomTabsCallbackStubProxy();
            }
        };
        this.IsEnabledMessage.put(-1, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(-1, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void FlutterError(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda43
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                DecoderCounters decoderCounters2 = decoderCounters;
                ((AnalyticsListener) obj).IsEnabledMessageCompanion(eventTime);
            }
        };
        this.IsEnabledMessage.put(1007, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1007, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void IsEnabledMessageCompanion(final String str, final long j, final long j2) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda42
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                DefaultAnalyticsCollector.FlutterError(eventTimeColorUtils, str, j2, j, (AnalyticsListener) obj);
            }
        };
        this.IsEnabledMessage.put(1008, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1008, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    static /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, String str, long j, long j2, AnalyticsListener analyticsListener) {
        analyticsListener.ColorUtils();
        analyticsListener.IsEnabledMessageCompanion(eventTime, str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void FlutterError(final Format format, final DecoderReuseEvaluation decoderReuseEvaluation) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda57
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                Format format2 = format;
                DecoderReuseEvaluation decoderReuseEvaluation2 = decoderReuseEvaluation;
                ((AnalyticsListener) obj).FlutterError(eventTime, format2);
            }
        };
        this.IsEnabledMessage.put(com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener.EVENT_AUDIO_INPUT_FORMAT_CHANGED, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener.EVENT_AUDIO_INPUT_FORMAT_CHANGED, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void IsEnabledMessageCompanion(final long j) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda61
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                long j2 = j;
                ((AnalyticsListener) obj).ColorUtilsCompanion();
            }
        };
        this.IsEnabledMessage.put(1010, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1010, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void FlutterError(final int i, final long j, final long j2) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda7
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).ColorUtils(eventTimeColorUtils, i, j, j2);
            }
        };
        this.IsEnabledMessage.put(1011, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1011, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void IsEnabledMessageCompanion(final String str) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda1
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).ColorUtilsCompanion(eventTimeColorUtils, str);
            }
        };
        this.IsEnabledMessage.put(1012, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1012, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void IsEnabledMessage(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.ColorUtils);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda58
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                DecoderCounters decoderCounters2 = decoderCounters;
                ((AnalyticsListener) obj).IsEnabledMessage(eventTime);
            }
        };
        this.IsEnabledMessage.put(1013, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1013, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void ColorUtilsCompanion(final Exception exc) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda21
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                Exception exc2 = exc;
                ((AnalyticsListener) obj).FlutterError();
            }
        };
        this.IsEnabledMessage.put(1014, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1014, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void IsEnabledMessage(final Exception exc) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda27
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                Exception exc2 = exc;
                ((AnalyticsListener) obj).IsEnabledMessageCompanion();
            }
        };
        this.IsEnabledMessage.put(com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener.EVENT_AUDIO_CODEC_ERROR, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener.EVENT_AUDIO_CODEC_ERROR, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void ColorUtilsCompanion(final AudioSink.AudioTrackConfig audioTrackConfig) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda44
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).FlutterError(eventTimeColorUtils, audioTrackConfig);
            }
        };
        this.IsEnabledMessage.put(1031, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1031, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void ColorUtils(final AudioSink.AudioTrackConfig audioTrackConfig) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda39
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).ColorUtils(eventTimeColorUtils, audioTrackConfig);
            }
        };
        this.IsEnabledMessage.put(1032, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1032, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onVolumeChanged(final float f) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda9
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).FlutterError(eventTimeColorUtils, f);
            }
        };
        this.IsEnabledMessage.put(22, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(22, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void ColorUtils(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda37
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                DecoderCounters decoderCounters2 = decoderCounters;
                ((AnalyticsListener) obj).ToggleMessage(eventTime);
            }
        };
        this.IsEnabledMessage.put(1015, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1015, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void FlutterError(final String str, final long j, final long j2) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda32
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                DefaultAnalyticsCollector.ColorUtilsCompanion(eventTimeColorUtils, str, j2, j, (AnalyticsListener) obj);
            }
        };
        this.IsEnabledMessage.put(1016, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1016, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    static /* synthetic */ void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, String str, long j, long j2, AnalyticsListener analyticsListener) {
        analyticsListener.IEngagementSignalsCallbackDefault();
        analyticsListener.FlutterError(eventTime, str);
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void ColorUtils(final Format format, final DecoderReuseEvaluation decoderReuseEvaluation) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda5
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                Format format2 = format;
                DecoderReuseEvaluation decoderReuseEvaluation2 = decoderReuseEvaluation;
                ((AnalyticsListener) obj).ColorUtilsCompanion(eventTime, format2);
            }
        };
        this.IsEnabledMessage.put(1017, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1017, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void IsEnabledMessageCompanion(final int i, final long j) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.ColorUtils);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda36
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                int i2 = i;
                long j2 = j;
                ((AnalyticsListener) obj).IsEnabledMessageCompanion(eventTime, i2);
            }
        };
        this.IsEnabledMessage.put(1018, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1018, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void ColorUtilsCompanion(final String str) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda6
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).ColorUtils(eventTimeColorUtils, str);
            }
        };
        this.IsEnabledMessage.put(1019, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1019, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void IsEnabledMessageCompanion(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.ColorUtils);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda64
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).IsEnabledMessageCompanion(eventTimeColorUtils, decoderCounters);
            }
        };
        this.IsEnabledMessage.put(1020, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1020, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void IsEnabledMessageCompanion(final Object obj, final long j) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda65
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj2) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                Object obj3 = obj;
                long j2 = j;
                ((AnalyticsListener) obj2).IsEnabledMessageCompanion(eventTime, obj3);
            }
        };
        this.IsEnabledMessage.put(26, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(26, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void IsEnabledMessage(final long j, final int i) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.ColorUtils);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda22
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                long j2 = j;
                int i2 = i;
                ((AnalyticsListener) obj).ICustomTabsServiceStubProxy();
            }
        };
        this.IsEnabledMessage.put(com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener.EVENT_VIDEO_FRAME_PROCESSING_OFFSET, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener.EVENT_VIDEO_FRAME_PROCESSING_OFFSET, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsCollector
    public final void IsEnabledMessageCompanion(final Exception exc) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda18
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                Exception exc2 = exc;
                ((AnalyticsListener) obj).ICustomTabsServiceStub();
            }
        };
        this.IsEnabledMessage.put(com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener.EVENT_VIDEO_CODEC_ERROR, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener.EVENT_VIDEO_CODEC_ERROR, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onSurfaceSizeChanged(final int i, final int i2) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda67
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).FlutterError(eventTimeColorUtils, i, i2);
            }
        };
        this.IsEnabledMessage.put(24, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(24, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    public final void ColorUtils(int i, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeFlutterError = FlutterError(i, mediaPeriodId);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda55
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeFlutterError;
                LoadEventInfo loadEventInfo2 = loadEventInfo;
                MediaLoadData mediaLoadData2 = mediaLoadData;
                ((AnalyticsListener) obj).WakelockPlusApiCompanioncodec2();
            }
        };
        this.IsEnabledMessage.put(1000, eventTimeFlutterError);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1000, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    public final void FlutterError(int i, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeFlutterError = FlutterError(i, mediaPeriodId);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda52
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeFlutterError;
                LoadEventInfo loadEventInfo2 = loadEventInfo;
                MediaLoadData mediaLoadData2 = mediaLoadData;
                ((AnalyticsListener) obj).WakelockPlusApiCodec();
            }
        };
        this.IsEnabledMessage.put(1001, eventTimeFlutterError);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1001, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    public final void IsEnabledMessage(int i, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeFlutterError = FlutterError(i, mediaPeriodId);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda38
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeFlutterError;
                LoadEventInfo loadEventInfo2 = loadEventInfo;
                MediaLoadData mediaLoadData2 = mediaLoadData;
                ((AnalyticsListener) obj).WakelockPlusApiCompanionExternalSyntheticLambda1();
            }
        };
        this.IsEnabledMessage.put(1002, eventTimeFlutterError);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1002, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    public final void FlutterError(int i, MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData, final IOException iOException, final boolean z) {
        final AnalyticsListener.EventTime eventTimeFlutterError = FlutterError(i, mediaPeriodId);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda33
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).IsEnabledMessageCompanion(eventTimeFlutterError, mediaLoadData, iOException);
            }
        };
        this.IsEnabledMessage.put(1003, eventTimeFlutterError);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1003, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    public final void IsEnabledMessage(int i, MediaSource.MediaPeriodId mediaPeriodId, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeFlutterError = FlutterError(i, mediaPeriodId);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda3
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).FlutterError(eventTimeFlutterError, mediaLoadData);
            }
        };
        this.IsEnabledMessage.put(1005, eventTimeFlutterError);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1005, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.source.MediaSourceEventListener
    public final void FlutterError(int i, MediaSource.MediaPeriodId mediaPeriodId, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime eventTimeFlutterError = FlutterError(i, mediaPeriodId);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda16
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).IsEnabledMessageCompanion(eventTimeFlutterError, mediaLoadData);
            }
        };
        this.IsEnabledMessage.put(1004, eventTimeFlutterError);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1004, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onTimelineChanged(Timeline timeline, final int i) {
        MediaPeriodQueueTracker mediaPeriodQueueTracker = this.WakelockPlusApiCompanion;
        Player player = (Player) Assertions.FlutterError(this.ToggleMessage);
        mediaPeriodQueueTracker.FlutterError = MediaPeriodQueueTracker.ColorUtils(player, mediaPeriodQueueTracker.IsEnabledMessageCompanion, mediaPeriodQueueTracker.ColorUtils, mediaPeriodQueueTracker.ColorUtilsCompanion);
        mediaPeriodQueueTracker.ColorUtils(player.ICustomTabsCallbackDefault());
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda35
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).WakelockPlusApi(eventTimeColorUtils, i);
            }
        };
        this.IsEnabledMessage.put(0, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(0, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onMediaItemTransition(final MediaItem mediaItem, final int i) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda51
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                MediaItem mediaItem2 = mediaItem;
                ((AnalyticsListener) obj).ColorUtilsCompanion(eventTime, i);
            }
        };
        this.IsEnabledMessage.put(1, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onTracksChanged(final Tracks tracks) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda26
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).ColorUtils(eventTimeColorUtils, tracks);
            }
        };
        this.IsEnabledMessage.put(2, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(2, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onIsLoadingChanged(final boolean z) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda69
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                DefaultAnalyticsCollector.FlutterError(eventTimeColorUtils, z, (AnalyticsListener) obj);
            }
        };
        this.IsEnabledMessage.put(3, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(3, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    static /* synthetic */ void FlutterError(AnalyticsListener.EventTime eventTime, boolean z, AnalyticsListener analyticsListener) {
        analyticsListener.WakelockPlusApiCompanionExternalSyntheticLambda0();
        analyticsListener.IsEnabledMessageCompanion(eventTime, z);
    }

    @Override // androidx.media3.common.Player.Listener
    public void onAvailableCommandsChanged(final Player.Commands commands) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda24
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                Player.Commands commands2 = commands;
                ((AnalyticsListener) obj).IsEnabledMessage();
            }
        };
        this.IsEnabledMessage.put(13, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(13, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerStateChanged(final boolean z, final int i) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda4
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                boolean z2 = z;
                int i2 = i;
                ((AnalyticsListener) obj)._BOUNDARY();
            }
        };
        this.IsEnabledMessage.put(-1, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(-1, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackStateChanged(final int i) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda50
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).ColorUtils(eventTimeColorUtils, i);
            }
        };
        this.IsEnabledMessage.put(4, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(4, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayWhenReadyChanged(final boolean z, final int i) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda46
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).ColorUtilsCompanion(eventTimeColorUtils, z, i);
            }
        };
        this.IsEnabledMessage.put(5, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(5, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackSuppressionReasonChanged(final int i) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda68
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).Messages_gKt(eventTimeColorUtils, i);
            }
        };
        this.IsEnabledMessage.put(6, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(6, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onIsPlayingChanged(final boolean z) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda47
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).FlutterError(eventTimeColorUtils, z);
            }
        };
        this.IsEnabledMessage.put(7, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(7, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onRepeatModeChanged(final int i) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda17
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).ToggleMessage(eventTimeColorUtils, i);
            }
        };
        this.IsEnabledMessage.put(8, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(8, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onShuffleModeEnabledChanged(final boolean z) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda49
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).ColorUtilsCompanion(eventTimeColorUtils, z);
            }
        };
        this.IsEnabledMessage.put(9, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(9, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerError(final PlaybackException playbackException) {
        final AnalyticsListener.EventTime eventTimeIsEnabledMessage = IsEnabledMessage(playbackException);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda40
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).ColorUtils(eventTimeIsEnabledMessage, playbackException);
            }
        };
        this.IsEnabledMessage.put(10, eventTimeIsEnabledMessage);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(10, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlayerErrorChanged(final PlaybackException playbackException) {
        final AnalyticsListener.EventTime eventTimeIsEnabledMessage = IsEnabledMessage(playbackException);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda53
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeIsEnabledMessage;
                PlaybackException playbackException2 = playbackException;
                ((AnalyticsListener) obj)._CREATION();
            }
        };
        this.IsEnabledMessage.put(10, eventTimeIsEnabledMessage);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(10, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPositionDiscontinuity(final Player.PositionInfo positionInfo, final Player.PositionInfo positionInfo2, final int i) {
        if (i == 1) {
            this.FlutterError = false;
        }
        MediaPeriodQueueTracker mediaPeriodQueueTracker = this.WakelockPlusApiCompanion;
        mediaPeriodQueueTracker.FlutterError = MediaPeriodQueueTracker.ColorUtils((Player) Assertions.FlutterError(this.ToggleMessage), mediaPeriodQueueTracker.IsEnabledMessageCompanion, mediaPeriodQueueTracker.ColorUtils, mediaPeriodQueueTracker.ColorUtilsCompanion);
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda23
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                DefaultAnalyticsCollector.IsEnabledMessage(eventTimeColorUtils, i, positionInfo, positionInfo2, (AnalyticsListener) obj);
            }
        };
        this.IsEnabledMessage.put(11, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(11, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    static /* synthetic */ void IsEnabledMessage(AnalyticsListener.EventTime eventTime, int i, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, AnalyticsListener analyticsListener) {
        analyticsListener.ICustomTabsCallbackStub();
        analyticsListener.ColorUtilsCompanion(eventTime, positionInfo, positionInfo2, i);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackParametersChanged(final PlaybackParameters playbackParameters) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda10
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).ColorUtils(eventTimeColorUtils, playbackParameters);
            }
        };
        this.IsEnabledMessage.put(12, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(12, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onSeekBackIncrementChanged(final long j) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda19
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                long j2 = j;
                ((AnalyticsListener) obj).ICustomTabsCallback_Parcel();
            }
        };
        this.IsEnabledMessage.put(16, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(16, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onSeekForwardIncrementChanged(final long j) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda66
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                long j2 = j;
                ((AnalyticsListener) obj).ICustomTabsServiceDefault();
            }
        };
        this.IsEnabledMessage.put(17, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(17, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onMaxSeekToPreviousPositionChanged(final long j) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda11
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                long j2 = j;
                ((AnalyticsListener) obj).ArtificialStackFrames();
            }
        };
        this.IsEnabledMessage.put(18, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(18, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onMediaMetadataChanged(final MediaMetadata mediaMetadata) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda54
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                MediaMetadata mediaMetadata2 = mediaMetadata;
                ((AnalyticsListener) obj).CoroutineDebuggingKt();
            }
        };
        this.IsEnabledMessage.put(14, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(14, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlaylistMetadataChanged(final MediaMetadata mediaMetadata) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda31
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                MediaMetadata mediaMetadata2 = mediaMetadata;
                ((AnalyticsListener) obj).ICustomTabsCallbackDefault();
            }
        };
        this.IsEnabledMessage.put(15, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(15, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onMetadata(final Metadata metadata) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda41
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).ColorUtilsCompanion(eventTimeColorUtils, metadata);
            }
        };
        this.IsEnabledMessage.put(28, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(28, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onCues(final List<Cue> list) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda30
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                List list2 = list;
                ((AnalyticsListener) obj).WakelockPlusApi();
            }
        };
        this.IsEnabledMessage.put(27, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(27, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onCues(final CueGroup cueGroup) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda45
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                CueGroup cueGroup2 = cueGroup;
                ((AnalyticsListener) obj).WakelockPlusApiCompanion();
            }
        };
        this.IsEnabledMessage.put(27, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(27, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onSkipSilenceEnabledChanged(final boolean z) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda48
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).IsEnabledMessage(eventTimeColorUtils, z);
            }
        };
        this.IsEnabledMessage.put(23, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(23, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onAudioSessionIdChanged(final int i) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda2
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).IsEnabledMessage(eventTimeColorUtils, i);
            }
        };
        this.IsEnabledMessage.put(21, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(21, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onAudioAttributesChanged(final AudioAttributes audioAttributes) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda59
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).ColorUtils(eventTimeColorUtils, audioAttributes);
            }
        };
        this.IsEnabledMessage.put(20, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(20, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onVideoSizeChanged(final VideoSize videoSize) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.Messages_gKt);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda63
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                DefaultAnalyticsCollector.ColorUtils(eventTimeColorUtils, videoSize, (AnalyticsListener) obj);
            }
        };
        this.IsEnabledMessage.put(25, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(25, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    static /* synthetic */ void ColorUtils(AnalyticsListener.EventTime eventTime, VideoSize videoSize, AnalyticsListener analyticsListener) {
        analyticsListener.ColorUtils(eventTime, videoSize);
        int i = videoSize.IsEnabledMessage;
        int i2 = videoSize.ColorUtils;
        int i3 = videoSize.IsEnabledMessageCompanion;
        float f = videoSize.ColorUtilsCompanion;
        analyticsListener.IEngagementSignalsCallback();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onTrackSelectionParametersChanged(final TrackSelectionParameters trackSelectionParameters) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda14
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                TrackSelectionParameters trackSelectionParameters2 = trackSelectionParameters;
                ((AnalyticsListener) obj).ICustomTabsService();
            }
        };
        this.IsEnabledMessage.put(19, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(19, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onDeviceInfoChanged(final DeviceInfo deviceInfo) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda25
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                DeviceInfo deviceInfo2 = deviceInfo;
                ((AnalyticsListener) obj).ToggleMessageCompanion();
            }
        };
        this.IsEnabledMessage.put(29, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(29, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onDeviceVolumeChanged(final int i, final boolean z) {
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda28
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                int i2 = i;
                boolean z2 = z;
                ((AnalyticsListener) obj).Messages_gKt();
            }
        };
        this.IsEnabledMessage.put(30, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(30, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.upstream.BandwidthMeter.EventListener
    public final void IsEnabledMessageCompanion(final int i, final long j, final long j2) {
        MediaPeriodQueueTracker mediaPeriodQueueTracker = this.WakelockPlusApiCompanion;
        final AnalyticsListener.EventTime eventTimeColorUtils = ColorUtils(mediaPeriodQueueTracker.IsEnabledMessageCompanion.isEmpty() ? null : (MediaSource.MediaPeriodId) Iterables.getLast(mediaPeriodQueueTracker.IsEnabledMessageCompanion));
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda20
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).ColorUtils(eventTimeColorUtils, i, j);
            }
        };
        this.IsEnabledMessage.put(1006, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1006, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    public final void ColorUtils(int i, MediaSource.MediaPeriodId mediaPeriodId, final int i2) {
        final AnalyticsListener.EventTime eventTimeFlutterError = FlutterError(i, mediaPeriodId);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda15
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                DefaultAnalyticsCollector.ColorUtilsCompanion(eventTimeFlutterError, i2, (AnalyticsListener) obj);
            }
        };
        this.IsEnabledMessage.put(1022, eventTimeFlutterError);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1022, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    static /* synthetic */ void ColorUtilsCompanion(AnalyticsListener.EventTime eventTime, int i, AnalyticsListener analyticsListener) {
        analyticsListener.ToggleMessage();
        analyticsListener.FlutterError(eventTime, i);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    public final void ColorUtils(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime eventTimeFlutterError = FlutterError(i, mediaPeriodId);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda12
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).ColorUtilsCompanion(eventTimeFlutterError);
            }
        };
        this.IsEnabledMessage.put(com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener.EVENT_DRM_KEYS_LOADED, eventTimeFlutterError);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener.EVENT_DRM_KEYS_LOADED, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    public final void ColorUtilsCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId, final Exception exc) {
        final AnalyticsListener.EventTime eventTimeFlutterError = FlutterError(i, mediaPeriodId);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda70
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).FlutterError(eventTimeFlutterError, exc);
            }
        };
        this.IsEnabledMessage.put(1024, eventTimeFlutterError);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1024, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    public final void IsEnabledMessage(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime eventTimeFlutterError = FlutterError(i, mediaPeriodId);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).FlutterError(eventTimeFlutterError);
            }
        };
        this.IsEnabledMessage.put(1025, eventTimeFlutterError);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1025, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    public final void ColorUtilsCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime eventTimeFlutterError = FlutterError(i, mediaPeriodId);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda56
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).ColorUtils(eventTimeFlutterError);
            }
        };
        this.IsEnabledMessage.put(com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener.EVENT_DRM_KEYS_REMOVED, eventTimeFlutterError);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener.EVENT_DRM_KEYS_REMOVED, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    public final void IsEnabledMessageCompanion(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime eventTimeFlutterError = FlutterError(i, mediaPeriodId);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda8
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((AnalyticsListener) obj).WakelockPlusApiCompanion(eventTimeFlutterError);
            }
        };
        this.IsEnabledMessage.put(1027, eventTimeFlutterError);
        ListenerSet<AnalyticsListener> listenerSet = this.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(1027, event);
        listenerSet.IsEnabledMessageCompanion();
    }

    private AnalyticsListener.EventTime ColorUtils(MediaSource.MediaPeriodId mediaPeriodId) {
        Assertions.FlutterError(this.ToggleMessage);
        Timeline timeline = mediaPeriodId == null ? null : this.WakelockPlusApiCompanion.IsEnabledMessage.get(mediaPeriodId);
        if (mediaPeriodId == null || timeline == null) {
            int iWakelockPlusApiCompanionExternalSyntheticLambda1 = this.ToggleMessage.WakelockPlusApiCompanionExternalSyntheticLambda1();
            Timeline timelineICustomTabsCallbackDefault = this.ToggleMessage.ICustomTabsCallbackDefault();
            if (iWakelockPlusApiCompanionExternalSyntheticLambda1 >= timelineICustomTabsCallbackDefault.IsEnabledMessage()) {
                timelineICustomTabsCallbackDefault = Timeline.ColorUtilsCompanion;
            }
            return FlutterError(timelineICustomTabsCallbackDefault, iWakelockPlusApiCompanionExternalSyntheticLambda1, (MediaSource.MediaPeriodId) null);
        }
        return FlutterError(timeline, timeline.ColorUtils(mediaPeriodId.IsEnabledMessage, this.ToggleMessageCompanion).Messages_gKt, mediaPeriodId);
    }

    private AnalyticsListener.EventTime FlutterError(int i, MediaSource.MediaPeriodId mediaPeriodId) {
        Assertions.FlutterError(this.ToggleMessage);
        if (mediaPeriodId == null) {
            Timeline timelineICustomTabsCallbackDefault = this.ToggleMessage.ICustomTabsCallbackDefault();
            if (i >= timelineICustomTabsCallbackDefault.IsEnabledMessage()) {
                timelineICustomTabsCallbackDefault = Timeline.ColorUtilsCompanion;
            }
            return FlutterError(timelineICustomTabsCallbackDefault, i, (MediaSource.MediaPeriodId) null);
        }
        if (this.WakelockPlusApiCompanion.IsEnabledMessage.get(mediaPeriodId) != null) {
            return ColorUtils(mediaPeriodId);
        }
        return FlutterError(Timeline.ColorUtilsCompanion, i, mediaPeriodId);
    }

    private AnalyticsListener.EventTime IsEnabledMessage(PlaybackException playbackException) {
        if (playbackException instanceof ExoPlaybackException) {
            ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
            if (exoPlaybackException.ColorUtilsCompanion != null) {
                return ColorUtils(exoPlaybackException.ColorUtilsCompanion);
            }
        }
        return ColorUtils(this.WakelockPlusApiCompanion.FlutterError);
    }

    static final class MediaPeriodQueueTracker {
        MediaSource.MediaPeriodId ColorUtils;
        final Timeline.Period ColorUtilsCompanion;
        MediaSource.MediaPeriodId FlutterError;
        MediaSource.MediaPeriodId Messages_gKt;
        ImmutableList<MediaSource.MediaPeriodId> IsEnabledMessageCompanion = ImmutableList.of();
        ImmutableMap<MediaSource.MediaPeriodId, Timeline> IsEnabledMessage = ImmutableMap.of();

        public MediaPeriodQueueTracker(Timeline.Period period) {
            this.ColorUtilsCompanion = period;
        }

        final void ColorUtils(Timeline timeline) {
            ImmutableMap.Builder<MediaSource.MediaPeriodId, Timeline> builder = ImmutableMap.builder();
            if (this.IsEnabledMessageCompanion.isEmpty()) {
                IsEnabledMessage(builder, this.ColorUtils, timeline);
                if (!Objects.equal(this.Messages_gKt, this.ColorUtils)) {
                    IsEnabledMessage(builder, this.Messages_gKt, timeline);
                }
                if (!Objects.equal(this.FlutterError, this.ColorUtils) && !Objects.equal(this.FlutterError, this.Messages_gKt)) {
                    IsEnabledMessage(builder, this.FlutterError, timeline);
                }
            } else {
                for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
                    IsEnabledMessage(builder, this.IsEnabledMessageCompanion.get(i), timeline);
                }
                if (!this.IsEnabledMessageCompanion.contains(this.FlutterError)) {
                    IsEnabledMessage(builder, this.FlutterError, timeline);
                }
            }
            this.IsEnabledMessage = builder.buildOrThrow();
        }

        private void IsEnabledMessage(ImmutableMap.Builder<MediaSource.MediaPeriodId, Timeline> builder, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
            if (mediaPeriodId == null) {
                return;
            }
            if (timeline.ColorUtils(mediaPeriodId.IsEnabledMessage) != -1) {
                builder.put(mediaPeriodId, timeline);
                return;
            }
            Timeline timeline2 = this.IsEnabledMessage.get(mediaPeriodId);
            if (timeline2 != null) {
                builder.put(mediaPeriodId, timeline2);
            }
        }

        static MediaSource.MediaPeriodId ColorUtils(Player player, ImmutableList<MediaSource.MediaPeriodId> immutableList, MediaSource.MediaPeriodId mediaPeriodId, Timeline.Period period) {
            Timeline timelineICustomTabsCallbackDefault = player.ICustomTabsCallbackDefault();
            int i_CREATION = player._CREATION();
            Object objColorUtils = timelineICustomTabsCallbackDefault.IsEnabledMessage() == 0 ? null : timelineICustomTabsCallbackDefault.ColorUtils(i_CREATION);
            int iColorUtils = (player.IEngagementSignalsCallbackStubProxy() || timelineICustomTabsCallbackDefault.IsEnabledMessage() == 0) ? -1 : timelineICustomTabsCallbackDefault.IsEnabledMessage(i_CREATION, period, false).ColorUtils(Util.ColorUtilsCompanion(player.CoroutineDebuggingKt()) - period.IsEnabledMessage);
            for (int i = 0; i < immutableList.size(); i++) {
                MediaSource.MediaPeriodId mediaPeriodId2 = immutableList.get(i);
                if (IsEnabledMessage(mediaPeriodId2, objColorUtils, player.IEngagementSignalsCallbackStubProxy(), player.WakelockPlusApiCodec(), player.WakelockPlusApiCompanioncodec2(), iColorUtils)) {
                    return mediaPeriodId2;
                }
            }
            if (immutableList.isEmpty() && mediaPeriodId != null) {
                if (IsEnabledMessage(mediaPeriodId, objColorUtils, player.IEngagementSignalsCallbackStubProxy(), player.WakelockPlusApiCodec(), player.WakelockPlusApiCompanioncodec2(), iColorUtils)) {
                    return mediaPeriodId;
                }
            }
            return null;
        }

        private static boolean IsEnabledMessage(MediaSource.MediaPeriodId mediaPeriodId, Object obj, boolean z, int i, int i2, int i3) {
            if (mediaPeriodId.IsEnabledMessage.equals(obj)) {
                return (z && mediaPeriodId.IsEnabledMessageCompanion == i && mediaPeriodId.FlutterError == i2) || (!z && mediaPeriodId.IsEnabledMessageCompanion == -1 && mediaPeriodId.ColorUtils == i3);
            }
            return false;
        }
    }

    public static /* synthetic */ void FlutterError(DefaultAnalyticsCollector defaultAnalyticsCollector) {
        final AnalyticsListener.EventTime eventTimeColorUtils = defaultAnalyticsCollector.ColorUtils(defaultAnalyticsCollector.WakelockPlusApiCompanion.FlutterError);
        ListenerSet.Event<AnalyticsListener> event = new ListenerSet.Event() { // from class: androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda34
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                AnalyticsListener.EventTime eventTime = eventTimeColorUtils;
                ((AnalyticsListener) obj).ICustomTabsCallback();
            }
        };
        defaultAnalyticsCollector.IsEnabledMessage.put(com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener.EVENT_PLAYER_RELEASED, eventTimeColorUtils);
        ListenerSet<AnalyticsListener> listenerSet = defaultAnalyticsCollector.ColorUtils;
        listenerSet.IsEnabledMessageCompanion(com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener.EVENT_PLAYER_RELEASED, event);
        listenerSet.IsEnabledMessageCompanion();
        defaultAnalyticsCollector.ColorUtils.ColorUtilsCompanion();
    }

    @RequiresNonNull
    private AnalyticsListener.EventTime FlutterError(Timeline timeline, int i, MediaSource.MediaPeriodId mediaPeriodId) {
        MediaSource.MediaPeriodId mediaPeriodId2 = timeline.IsEnabledMessage() == 0 ? null : mediaPeriodId;
        long jFlutterError = this.ColorUtilsCompanion.FlutterError();
        boolean z = timeline.equals(this.ToggleMessage.ICustomTabsCallbackDefault()) && i == this.ToggleMessage.WakelockPlusApiCompanionExternalSyntheticLambda1();
        long jColorUtils = 0;
        if (mediaPeriodId2 == null || mediaPeriodId2.IsEnabledMessageCompanion == -1) {
            if (z) {
                jColorUtils = this.ToggleMessage.ArtificialStackFrames();
            } else if (timeline.IsEnabledMessage() != 0) {
                jColorUtils = Util.ColorUtils(timeline.IsEnabledMessageCompanion(i, this.WakelockPlusApi, 0L).IsEnabledMessageCompanion);
            }
        } else if (z && this.ToggleMessage.WakelockPlusApiCodec() == mediaPeriodId2.IsEnabledMessageCompanion && this.ToggleMessage.WakelockPlusApiCompanioncodec2() == mediaPeriodId2.FlutterError) {
            jColorUtils = this.ToggleMessage.CoroutineDebuggingKt();
        }
        return new AnalyticsListener.EventTime(jFlutterError, timeline, i, mediaPeriodId2, jColorUtils, this.ToggleMessage.ICustomTabsCallbackDefault(), this.ToggleMessage.WakelockPlusApiCompanionExternalSyntheticLambda1(), this.WakelockPlusApiCompanion.FlutterError, this.ToggleMessage.CoroutineDebuggingKt(), this.ToggleMessage.IEngagementSignalsCallbackDefault());
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionEventListener
    public final /* synthetic */ void ColorUtilsCompanion() {
        DrmSessionEventListener.CC.FlutterError();
    }
}
