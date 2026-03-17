package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Path;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CanvasDrawScopeKt {
    public static final /* synthetic */ DrawTransform FlutterError(final DrawContext drawContext) {
        return new DrawTransform() { // from class: androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1
            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            public final void FlutterError(float f, float f2) {
                Canvas canvasIsEnabledMessageCompanion = drawContext.IsEnabledMessageCompanion();
                DrawContext drawContext2 = drawContext;
                long jColorUtils = SizeKt.ColorUtils(Size.IsEnabledMessage(drawContext2.ColorUtils()) - (f + 0.0f), Size.FlutterError(drawContext.ColorUtils()) - (f2 + 0.0f));
                if (Size.IsEnabledMessage(jColorUtils) < 0.0f || Size.FlutterError(jColorUtils) < 0.0f) {
                    throw new IllegalArgumentException("Width and height must be greater than or equal to zero".toString());
                }
                drawContext2.FlutterError(jColorUtils);
                canvasIsEnabledMessageCompanion.FlutterError(0.0f, 0.0f);
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            public final void IsEnabledMessageCompanion(float p0, float p1, float p2, float p3, int p4) {
                drawContext.IsEnabledMessageCompanion().IsEnabledMessageCompanion(p0, p1, p2, p3, p4);
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            public final void IsEnabledMessage(Path p0, int p1) {
                drawContext.IsEnabledMessageCompanion().ColorUtils(p0, p1);
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            public final void IsEnabledMessage(float p0, float p1) {
                drawContext.IsEnabledMessageCompanion().FlutterError(p0, p1);
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            public final void IsEnabledMessage(float p0, long p1) {
                Canvas canvasIsEnabledMessageCompanion = drawContext.IsEnabledMessageCompanion();
                canvasIsEnabledMessageCompanion.FlutterError(Offset.ToggleMessage(p1), Offset.Messages_gKt(p1));
                canvasIsEnabledMessageCompanion.ColorUtils(p0);
                canvasIsEnabledMessageCompanion.FlutterError(-Offset.ToggleMessage(p1), -Offset.Messages_gKt(p1));
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            public final void ColorUtils(float p0, float p1, long p2) {
                Canvas canvasIsEnabledMessageCompanion = drawContext.IsEnabledMessageCompanion();
                canvasIsEnabledMessageCompanion.FlutterError(Offset.ToggleMessage(p2), Offset.Messages_gKt(p2));
                canvasIsEnabledMessageCompanion.ColorUtils(p0, p1);
                canvasIsEnabledMessageCompanion.FlutterError(-Offset.ToggleMessage(p2), -Offset.Messages_gKt(p2));
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            public final void ColorUtilsCompanion(float[] p0) {
                drawContext.IsEnabledMessageCompanion().FlutterError(p0);
            }
        };
    }
}
