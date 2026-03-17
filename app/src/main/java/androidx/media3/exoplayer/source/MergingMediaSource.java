package androidx.media3.exoplayer.source;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.upstream.Allocator;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.Multimap;
import com.google.common.collect.MultimapBuilder;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class MergingMediaSource extends CompositeMediaSource<Integer> {
    private static final MediaItem FlutterError;
    private final ArrayList<MediaSource> ArtificialStackFrames;
    private final boolean ColorUtils;
    private final Map<Object, Long> ColorUtilsCompanion;
    private final Multimap<Object, ClippingMediaPeriod> IsEnabledMessage;
    private final boolean IsEnabledMessageCompanion;
    private final MediaSource[] ToggleMessage;
    private final CompositeSequenceableLoaderFactory ToggleMessageCompanion;
    private final Timeline[] WakelockPlusApiCodec;
    private IllegalMergeException WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long[][] WakelockPlusApiCompanionExternalSyntheticLambda1;

    public static final class IllegalMergeException extends IOException {
        public final int ColorUtilsCompanion = 0;

        /* JADX INFO: loaded from: classes2.dex */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Reason {
        }
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    protected final /* synthetic */ MediaSource.MediaPeriodId ColorUtils(Integer num, MediaSource.MediaPeriodId mediaPeriodId) {
        if (num.intValue() != 0) {
            return null;
        }
        return mediaPeriodId;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: ColorUtils */
    public final /* synthetic */ void IsEnabledMessage(Integer num, MediaSource mediaSource, Timeline timeline) {
        Timeline[] timelineArr;
        Integer num2 = num;
        if (this.WakelockPlusApiCompanion == null) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == -1) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = timeline.FlutterError();
            } else if (timeline.FlutterError() != this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                this.WakelockPlusApiCompanion = new IllegalMergeException();
                return;
            }
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.length == 0) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApiCodec.length);
            }
            this.ArtificialStackFrames.remove(mediaSource);
            this.WakelockPlusApiCodec[num2.intValue()] = timeline;
            if (this.ArtificialStackFrames.isEmpty()) {
                if (this.ColorUtils) {
                    Timeline.Period period = new Timeline.Period();
                    for (int i = 0; i < this.WakelockPlusApiCompanionExternalSyntheticLambda0; i++) {
                        long j = -this.WakelockPlusApiCodec[0].IsEnabledMessage(i, period, false).IsEnabledMessage;
                        int i2 = 1;
                        while (true) {
                            Timeline[] timelineArr2 = this.WakelockPlusApiCodec;
                            if (i2 < timelineArr2.length) {
                                this.WakelockPlusApiCompanionExternalSyntheticLambda1[i][i2] = j - (-timelineArr2[i2].IsEnabledMessage(i, period, false).IsEnabledMessage);
                                i2++;
                            }
                        }
                    }
                }
                Timeline clippedTimeline = this.WakelockPlusApiCodec[0];
                if (this.IsEnabledMessageCompanion) {
                    Timeline.Period period2 = new Timeline.Period();
                    for (int i3 = 0; i3 < this.WakelockPlusApiCompanionExternalSyntheticLambda0; i3++) {
                        int i4 = 0;
                        long j2 = Long.MIN_VALUE;
                        while (true) {
                            timelineArr = this.WakelockPlusApiCodec;
                            if (i4 >= timelineArr.length) {
                                break;
                            }
                            long j3 = timelineArr[i4].IsEnabledMessage(i3, period2, false).FlutterError;
                            if (j3 != C.TIME_UNSET) {
                                long j4 = j3 + this.WakelockPlusApiCompanionExternalSyntheticLambda1[i3][i4];
                                if (j2 == Long.MIN_VALUE || j4 < j2) {
                                    j2 = j4;
                                }
                            }
                            i4++;
                        }
                        Object objColorUtils = timelineArr[0].ColorUtils(i3);
                        this.ColorUtilsCompanion.put(objColorUtils, Long.valueOf(j2));
                        for (ClippingMediaPeriod clippingMediaPeriod : this.IsEnabledMessage.get(objColorUtils)) {
                            clippingMediaPeriod.IsEnabledMessage = 0L;
                            clippingMediaPeriod.FlutterError = j2;
                        }
                    }
                    clippedTimeline = new ClippedTimeline(clippedTimeline, this.ColorUtilsCompanion);
                }
                ColorUtilsCompanion(clippedTimeline);
            }
        }
    }

    static {
        MediaItem.Builder builder = new MediaItem.Builder();
        builder.IsEnabledMessage = (String) Assertions.FlutterError("MergingMediaSource");
        FlutterError = builder.ColorUtils();
    }

    public MergingMediaSource(MediaSource... mediaSourceArr) {
        this(mediaSourceArr, (byte) 0);
    }

    private MergingMediaSource(MediaSource[] mediaSourceArr, byte b) {
        this(false, mediaSourceArr);
    }

    private MergingMediaSource(boolean z, MediaSource... mediaSourceArr) {
        this(false, false, new DefaultCompositeSequenceableLoaderFactory(), mediaSourceArr);
    }

    private MergingMediaSource(boolean z, boolean z2, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, MediaSource... mediaSourceArr) {
        this.ColorUtils = z;
        this.IsEnabledMessageCompanion = false;
        this.ToggleMessage = mediaSourceArr;
        this.ToggleMessageCompanion = compositeSequenceableLoaderFactory;
        this.ArtificialStackFrames = new ArrayList<>(Arrays.asList(mediaSourceArr));
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1;
        this.WakelockPlusApiCodec = new Timeline[mediaSourceArr.length];
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new long[0][];
        this.ColorUtilsCompanion = new HashMap();
        this.IsEnabledMessage = MultimapBuilder.hashKeys().arrayListValues().build();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaItem IsEnabledMessageCompanion() {
        MediaSource[] mediaSourceArr = this.ToggleMessage;
        return mediaSourceArr.length > 0 ? mediaSourceArr[0].IsEnabledMessageCompanion() : FlutterError;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void ColorUtils(MediaItem mediaItem) {
        this.ToggleMessage[0].ColorUtils(mediaItem);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtilsCompanion(TransferListener transferListener) {
        super.ColorUtilsCompanion(transferListener);
        for (int i = 0; i < this.ToggleMessage.length; i++) {
            FlutterError(Integer.valueOf(i), this.ToggleMessage[i]);
        }
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void FlutterError() throws IOException {
        IllegalMergeException illegalMergeException = this.WakelockPlusApiCompanion;
        if (illegalMergeException != null) {
            throw illegalMergeException;
        }
        super.FlutterError();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        int length = this.ToggleMessage.length;
        MediaPeriod[] mediaPeriodArr = new MediaPeriod[length];
        int iColorUtils = this.WakelockPlusApiCodec[0].ColorUtils(mediaPeriodId.IsEnabledMessage);
        for (int i = 0; i < length; i++) {
            mediaPeriodArr[i] = this.ToggleMessage[i].ColorUtilsCompanion(mediaPeriodId.IsEnabledMessageCompanion(this.WakelockPlusApiCodec[i].ColorUtils(iColorUtils)), allocator, j - this.WakelockPlusApiCompanionExternalSyntheticLambda1[iColorUtils][i]);
        }
        MergingMediaPeriod mergingMediaPeriod = new MergingMediaPeriod(this.ToggleMessageCompanion, this.WakelockPlusApiCompanionExternalSyntheticLambda1[iColorUtils], mediaPeriodArr);
        if (!this.IsEnabledMessageCompanion) {
            return mergingMediaPeriod;
        }
        ClippingMediaPeriod clippingMediaPeriod = new ClippingMediaPeriod(mergingMediaPeriod, true, 0L, ((Long) Assertions.FlutterError(this.ColorUtilsCompanion.get(mediaPeriodId.IsEnabledMessage))).longValue());
        this.IsEnabledMessage.put(mediaPeriodId.IsEnabledMessage, clippingMediaPeriod);
        return clippingMediaPeriod;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        if (this.IsEnabledMessageCompanion) {
            ClippingMediaPeriod clippingMediaPeriod = (ClippingMediaPeriod) mediaPeriod;
            Iterator<Map.Entry<Object, ClippingMediaPeriod>> it = this.IsEnabledMessage.entries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Object, ClippingMediaPeriod> next = it.next();
                if (next.getValue().equals(clippingMediaPeriod)) {
                    this.IsEnabledMessage.remove(next.getKey(), next.getValue());
                    break;
                }
            }
            mediaPeriod = clippingMediaPeriod.IsEnabledMessageCompanion;
        }
        MergingMediaPeriod mergingMediaPeriod = (MergingMediaPeriod) mediaPeriod;
        int i = 0;
        while (true) {
            MediaSource[] mediaSourceArr = this.ToggleMessage;
            if (i >= mediaSourceArr.length) {
                return;
            }
            MediaSource mediaSource = mediaSourceArr[i];
            MediaPeriod mediaPeriod2 = mergingMediaPeriod.IsEnabledMessageCompanion[i];
            if (mediaPeriod2 instanceof TimeOffsetMediaPeriod) {
                mediaPeriod2 = ((TimeOffsetMediaPeriod) mediaPeriod2).ColorUtils;
            }
            mediaSource.IsEnabledMessageCompanion(mediaPeriod2);
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtils() {
        super.ColorUtils();
        Arrays.fill(this.WakelockPlusApiCodec, (Object) null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1;
        this.WakelockPlusApiCompanion = null;
        this.ArtificialStackFrames.clear();
        Collections.addAll(this.ArtificialStackFrames, this.ToggleMessage);
    }

    static final class ClippedTimeline extends ForwardingTimeline {
        private final long[] FlutterError;
        private final long[] IsEnabledMessageCompanion;

        public ClippedTimeline(Timeline timeline, Map<Object, Long> map) {
            super(timeline);
            int iIsEnabledMessage = timeline.IsEnabledMessage();
            this.FlutterError = new long[timeline.IsEnabledMessage()];
            Timeline.Window window = new Timeline.Window();
            for (int i = 0; i < iIsEnabledMessage; i++) {
                this.FlutterError[i] = timeline.IsEnabledMessageCompanion(i, window, 0L).ColorUtils;
            }
            int iFlutterError = timeline.FlutterError();
            this.IsEnabledMessageCompanion = new long[iFlutterError];
            Timeline.Period period = new Timeline.Period();
            for (int i2 = 0; i2 < iFlutterError; i2++) {
                timeline.IsEnabledMessage(i2, period, true);
                long jLongValue = ((Long) Assertions.FlutterError(map.get(period.WakelockPlusApi))).longValue();
                this.IsEnabledMessageCompanion[i2] = jLongValue == Long.MIN_VALUE ? period.FlutterError : jLongValue;
                if (period.FlutterError != C.TIME_UNSET) {
                    long[] jArr = this.FlutterError;
                    int i3 = period.Messages_gKt;
                    jArr[i3] = jArr[i3] - (period.FlutterError - this.IsEnabledMessageCompanion[i2]);
                }
            }
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        public final Timeline.Window IsEnabledMessageCompanion(int i, Timeline.Window window, long j) {
            long jMin;
            super.IsEnabledMessageCompanion(i, window, j);
            window.ColorUtils = this.FlutterError[i];
            if (window.ColorUtils == C.TIME_UNSET || window.IsEnabledMessageCompanion == C.TIME_UNSET) {
                jMin = window.IsEnabledMessageCompanion;
            } else {
                jMin = Math.min(window.IsEnabledMessageCompanion, window.ColorUtils);
            }
            window.IsEnabledMessageCompanion = jMin;
            return window;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        public final Timeline.Period IsEnabledMessage(int i, Timeline.Period period, boolean z) {
            super.IsEnabledMessage(i, period, z);
            period.FlutterError = this.IsEnabledMessageCompanion[i];
            return period;
        }
    }
}
