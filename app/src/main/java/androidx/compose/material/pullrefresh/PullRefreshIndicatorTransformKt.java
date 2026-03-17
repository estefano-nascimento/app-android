package androidx.compose.material.pullrefresh;

import androidx.compose.animation.core.EasingKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/material/pullrefresh/PullRefreshState;", "p0", "", "p1", "ColorUtils", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/pullrefresh/PullRefreshState;Z)Landroidx/compose/ui/Modifier;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PullRefreshIndicatorTransformKt {
    public static final Modifier ColorUtils(Modifier modifier, final PullRefreshState pullRefreshState, final boolean z) {
        Function1<InspectorInfo, Unit> function1IsEnabledMessageCompanion = InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorTransformKt$pullRefreshIndicatorTransform$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                IsEnabledMessageCompanion(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "pullRefreshIndicatorTransform";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("state", pullRefreshState));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("scale", Boolean.valueOf(z)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion();
        Modifier.Companion companion = Modifier.INSTANCE;
        return InspectableValueKt.ColorUtilsCompanion(modifier, function1IsEnabledMessageCompanion, GraphicsLayerModifierKt.IsEnabledMessage(DrawModifierKt.FlutterError(Modifier.INSTANCE, new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorTransformKt$pullRefreshIndicatorTransform$2$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                FlutterError(contentDrawScope);
                return Unit.INSTANCE;
            }

            public final void FlutterError(ContentDrawScope contentDrawScope) {
                ClipOp.Companion companion2 = ClipOp.INSTANCE;
                int iColorUtilsCompanion = ClipOp.Companion.ColorUtilsCompanion();
                DrawContext flutterError = contentDrawScope.getFlutterError();
                long jColorUtils = flutterError.ColorUtils();
                flutterError.IsEnabledMessageCompanion().IsEnabledMessage();
                flutterError.getColorUtils().IsEnabledMessageCompanion(-3.4028235E38f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE, iColorUtilsCompanion);
                contentDrawScope.FlutterError();
                flutterError.IsEnabledMessageCompanion().ColorUtilsCompanion();
                flutterError.FlutterError(jColorUtils);
            }
        }), new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorTransformKt$pullRefreshIndicatorTransform$2$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(GraphicsLayerScope graphicsLayerScope) {
                ColorUtilsCompanion(graphicsLayerScope);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(GraphicsLayerScope graphicsLayerScope) {
                graphicsLayerScope.WakelockPlusApiCodec(pullRefreshState.IsEnabledMessage() - Size.FlutterError(graphicsLayerScope.getCoroutineDebuggingKt()));
                if (!z || pullRefreshState.FlutterError()) {
                    return;
                }
                float fCoerceIn = RangesKt.coerceIn(EasingKt.IsEnabledMessage().ColorUtils(pullRefreshState.IsEnabledMessage() / pullRefreshState.ToggleMessageCompanion()), 0.0f, 1.0f);
                graphicsLayerScope.WakelockPlusApiCompanionExternalSyntheticLambda1(fCoerceIn);
                graphicsLayerScope.ArtificialStackFrames(fCoerceIn);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }));
    }
}
