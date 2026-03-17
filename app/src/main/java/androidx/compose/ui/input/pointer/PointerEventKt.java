package androidx.compose.ui.input.pointer;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.unit.IntSize;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001e\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\f\u001a$\u0010\b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rø\u0001\u0000¢\u0006\u0004\b\b\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\u0010*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0011\u0010\u0013\u001a\u00020\u0010*\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u001b\u0010\u0005\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0014\u001a\u0011\u0010\u0015\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0003\u001a\u0011\u0010\u0016\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputChange;", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/input/pointer/PointerInputChange;)Z", "FlutterError", "ColorUtils", "IsEnabledMessage", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/input/pointer/PointerInputChange;)V", "Landroidx/compose/ui/unit/IntSize;", "p0", "(Landroidx/compose/ui/input/pointer/PointerInputChange;J)Z", "Landroidx/compose/ui/geometry/Size;", "p1", "(Landroidx/compose/ui/input/pointer/PointerInputChange;JJ)Z", "Landroidx/compose/ui/geometry/Offset;", "WakelockPlusApiCompanion", "(Landroidx/compose/ui/input/pointer/PointerInputChange;)J", "ToggleMessageCompanion", "(Landroidx/compose/ui/input/pointer/PointerInputChange;Z)J", "ToggleMessage", "Messages_gKt"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PointerEventKt {
    public static final boolean ColorUtilsCompanion(PointerInputChange pointerInputChange) {
        return (pointerInputChange.ColorUtilsCompanion.ColorUtils || pointerInputChange.ColorUtilsCompanion.IsEnabledMessageCompanion || pointerInputChange.getWakelockPlusApi() || !pointerInputChange.getToggleMessageCompanion()) ? false : true;
    }

    public static final boolean FlutterError(PointerInputChange pointerInputChange) {
        return !pointerInputChange.getWakelockPlusApi() && pointerInputChange.getToggleMessageCompanion();
    }

    public static final boolean ColorUtils(PointerInputChange pointerInputChange) {
        return (pointerInputChange.ColorUtilsCompanion.ColorUtils || pointerInputChange.ColorUtilsCompanion.IsEnabledMessageCompanion || !pointerInputChange.getWakelockPlusApi() || pointerInputChange.getToggleMessageCompanion()) ? false : true;
    }

    public static final boolean IsEnabledMessage(PointerInputChange pointerInputChange) {
        return pointerInputChange.getWakelockPlusApi() && !pointerInputChange.getToggleMessageCompanion();
    }

    public static final boolean ToggleMessage(PointerInputChange pointerInputChange) {
        long jColorUtils = ColorUtils(pointerInputChange, false);
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        return !Offset.FlutterError(jColorUtils, Offset.Companion.IsEnabledMessageCompanion());
    }

    public static final boolean Messages_gKt(PointerInputChange pointerInputChange) {
        long jColorUtils = ColorUtils(pointerInputChange, true);
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        return !Offset.FlutterError(jColorUtils, Offset.Companion.IsEnabledMessageCompanion());
    }

    public static final long WakelockPlusApiCompanion(PointerInputChange pointerInputChange) {
        return ColorUtils(pointerInputChange, false);
    }

    public static final long ToggleMessageCompanion(PointerInputChange pointerInputChange) {
        return ColorUtils(pointerInputChange, true);
    }

    private static final long ColorUtils(PointerInputChange pointerInputChange, boolean z) {
        long jColorUtilsCompanion = Offset.ColorUtilsCompanion(pointerInputChange.getIsEnabledMessage(), pointerInputChange.getWakelockPlusApiCompanion());
        if (z) {
            return jColorUtilsCompanion;
        }
        if (!pointerInputChange.ColorUtilsCompanion.ColorUtils && !pointerInputChange.ColorUtilsCompanion.IsEnabledMessageCompanion) {
            return jColorUtilsCompanion;
        }
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        return Offset.Companion.IsEnabledMessageCompanion();
    }

    @Deprecated(message = "Use consume() instead", replaceWith = @ReplaceWith(expression = "consume()", imports = {}))
    public static final void IsEnabledMessageCompanion(PointerInputChange pointerInputChange) {
        pointerInputChange.ColorUtilsCompanion.ColorUtils = true;
        pointerInputChange.ColorUtilsCompanion.IsEnabledMessageCompanion = true;
    }

    @Deprecated(message = "Use isOutOfBounds() that supports minimum touch target", replaceWith = @ReplaceWith(expression = "this.isOutOfBounds(size, extendedTouchPadding)", imports = {}))
    public static final boolean IsEnabledMessage(PointerInputChange pointerInputChange, long j) {
        long isEnabledMessage = pointerInputChange.getIsEnabledMessage();
        float fToggleMessage = Offset.ToggleMessage(isEnabledMessage);
        float fMessages_gKt = Offset.Messages_gKt(isEnabledMessage);
        return fToggleMessage < 0.0f || fToggleMessage > ((float) IntSize.ColorUtilsCompanion(j)) || fMessages_gKt < 0.0f || fMessages_gKt > ((float) IntSize.IsEnabledMessageCompanion(j));
    }

    public static final boolean IsEnabledMessageCompanion(PointerInputChange pointerInputChange, long j, long j2) {
        int wakelockPlusApiCompanionExternalSyntheticLambda0 = pointerInputChange.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        PointerType.Companion companion = PointerType.INSTANCE;
        if (!PointerType.ColorUtils(wakelockPlusApiCompanionExternalSyntheticLambda0, PointerType.Companion.IsEnabledMessageCompanion())) {
            return IsEnabledMessage(pointerInputChange, j);
        }
        long isEnabledMessage = pointerInputChange.getIsEnabledMessage();
        float fToggleMessage = Offset.ToggleMessage(isEnabledMessage);
        float fMessages_gKt = Offset.Messages_gKt(isEnabledMessage);
        return fToggleMessage < (-Size.IsEnabledMessage(j2)) || fToggleMessage > ((float) IntSize.ColorUtilsCompanion(j)) + Size.IsEnabledMessage(j2) || fMessages_gKt < (-Size.FlutterError(j2)) || fMessages_gKt > ((float) IntSize.IsEnabledMessageCompanion(j)) + Size.FlutterError(j2);
    }
}
