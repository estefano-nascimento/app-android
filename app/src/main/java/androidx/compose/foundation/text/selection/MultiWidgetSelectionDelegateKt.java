package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.unit.IntSize;
import java.util.Comparator;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a6\u0010\u0005\u001a\u00020\u000b*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\f\u001a#\u0010\u000e\u001a\u00020\r*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a;\u0010\u0005\u001a\u00020\u0004*\u00020\u00102\u0016\u0010\u0001\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0011j\b\u0012\u0004\u0012\u00020\t`\u00122\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/geometry/Offset;", "p0", "Landroidx/compose/ui/text/TextLayoutResult;", "p1", "", "ColorUtils", "(JLandroidx/compose/ui/text/TextLayoutResult;)I", "Landroidx/compose/foundation/text/selection/SelectionLayoutBuilder;", "p2", "", "p3", "", "(Landroidx/compose/foundation/text/selection/SelectionLayoutBuilder;Landroidx/compose/ui/text/TextLayoutResult;JJJ)V", "Landroidx/compose/foundation/text/selection/Direction;", "FlutterError", "(Landroidx/compose/foundation/text/selection/SelectionLayoutBuilder;JJ)Landroidx/compose/foundation/text/selection/Direction;", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "Ljava/util/Comparator;", "Lkotlin/ColorUtilsCompanion;", "(Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;Ljava/util/Comparator;JI)I"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MultiWidgetSelectionDelegateKt {
    public static final void ColorUtils(SelectionLayoutBuilder selectionLayoutBuilder, TextLayoutResult textLayoutResult, long j, long j2, long j3) {
        Direction direction;
        Direction direction2;
        Direction directionIsEnabledMessageCompanion;
        Direction direction3;
        Direction direction4;
        Direction direction5;
        Direction direction6;
        int iColorUtils;
        int iColorUtils2;
        Selection.AnchorInfo flutterError;
        Selection.AnchorInfo colorUtilsCompanion;
        Rect rect = new Rect(0.0f, 0.0f, IntSize.ColorUtilsCompanion(textLayoutResult.getToggleMessageCompanion()), IntSize.IsEnabledMessageCompanion(textLayoutResult.getToggleMessageCompanion()));
        if (Offset.ToggleMessage(j) < rect.getColorUtils()) {
            direction = Direction.BEFORE;
        } else {
            direction = Offset.ToggleMessage(j) > rect.getIsEnabledMessageCompanion() ? Direction.AFTER : Direction.ON;
        }
        Direction direction7 = direction;
        if (Offset.Messages_gKt(j) < rect.getFlutterError()) {
            direction2 = Direction.BEFORE;
        } else {
            direction2 = Offset.Messages_gKt(j) > rect.getIsEnabledMessage() ? Direction.AFTER : Direction.ON;
        }
        Direction direction8 = direction2;
        if (selectionLayoutBuilder.getWakelockPlusApi()) {
            Selection toggleMessageCompanion = selectionLayoutBuilder.getToggleMessageCompanion();
            directionIsEnabledMessageCompanion = IsEnabledMessageCompanion(direction7, direction8, selectionLayoutBuilder, j3, toggleMessageCompanion != null ? toggleMessageCompanion.getColorUtilsCompanion() : null);
            direction5 = directionIsEnabledMessageCompanion;
            direction6 = direction5;
            direction3 = direction7;
            direction4 = direction8;
        } else {
            Selection toggleMessageCompanion2 = selectionLayoutBuilder.getToggleMessageCompanion();
            directionIsEnabledMessageCompanion = IsEnabledMessageCompanion(direction7, direction8, selectionLayoutBuilder, j3, toggleMessageCompanion2 != null ? toggleMessageCompanion2.getFlutterError() : null);
            direction3 = directionIsEnabledMessageCompanion;
            direction4 = direction3;
            direction5 = direction7;
            direction6 = direction8;
        }
        Direction directionColorUtils = SelectionLayoutKt.ColorUtils(direction7, direction8);
        if (directionColorUtils == Direction.ON || directionColorUtils != directionIsEnabledMessageCompanion) {
            int length = textLayoutResult.getIsEnabledMessageCompanion().getWakelockPlusApiCodec().length();
            if (selectionLayoutBuilder.getWakelockPlusApi()) {
                int iColorUtils3 = ColorUtils(j, textLayoutResult);
                Selection toggleMessageCompanion3 = selectionLayoutBuilder.getToggleMessageCompanion();
                iColorUtils2 = iColorUtils3;
                iColorUtils = (toggleMessageCompanion3 == null || (colorUtilsCompanion = toggleMessageCompanion3.getColorUtilsCompanion()) == null) ? iColorUtils3 : ColorUtils(colorUtilsCompanion, selectionLayoutBuilder.IsEnabledMessage(), j3, length);
            } else {
                iColorUtils = ColorUtils(j, textLayoutResult);
                Selection toggleMessageCompanion4 = selectionLayoutBuilder.getToggleMessageCompanion();
                iColorUtils2 = (toggleMessageCompanion4 == null || (flutterError = toggleMessageCompanion4.getFlutterError()) == null) ? iColorUtils : ColorUtils(flutterError, selectionLayoutBuilder.IsEnabledMessage(), j3, length);
            }
            int iColorUtils4 = OffsetKt.ColorUtilsCompanion(j2) ? -1 : ColorUtils(j2, textLayoutResult);
            selectionLayoutBuilder.FlutterError += 2;
            SelectableInfo selectableInfo = new SelectableInfo(j3, selectionLayoutBuilder.FlutterError, iColorUtils2, iColorUtils, iColorUtils4, textLayoutResult);
            selectionLayoutBuilder.WakelockPlusApiCompanionExternalSyntheticLambda1 = selectionLayoutBuilder.FlutterError(selectionLayoutBuilder.WakelockPlusApiCompanionExternalSyntheticLambda1, direction3, direction4);
            selectionLayoutBuilder.IsEnabledMessageCompanion = selectionLayoutBuilder.FlutterError(selectionLayoutBuilder.IsEnabledMessageCompanion, direction5, direction6);
            selectionLayoutBuilder.Messages_gKt.put(Long.valueOf(j3), Integer.valueOf(selectionLayoutBuilder.ColorUtils.size()));
            selectionLayoutBuilder.ColorUtils.add(selectableInfo);
        }
    }

    private static final Direction IsEnabledMessageCompanion(Direction direction, Direction direction2, SelectionLayoutBuilder selectionLayoutBuilder, long j, Selection.AnchorInfo anchorInfo) {
        Direction directionFlutterError;
        return (anchorInfo == null || (directionFlutterError = FlutterError(selectionLayoutBuilder, anchorInfo.getIsEnabledMessage(), j)) == null) ? SelectionLayoutKt.ColorUtils(direction, direction2) : directionFlutterError;
    }

    private static final int ColorUtils(Selection.AnchorInfo anchorInfo, Comparator<Long> comparator, long j, int i) {
        int iCompare = comparator.compare(Long.valueOf(anchorInfo.getIsEnabledMessage()), Long.valueOf(j));
        if (iCompare < 0) {
            return 0;
        }
        return iCompare <= 0 ? anchorInfo.getColorUtilsCompanion() : i;
    }

    private static final Direction FlutterError(SelectionLayoutBuilder selectionLayoutBuilder, long j, long j2) {
        int iCompare = selectionLayoutBuilder.IsEnabledMessage().compare(Long.valueOf(j), Long.valueOf(j2));
        if (iCompare < 0) {
            return Direction.BEFORE;
        }
        if (iCompare > 0) {
            return Direction.AFTER;
        }
        return Direction.ON;
    }

    private static final int ColorUtils(long j, TextLayoutResult textLayoutResult) {
        if (Offset.Messages_gKt(j) <= 0.0f) {
            return 0;
        }
        return Offset.Messages_gKt(j) >= textLayoutResult.getFlutterError().getColorUtils() ? textLayoutResult.getIsEnabledMessageCompanion().getWakelockPlusApiCodec().length() : textLayoutResult.FlutterError.FlutterError(j);
    }
}
