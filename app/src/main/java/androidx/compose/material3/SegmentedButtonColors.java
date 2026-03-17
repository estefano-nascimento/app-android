package androidx.compose.material3;

import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0011H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0011H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0013J\"\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0011H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0012\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0015\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u0014\u0010\u0014\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u0014\u0010\u001b\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010!\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0014\u0010\"\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u0014\u0010 \u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b!\u0010\u001cR\u0014\u0010$\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b#\u0010\u001cR\u0014\u0010#\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b$\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/SegmentedButtonColors;", "", "Landroidx/compose/ui/graphics/Color;", "p0", "p1", "p2", "p3", "p4", "p5", "p6", "p7", "p8", "p9", "p10", "p11", "<init>", "(JJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "ColorUtilsCompanion", "(ZZ)J", "IsEnabledMessage", "FlutterError", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessageCompanion", "J", "ColorUtils", "ToggleMessage", "WakelockPlusApi", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "Messages_gKt", "WakelockPlusApiCompanioncodec2", "ArtificialStackFrames"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SegmentedButtonColors {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final long WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final long ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;
    private final long Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final long WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final long WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final long ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final long ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final long ArtificialStackFrames;

    private SegmentedButtonColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12) {
        this.FlutterError = j;
        this.ColorUtils = j2;
        this.ColorUtilsCompanion = j3;
        this.ArtificialStackFrames = j4;
        this.WakelockPlusApiCompanioncodec2 = j5;
        this.ToggleMessageCompanion = j6;
        this.IsEnabledMessageCompanion = j7;
        this.WakelockPlusApi = j8;
        this.IsEnabledMessage = j9;
        this.Messages_gKt = j10;
        this.ToggleMessage = j11;
        this.WakelockPlusApiCompanion = j12;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || getClass() != p0.getClass()) {
            return false;
        }
        SegmentedButtonColors segmentedButtonColors = (SegmentedButtonColors) p0;
        return Color.ColorUtils(this.ColorUtilsCompanion, segmentedButtonColors.ColorUtilsCompanion) && Color.ColorUtils(this.ColorUtils, segmentedButtonColors.ColorUtils) && Color.ColorUtils(this.FlutterError, segmentedButtonColors.FlutterError) && Color.ColorUtils(this.ToggleMessageCompanion, segmentedButtonColors.ToggleMessageCompanion) && Color.ColorUtils(this.WakelockPlusApiCompanioncodec2, segmentedButtonColors.WakelockPlusApiCompanioncodec2) && Color.ColorUtils(this.ArtificialStackFrames, segmentedButtonColors.ArtificialStackFrames) && Color.ColorUtils(this.IsEnabledMessage, segmentedButtonColors.IsEnabledMessage) && Color.ColorUtils(this.WakelockPlusApi, segmentedButtonColors.WakelockPlusApi) && Color.ColorUtils(this.IsEnabledMessageCompanion, segmentedButtonColors.IsEnabledMessageCompanion) && Color.ColorUtils(this.WakelockPlusApiCompanion, segmentedButtonColors.WakelockPlusApiCompanion) && Color.ColorUtils(this.ToggleMessage, segmentedButtonColors.ToggleMessage) && Color.ColorUtils(this.Messages_gKt, segmentedButtonColors.Messages_gKt);
    }

    public final int hashCode() {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtilsCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtils);
        int iWakelockPlusApiCompanionExternalSyntheticLambda03 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.FlutterError);
        int iWakelockPlusApiCompanionExternalSyntheticLambda04 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessageCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda05 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanioncodec2);
        int iWakelockPlusApiCompanionExternalSyntheticLambda06 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ArtificialStackFrames);
        int iWakelockPlusApiCompanionExternalSyntheticLambda07 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda08 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApi);
        int iWakelockPlusApiCompanionExternalSyntheticLambda09 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessageCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda010 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanion);
        return (((((((((((((((((((((iWakelockPlusApiCompanionExternalSyntheticLambda0 * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda02) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda03) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda04) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda05) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda06) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda07) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda08) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda09) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda010) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessage)) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.Messages_gKt);
    }

    public final long FlutterError(boolean p0, boolean p1) {
        if (p0 && p1) {
            return this.ColorUtils;
        }
        return (!p0 || p1) ? (p0 || !p1) ? this.ToggleMessage : this.WakelockPlusApi : this.WakelockPlusApiCompanioncodec2;
    }

    public final long IsEnabledMessage(boolean p0, boolean p1) {
        if (p0 && p1) {
            return this.FlutterError;
        }
        return (!p0 || p1) ? (p0 || !p1) ? this.Messages_gKt : this.IsEnabledMessageCompanion : this.ArtificialStackFrames;
    }

    public final long ColorUtilsCompanion(boolean p0, boolean p1) {
        if (p0 && p1) {
            return this.ColorUtilsCompanion;
        }
        return (!p0 || p1) ? (p0 || !p1) ? this.WakelockPlusApiCompanion : this.IsEnabledMessage : this.ToggleMessageCompanion;
    }

    public /* synthetic */ SegmentedButtonColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12);
    }
}
