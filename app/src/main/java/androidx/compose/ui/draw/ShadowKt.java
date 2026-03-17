package androidx.compose.ui.draw;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ShadowKt {
    public static /* synthetic */ Modifier FlutterError(Modifier modifier, final float f, final Shape shape, final boolean z) {
        final long jFlutterError = GraphicsLayerScopeKt.FlutterError();
        final long jFlutterError2 = GraphicsLayerScopeKt.FlutterError();
        if (Dp.FlutterError(f, Dp.FlutterError(0.0f)) > 0 || z) {
            return InspectableValueKt.ColorUtilsCompanion(modifier, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.ui.draw.ShadowKt$shadow-s4CzXII$$inlined$debugInspectorInfo$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                    ColorUtilsCompanion(inspectorInfo);
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(InspectorInfo inspectorInfo) {
                    inspectorInfo.ColorUtilsCompanion = "shadow";
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("elevation", Dp.IsEnabledMessageCompanion(f)));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("shape", shape));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("clip", Boolean.valueOf(z)));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("ambientColor", Color.ColorUtilsCompanion(jFlutterError)));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("spotColor", Color.ColorUtilsCompanion(jFlutterError2)));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            } : InspectableValueKt.IsEnabledMessageCompanion(), GraphicsLayerModifierKt.IsEnabledMessage(Modifier.INSTANCE, new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.ui.draw.ShadowKt$shadow$2$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(GraphicsLayerScope graphicsLayerScope) {
                    IsEnabledMessageCompanion(graphicsLayerScope);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(GraphicsLayerScope graphicsLayerScope) {
                    graphicsLayerScope.WakelockPlusApiCompanionExternalSyntheticLambda0(graphicsLayerScope.IsEnabledMessageCompanion(f));
                    graphicsLayerScope.IsEnabledMessageCompanion(shape);
                    graphicsLayerScope.IsEnabledMessage(z);
                    graphicsLayerScope.ToggleMessage(jFlutterError);
                    graphicsLayerScope.WakelockPlusApiCompanion(jFlutterError2);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            }));
        }
        return modifier;
    }
}
