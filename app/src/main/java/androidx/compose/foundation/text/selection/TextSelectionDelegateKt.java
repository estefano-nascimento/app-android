package androidx.compose.foundation.text.selection;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.MultiParagraphKt;
import androidx.compose.ui.text.ParagraphInfo;
import androidx.compose.ui.text.TextLayoutResult;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/ui/text/TextLayoutResult;", "p0", "", "p1", "", "p2", "p3", "Landroidx/compose/ui/geometry/Offset;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/text/TextLayoutResult;IZZ)J"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextSelectionDelegateKt {
    public static final long IsEnabledMessageCompanion(TextLayoutResult textLayoutResult, int i, boolean z, boolean z2) {
        int iIsEnabledMessage;
        int iWakelockPlusApiCompanion = textLayoutResult.FlutterError.WakelockPlusApiCompanion(i);
        if (iWakelockPlusApiCompanion >= textLayoutResult.FlutterError.getFlutterError()) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        boolean z3 = textLayoutResult.FlutterError.ColorUtilsCompanion(((!z || z2) && (z || !z2)) ? Math.max(i + (-1), 0) : i) == textLayoutResult.FlutterError.WakelockPlusApiCompanioncodec2(i);
        MultiParagraph multiParagraph = textLayoutResult.FlutterError;
        multiParagraph.IsEnabledMessage(i);
        if (i == multiParagraph.IsEnabledMessage.getFlutterError().length()) {
            iIsEnabledMessage = CollectionsKt.getLastIndex(multiParagraph.WakelockPlusApi);
        } else {
            iIsEnabledMessage = MultiParagraphKt.IsEnabledMessage(multiParagraph.WakelockPlusApi, i);
        }
        ParagraphInfo paragraphInfo = multiParagraph.WakelockPlusApi.get(iIsEnabledMessage);
        return OffsetKt.ColorUtils(paragraphInfo.getColorUtils().IsEnabledMessage(RangesKt.coerceIn(i, paragraphInfo.IsEnabledMessageCompanion, paragraphInfo.IsEnabledMessage) - paragraphInfo.IsEnabledMessageCompanion, z3), textLayoutResult.FlutterError.ToggleMessageCompanion(iWakelockPlusApiCompanion));
    }
}
