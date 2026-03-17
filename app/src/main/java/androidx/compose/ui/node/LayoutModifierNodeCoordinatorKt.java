package androidx.compose.ui.node;

import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.unit.IntOffset;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LayoutModifierNodeCoordinatorKt {
    public static final /* synthetic */ int ColorUtils(LookaheadCapablePlaceable lookaheadCapablePlaceable, AlignmentLine alignmentLine) {
        int iColorUtilsCompanion;
        LookaheadCapablePlaceable lookaheadCapablePlaceable_BOUNDARY = lookaheadCapablePlaceable._BOUNDARY();
        if (lookaheadCapablePlaceable_BOUNDARY == null) {
            StringBuilder sb = new StringBuilder("Child of ");
            sb.append(lookaheadCapablePlaceable);
            sb.append(" cannot be null when calculating alignment line");
            throw new IllegalStateException(sb.toString().toString());
        }
        if (lookaheadCapablePlaceable.CoroutineDebuggingKt().Messages_gKt().containsKey(alignmentLine)) {
            Integer num = lookaheadCapablePlaceable.CoroutineDebuggingKt().Messages_gKt().get(alignmentLine);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int iIsEnabledMessageCompanion = lookaheadCapablePlaceable_BOUNDARY.IsEnabledMessageCompanion(alignmentLine);
        if (iIsEnabledMessageCompanion == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        lookaheadCapablePlaceable_BOUNDARY.ColorUtilsCompanion = true;
        lookaheadCapablePlaceable.ColorUtils = true;
        lookaheadCapablePlaceable.ICustomTabsService();
        lookaheadCapablePlaceable_BOUNDARY.ColorUtilsCompanion = false;
        lookaheadCapablePlaceable.ColorUtils = false;
        if (alignmentLine instanceof HorizontalAlignmentLine) {
            iColorUtilsCompanion = IntOffset.ToggleMessageCompanion(lookaheadCapablePlaceable_BOUNDARY.getWakelockPlusApiCompanioncodec2());
        } else {
            iColorUtilsCompanion = IntOffset.ColorUtilsCompanion(lookaheadCapablePlaceable_BOUNDARY.getWakelockPlusApiCompanioncodec2());
        }
        return iIsEnabledMessageCompanion + iColorUtilsCompanion;
    }
}
