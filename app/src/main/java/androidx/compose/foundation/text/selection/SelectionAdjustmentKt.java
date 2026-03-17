package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.StringHelpers_androidKt;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a,\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a\u001c\u0010\u000e\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\rH\u0002\u001a\u0014\u0010\u0011\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0014\u0010\u0012\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u001c\u0010\u0013\u001a\u00020\n*\u00020\b2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\nH\u0002\u001a4\u0010\u0015\u001a\u00020\u0007*\u00020\b2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0002\u001a\u001c\u0010\u0019\u001a\u00020\u0007*\u00020\u00032\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0007H\u0002¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\rX\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0007X\u008a\u0084\u0002"}, d2 = {"adjustToBoundaries", "Landroidx/compose/foundation/text/selection/Selection;", TtmlNode.TAG_LAYOUT, "Landroidx/compose/foundation/text/selection/SelectionLayout;", "boundaryFunction", "Landroidx/compose/foundation/text/selection/BoundaryFunction;", "anchorOnBoundary", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "Landroidx/compose/foundation/text/selection/SelectableInfo;", "crossed", "", "isStart", "slot", "", "changeOffset", "info", "newOffset", "ensureAtLeastOneChar", "expandOneChar", "isExpanding", "currentRawOffset", "snapToWordBoundary", "currentLine", "currentOffset", "otherOffset", "updateSelectionBoundary", "previousSelectionAnchor", "foundation_release", "currentRawLine", "anchorSnappedToWordBoundary"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SelectionAdjustmentKt {
    private static final Selection.AnchorInfo IsEnabledMessage(SelectableInfo selectableInfo, boolean z, boolean z2, int i, BoundaryFunction boundaryFunction) {
        int colorUtils = z2 ? selectableInfo.getColorUtils() : selectableInfo.getIsEnabledMessageCompanion();
        if (i == selectableInfo.getToggleMessage()) {
            long jFlutterError = boundaryFunction.FlutterError(selectableInfo, colorUtils);
            int iMessages_gKt = z ^ z2 ? TextRange.Messages_gKt(jFlutterError) : TextRange.IsEnabledMessage(jFlutterError);
            return new Selection.AnchorInfo(SelectionLayoutKt.IsEnabledMessage(selectableInfo.ToggleMessageCompanion, iMessages_gKt), iMessages_gKt, selectableInfo.IsEnabledMessage);
        }
        return new Selection.AnchorInfo(SelectionLayoutKt.IsEnabledMessage(selectableInfo.ToggleMessageCompanion, colorUtils), colorUtils, selectableInfo.IsEnabledMessage);
    }

    public static final Selection IsEnabledMessage(Selection selection, SelectionLayout selectionLayout) {
        int iFlutterError;
        if (!SelectionLayoutKt.IsEnabledMessage(selection, selectionLayout)) {
            return selection;
        }
        String colorUtils = selectionLayout.getMessages_gKt().ToggleMessageCompanion.getIsEnabledMessageCompanion().getWakelockPlusApiCodec().getColorUtils();
        if (selectionLayout.ToggleMessageCompanion() > 1 || selectionLayout.getToggleMessageCompanion() == null || colorUtils.length() == 0) {
            return selection;
        }
        SelectableInfo messages_gKt = selectionLayout.getMessages_gKt();
        String colorUtils2 = messages_gKt.ToggleMessageCompanion.getIsEnabledMessageCompanion().getWakelockPlusApiCodec().getColorUtils();
        int colorUtils3 = messages_gKt.getColorUtils();
        int length = colorUtils2.length();
        boolean z = false;
        if (colorUtils3 == 0) {
            int iFlutterError2 = StringHelpers_androidKt.FlutterError(colorUtils2, 0);
            if (selectionLayout.getWakelockPlusApiCompanion()) {
                return Selection.FlutterError(selection, Selection.AnchorInfo.IsEnabledMessage(selection.getFlutterError(), messages_gKt.getToggleMessageCompanion().FlutterError.ColorUtilsCompanion(iFlutterError2), iFlutterError2), null, true, 2);
            }
            return Selection.FlutterError(selection, null, Selection.AnchorInfo.IsEnabledMessage(selection.getColorUtilsCompanion(), messages_gKt.getToggleMessageCompanion().FlutterError.ColorUtilsCompanion(iFlutterError2), iFlutterError2), false, 1);
        }
        if (colorUtils3 == length) {
            int iColorUtils = StringHelpers_androidKt.ColorUtils(colorUtils2, length);
            if (selectionLayout.getWakelockPlusApiCompanion()) {
                return Selection.FlutterError(selection, Selection.AnchorInfo.IsEnabledMessage(selection.getFlutterError(), messages_gKt.getToggleMessageCompanion().FlutterError.ColorUtilsCompanion(iColorUtils), iColorUtils), null, false, 2);
            }
            return Selection.FlutterError(selection, null, Selection.AnchorInfo.IsEnabledMessage(selection.getColorUtilsCompanion(), messages_gKt.getToggleMessageCompanion().FlutterError.ColorUtilsCompanion(iColorUtils), iColorUtils), true, 1);
        }
        Selection toggleMessageCompanion = selectionLayout.getToggleMessageCompanion();
        if (toggleMessageCompanion != null && toggleMessageCompanion.getIsEnabledMessageCompanion()) {
            z = true;
        }
        if (selectionLayout.getWakelockPlusApiCompanion() ^ z) {
            iFlutterError = StringHelpers_androidKt.ColorUtils(colorUtils2, colorUtils3);
        } else {
            iFlutterError = StringHelpers_androidKt.FlutterError(colorUtils2, colorUtils3);
        }
        if (selectionLayout.getWakelockPlusApiCompanion()) {
            return Selection.FlutterError(selection, Selection.AnchorInfo.IsEnabledMessage(selection.getFlutterError(), messages_gKt.getToggleMessageCompanion().FlutterError.ColorUtilsCompanion(iFlutterError), iFlutterError), null, z, 2);
        }
        return Selection.FlutterError(selection, null, Selection.AnchorInfo.IsEnabledMessage(selection.getColorUtilsCompanion(), messages_gKt.getToggleMessageCompanion().FlutterError.ColorUtilsCompanion(iFlutterError), iFlutterError), z, 1);
    }

    public static final /* synthetic */ Selection IsEnabledMessageCompanion(SelectionLayout selectionLayout, BoundaryFunction boundaryFunction) {
        boolean z = selectionLayout.ColorUtils() == CrossStatus.CROSSED;
        return new Selection(IsEnabledMessage(selectionLayout.WakelockPlusApi(), z, true, selectionLayout.getArtificialStackFrames(), boundaryFunction), IsEnabledMessage(selectionLayout.IsEnabledMessageCompanion(), z, false, selectionLayout.getFlutterError(), boundaryFunction), z);
    }

    public static final /* synthetic */ Selection.AnchorInfo IsEnabledMessageCompanion(SelectableInfo selectableInfo, int i, int i2, int i3, boolean z, boolean z2) {
        int iMessages_gKt;
        int iFlutterError;
        long jWakelockPlusApiCodec = selectableInfo.getToggleMessageCompanion().FlutterError.WakelockPlusApiCodec(i2);
        if (selectableInfo.getToggleMessageCompanion().FlutterError.WakelockPlusApiCompanion(TextRange.Messages_gKt(jWakelockPlusApiCodec)) == i) {
            iMessages_gKt = TextRange.Messages_gKt(jWakelockPlusApiCodec);
        } else if (i >= selectableInfo.getToggleMessageCompanion().FlutterError.getFlutterError()) {
            iMessages_gKt = selectableInfo.getToggleMessageCompanion().FlutterError.Messages_gKt(selectableInfo.getToggleMessageCompanion().FlutterError.getFlutterError() - 1);
        } else {
            iMessages_gKt = selectableInfo.getToggleMessageCompanion().FlutterError.Messages_gKt(i);
        }
        if (selectableInfo.getToggleMessageCompanion().FlutterError.WakelockPlusApiCompanion(TextRange.IsEnabledMessage(jWakelockPlusApiCodec)) == i) {
            iFlutterError = TextRange.IsEnabledMessage(jWakelockPlusApiCodec);
        } else if (i >= selectableInfo.getToggleMessageCompanion().FlutterError.getFlutterError()) {
            iFlutterError = selectableInfo.getToggleMessageCompanion().FlutterError.FlutterError(selectableInfo.getToggleMessageCompanion().FlutterError.getFlutterError() - 1, false);
        } else {
            iFlutterError = selectableInfo.getToggleMessageCompanion().FlutterError.FlutterError(i, false);
        }
        if (iMessages_gKt == i3) {
            return new Selection.AnchorInfo(SelectionLayoutKt.IsEnabledMessage(selectableInfo.ToggleMessageCompanion, iFlutterError), iFlutterError, selectableInfo.IsEnabledMessage);
        }
        if (iFlutterError == i3) {
            return new Selection.AnchorInfo(SelectionLayoutKt.IsEnabledMessage(selectableInfo.ToggleMessageCompanion, iMessages_gKt), iMessages_gKt, selectableInfo.IsEnabledMessage);
        }
        if (!(z ^ z2) ? i2 >= iMessages_gKt : i2 > iFlutterError) {
            iMessages_gKt = iFlutterError;
        }
        return new Selection.AnchorInfo(SelectionLayoutKt.IsEnabledMessage(selectableInfo.ToggleMessageCompanion, iMessages_gKt), iMessages_gKt, selectableInfo.IsEnabledMessage);
    }

    public static final /* synthetic */ Selection.AnchorInfo FlutterError(final SelectionLayout selectionLayout, final SelectableInfo selectableInfo, Selection.AnchorInfo anchorInfo) {
        final int colorUtils = selectionLayout.getWakelockPlusApiCompanion() ? selectableInfo.getColorUtils() : selectableInfo.getIsEnabledMessageCompanion();
        if ((selectionLayout.getWakelockPlusApiCompanion() ? selectionLayout.getArtificialStackFrames() : selectionLayout.getFlutterError()) == selectableInfo.getToggleMessage()) {
            final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<Integer>() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustmentKt$updateSelectionBoundary$currentRawLine$2
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final Integer invoke() {
                    TextLayoutResult toggleMessageCompanion = selectableInfo.getToggleMessageCompanion();
                    return Integer.valueOf(toggleMessageCompanion.FlutterError.WakelockPlusApiCompanion(colorUtils));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
            final int isEnabledMessageCompanion = selectionLayout.getWakelockPlusApiCompanion() ? selectableInfo.getIsEnabledMessageCompanion() : selectableInfo.getColorUtils();
            final int i = colorUtils;
            Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<Selection.AnchorInfo>() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustmentKt$updateSelectionBoundary$anchorSnappedToWordBoundary$2
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                public final Selection.AnchorInfo invoke() {
                    return SelectionAdjustmentKt.IsEnabledMessageCompanion(selectableInfo, ((Number) lazy.getValue()).intValue(), i, isEnabledMessageCompanion, selectionLayout.getWakelockPlusApiCompanion(), selectionLayout.ColorUtils() == CrossStatus.CROSSED);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
            if (selectableInfo.getIsEnabledMessage() == anchorInfo.getIsEnabledMessage()) {
                int flutterError = selectableInfo.getFlutterError();
                if (colorUtils == flutterError) {
                    return anchorInfo;
                }
                if (((Number) lazy.getValue()).intValue() == selectableInfo.getToggleMessageCompanion().FlutterError.WakelockPlusApiCompanion(flutterError)) {
                    int colorUtilsCompanion = anchorInfo.getColorUtilsCompanion();
                    long jWakelockPlusApiCodec = selectableInfo.getToggleMessageCompanion().FlutterError.WakelockPlusApiCodec(colorUtilsCompanion);
                    boolean wakelockPlusApiCompanion = selectionLayout.getWakelockPlusApiCompanion();
                    if (selectableInfo.getFlutterError() != -1) {
                        if (colorUtils != selectableInfo.getFlutterError()) {
                            if (!(wakelockPlusApiCompanion ^ (selectableInfo.ColorUtilsCompanion() == CrossStatus.CROSSED))) {
                            }
                        }
                        return new Selection.AnchorInfo(SelectionLayoutKt.IsEnabledMessage(selectableInfo.ToggleMessageCompanion, colorUtils), colorUtils, selectableInfo.IsEnabledMessage);
                    }
                    if (colorUtilsCompanion != TextRange.Messages_gKt(jWakelockPlusApiCodec) && colorUtilsCompanion != TextRange.IsEnabledMessage(jWakelockPlusApiCodec)) {
                        return new Selection.AnchorInfo(SelectionLayoutKt.IsEnabledMessage(selectableInfo.ToggleMessageCompanion, colorUtils), colorUtils, selectableInfo.IsEnabledMessage);
                    }
                }
            }
            return (Selection.AnchorInfo) lazy2.getValue();
        }
        return new Selection.AnchorInfo(SelectionLayoutKt.IsEnabledMessage(selectableInfo.ToggleMessageCompanion, colorUtils), colorUtils, selectableInfo.IsEnabledMessage);
    }
}
