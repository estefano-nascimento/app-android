package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0019J%\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0019R\u0017\u0010\u001d\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0017\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR\u0017\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0017\u0010\u001e\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u001cR\u0017\u0010 \u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u0017\u0010\u001f\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b!\u0010\u001cR\u0017\u0010\"\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0017\u0010!\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0017\u0010#\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b#\u0010\u001c\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/DefaultSliderColors;", "Landroidx/compose/material/SliderColors;", "Landroidx/compose/ui/graphics/Color;", "p0", "p1", "p2", "p3", "p4", "p5", "p6", "p7", "p8", "p9", "<init>", "(JJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/runtime/State;", "ColorUtils", "(ZLandroidx/compose/runtime/Composer;)Landroidx/compose/runtime/State;", "(ZZLandroidx/compose/runtime/Composer;)Landroidx/compose/runtime/State;", "IsEnabledMessageCompanion", "IsEnabledMessage", "J", "ColorUtilsCompanion", "FlutterError", "ToggleMessage", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "WakelockPlusApi", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DefaultSliderColors implements SliderColors {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final long ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;
    private final long IsEnabledMessageCompanion;
    private final long Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final long ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final long WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final long WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final long ToggleMessage;

    private DefaultSliderColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        this.Messages_gKt = j;
        this.ToggleMessage = j2;
        this.ColorUtils = j3;
        this.WakelockPlusApiCompanion = j4;
        this.IsEnabledMessage = j5;
        this.ToggleMessageCompanion = j6;
        this.ColorUtilsCompanion = j7;
        this.WakelockPlusApi = j8;
        this.IsEnabledMessageCompanion = j9;
        this.FlutterError = j10;
    }

    @Override // androidx.compose.material.SliderColors
    public final State<Color> ColorUtils(boolean z, Composer composer) {
        composer.IsEnabledMessage(-1733795637);
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(z ? this.Messages_gKt : this.ToggleMessage), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.SliderColors
    public final State<Color> IsEnabledMessageCompanion(boolean z, boolean z2, Composer composer) {
        long j;
        composer.IsEnabledMessage(1575395620);
        if (z) {
            j = z2 ? this.ColorUtils : this.WakelockPlusApiCompanion;
        } else {
            j = z2 ? this.IsEnabledMessage : this.ToggleMessageCompanion;
        }
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.SliderColors
    public final State<Color> ColorUtils(boolean z, boolean z2, Composer composer) {
        long j;
        composer.IsEnabledMessage(-1491563694);
        if (z) {
            j = z2 ? this.ColorUtilsCompanion : this.WakelockPlusApi;
        } else {
            j = z2 ? this.IsEnabledMessageCompanion : this.FlutterError;
        }
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || getClass() != p0.getClass()) {
            return false;
        }
        DefaultSliderColors defaultSliderColors = (DefaultSliderColors) p0;
        return Color.ColorUtils(this.Messages_gKt, defaultSliderColors.Messages_gKt) && Color.ColorUtils(this.ToggleMessage, defaultSliderColors.ToggleMessage) && Color.ColorUtils(this.ColorUtils, defaultSliderColors.ColorUtils) && Color.ColorUtils(this.WakelockPlusApiCompanion, defaultSliderColors.WakelockPlusApiCompanion) && Color.ColorUtils(this.IsEnabledMessage, defaultSliderColors.IsEnabledMessage) && Color.ColorUtils(this.ToggleMessageCompanion, defaultSliderColors.ToggleMessageCompanion) && Color.ColorUtils(this.ColorUtilsCompanion, defaultSliderColors.ColorUtilsCompanion) && Color.ColorUtils(this.WakelockPlusApi, defaultSliderColors.WakelockPlusApi) && Color.ColorUtils(this.IsEnabledMessageCompanion, defaultSliderColors.IsEnabledMessageCompanion) && Color.ColorUtils(this.FlutterError, defaultSliderColors.FlutterError);
    }

    public final int hashCode() {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.Messages_gKt);
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda03 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtils);
        int iWakelockPlusApiCompanionExternalSyntheticLambda04 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda05 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda06 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessageCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda07 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtilsCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda08 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApi);
        return (((((((((((((((((iWakelockPlusApiCompanionExternalSyntheticLambda0 * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda02) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda03) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda04) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda05) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda06) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda07) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda08) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessageCompanion)) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.FlutterError);
    }

    public /* synthetic */ DefaultSliderColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10);
    }
}
