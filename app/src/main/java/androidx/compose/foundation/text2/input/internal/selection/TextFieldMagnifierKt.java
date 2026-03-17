package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.SelectionManagerKt;
import androidx.compose.foundation.text2.input.internal.TextLayoutState;
import androidx.compose.foundation.text2.input.internal.TextLayoutStateKt;
import androidx.compose.foundation.text2.input.internal.TransformedTextFieldState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a2\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "p0", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;", "p1", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "p2", "Landroidx/compose/ui/unit/IntSize;", "p3", "Landroidx/compose/ui/geometry/Offset;", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;Landroidx/compose/foundation/text2/input/internal/TextLayoutState;J)J"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextFieldMagnifierKt {
    public static final long IsEnabledMessageCompanion(TransformedTextFieldState transformedTextFieldState, TextFieldSelectionState textFieldSelectionState, TextLayoutState textLayoutState, long j) {
        int iMessages_gKt;
        long jMessages_gKt = textFieldSelectionState.Messages_gKt();
        if (OffsetKt.ColorUtilsCompanion(jMessages_gKt) || transformedTextFieldState.ColorUtils().length() == 0) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        long colorUtilsCompanion = transformedTextFieldState.ColorUtils().getColorUtilsCompanion();
        Handle handleColorUtils = textFieldSelectionState.ColorUtils();
        int i = handleColorUtils == null ? -1 : WhenMappings.$EnumSwitchMapping$0[handleColorUtils.ordinal()];
        if (i == -1) {
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        if (i == 1 || i == 2) {
            iMessages_gKt = TextRange.Messages_gKt(colorUtilsCompanion);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iMessages_gKt = TextRange.IsEnabledMessage(colorUtilsCompanion);
        }
        TextLayoutResult textLayoutResultIsEnabledMessageCompanion = textLayoutState.IsEnabledMessageCompanion();
        if (textLayoutResultIsEnabledMessageCompanion == null) {
            Offset.Companion companion3 = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        float fToggleMessage = Offset.ToggleMessage(jMessages_gKt);
        int iWakelockPlusApiCompanion = textLayoutResultIsEnabledMessageCompanion.FlutterError.WakelockPlusApiCompanion(iMessages_gKt);
        float fWakelockPlusApi = textLayoutResultIsEnabledMessageCompanion.FlutterError.WakelockPlusApi(iWakelockPlusApiCompanion);
        float fToggleMessage2 = textLayoutResultIsEnabledMessageCompanion.FlutterError.ToggleMessage(iWakelockPlusApiCompanion);
        float fCoerceIn = RangesKt.coerceIn(fToggleMessage, Math.min(fWakelockPlusApi, fToggleMessage2), Math.max(fWakelockPlusApi, fToggleMessage2));
        if (Math.abs(fToggleMessage - fCoerceIn) > IntSize.ColorUtilsCompanion(j) / 2) {
            Offset.Companion companion4 = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        float fWakelockPlusApiCompanionExternalSyntheticLambda0 = textLayoutResultIsEnabledMessageCompanion.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0(iWakelockPlusApiCompanion);
        long jColorUtils = OffsetKt.ColorUtils(fCoerceIn, ((textLayoutResultIsEnabledMessageCompanion.FlutterError.ToggleMessageCompanion(iWakelockPlusApiCompanion) - fWakelockPlusApiCompanionExternalSyntheticLambda0) / 2.0f) + fWakelockPlusApiCompanionExternalSyntheticLambda0);
        LayoutCoordinates layoutCoordinatesIsEnabledMessage = textLayoutState.IsEnabledMessage();
        if (layoutCoordinatesIsEnabledMessage != null) {
            if (!layoutCoordinatesIsEnabledMessage.Messages_gKt()) {
                layoutCoordinatesIsEnabledMessage = null;
            }
            if (layoutCoordinatesIsEnabledMessage != null) {
                jColorUtils = TextLayoutStateKt.ColorUtils(jColorUtils, SelectionManagerKt.ColorUtilsCompanion(layoutCoordinatesIsEnabledMessage));
            }
        }
        return TextLayoutStateKt.IsEnabledMessage(textLayoutState, jColorUtils);
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Handle.values().length];
            try {
                iArr[Handle.Cursor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Handle.SelectionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Handle.SelectionEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
