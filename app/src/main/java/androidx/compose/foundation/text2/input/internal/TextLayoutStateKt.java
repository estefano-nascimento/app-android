package androidx.compose.foundation.text2.input.internal;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001e\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001e\u0010\u0006\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001e\u0010\b\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/geometry/Rect;", "p0", "ColorUtils", "(JLandroidx/compose/ui/geometry/Rect;)J", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/text2/input/internal/TextLayoutState;J)J", "IsEnabledMessage"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextLayoutStateKt {
    public static final long ColorUtils(long j, Rect rect) {
        float isEnabledMessageCompanion;
        float isEnabledMessage;
        if (Offset.ToggleMessage(j) < rect.getColorUtils()) {
            isEnabledMessageCompanion = rect.getColorUtils();
        } else {
            isEnabledMessageCompanion = Offset.ToggleMessage(j) > rect.getIsEnabledMessageCompanion() ? rect.getIsEnabledMessageCompanion() : Offset.ToggleMessage(j);
        }
        if (Offset.Messages_gKt(j) < rect.getFlutterError()) {
            isEnabledMessage = rect.getFlutterError();
        } else {
            isEnabledMessage = Offset.Messages_gKt(j) > rect.getIsEnabledMessage() ? rect.getIsEnabledMessage() : Offset.Messages_gKt(j);
        }
        return OffsetKt.ColorUtils(isEnabledMessageCompanion, isEnabledMessage);
    }

    public static final long IsEnabledMessage(TextLayoutState textLayoutState, long j) {
        LayoutCoordinates layoutCoordinatesIsEnabledMessage = textLayoutState.IsEnabledMessage();
        if (layoutCoordinatesIsEnabledMessage == null) {
            return j;
        }
        Offset offsetColorUtilsCompanion = null;
        if (!layoutCoordinatesIsEnabledMessage.Messages_gKt()) {
            layoutCoordinatesIsEnabledMessage = null;
        }
        if (layoutCoordinatesIsEnabledMessage == null) {
            return j;
        }
        LayoutCoordinates layoutCoordinatesColorUtils = textLayoutState.ColorUtils();
        if (layoutCoordinatesColorUtils != null) {
            if (!layoutCoordinatesColorUtils.Messages_gKt()) {
                layoutCoordinatesColorUtils = null;
            }
            if (layoutCoordinatesColorUtils != null) {
                offsetColorUtilsCompanion = Offset.ColorUtilsCompanion(layoutCoordinatesColorUtils.IsEnabledMessage(layoutCoordinatesIsEnabledMessage, j));
            }
        }
        return offsetColorUtilsCompanion != null ? offsetColorUtilsCompanion.ColorUtils : j;
    }

    public static final long IsEnabledMessageCompanion(TextLayoutState textLayoutState, long j) {
        Offset offsetColorUtilsCompanion;
        LayoutCoordinates layoutCoordinatesIsEnabledMessage = textLayoutState.IsEnabledMessage();
        if (layoutCoordinatesIsEnabledMessage == null) {
            return j;
        }
        LayoutCoordinates layoutCoordinatesFlutterError = textLayoutState.FlutterError();
        if (layoutCoordinatesFlutterError != null) {
            offsetColorUtilsCompanion = Offset.ColorUtilsCompanion((layoutCoordinatesIsEnabledMessage.Messages_gKt() && layoutCoordinatesFlutterError.Messages_gKt()) ? layoutCoordinatesIsEnabledMessage.IsEnabledMessage(layoutCoordinatesFlutterError, j) : j);
        } else {
            offsetColorUtilsCompanion = null;
        }
        return offsetColorUtilsCompanion != null ? offsetColorUtilsCompanion.ColorUtils : j;
    }
}
