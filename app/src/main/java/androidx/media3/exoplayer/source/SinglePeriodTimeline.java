package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
public final class SinglePeriodTimeline extends Timeline {
    private static final Object ColorUtils = new Object();
    private static final MediaItem IsEnabledMessageCompanion;
    private final boolean ArtificialStackFrames;
    private final long CoroutineDebuggingKt;
    private final long FlutterError;
    private final boolean IsEnabledMessage;
    private final MediaItem.LiveConfiguration Messages_gKt;
    private final MediaItem ToggleMessage;
    private final boolean ToggleMessageCompanion;
    private final long WakelockPlusApi;
    private final long WakelockPlusApiCodec;
    private final Object WakelockPlusApiCompanion;
    private final long WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final long WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final long WakelockPlusApiCompanioncodec2;

    @Override // androidx.media3.common.Timeline
    public final int FlutterError() {
        return 1;
    }

    @Override // androidx.media3.common.Timeline
    public final int IsEnabledMessage() {
        return 1;
    }

    static {
        MediaItem.Builder builder = new MediaItem.Builder();
        builder.IsEnabledMessage = (String) Assertions.FlutterError("SinglePeriodTimeline");
        builder.ToggleMessageCompanion = Uri.EMPTY;
        IsEnabledMessageCompanion = builder.ColorUtils();
    }

    public SinglePeriodTimeline(long j, boolean z, boolean z2, MediaItem mediaItem) {
        this(j, j, 0L, 0L, z, false, z2, null, mediaItem);
    }

    public SinglePeriodTimeline(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, Object obj, MediaItem mediaItem) {
        this(C.TIME_UNSET, C.TIME_UNSET, j, j2, j3, j4, z, z2, false, obj, mediaItem, z3 ? mediaItem.ColorUtils : null);
    }

    public SinglePeriodTimeline(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, Object obj, MediaItem mediaItem, MediaItem.LiveConfiguration liveConfiguration) {
        this.WakelockPlusApiCompanioncodec2 = j;
        this.CoroutineDebuggingKt = j2;
        this.FlutterError = C.TIME_UNSET;
        this.WakelockPlusApi = j3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = j5;
        this.WakelockPlusApiCodec = j6;
        this.ToggleMessageCompanion = z;
        this.IsEnabledMessage = z2;
        this.ArtificialStackFrames = z3;
        this.WakelockPlusApiCompanion = obj;
        this.ToggleMessage = (MediaItem) Assertions.FlutterError(mediaItem);
        this.Messages_gKt = liveConfiguration;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e A[PHI: r1
      0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000c, B:5:0x0010, B:7:0x0016, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.media3.common.Timeline
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.media3.common.Timeline.Window IsEnabledMessageCompanion(int r25, androidx.media3.common.Timeline.Window r26, long r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = 1
            r2 = r25
            androidx.media3.common.util.Assertions.ColorUtilsCompanion(r2, r1)
            long r1 = r0.WakelockPlusApiCodec
            boolean r3 = r0.IsEnabledMessage
            if (r3 == 0) goto L2e
            boolean r3 = r0.ArtificialStackFrames
            if (r3 != 0) goto L2e
            r3 = 0
            int r3 = (r27 > r3 ? 1 : (r27 == r3 ? 0 : -1))
            if (r3 == 0) goto L2e
            long r3 = r0.WakelockPlusApiCompanionExternalSyntheticLambda1
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L24
            goto L2b
        L24:
            long r1 = r1 + r27
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 > 0) goto L2b
            goto L2e
        L2b:
            r16 = r5
            goto L30
        L2e:
            r16 = r1
        L30:
            java.lang.Object r4 = androidx.media3.common.Timeline.Window.IsEnabledMessage
            androidx.media3.common.MediaItem r5 = r0.ToggleMessage
            java.lang.Object r6 = r0.WakelockPlusApiCompanion
            long r7 = r0.WakelockPlusApiCompanioncodec2
            long r9 = r0.CoroutineDebuggingKt
            long r11 = r0.FlutterError
            boolean r13 = r0.ToggleMessageCompanion
            boolean r14 = r0.IsEnabledMessage
            androidx.media3.common.MediaItem$LiveConfiguration r15 = r0.Messages_gKt
            long r1 = r0.WakelockPlusApiCompanionExternalSyntheticLambda1
            r18 = r1
            r20 = 0
            r21 = 0
            long r1 = r0.WakelockPlusApiCompanionExternalSyntheticLambda0
            r22 = r1
            r3 = r26
            androidx.media3.common.Timeline$Window r1 = r3.ColorUtils(r4, r5, r6, r7, r9, r11, r13, r14, r15, r16, r18, r20, r21, r22)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.SinglePeriodTimeline.IsEnabledMessageCompanion(int, androidx.media3.common.Timeline$Window, long):androidx.media3.common.Timeline$Window");
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Period IsEnabledMessage(int i, Timeline.Period period, boolean z) {
        Assertions.ColorUtilsCompanion(i, 1);
        return period.IsEnabledMessageCompanion(null, z ? ColorUtils : null, 0, this.WakelockPlusApi, -this.WakelockPlusApiCompanionExternalSyntheticLambda0, AdPlaybackState.IsEnabledMessage, false);
    }

    @Override // androidx.media3.common.Timeline
    public final int ColorUtils(Object obj) {
        return ColorUtils.equals(obj) ? 0 : -1;
    }

    @Override // androidx.media3.common.Timeline
    public final Object ColorUtils(int i) {
        Assertions.ColorUtilsCompanion(i, 1);
        return ColorUtils;
    }
}
