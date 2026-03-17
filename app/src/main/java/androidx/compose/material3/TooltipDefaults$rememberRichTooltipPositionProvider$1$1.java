package androidx.compose.material3;

import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J2\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material3/TooltipDefaults$rememberRichTooltipPositionProvider$1$1;", "Landroidx/compose/ui/window/PopupPositionProvider;", "Landroidx/compose/ui/unit/IntRect;", "p0", "Landroidx/compose/ui/unit/IntSize;", "p1", "Landroidx/compose/ui/unit/LayoutDirection;", "p2", "p3", "Landroidx/compose/ui/unit/IntOffset;", "ColorUtils", "(Landroidx/compose/ui/unit/IntRect;JLandroidx/compose/ui/unit/LayoutDirection;J)J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TooltipDefaults$rememberRichTooltipPositionProvider$1$1 implements PopupPositionProvider {
    final /* synthetic */ int ColorUtils;

    @Override // androidx.compose.ui.window.PopupPositionProvider
    public final long ColorUtils(IntRect p0, long p1, LayoutDirection p2, long p3) {
        int isEnabledMessage = p0.getIsEnabledMessage();
        if (IntSize.ColorUtilsCompanion(p3) + isEnabledMessage > IntSize.ColorUtilsCompanion(p1) && (isEnabledMessage = p0.getColorUtilsCompanion() - IntSize.ColorUtilsCompanion(p3)) < 0) {
            isEnabledMessage = p0.getColorUtilsCompanion() + (((p0.IsEnabledMessage - p0.ColorUtilsCompanion) - IntSize.ColorUtilsCompanion(p3)) / 2);
        }
        int colorUtils = (p0.getColorUtils() - IntSize.IsEnabledMessageCompanion(p3)) - this.ColorUtils;
        if (colorUtils < 0) {
            colorUtils = this.ColorUtils + p0.getIsEnabledMessageCompanion();
        }
        return IntOffsetKt.ColorUtilsCompanion(isEnabledMessage, colorUtils);
    }
}
