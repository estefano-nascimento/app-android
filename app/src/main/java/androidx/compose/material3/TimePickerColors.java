package androidx.compose.material3;

import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\u00020\u00028\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001e\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0017\u0010\u001b\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0017\u0010 \u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR\u001d\u0010\"\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u001cR\u0017\u0010#\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0017\u0010$\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\"\u0010\u001aR\u0017\u0010%\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b \u0010\u001aR\u0017\u0010'\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b&\u0010\u001aR\u001d\u0010&\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b(\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010(\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b%\u0010\u001aR\u0017\u0010\u0019\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b$\u0010\u001aR\u0017\u0010)\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b'\u0010\u001aR\u0017\u0010\u001f\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b#\u0010\u001a\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/TimePickerColors;", "", "Landroidx/compose/ui/graphics/Color;", "p0", "p1", "p2", "p3", "p4", "p5", "p6", "p7", "p8", "p9", "p10", "p11", "p12", "p13", "<init>", "(JJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ArtificialStackFrames", "J", "ColorUtils", "()J", "FlutterError", "ColorUtilsCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda0", "IsEnabledMessageCompanion", "WakelockPlusApiCompanioncodec2", "IsEnabledMessage", "WakelockPlusApi", "ToggleMessage", "Messages_gKt", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCodec"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TimePickerColors {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final long FlutterError;
    final long ColorUtils;
    final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final long WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final long ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final long Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    final long WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    final long ArtificialStackFrames;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    final long WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    final long WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    final long WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final long ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final long IsEnabledMessage;

    private TimePickerColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14) {
        this.FlutterError = j;
        this.ToggleMessageCompanion = j2;
        this.IsEnabledMessageCompanion = j3;
        this.IsEnabledMessage = j4;
        this.ColorUtilsCompanion = j5;
        this.ColorUtils = j6;
        this.WakelockPlusApi = j7;
        this.Messages_gKt = j8;
        this.ToggleMessage = j9;
        this.WakelockPlusApiCompanion = j10;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j11;
        this.WakelockPlusApiCodec = j12;
        this.ArtificialStackFrames = j13;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = j14;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || getClass() != p0.getClass()) {
            return false;
        }
        TimePickerColors timePickerColors = (TimePickerColors) p0;
        return Color.ColorUtils(this.FlutterError, timePickerColors.FlutterError) && Color.ColorUtils(this.ToggleMessageCompanion, timePickerColors.ToggleMessageCompanion) && Color.ColorUtils(this.IsEnabledMessageCompanion, timePickerColors.IsEnabledMessageCompanion) && Color.ColorUtils(this.IsEnabledMessage, timePickerColors.IsEnabledMessage) && Color.ColorUtils(this.WakelockPlusApi, timePickerColors.WakelockPlusApi) && Color.ColorUtils(this.Messages_gKt, timePickerColors.Messages_gKt) && Color.ColorUtils(this.ToggleMessage, timePickerColors.ToggleMessage) && Color.ColorUtils(this.WakelockPlusApiCompanion, timePickerColors.WakelockPlusApiCompanion) && Color.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda1, timePickerColors.WakelockPlusApiCompanionExternalSyntheticLambda1) && Color.ColorUtils(this.WakelockPlusApiCodec, timePickerColors.WakelockPlusApiCodec) && Color.ColorUtils(this.ArtificialStackFrames, timePickerColors.ArtificialStackFrames) && Color.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0, timePickerColors.WakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    public final int hashCode() {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.FlutterError);
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessageCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda03 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessageCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda04 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda05 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApi);
        int iWakelockPlusApiCompanionExternalSyntheticLambda06 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.Messages_gKt);
        int iWakelockPlusApiCompanionExternalSyntheticLambda07 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda08 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda09 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        int iWakelockPlusApiCompanionExternalSyntheticLambda010 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCodec);
        return (((((((((((((((((((((iWakelockPlusApiCompanionExternalSyntheticLambda0 * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda02) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda03) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda04) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda05) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda06) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda07) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda08) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda09) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda010) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ArtificialStackFrames)) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final long getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final long getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final long getFlutterError() {
        return this.FlutterError;
    }

    public /* synthetic */ TimePickerColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14);
    }
}
