package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\fJ\u001a\u0010\u000f\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0017\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/DefaultButtonColors;", "Landroidx/compose/material/ButtonColors;", "Landroidx/compose/ui/graphics/Color;", "p0", "p1", "p2", "p3", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Landroidx/compose/runtime/State;", "IsEnabledMessage", "(ZLandroidx/compose/runtime/Composer;)Landroidx/compose/runtime/State;", "IsEnabledMessageCompanion", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtils", "J", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DefaultButtonColors implements ButtonColors {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final long ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long FlutterError;

    private DefaultButtonColors(long j, long j2, long j3, long j4) {
        this.IsEnabledMessageCompanion = j;
        this.FlutterError = j2;
        this.ColorUtils = j3;
        this.IsEnabledMessage = j4;
    }

    @Override // androidx.compose.material.ButtonColors
    public final State<Color> IsEnabledMessage(boolean z, Composer composer) {
        composer.IsEnabledMessage(-655254499);
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(z ? this.IsEnabledMessageCompanion : this.ColorUtils), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.ButtonColors
    public final State<Color> IsEnabledMessageCompanion(boolean z, Composer composer) {
        composer.IsEnabledMessage(-2133647540);
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(z ? this.FlutterError : this.IsEnabledMessage), composer, 0);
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
        DefaultButtonColors defaultButtonColors = (DefaultButtonColors) p0;
        return Color.ColorUtils(this.IsEnabledMessageCompanion, defaultButtonColors.IsEnabledMessageCompanion) && Color.ColorUtils(this.FlutterError, defaultButtonColors.FlutterError) && Color.ColorUtils(this.ColorUtils, defaultButtonColors.ColorUtils) && Color.ColorUtils(this.IsEnabledMessage, defaultButtonColors.IsEnabledMessage);
    }

    public final int hashCode() {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessageCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.FlutterError);
        return (((((iWakelockPlusApiCompanionExternalSyntheticLambda0 * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda02) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtils)) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage);
    }

    public /* synthetic */ DefaultButtonColors(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4);
    }
}
