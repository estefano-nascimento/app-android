package androidx.compose.material3;

import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/MenuItemColors;", "", "Landroidx/compose/ui/graphics/Color;", "p0", "p1", "p2", "p3", "p4", "p5", "<init>", "(JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessage", "J", "FlutterError", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "ColorUtils", "Messages_gKt", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MenuItemColors {
    final long ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final long IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final long FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    final long ToggleMessageCompanion;

    private MenuItemColors(long j, long j2, long j3, long j4, long j5, long j6) {
        this.IsEnabledMessage = j;
        this.ColorUtilsCompanion = j2;
        this.ToggleMessageCompanion = j3;
        this.IsEnabledMessageCompanion = j4;
        this.FlutterError = j5;
        this.ColorUtils = j6;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || !(p0 instanceof MenuItemColors)) {
            return false;
        }
        MenuItemColors menuItemColors = (MenuItemColors) p0;
        return Color.ColorUtils(this.IsEnabledMessage, menuItemColors.IsEnabledMessage) && Color.ColorUtils(this.ColorUtilsCompanion, menuItemColors.ColorUtilsCompanion) && Color.ColorUtils(this.ToggleMessageCompanion, menuItemColors.ToggleMessageCompanion) && Color.ColorUtils(this.IsEnabledMessageCompanion, menuItemColors.IsEnabledMessageCompanion) && Color.ColorUtils(this.FlutterError, menuItemColors.FlutterError) && Color.ColorUtils(this.ColorUtils, menuItemColors.ColorUtils);
    }

    public final int hashCode() {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtilsCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda03 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessageCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda04 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessageCompanion);
        return (((((((((iWakelockPlusApiCompanionExternalSyntheticLambda0 * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda02) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda03) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda04) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.FlutterError)) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtils);
    }

    public /* synthetic */ MenuItemColors(long j, long j2, long j3, long j4, long j5, long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6);
    }
}
