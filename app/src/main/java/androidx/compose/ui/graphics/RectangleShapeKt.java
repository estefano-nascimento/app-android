package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0001\u001a\u00020\u00008\u0007¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/Shape;", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/Shape;", "()Landroidx/compose/ui/graphics/Shape;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RectangleShapeKt {
    private static final Shape ColorUtilsCompanion = new Shape() { // from class: androidx.compose.ui.graphics.RectangleShapeKt$RectangleShape$1
        @Override // androidx.compose.ui.graphics.Shape
        public final /* synthetic */ Outline IsEnabledMessageCompanion(long j, LayoutDirection layoutDirection, Density density) {
            return new Outline.Rectangle(SizeKt.FlutterError(j));
        }

        public final String toString() {
            return "RectangleShape";
        }
    };

    public static final Shape ColorUtilsCompanion() {
        return ColorUtilsCompanion;
    }
}
