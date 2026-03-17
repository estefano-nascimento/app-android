package androidx.compose.material;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/DefaultRadioButtonColors;", "Landroidx/compose/material/RadioButtonColors;", "Landroidx/compose/ui/graphics/Color;", "p0", "p1", "p2", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/runtime/State;", "IsEnabledMessage", "(ZZLandroidx/compose/runtime/Composer;)Landroidx/compose/runtime/State;", "FlutterError", "J", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DefaultRadioButtonColors implements RadioButtonColors {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final long IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long IsEnabledMessageCompanion;

    private DefaultRadioButtonColors(long j, long j2, long j3) {
        this.IsEnabledMessage = j;
        this.IsEnabledMessageCompanion = j2;
        this.ColorUtilsCompanion = j3;
    }

    @Override // androidx.compose.material.RadioButtonColors
    public final State<Color> IsEnabledMessage(boolean z, boolean z2, Composer composer) {
        long j;
        State<Color> stateIsEnabledMessageCompanion;
        composer.IsEnabledMessage(1243421834);
        if (z) {
            j = !z2 ? this.IsEnabledMessageCompanion : this.IsEnabledMessage;
        } else {
            j = this.ColorUtilsCompanion;
        }
        long j2 = j;
        if (z) {
            composer.IsEnabledMessage(-1052799107);
            stateIsEnabledMessageCompanion = SingleValueAnimationKt.ColorUtilsCompanion(j2, AnimationSpecKt.ColorUtilsCompanion(100, 0, (Easing) null, 6), null, composer, 48, 12);
            composer.Messages_gKt();
        } else {
            composer.IsEnabledMessage(-1052799002);
            stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j2), composer, 0);
            composer.Messages_gKt();
        }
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
        DefaultRadioButtonColors defaultRadioButtonColors = (DefaultRadioButtonColors) p0;
        return Color.ColorUtils(this.IsEnabledMessage, defaultRadioButtonColors.IsEnabledMessage) && Color.ColorUtils(this.IsEnabledMessageCompanion, defaultRadioButtonColors.IsEnabledMessageCompanion) && Color.ColorUtils(this.ColorUtilsCompanion, defaultRadioButtonColors.ColorUtilsCompanion);
    }

    public final int hashCode() {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage);
        return (((iWakelockPlusApiCompanionExternalSyntheticLambda0 * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessageCompanion)) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtilsCompanion);
    }

    public /* synthetic */ DefaultRadioButtonColors(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3);
    }
}
