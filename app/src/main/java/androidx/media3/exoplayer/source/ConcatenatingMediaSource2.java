package androidx.media3.exoplayer.source;

import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.source.MaskingMediaSource;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.upstream.Allocator;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class ConcatenatingMediaSource2 extends CompositeMediaSource<Integer> {
    private final IdentityHashMap<MediaPeriod, MediaSourceHolder> ColorUtils;
    private Handler ColorUtilsCompanion;
    private MediaItem FlutterError;
    private final ImmutableList<MediaSourceHolder> IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;

    public static final class Builder {
        private final ImmutableList.Builder<MediaSourceHolder> FlutterError = ImmutableList.builder();
    }

    static final class MediaSourceHolder {
        public final int ColorUtils;
        public final long ColorUtilsCompanion;
        public final HashMap<Object, Long> FlutterError;
        public int IsEnabledMessage;
        public final MaskingMediaSource IsEnabledMessageCompanion;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    protected final void ToggleMessageCompanion() {
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    protected final /* synthetic */ long ColorUtils(Integer num, long j, MediaSource.MediaPeriodId mediaPeriodId) {
        Long l;
        return (j == C.TIME_UNSET || mediaPeriodId == null || mediaPeriodId.IsEnabledMessageCompanion != -1 || (l = this.IsEnabledMessage.get(num.intValue()).FlutterError.get(mediaPeriodId.IsEnabledMessage)) == null) ? j : j + Util.ColorUtils(l.longValue());
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    protected final /* synthetic */ MediaSource.MediaPeriodId ColorUtils(Integer num, MediaSource.MediaPeriodId mediaPeriodId) {
        Integer num2 = num;
        if (num2.intValue() != ((int) (mediaPeriodId.ColorUtilsCompanion % ((long) this.IsEnabledMessage.size())))) {
            return null;
        }
        long size = mediaPeriodId.ColorUtilsCompanion / ((long) this.IsEnabledMessage.size());
        int iIntValue = num2.intValue();
        return mediaPeriodId.IsEnabledMessageCompanion(Pair.create(Integer.valueOf(iIntValue), mediaPeriodId.IsEnabledMessage)).IsEnabledMessage(size);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: ColorUtils */
    public final /* synthetic */ void IsEnabledMessage(Integer num, MediaSource mediaSource, Timeline timeline) {
        if (this.IsEnabledMessageCompanion) {
            return;
        }
        ((Handler) Assertions.FlutterError(this.ColorUtilsCompanion)).obtainMessage(1).sendToTarget();
        this.IsEnabledMessageCompanion = true;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    protected final /* bridge */ /* synthetic */ int IsEnabledMessageCompanion(Integer num, int i) {
        return 0;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final Timeline WakelockPlusApiCompanion() {
        return IsEnabledMessage();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaItem IsEnabledMessageCompanion() {
        MediaItem mediaItem;
        synchronized (this) {
            mediaItem = this.FlutterError;
        }
        return mediaItem;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void ColorUtils(MediaItem mediaItem) {
        synchronized (this) {
            this.FlutterError = mediaItem;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtilsCompanion(TransferListener transferListener) {
        super.ColorUtilsCompanion(transferListener);
        this.ColorUtilsCompanion = new Handler(new Handler.Callback() { // from class: androidx.media3.exoplayer.source.ConcatenatingMediaSource2$$ExternalSyntheticLambda0
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return ConcatenatingMediaSource2.IsEnabledMessage(this.IsEnabledMessage, message);
            }
        });
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            FlutterError(Integer.valueOf(i), this.IsEnabledMessage.get(i).IsEnabledMessageCompanion);
        }
        if (this.IsEnabledMessageCompanion) {
            return;
        }
        ((Handler) Assertions.FlutterError(this.ColorUtilsCompanion)).obtainMessage(1).sendToTarget();
        this.IsEnabledMessageCompanion = true;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MediaSourceHolder mediaSourceHolder = this.IsEnabledMessage.get(((Integer) ((Pair) mediaPeriodId.IsEnabledMessage).first).intValue());
        MediaSource.MediaPeriodId mediaPeriodIdIsEnabledMessage = mediaPeriodId.IsEnabledMessageCompanion(((Pair) mediaPeriodId.IsEnabledMessage).second).IsEnabledMessage((mediaPeriodId.ColorUtilsCompanion * ((long) this.IsEnabledMessage.size())) + ((long) mediaSourceHolder.ColorUtils));
        ColorUtilsCompanion(Integer.valueOf(mediaSourceHolder.ColorUtils));
        mediaSourceHolder.IsEnabledMessage++;
        long jLongValue = mediaPeriodId.IsEnabledMessageCompanion != -1 ? 0L : ((Long) Assertions.FlutterError(mediaSourceHolder.FlutterError.get(mediaPeriodIdIsEnabledMessage.IsEnabledMessage))).longValue();
        TimeOffsetMediaPeriod timeOffsetMediaPeriod = new TimeOffsetMediaPeriod(mediaSourceHolder.IsEnabledMessageCompanion.ColorUtilsCompanion(mediaPeriodIdIsEnabledMessage, allocator, j - jLongValue), jLongValue);
        this.ColorUtils.put(timeOffsetMediaPeriod, mediaSourceHolder);
        ColorUtilsCompanion();
        return timeOffsetMediaPeriod;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        ((MediaSourceHolder) Assertions.FlutterError(this.ColorUtils.remove(mediaPeriod))).IsEnabledMessageCompanion.IsEnabledMessageCompanion(((TimeOffsetMediaPeriod) mediaPeriod).ColorUtils);
        r0.IsEnabledMessage--;
        if (this.ColorUtils.isEmpty()) {
            return;
        }
        ColorUtilsCompanion();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtils() {
        super.ColorUtils();
        Handler handler = this.ColorUtilsCompanion;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.ColorUtilsCompanion = null;
        }
        this.IsEnabledMessageCompanion = false;
    }

    private void ColorUtilsCompanion() {
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            MediaSourceHolder mediaSourceHolder = this.IsEnabledMessage.get(i);
            if (mediaSourceHolder.IsEnabledMessage == 0) {
                IsEnabledMessageCompanion(Integer.valueOf(mediaSourceHolder.ColorUtils));
            }
        }
    }

    private ConcatenatedTimeline IsEnabledMessage() {
        boolean z;
        Object obj;
        int i;
        long j;
        long j2;
        Timeline.Window window;
        ConcatenatingMediaSource2 concatenatingMediaSource2 = this;
        Timeline.Window window2 = new Timeline.Window();
        Timeline.Period period = new Timeline.Period();
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList.Builder builder2 = ImmutableList.builder();
        ImmutableList.Builder builder3 = ImmutableList.builder();
        int size = concatenatingMediaSource2.IsEnabledMessage.size();
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        int i2 = 0;
        Object obj2 = null;
        int iFlutterError = 0;
        boolean z5 = false;
        long j3 = 0;
        boolean z6 = false;
        long j4 = 0;
        long j5 = 0;
        while (i2 < size) {
            MediaSourceHolder mediaSourceHolder = concatenatingMediaSource2.IsEnabledMessage.get(i2);
            MaskingMediaSource.MaskingTimeline maskingTimeline = mediaSourceHolder.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
            Assertions.FlutterError(!(maskingTimeline.IsEnabledMessage() == 0 ? z2 : false), "Can't concatenate empty child Timeline.");
            builder.add(maskingTimeline);
            builder2.add(Integer.valueOf(iFlutterError));
            iFlutterError += maskingTimeline.FlutterError();
            int i3 = 0;
            while (i3 < maskingTimeline.IsEnabledMessage()) {
                MediaSourceHolder mediaSourceHolder2 = mediaSourceHolder;
                maskingTimeline.IsEnabledMessageCompanion(i3, window2, 0L);
                if (!z5) {
                    obj2 = window2.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    z5 = true;
                }
                boolean z7 = z3 && Util.IsEnabledMessageCompanion(obj2, window2.WakelockPlusApiCompanionExternalSyntheticLambda1);
                long j6 = window2.ColorUtils;
                if (j6 == C.TIME_UNSET) {
                    if (mediaSourceHolder2.ColorUtilsCompanion == C.TIME_UNSET) {
                        return null;
                    }
                    j6 = mediaSourceHolder2.ColorUtilsCompanion;
                }
                j4 += j6;
                if (mediaSourceHolder2.ColorUtils == 0 && i3 == 0) {
                    z = z7;
                    obj = obj2;
                    j5 = window2.IsEnabledMessageCompanion;
                    j3 = -window2.WakelockPlusApiCompanionExternalSyntheticLambda0;
                } else {
                    z = z7;
                    obj = obj2;
                }
                z4 &= window2.WakelockPlusApiCompanion || window2.Messages_gKt;
                z6 |= window2.WakelockPlusApi;
                int i4 = window2.FlutterError;
                while (i4 <= window2.ToggleMessageCompanion) {
                    builder3.add(Long.valueOf(j3));
                    maskingTimeline.IsEnabledMessage(i4, period, true);
                    int i5 = iFlutterError;
                    long j7 = period.FlutterError;
                    if (j7 == C.TIME_UNSET) {
                        Assertions.FlutterError(window2.FlutterError == window2.ToggleMessageCompanion, "Can't apply placeholder duration to multiple periods with unknown duration in a single window.");
                        j7 = window2.WakelockPlusApiCompanionExternalSyntheticLambda0 + j6;
                    }
                    Object obj3 = obj;
                    if (i4 != window2.FlutterError || ((mediaSourceHolder2.ColorUtils == 0 && i3 == 0) || j7 == C.TIME_UNSET)) {
                        i = size;
                        j = j6;
                        j2 = 0;
                    } else {
                        i = size;
                        j = j6;
                        j2 = -window2.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        j7 += j2;
                    }
                    Object objFlutterError = Assertions.FlutterError(period.WakelockPlusApi);
                    int i6 = i;
                    if (mediaSourceHolder2.IsEnabledMessage == 0 || !mediaSourceHolder2.FlutterError.containsKey(objFlutterError)) {
                        window = window2;
                    } else {
                        window = window2;
                        boolean z8 = mediaSourceHolder2.FlutterError.get(objFlutterError).equals(Long.valueOf(j2));
                        Assertions.FlutterError(z8, "Can't handle windows with changing offset in first period.");
                        mediaSourceHolder2.FlutterError.put(objFlutterError, Long.valueOf(j2));
                        j3 += j7;
                        i4++;
                        iFlutterError = i5;
                        obj = obj3;
                        j6 = j;
                        size = i6;
                        window2 = window;
                    }
                    Assertions.FlutterError(z8, "Can't handle windows with changing offset in first period.");
                    mediaSourceHolder2.FlutterError.put(objFlutterError, Long.valueOf(j2));
                    j3 += j7;
                    i4++;
                    iFlutterError = i5;
                    obj = obj3;
                    j6 = j;
                    size = i6;
                    window2 = window;
                }
                i3++;
                z2 = true;
                mediaSourceHolder = mediaSourceHolder2;
                z3 = z;
                obj2 = obj;
            }
            i2++;
            concatenatingMediaSource2 = this;
        }
        return new ConcatenatedTimeline(IsEnabledMessageCompanion(), builder.build(), builder2.build(), builder3.build(), z4, z6, j4, j5, !z3 ? null : obj2);
    }

    static final class ConcatenatedTimeline extends Timeline {
        private final boolean ColorUtils;
        private final long FlutterError;
        private final long IsEnabledMessage;
        private final ImmutableList<Integer> IsEnabledMessageCompanion;
        private final ImmutableList<Timeline> Messages_gKt;
        private final ImmutableList<Long> ToggleMessage;
        private final MediaItem ToggleMessageCompanion;
        private final boolean WakelockPlusApi;
        private final Object WakelockPlusApiCompanion;

        @Override // androidx.media3.common.Timeline
        public final int IsEnabledMessage() {
            return 1;
        }

        public ConcatenatedTimeline(MediaItem mediaItem, ImmutableList<Timeline> immutableList, ImmutableList<Integer> immutableList2, ImmutableList<Long> immutableList3, boolean z, boolean z2, long j, long j2, Object obj) {
            this.ToggleMessageCompanion = mediaItem;
            this.Messages_gKt = immutableList;
            this.IsEnabledMessageCompanion = immutableList2;
            this.ToggleMessage = immutableList3;
            this.WakelockPlusApi = z;
            this.ColorUtils = z2;
            this.IsEnabledMessage = j;
            this.FlutterError = j2;
            this.WakelockPlusApiCompanion = obj;
        }

        @Override // androidx.media3.common.Timeline
        public final int FlutterError() {
            return this.ToggleMessage.size();
        }

        @Override // androidx.media3.common.Timeline
        public final Timeline.Window IsEnabledMessageCompanion(int i, Timeline.Window window, long j) {
            return window.ColorUtils(Timeline.Window.IsEnabledMessage, this.ToggleMessageCompanion, this.WakelockPlusApiCompanion, C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, this.WakelockPlusApi, this.ColorUtils, null, this.FlutterError, this.IsEnabledMessage, 0, this.ToggleMessage.size() - 1, -this.ToggleMessage.get(0).longValue());
        }

        @Override // androidx.media3.common.Timeline
        public final Timeline.Period ColorUtils(Object obj, Timeline.Period period) {
            int iIsEnabledMessage = ConcatenatingMediaSource2.IsEnabledMessage(obj);
            Object objFlutterError = ConcatenatingMediaSource2.FlutterError(obj);
            Timeline timeline = this.Messages_gKt.get(iIsEnabledMessage);
            int iIntValue = this.IsEnabledMessageCompanion.get(iIsEnabledMessage).intValue() + timeline.ColorUtils(objFlutterError);
            timeline.ColorUtils(objFlutterError, period);
            period.Messages_gKt = 0;
            period.IsEnabledMessage = this.ToggleMessage.get(iIntValue).longValue();
            period.FlutterError = IsEnabledMessageCompanion(period, iIntValue);
            period.WakelockPlusApi = obj;
            return period;
        }

        @Override // androidx.media3.common.Timeline
        public final Timeline.Period IsEnabledMessage(int i, Timeline.Period period, boolean z) {
            int iIsEnabledMessageCompanion = Util.IsEnabledMessageCompanion((List<? extends Comparable<? super Integer>>) this.IsEnabledMessageCompanion, Integer.valueOf(i + 1), false, false);
            this.Messages_gKt.get(iIsEnabledMessageCompanion).IsEnabledMessage(i - this.IsEnabledMessageCompanion.get(iIsEnabledMessageCompanion).intValue(), period, z);
            period.Messages_gKt = 0;
            period.IsEnabledMessage = this.ToggleMessage.get(i).longValue();
            period.FlutterError = IsEnabledMessageCompanion(period, i);
            if (z) {
                period.WakelockPlusApi = ConcatenatingMediaSource2.ColorUtils(iIsEnabledMessageCompanion, Assertions.FlutterError(period.WakelockPlusApi));
            }
            return period;
        }

        @Override // androidx.media3.common.Timeline
        public final int ColorUtils(Object obj) {
            if (!(obj instanceof Pair) || !(((Pair) obj).first instanceof Integer)) {
                return -1;
            }
            int iIsEnabledMessage = ConcatenatingMediaSource2.IsEnabledMessage(obj);
            int iColorUtils = this.Messages_gKt.get(iIsEnabledMessage).ColorUtils(ConcatenatingMediaSource2.FlutterError(obj));
            if (iColorUtils == -1) {
                return -1;
            }
            return this.IsEnabledMessageCompanion.get(iIsEnabledMessage).intValue() + iColorUtils;
        }

        @Override // androidx.media3.common.Timeline
        public final Object ColorUtils(int i) {
            int iIsEnabledMessageCompanion = Util.IsEnabledMessageCompanion((List<? extends Comparable<? super Integer>>) this.IsEnabledMessageCompanion, Integer.valueOf(i + 1), false, false);
            return ConcatenatingMediaSource2.ColorUtils(iIsEnabledMessageCompanion, this.Messages_gKt.get(iIsEnabledMessageCompanion).ColorUtils(i - this.IsEnabledMessageCompanion.get(iIsEnabledMessageCompanion).intValue()));
        }

        private long IsEnabledMessageCompanion(Timeline.Period period, int i) {
            if (period.FlutterError == C.TIME_UNSET) {
                return C.TIME_UNSET;
            }
            return (i == this.ToggleMessage.size() + (-1) ? this.IsEnabledMessage : this.ToggleMessage.get(i + 1).longValue()) - this.ToggleMessage.get(i).longValue();
        }
    }

    public static /* synthetic */ boolean IsEnabledMessage(ConcatenatingMediaSource2 concatenatingMediaSource2, Message message) {
        if (message.what == 1) {
            concatenatingMediaSource2.IsEnabledMessageCompanion = false;
            ConcatenatedTimeline concatenatedTimelineIsEnabledMessage = concatenatingMediaSource2.IsEnabledMessage();
            if (concatenatedTimelineIsEnabledMessage != null) {
                concatenatingMediaSource2.ColorUtilsCompanion((Timeline) concatenatedTimelineIsEnabledMessage);
            }
        }
        return true;
    }

    static /* synthetic */ int IsEnabledMessage(Object obj) {
        return ((Integer) ((Pair) obj).first).intValue();
    }

    static /* synthetic */ Object FlutterError(Object obj) {
        return ((Pair) obj).second;
    }

    static /* synthetic */ Object ColorUtils(int i, Object obj) {
        return Pair.create(Integer.valueOf(i), obj);
    }
}
