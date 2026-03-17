package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.RenderEffectKt;
import androidx.compose.ui.graphics.Shape;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/GraphicsLayerScope;", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/graphics/GraphicsLayerScope;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class BlurKt$blur$1 extends Lambda implements Function1<GraphicsLayerScope, Unit> {
    final /* synthetic */ float $ColorUtils;
    final /* synthetic */ int $ColorUtilsCompanion;
    final /* synthetic */ boolean $FlutterError;
    final /* synthetic */ float $IsEnabledMessage;
    final /* synthetic */ Shape $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(GraphicsLayerScope graphicsLayerScope) {
        ColorUtilsCompanion(graphicsLayerScope);
        return Unit.INSTANCE;
    }

    public final void ColorUtilsCompanion(GraphicsLayerScope graphicsLayerScope) {
        float fIsEnabledMessageCompanion = graphicsLayerScope.IsEnabledMessageCompanion(this.$IsEnabledMessage);
        float fIsEnabledMessageCompanion2 = graphicsLayerScope.IsEnabledMessageCompanion(this.$ColorUtils);
        graphicsLayerScope.IsEnabledMessage((fIsEnabledMessageCompanion <= 0.0f || fIsEnabledMessageCompanion2 <= 0.0f) ? null : RenderEffectKt.ColorUtilsCompanion(fIsEnabledMessageCompanion, fIsEnabledMessageCompanion2, this.$ColorUtilsCompanion));
        Shape shapeColorUtilsCompanion = this.$IsEnabledMessageCompanion;
        if (shapeColorUtilsCompanion == null) {
            shapeColorUtilsCompanion = RectangleShapeKt.ColorUtilsCompanion();
        }
        graphicsLayerScope.IsEnabledMessageCompanion(shapeColorUtilsCompanion);
        graphicsLayerScope.IsEnabledMessage(this.$FlutterError);
    }
}
