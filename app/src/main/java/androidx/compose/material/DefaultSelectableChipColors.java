package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u0011R\u0017\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0017\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0017\u0010\u001c\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u0017\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0017\u0010\u001e\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0017\u0010\u001d\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR\u0017\u0010 \u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0017\u0010\u001f\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b \u0010\u001a\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/DefaultSelectableChipColors;", "Landroidx/compose/material/SelectableChipColors;", "Landroidx/compose/ui/graphics/Color;", "p0", "p1", "p2", "p3", "p4", "p5", "p6", "p7", "p8", "<init>", "(JJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Landroidx/compose/runtime/State;", "FlutterError", "(ZZLandroidx/compose/runtime/Composer;)Landroidx/compose/runtime/State;", "IsEnabledMessageCompanion", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtilsCompanion", "J", "ColorUtils", "IsEnabledMessage", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "WakelockPlusApi", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DefaultSelectableChipColors implements SelectableChipColors {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final long FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final long ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final long WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final long WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final long ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final long ToggleMessage;

    private DefaultSelectableChipColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9) {
        this.ColorUtils = j;
        this.ColorUtilsCompanion = j2;
        this.WakelockPlusApiCompanion = j3;
        this.IsEnabledMessage = j4;
        this.FlutterError = j5;
        this.IsEnabledMessageCompanion = j6;
        this.ToggleMessageCompanion = j7;
        this.ToggleMessage = j8;
        this.WakelockPlusApi = j9;
    }

    @Override // androidx.compose.material.SelectableChipColors
    public final State<Color> FlutterError(boolean z, boolean z2, Composer composer) {
        long j;
        composer.IsEnabledMessage(-403836585);
        if (z) {
            j = !z2 ? this.ColorUtils : this.ToggleMessageCompanion;
        } else {
            j = this.IsEnabledMessage;
        }
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.SelectableChipColors
    public final State<Color> IsEnabledMessageCompanion(boolean z, boolean z2, Composer composer) {
        long j;
        composer.IsEnabledMessage(2025240134);
        if (z) {
            j = !z2 ? this.ColorUtilsCompanion : this.ToggleMessage;
        } else {
            j = this.FlutterError;
        }
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.SelectableChipColors
    public final State<Color> ColorUtilsCompanion(boolean z, boolean z2, Composer composer) {
        long j;
        composer.IsEnabledMessage(189838188);
        if (z) {
            j = !z2 ? this.WakelockPlusApiCompanion : this.WakelockPlusApi;
        } else {
            j = this.IsEnabledMessageCompanion;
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
        DefaultSelectableChipColors defaultSelectableChipColors = (DefaultSelectableChipColors) p0;
        return Color.ColorUtils(this.ColorUtils, defaultSelectableChipColors.ColorUtils) && Color.ColorUtils(this.ColorUtilsCompanion, defaultSelectableChipColors.ColorUtilsCompanion) && Color.ColorUtils(this.WakelockPlusApiCompanion, defaultSelectableChipColors.WakelockPlusApiCompanion) && Color.ColorUtils(this.IsEnabledMessage, defaultSelectableChipColors.IsEnabledMessage) && Color.ColorUtils(this.FlutterError, defaultSelectableChipColors.FlutterError) && Color.ColorUtils(this.IsEnabledMessageCompanion, defaultSelectableChipColors.IsEnabledMessageCompanion) && Color.ColorUtils(this.ToggleMessageCompanion, defaultSelectableChipColors.ToggleMessageCompanion) && Color.ColorUtils(this.ToggleMessage, defaultSelectableChipColors.ToggleMessage) && Color.ColorUtils(this.WakelockPlusApi, defaultSelectableChipColors.WakelockPlusApi);
    }

    public final int hashCode() {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtils);
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtilsCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda03 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda04 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda05 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.FlutterError);
        int iWakelockPlusApiCompanionExternalSyntheticLambda06 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessageCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda07 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessageCompanion);
        return (((((((((((((((iWakelockPlusApiCompanionExternalSyntheticLambda0 * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda02) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda03) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda04) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda05) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda06) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda07) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessage)) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApi);
    }

    public /* synthetic */ DefaultSelectableChipColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8, j9);
    }
}
