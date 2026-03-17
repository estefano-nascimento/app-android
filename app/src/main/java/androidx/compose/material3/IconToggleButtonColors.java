package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u000f\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\r\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/IconToggleButtonColors;", "", "Landroidx/compose/ui/graphics/Color;", "p0", "p1", "p2", "p3", "p4", "p5", "<init>", "(JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Landroidx/compose/runtime/State;", "ColorUtils", "(ZZLandroidx/compose/runtime/Composer;)Landroidx/compose/runtime/State;", "FlutterError", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtilsCompanion", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IconToggleButtonColors {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final long IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;
    private final long IsEnabledMessageCompanion;
    private final long Messages_gKt;

    private IconToggleButtonColors(long j, long j2, long j3, long j4, long j5, long j6) {
        this.ColorUtils = j;
        this.ColorUtilsCompanion = j2;
        this.IsEnabledMessage = j3;
        this.Messages_gKt = j4;
        this.FlutterError = j5;
        this.IsEnabledMessageCompanion = j6;
    }

    public final State<Color> ColorUtils(boolean z, boolean z2, Composer composer) {
        long j;
        composer.IsEnabledMessage(1175394478);
        if (z) {
            j = !z2 ? this.ColorUtils : this.FlutterError;
        } else {
            j = this.IsEnabledMessage;
        }
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    public final State<Color> FlutterError(boolean z, boolean z2, Composer composer) {
        long j;
        composer.IsEnabledMessage(1340854054);
        if (z) {
            j = !z2 ? this.ColorUtilsCompanion : this.IsEnabledMessageCompanion;
        } else {
            j = this.Messages_gKt;
        }
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || !(p0 instanceof IconToggleButtonColors)) {
            return false;
        }
        IconToggleButtonColors iconToggleButtonColors = (IconToggleButtonColors) p0;
        return Color.ColorUtils(this.ColorUtils, iconToggleButtonColors.ColorUtils) && Color.ColorUtils(this.ColorUtilsCompanion, iconToggleButtonColors.ColorUtilsCompanion) && Color.ColorUtils(this.IsEnabledMessage, iconToggleButtonColors.IsEnabledMessage) && Color.ColorUtils(this.Messages_gKt, iconToggleButtonColors.Messages_gKt) && Color.ColorUtils(this.FlutterError, iconToggleButtonColors.FlutterError) && Color.ColorUtils(this.IsEnabledMessageCompanion, iconToggleButtonColors.IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtils);
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtilsCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda03 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda04 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.Messages_gKt);
        return (((((((((iWakelockPlusApiCompanionExternalSyntheticLambda0 * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda02) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda03) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda04) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.FlutterError)) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessageCompanion);
    }

    public /* synthetic */ IconToggleButtonColors(long j, long j2, long j3, long j4, long j5, long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6);
    }
}
