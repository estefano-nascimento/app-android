package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u001a\u0010\f\u001a\u00020\b8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000b\"\u0014\u0010\u0005\u001a\u00020\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006"}, d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/gestures/Orientation;", "p0", "ColorUtilsCompanion", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/Orientation;)Landroidx/compose/ui/Modifier;", "FlutterError", "Landroidx/compose/ui/Modifier;", "IsEnabledMessage", "Landroidx/compose/ui/unit/Dp;", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "()F", "IsEnabledMessageCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ClipScrollableContainerKt {
    private static final float ColorUtils = Dp.FlutterError(30.0f);
    private static final Modifier FlutterError = ClipKt.IsEnabledMessage(Modifier.INSTANCE, new Shape() { // from class: androidx.compose.foundation.ClipScrollableContainerKt$HorizontalScrollableClipModifier$1
        @Override // androidx.compose.ui.graphics.Shape
        public final Outline IsEnabledMessageCompanion(long p0, LayoutDirection p1, Density p2) {
            float fColorUtils = p2.ColorUtils(ClipScrollableContainerKt.ColorUtilsCompanion());
            return new Outline.Rectangle(new Rect(0.0f, -fColorUtils, Size.IsEnabledMessage(p0), Size.FlutterError(p0) + fColorUtils));
        }
    });
    private static final Modifier ColorUtilsCompanion = ClipKt.IsEnabledMessage(Modifier.INSTANCE, new Shape() { // from class: androidx.compose.foundation.ClipScrollableContainerKt$VerticalScrollableClipModifier$1
        @Override // androidx.compose.ui.graphics.Shape
        public final Outline IsEnabledMessageCompanion(long p0, LayoutDirection p1, Density p2) {
            float fColorUtils = p2.ColorUtils(ClipScrollableContainerKt.ColorUtilsCompanion());
            return new Outline.Rectangle(new Rect(-fColorUtils, 0.0f, Size.IsEnabledMessage(p0) + fColorUtils, Size.FlutterError(p0)));
        }
    });

    public static final Modifier ColorUtilsCompanion(Modifier modifier, Orientation orientation) {
        return modifier.FlutterError(orientation == Orientation.Vertical ? ColorUtilsCompanion : FlutterError);
    }

    public static final float ColorUtilsCompanion() {
        return ColorUtils;
    }
}
