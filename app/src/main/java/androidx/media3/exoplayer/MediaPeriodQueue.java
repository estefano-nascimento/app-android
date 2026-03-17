package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.MediaPeriodHolder;
import androidx.media3.exoplayer.analytics.AnalyticsCollector;
import androidx.media3.exoplayer.source.MediaSource;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class MediaPeriodQueue {
    final AnalyticsCollector ColorUtils;
    Object ColorUtilsCompanion;
    MediaPeriodHolder FlutterError;
    final MediaPeriodHolder.Factory IsEnabledMessage;
    int IsEnabledMessageCompanion;
    int ToggleMessage;
    MediaPeriodHolder ToggleMessageCompanion;
    ExoPlayer.PreloadConfiguration WakelockPlusApi;
    private long WakelockPlusApiCodec;
    MediaPeriodHolder WakelockPlusApiCompanion;
    boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final HandlerWrapper WakelockPlusApiCompanioncodec2;
    private final Timeline.Period ArtificialStackFrames = new Timeline.Period();
    private final Timeline.Window _CREATION = new Timeline.Window();
    List<MediaPeriodHolder> Messages_gKt = new ArrayList();

    static boolean ColorUtils(long j, long j2) {
        return j == C.TIME_UNSET || j == j2;
    }

    public MediaPeriodQueue(AnalyticsCollector analyticsCollector, HandlerWrapper handlerWrapper, MediaPeriodHolder.Factory factory, ExoPlayer.PreloadConfiguration preloadConfiguration) {
        this.ColorUtils = analyticsCollector;
        this.WakelockPlusApiCompanioncodec2 = handlerWrapper;
        this.IsEnabledMessage = factory;
        this.WakelockPlusApi = preloadConfiguration;
    }

    public final void IsEnabledMessageCompanion(Timeline timeline) {
        MediaPeriodHolder mediaPeriodHolder;
        if (this.WakelockPlusApi.ColorUtils != C.TIME_UNSET && (mediaPeriodHolder = this.FlutterError) != null) {
            ArrayList arrayList = new ArrayList();
            Pair<Object, Long> pairColorUtils = ColorUtils(timeline, mediaPeriodHolder.FlutterError.ColorUtils.IsEnabledMessage);
            if (pairColorUtils != null && timeline.IsEnabledMessageCompanion(timeline.ColorUtils(pairColorUtils.first, this.ArtificialStackFrames).Messages_gKt, this._CREATION, 0L).ToggleMessage == null) {
                long jFlutterError = FlutterError(pairColorUtils.first);
                if (jFlutterError == -1) {
                    jFlutterError = this.WakelockPlusApiCodec;
                    this.WakelockPlusApiCodec = 1 + jFlutterError;
                }
                MediaPeriodInfo mediaPeriodInfoColorUtilsCompanion = ColorUtilsCompanion(timeline, pairColorUtils.first, ((Long) pairColorUtils.second).longValue(), jFlutterError);
                MediaPeriodHolder mediaPeriodHolderIsEnabledMessage = IsEnabledMessage(mediaPeriodInfoColorUtilsCompanion);
                if (mediaPeriodHolderIsEnabledMessage == null) {
                    mediaPeriodHolderIsEnabledMessage = this.IsEnabledMessage.ColorUtilsCompanion(mediaPeriodInfoColorUtilsCompanion, (mediaPeriodHolder.ToggleMessageCompanion + mediaPeriodHolder.FlutterError.ColorUtilsCompanion) - mediaPeriodInfoColorUtilsCompanion.WakelockPlusApiCompanion);
                }
                arrayList.add(mediaPeriodHolderIsEnabledMessage);
            }
            IsEnabledMessage(arrayList);
            return;
        }
        if (this.Messages_gKt.isEmpty()) {
            return;
        }
        IsEnabledMessage(new ArrayList());
    }

    final MediaPeriodHolder IsEnabledMessage(MediaPeriodInfo mediaPeriodInfo) {
        for (int i = 0; i < this.Messages_gKt.size(); i++) {
            if (this.Messages_gKt.get(i).ColorUtils(mediaPeriodInfo)) {
                return this.Messages_gKt.remove(i);
            }
        }
        return null;
    }

    final void IsEnabledMessage(List<MediaPeriodHolder> list) {
        for (int i = 0; i < this.Messages_gKt.size(); i++) {
            this.Messages_gKt.get(i).WakelockPlusApi();
        }
        this.Messages_gKt = list;
    }

    private MediaPeriodInfo ColorUtilsCompanion(Timeline timeline, Object obj, long j, long j2) {
        MediaSource.MediaPeriodId mediaPeriodIdIsEnabledMessageCompanion = IsEnabledMessageCompanion(timeline, obj, j, j2, this._CREATION, this.ArtificialStackFrames);
        if (mediaPeriodIdIsEnabledMessageCompanion.IsEnabledMessageCompanion != -1) {
            return IsEnabledMessageCompanion(timeline, mediaPeriodIdIsEnabledMessageCompanion.IsEnabledMessage, mediaPeriodIdIsEnabledMessageCompanion.IsEnabledMessageCompanion, mediaPeriodIdIsEnabledMessageCompanion.FlutterError, j, mediaPeriodIdIsEnabledMessageCompanion.ColorUtilsCompanion);
        }
        return IsEnabledMessage(timeline, mediaPeriodIdIsEnabledMessageCompanion.IsEnabledMessage, j, C.TIME_UNSET, mediaPeriodIdIsEnabledMessageCompanion.ColorUtilsCompanion);
    }

    private Pair<Object, Long> ColorUtils(Timeline timeline, Object obj) {
        int iFlutterError = timeline.FlutterError(timeline.ColorUtils(obj, this.ArtificialStackFrames).Messages_gKt, this.ToggleMessage, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        if (iFlutterError != -1) {
            return timeline.IsEnabledMessageCompanion(this._CREATION, this.ArtificialStackFrames, iFlutterError, C.TIME_UNSET, 0L);
        }
        return null;
    }

    public final boolean IsEnabledMessageCompanion(MediaPeriodHolder mediaPeriodHolder) {
        Assertions.IsEnabledMessageCompanion(mediaPeriodHolder);
        boolean z = false;
        if (mediaPeriodHolder.equals(this.FlutterError)) {
            return false;
        }
        this.FlutterError = mediaPeriodHolder;
        while (mediaPeriodHolder.ColorUtils != null) {
            mediaPeriodHolder = (MediaPeriodHolder) Assertions.FlutterError(mediaPeriodHolder.ColorUtils);
            if (mediaPeriodHolder == this.WakelockPlusApiCompanion) {
                this.WakelockPlusApiCompanion = this.ToggleMessageCompanion;
                z = true;
            }
            mediaPeriodHolder.WakelockPlusApi();
            this.IsEnabledMessageCompanion--;
        }
        MediaPeriodHolder mediaPeriodHolder2 = (MediaPeriodHolder) Assertions.FlutterError(this.FlutterError);
        if (mediaPeriodHolder2.ColorUtils != null) {
            mediaPeriodHolder2.ColorUtilsCompanion();
            mediaPeriodHolder2.ColorUtils = null;
            mediaPeriodHolder2.IsEnabledMessage();
        }
        ColorUtils();
        return z;
    }

    public final void IsEnabledMessageCompanion() {
        if (this.IsEnabledMessageCompanion == 0) {
            return;
        }
        MediaPeriodHolder mediaPeriodHolder = (MediaPeriodHolder) Assertions.IsEnabledMessageCompanion(this.ToggleMessageCompanion);
        this.ColorUtilsCompanion = mediaPeriodHolder.WakelockPlusApiCodec;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = mediaPeriodHolder.FlutterError.ColorUtils.ColorUtilsCompanion;
        while (mediaPeriodHolder != null) {
            mediaPeriodHolder.WakelockPlusApi();
            mediaPeriodHolder = mediaPeriodHolder.ColorUtils;
        }
        this.ToggleMessageCompanion = null;
        this.FlutterError = null;
        this.WakelockPlusApiCompanion = null;
        this.IsEnabledMessageCompanion = 0;
        ColorUtils();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.media3.exoplayer.MediaPeriodInfo IsEnabledMessage(androidx.media3.common.Timeline r19, androidx.media3.exoplayer.MediaPeriodInfo r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            androidx.media3.exoplayer.source.MediaSource$MediaPeriodId r3 = r2.ColorUtils
            boolean r12 = ColorUtils(r3)
            boolean r13 = r0.ColorUtils(r1, r3)
            boolean r14 = r0.FlutterError(r1, r3, r12)
            androidx.media3.exoplayer.source.MediaSource$MediaPeriodId r4 = r2.ColorUtils
            java.lang.Object r4 = r4.IsEnabledMessage
            androidx.media3.common.Timeline$Period r5 = r0.ArtificialStackFrames
            r1.ColorUtils(r4, r5)
            int r1 = r3.IsEnabledMessageCompanion
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = -1
            if (r1 == r6) goto L28
            goto L35
        L28:
            int r1 = r3.ColorUtils
            if (r1 == r6) goto L35
            androidx.media3.common.Timeline$Period r1 = r0.ArtificialStackFrames
            int r7 = r3.ColorUtils
            long r7 = r1.ColorUtils(r7)
            goto L36
        L35:
            r7 = r4
        L36:
            int r1 = r3.IsEnabledMessageCompanion
            if (r1 == r6) goto L46
            androidx.media3.common.Timeline$Period r1 = r0.ArtificialStackFrames
            int r4 = r3.IsEnabledMessageCompanion
            int r5 = r3.FlutterError
            long r4 = r1.IsEnabledMessageCompanion(r4, r5)
        L44:
            r9 = r4
            goto L57
        L46:
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 == 0) goto L52
            r4 = -9223372036854775808
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 == 0) goto L52
            r9 = r7
            goto L57
        L52:
            androidx.media3.common.Timeline$Period r1 = r0.ArtificialStackFrames
            long r4 = r1.FlutterError
            goto L44
        L57:
            int r1 = r3.IsEnabledMessageCompanion
            if (r1 == r6) goto L65
            androidx.media3.common.Timeline$Period r1 = r0.ArtificialStackFrames
            int r4 = r3.IsEnabledMessageCompanion
            boolean r1 = r1.WakelockPlusApi(r4)
        L63:
            r11 = r1
            goto L77
        L65:
            int r1 = r3.ColorUtils
            if (r1 == r6) goto L75
            androidx.media3.common.Timeline$Period r1 = r0.ArtificialStackFrames
            int r4 = r3.ColorUtils
            boolean r1 = r1.WakelockPlusApi(r4)
            if (r1 == 0) goto L75
            r1 = 1
            goto L63
        L75:
            r1 = 0
            goto L63
        L77:
            androidx.media3.exoplayer.MediaPeriodInfo r15 = new androidx.media3.exoplayer.MediaPeriodInfo
            long r4 = r2.WakelockPlusApiCompanion
            long r1 = r2.Messages_gKt
            r16 = r1
            r1 = r15
            r2 = r3
            r3 = r4
            r5 = r16
            r1.<init>(r2, r3, r5, r7, r9, r11, r12, r13, r14)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.MediaPeriodQueue.IsEnabledMessage(androidx.media3.common.Timeline, androidx.media3.exoplayer.MediaPeriodInfo):androidx.media3.exoplayer.MediaPeriodInfo");
    }

    private static MediaSource.MediaPeriodId IsEnabledMessageCompanion(Timeline timeline, Object obj, long j, long j2, Timeline.Window window, Timeline.Period period) {
        timeline.ColorUtils(obj, period);
        timeline.IsEnabledMessageCompanion(period.Messages_gKt, window, 0L);
        Object objFlutterError = obj;
        for (int iColorUtils = timeline.ColorUtils(obj); IsEnabledMessage(period) && iColorUtils <= window.ToggleMessageCompanion; iColorUtils++) {
            timeline.IsEnabledMessage(iColorUtils, period, true);
            objFlutterError = Assertions.FlutterError(period.WakelockPlusApi);
        }
        timeline.ColorUtils(objFlutterError, period);
        int iIsEnabledMessage = period.IsEnabledMessage(j);
        if (iIsEnabledMessage == -1) {
            return new MediaSource.MediaPeriodId(objFlutterError, j2, period.ColorUtils(j));
        }
        return new MediaSource.MediaPeriodId(objFlutterError, iIsEnabledMessage, period.FlutterError(iIsEnabledMessage), j2);
    }

    private static boolean IsEnabledMessage(Timeline.Period period) {
        int i = period.IsEnabledMessageCompanion.ColorUtilsCompanion;
        if (i == 0) {
            return false;
        }
        if ((i == 1 && period.IsEnabledMessageCompanion.ColorUtilsCompanion - 1 == 0 && period.IsEnabledMessageCompanion.IsEnabledMessage(0)) || !period.WakelockPlusApi(period.IsEnabledMessageCompanion.WakelockPlusApiCompanion)) {
            return false;
        }
        long jIsEnabledMessageCompanion = 0;
        if (period.IsEnabledMessage(0L) != -1) {
            return false;
        }
        if (period.FlutterError == 0) {
            return true;
        }
        int i2 = i - 1;
        int i3 = (i2 == period.IsEnabledMessageCompanion.ColorUtilsCompanion - 1 && period.IsEnabledMessageCompanion.IsEnabledMessage(i2)) ? 2 : 1;
        for (int i4 = 0; i4 <= i - i3; i4++) {
            jIsEnabledMessageCompanion += period.IsEnabledMessageCompanion(i4);
        }
        return period.FlutterError <= jIsEnabledMessageCompanion;
    }

    public final MediaSource.MediaPeriodId IsEnabledMessageCompanion(Timeline timeline, Object obj, long j) {
        long jIsEnabledMessageCompanion = IsEnabledMessageCompanion(timeline, obj);
        timeline.ColorUtils(obj, this.ArtificialStackFrames);
        timeline.IsEnabledMessageCompanion(this.ArtificialStackFrames.Messages_gKt, this._CREATION, 0L);
        boolean z = false;
        for (int iColorUtils = timeline.ColorUtils(obj); iColorUtils >= this._CREATION.FlutterError; iColorUtils--) {
            timeline.IsEnabledMessage(iColorUtils, this.ArtificialStackFrames, true);
            boolean z2 = this.ArtificialStackFrames.IsEnabledMessageCompanion.ColorUtilsCompanion > 0;
            z |= z2;
            Timeline.Period period = this.ArtificialStackFrames;
            if (period.IsEnabledMessage(period.FlutterError) != -1) {
                obj = Assertions.FlutterError(this.ArtificialStackFrames.WakelockPlusApi);
            }
            if (z && (!z2 || this.ArtificialStackFrames.FlutterError != 0)) {
                break;
            }
        }
        return IsEnabledMessageCompanion(timeline, obj, j, jIsEnabledMessageCompanion, this._CREATION, this.ArtificialStackFrames);
    }

    final void ColorUtils() {
        final ImmutableList.Builder builder = ImmutableList.builder();
        for (MediaPeriodHolder mediaPeriodHolder = this.ToggleMessageCompanion; mediaPeriodHolder != null; mediaPeriodHolder = mediaPeriodHolder.ColorUtils) {
            builder.add(mediaPeriodHolder.FlutterError.ColorUtils);
        }
        MediaPeriodHolder mediaPeriodHolder2 = this.WakelockPlusApiCompanion;
        final MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodHolder2 == null ? null : mediaPeriodHolder2.FlutterError.ColorUtils;
        this.WakelockPlusApiCompanioncodec2.ColorUtils(new Runnable() { // from class: androidx.media3.exoplayer.MediaPeriodQueue$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MediaPeriodQueue mediaPeriodQueue = this.FlutterError;
                ImmutableList.Builder builder2 = builder;
                mediaPeriodQueue.ColorUtils.IsEnabledMessageCompanion(builder2.build(), mediaPeriodId);
            }
        });
    }

    private long IsEnabledMessageCompanion(Timeline timeline, Object obj) {
        int iColorUtils;
        int i = timeline.ColorUtils(obj, this.ArtificialStackFrames).Messages_gKt;
        Object obj2 = this.ColorUtilsCompanion;
        if (obj2 != null && (iColorUtils = timeline.ColorUtils(obj2)) != -1 && timeline.IsEnabledMessage(iColorUtils, this.ArtificialStackFrames, false).Messages_gKt == i) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        for (MediaPeriodHolder mediaPeriodHolder = this.ToggleMessageCompanion; mediaPeriodHolder != null; mediaPeriodHolder = mediaPeriodHolder.ColorUtils) {
            if (mediaPeriodHolder.WakelockPlusApiCodec.equals(obj)) {
                return mediaPeriodHolder.FlutterError.ColorUtils.ColorUtilsCompanion;
            }
        }
        for (MediaPeriodHolder mediaPeriodHolder2 = this.ToggleMessageCompanion; mediaPeriodHolder2 != null; mediaPeriodHolder2 = mediaPeriodHolder2.ColorUtils) {
            int iColorUtils2 = timeline.ColorUtils(mediaPeriodHolder2.WakelockPlusApiCodec);
            if (iColorUtils2 != -1 && timeline.IsEnabledMessage(iColorUtils2, this.ArtificialStackFrames, false).Messages_gKt == i) {
                return mediaPeriodHolder2.FlutterError.ColorUtils.ColorUtilsCompanion;
            }
        }
        long jFlutterError = FlutterError(obj);
        if (jFlutterError != -1) {
            return jFlutterError;
        }
        long j = this.WakelockPlusApiCodec;
        this.WakelockPlusApiCodec = 1 + j;
        if (this.ToggleMessageCompanion == null) {
            this.ColorUtilsCompanion = obj;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j;
        }
        return j;
    }

    private long FlutterError(Object obj) {
        for (int i = 0; i < this.Messages_gKt.size(); i++) {
            MediaPeriodHolder mediaPeriodHolder = this.Messages_gKt.get(i);
            if (mediaPeriodHolder.WakelockPlusApiCodec.equals(obj)) {
                return mediaPeriodHolder.FlutterError.ColorUtils.ColorUtilsCompanion;
            }
        }
        return -1L;
    }

    static boolean IsEnabledMessage(MediaPeriodInfo mediaPeriodInfo, MediaPeriodInfo mediaPeriodInfo2) {
        return mediaPeriodInfo.WakelockPlusApiCompanion == mediaPeriodInfo2.WakelockPlusApiCompanion && mediaPeriodInfo.ColorUtils.equals(mediaPeriodInfo2.ColorUtils);
    }

    final boolean IsEnabledMessage(Timeline timeline) {
        MediaPeriodHolder mediaPeriodHolder = this.ToggleMessageCompanion;
        if (mediaPeriodHolder == null) {
            return true;
        }
        int iColorUtils = timeline.ColorUtils(mediaPeriodHolder.WakelockPlusApiCodec);
        while (true) {
            iColorUtils = timeline.ColorUtils(iColorUtils, this.ArtificialStackFrames, this._CREATION, this.ToggleMessage, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            while (((MediaPeriodHolder) Assertions.FlutterError(mediaPeriodHolder)).ColorUtils != null && !mediaPeriodHolder.FlutterError.ToggleMessageCompanion) {
                mediaPeriodHolder = mediaPeriodHolder.ColorUtils;
            }
            MediaPeriodHolder mediaPeriodHolder2 = mediaPeriodHolder.ColorUtils;
            if (iColorUtils == -1 || mediaPeriodHolder2 == null || timeline.ColorUtils(mediaPeriodHolder2.WakelockPlusApiCodec) != iColorUtils) {
                break;
            }
            mediaPeriodHolder = mediaPeriodHolder2;
        }
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(mediaPeriodHolder);
        mediaPeriodHolder.FlutterError = IsEnabledMessage(timeline, mediaPeriodHolder.FlutterError);
        return !zIsEnabledMessageCompanion;
    }

    final MediaPeriodInfo ColorUtilsCompanion(Timeline timeline, MediaPeriodHolder mediaPeriodHolder, long j) {
        MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.FlutterError;
        long j2 = (mediaPeriodHolder.ToggleMessageCompanion + mediaPeriodInfo.ColorUtilsCompanion) - j;
        if (mediaPeriodInfo.ToggleMessageCompanion) {
            return IsEnabledMessage(timeline, mediaPeriodHolder, j2);
        }
        return IsEnabledMessageCompanion(timeline, mediaPeriodHolder, j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private androidx.media3.exoplayer.MediaPeriodInfo IsEnabledMessage(androidx.media3.common.Timeline r23, androidx.media3.exoplayer.MediaPeriodHolder r24, long r25) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.MediaPeriodQueue.IsEnabledMessage(androidx.media3.common.Timeline, androidx.media3.exoplayer.MediaPeriodHolder, long):androidx.media3.exoplayer.MediaPeriodInfo");
    }

    private MediaPeriodInfo IsEnabledMessageCompanion(Timeline timeline, MediaPeriodHolder mediaPeriodHolder, long j) {
        MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.FlutterError;
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.ColorUtils;
        timeline.ColorUtils(mediaPeriodId.IsEnabledMessage, this.ArtificialStackFrames);
        if (mediaPeriodId.IsEnabledMessageCompanion != -1) {
            int i = mediaPeriodId.IsEnabledMessageCompanion;
            int iIsEnabledMessage = this.ArtificialStackFrames.IsEnabledMessage(i);
            if (iIsEnabledMessage == -1) {
                return null;
            }
            int iIsEnabledMessage2 = this.ArtificialStackFrames.IsEnabledMessage(i, mediaPeriodId.FlutterError);
            if (iIsEnabledMessage2 < iIsEnabledMessage) {
                return IsEnabledMessageCompanion(timeline, mediaPeriodId.IsEnabledMessage, i, iIsEnabledMessage2, mediaPeriodInfo.Messages_gKt, mediaPeriodId.ColorUtilsCompanion);
            }
            long jLongValue = mediaPeriodInfo.Messages_gKt;
            if (jLongValue == C.TIME_UNSET) {
                Timeline.Window window = this._CREATION;
                Timeline.Period period = this.ArtificialStackFrames;
                Pair<Object, Long> pairIsEnabledMessageCompanion = timeline.IsEnabledMessageCompanion(window, period, period.Messages_gKt, C.TIME_UNSET, Math.max(0L, j));
                if (pairIsEnabledMessageCompanion == null) {
                    return null;
                }
                jLongValue = ((Long) pairIsEnabledMessageCompanion.second).longValue();
            }
            return IsEnabledMessage(timeline, mediaPeriodId.IsEnabledMessage, Math.max(ColorUtils(timeline, mediaPeriodId.IsEnabledMessage, mediaPeriodId.IsEnabledMessageCompanion), jLongValue), mediaPeriodInfo.Messages_gKt, mediaPeriodId.ColorUtilsCompanion);
        }
        if (mediaPeriodId.ColorUtils != -1) {
            Timeline.Period period2 = this.ArtificialStackFrames;
            int i2 = mediaPeriodId.ColorUtils;
            if (i2 == period2.IsEnabledMessageCompanion.ColorUtilsCompanion - 1 && period2.IsEnabledMessageCompanion.IsEnabledMessage(i2)) {
                return IsEnabledMessage(timeline, mediaPeriodHolder, j);
            }
        }
        int iFlutterError = this.ArtificialStackFrames.FlutterError(mediaPeriodId.ColorUtils);
        boolean z = this.ArtificialStackFrames.WakelockPlusApi(mediaPeriodId.ColorUtils) && this.ArtificialStackFrames.ColorUtils(mediaPeriodId.ColorUtils, iFlutterError) == 3;
        if (iFlutterError == this.ArtificialStackFrames.IsEnabledMessage(mediaPeriodId.ColorUtils) || z) {
            return IsEnabledMessage(timeline, mediaPeriodId.IsEnabledMessage, ColorUtils(timeline, mediaPeriodId.IsEnabledMessage, mediaPeriodId.ColorUtils), mediaPeriodInfo.ColorUtilsCompanion, mediaPeriodId.ColorUtilsCompanion);
        }
        return IsEnabledMessageCompanion(timeline, mediaPeriodId.IsEnabledMessage, mediaPeriodId.ColorUtils, iFlutterError, mediaPeriodInfo.ColorUtilsCompanion, mediaPeriodId.ColorUtilsCompanion);
    }

    final MediaPeriodInfo ColorUtils(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j, long j2) {
        timeline.ColorUtils(mediaPeriodId.IsEnabledMessage, this.ArtificialStackFrames);
        if (mediaPeriodId.IsEnabledMessageCompanion != -1) {
            return IsEnabledMessageCompanion(timeline, mediaPeriodId.IsEnabledMessage, mediaPeriodId.IsEnabledMessageCompanion, mediaPeriodId.FlutterError, j, mediaPeriodId.ColorUtilsCompanion);
        }
        return IsEnabledMessage(timeline, mediaPeriodId.IsEnabledMessage, j2, j, mediaPeriodId.ColorUtilsCompanion);
    }

    private MediaPeriodInfo IsEnabledMessageCompanion(Timeline timeline, Object obj, int i, int i2, long j, long j2) {
        MediaSource.MediaPeriodId mediaPeriodId = new MediaSource.MediaPeriodId(obj, i, i2, j2);
        long jIsEnabledMessageCompanion = timeline.ColorUtils(mediaPeriodId.IsEnabledMessage, this.ArtificialStackFrames).IsEnabledMessageCompanion(mediaPeriodId.IsEnabledMessageCompanion, mediaPeriodId.FlutterError);
        long j3 = i2 == this.ArtificialStackFrames.FlutterError(i) ? this.ArtificialStackFrames.IsEnabledMessageCompanion.IsEnabledMessageCompanion : 0L;
        return new MediaPeriodInfo(mediaPeriodId, (jIsEnabledMessageCompanion == C.TIME_UNSET || j3 < jIsEnabledMessageCompanion) ? j3 : Math.max(0L, jIsEnabledMessageCompanion - 1), j, C.TIME_UNSET, jIsEnabledMessageCompanion, this.ArtificialStackFrames.WakelockPlusApi(mediaPeriodId.IsEnabledMessageCompanion), false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private androidx.media3.exoplayer.MediaPeriodInfo IsEnabledMessage(androidx.media3.common.Timeline r26, java.lang.Object r27, long r28, long r30, long r32) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.MediaPeriodQueue.IsEnabledMessage(androidx.media3.common.Timeline, java.lang.Object, long, long, long):androidx.media3.exoplayer.MediaPeriodInfo");
    }

    private boolean ColorUtils(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        if (ColorUtils(mediaPeriodId)) {
            return timeline.IsEnabledMessageCompanion(timeline.ColorUtils(mediaPeriodId.IsEnabledMessage, this.ArtificialStackFrames).Messages_gKt, this._CREATION, 0L).ToggleMessageCompanion == timeline.ColorUtils(mediaPeriodId.IsEnabledMessage);
        }
        return false;
    }

    private boolean FlutterError(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, boolean z) {
        int iColorUtils = timeline.ColorUtils(mediaPeriodId.IsEnabledMessage);
        return !timeline.IsEnabledMessageCompanion(timeline.IsEnabledMessage(iColorUtils, this.ArtificialStackFrames, false).Messages_gKt, this._CREATION, 0L).WakelockPlusApi && timeline.ColorUtils(iColorUtils, this.ArtificialStackFrames, this._CREATION, this.ToggleMessage, this.WakelockPlusApiCompanionExternalSyntheticLambda0) == -1 && z;
    }

    private long ColorUtils(Timeline timeline, Object obj, int i) {
        timeline.ColorUtils(obj, this.ArtificialStackFrames);
        long jColorUtils = this.ArtificialStackFrames.ColorUtils(i);
        if (jColorUtils == Long.MIN_VALUE) {
            return this.ArtificialStackFrames.FlutterError;
        }
        return jColorUtils + this.ArtificialStackFrames.IsEnabledMessageCompanion(i);
    }

    private static boolean ColorUtils(MediaSource.MediaPeriodId mediaPeriodId) {
        return mediaPeriodId.IsEnabledMessageCompanion == -1 && mediaPeriodId.ColorUtils == -1;
    }

    public final MediaPeriodHolder ColorUtilsCompanion() {
        MediaPeriodHolder mediaPeriodHolder = this.ToggleMessageCompanion;
        if (mediaPeriodHolder == null) {
            return null;
        }
        if (mediaPeriodHolder == this.WakelockPlusApiCompanion) {
            this.WakelockPlusApiCompanion = mediaPeriodHolder.ColorUtils;
        }
        this.ToggleMessageCompanion.WakelockPlusApi();
        int i = this.IsEnabledMessageCompanion - 1;
        this.IsEnabledMessageCompanion = i;
        if (i == 0) {
            this.FlutterError = null;
            this.ColorUtilsCompanion = this.ToggleMessageCompanion.WakelockPlusApiCodec;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.ToggleMessageCompanion.FlutterError.ColorUtils.ColorUtilsCompanion;
        }
        this.ToggleMessageCompanion = this.ToggleMessageCompanion.ColorUtils;
        ColorUtils();
        return this.ToggleMessageCompanion;
    }
}
